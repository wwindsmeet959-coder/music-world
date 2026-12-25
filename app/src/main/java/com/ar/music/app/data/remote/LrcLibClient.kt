package com.ar.music.app.data.remote

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import okhttp3.HttpUrl.Companion.toHttpUrl
import okhttp3.OkHttpClient
import okhttp3.Request
import org.json.JSONArray
import org.json.JSONObject
import java.io.IOException
import java.net.UnknownHostException
import java.text.Normalizer
import java.util.Locale
import javax.inject.Inject
import javax.inject.Singleton
import kotlin.math.abs
import kotlin.math.max
import kotlin.math.min
import kotlin.math.pow
import kotlin.math.roundToLong

/**
 * Looks up synced/plain lyrics on LRCLIB. Results (including misses) are cached in memory
 * and requests are paced/rate-limited politely.
 */
@Singleton
class LrcLibClient @Inject constructor(private val client: OkHttpClient) {

    private data class CacheEntry(val at: Long, val ttl: Long, val value: JSONObject)

    private data class Want(
        val title: String,
        val artist: String,
        val album: String?,
        val durationSec: Int,
    )

    private data class LrcWord(var startMs: Long, var endMs: Long?, var text: String)

    private data class LrcLine(
        var startMs: Long,
        var endMs: Long?,
        val text: String,
        val words: List<LrcWord>,
    )

    private data class ParsedWords(val text: String, val words: List<LrcWord>)

    private val base = "https://lrclib.net"
    private val userAgent = "AR-MUSIC/1.0 (Android music app; lyrics via LRCLIB)"
    private val gate = Mutex()
    private val cache = HashMap<String, CacheEntry>()

    @Volatile
    private var blockedUntil = 0L
    private var lastAsked = 0L
    private var refusals = 0

    suspend fun lookupLyrics(title: String, artist: String, album: String, durationSec: Int): JSONObject {
        val titleTrim = title.trim()
        val artistTrim = artist.trim()
        val albumTrim = album.trim()
        val duration = if (durationSec > 0) durationSec else 0
        val want = Want(titleTrim, artistTrim, albumTrim.ifEmpty { null }, duration)

        if (
            titleTrim.isEmpty() ||
            artistTrim.isEmpty() ||
            artistTrim.equals("unknown artist", ignoreCase = true)
        ) {
            return JSONObject()
                .put("found", false)
                .put("provider", "lrclib")
                .put("reason", "metadata")
        }

        val cacheKey = "lrclib:${normText(titleTrim)}|${normText(artistTrim)}|${normText(albumTrim)}|$duration"
        synchronized(cache) {
            val entry = cache[cacheKey]
            if (entry != null && System.currentTimeMillis() - entry.at < entry.ttl) {
                return entry.value
            }
        }

        var directDoc: JSONObject? = null
        if (want.durationSec > 0) {
            val params = linkedMapOf(
                "track_name" to titleTrim,
                "artist_name" to artistTrim,
                "duration" to want.durationSec.toString(),
            )
            if (albumTrim.isNotEmpty()) params["album_name"] = albumTrim
            val res = lrclibGet("/api/get", params)
            val record = when (res) {
                is JSONArray -> res.optJSONObject(0)
                is JSONObject -> res
                else -> null
            }
            if (record != null && record.text("trackName").isNotEmpty()) {
                val score = scoreRecord(record, want)
                if (score > 0.0 || record.optBoolean("instrumental", false)) {
                    directDoc = buildDoc(record)
                }
            }
        }

        var doc = directDoc
        if (doc == null || (!doc.optBoolean("synced", false) && !doc.optBoolean("instrumental", false))) {
            val params = linkedMapOf(
                "track_name" to titleTrim,
                "artist_name" to artistTrim,
            )
            val res = lrclibGet("/api/search", params)
            if (res is JSONArray) {
                var best: JSONObject? = null
                var bestScore = 0.0
                for (index in 0 until res.length()) {
                    val record = res.optJSONObject(index) ?: continue
                    if (
                        record.text("syncedLyrics").isNotEmpty() ||
                        record.text("plainLyrics").isNotEmpty() ||
                        record.optBoolean("instrumental", false) ||
                        rawText(record.opt("lyricsfile")).isNotEmpty()
                    ) {
                        val score = scoreRecord(record, want)
                        if (score > bestScore) {
                            best = record
                            bestScore = score
                        }
                    }
                }
                if (best != null && bestScore >= 45.0) {
                    val built = buildDoc(best)
                    if (built != null && (built.optBoolean("synced", false) || built.optBoolean("instrumental", false))) {
                        doc = built
                    } else if (doc == null && built != null) {
                        doc = built
                    }
                }
            }
        }

        val result = doc ?: JSONObject()
            .put("found", false)
            .put("provider", "lrclib")
            .put("reason", "not_found")
        val ttl = if (result.optBoolean("found", false)) SYNCED_TTL_MS else MISS_TTL_MS
        synchronized(cache) {
            cache[cacheKey] = CacheEntry(System.currentTimeMillis(), ttl, result)
            if (cache.size > 400) {
                cache.entries.sortedBy { it.value.at }.take(100).forEach { cache.remove(it.key) }
            }
        }
        return result
    }

    private suspend fun lrclibGet(path: String, params: Map<String, String>): Any? {
        val now = System.currentTimeMillis()
        if (now < blockedUntil) {
            throw LyricsProblem(
                kind = "rate_limited",
                retryAfterMs = blockedUntil - now,
                message = "LRCLIB asked us to slow down.",
            )
        }
        return withContext(Dispatchers.IO) {
            gate.withLock {
                val nowLocked = System.currentTimeMillis()
                if (nowLocked < blockedUntil) {
                    throw LyricsProblem(
                        kind = "rate_limited",
                        retryAfterMs = blockedUntil - nowLocked,
                        message = "LRCLIB asked us to slow down.",
                    )
                }
                val waitMs = (lastAsked + MIN_INTERVAL_MS) - System.currentTimeMillis()
                if (waitMs > 0) delay(waitMs)
                lastAsked = System.currentTimeMillis()

                val url = buildUrl(path, params)
                val request = Request.Builder()
                    .url(url)
                    .header("User-Agent", userAgent)
                    .header("Accept", "application/json")
                    .get()
                    .build()
                val call = client.newCall(request)
                call.timeout().timeout(9, java.util.concurrent.TimeUnit.SECONDS)
                try {
                    call.execute().use { response ->
                        val code = response.code
                        if (code == 404) return@use null
                        if (code == 429) {
                            val retryAfter = response.header("Retry-After")?.toDoubleOrNull()
                            refusals++
                            val wait = if (
                                retryAfter != null &&
                                retryAfter.isFinite() &&
                                retryAfter > 0.0
                            ) {
                                retryAfter * 1000.0
                            } else {
                                2.0.pow(min(refusals - 1, 4)) * 30000.0
                            }
                            val waitMs2 = min(600000.0, wait).roundToLong()
                            blockedUntil = System.currentTimeMillis() + waitMs2
                            throw LyricsProblem(
                                kind = "rate_limited",
                                retryAfterMs = waitMs2,
                                message = "LRCLIB asked us to slow down.",
                            )
                        }
                        if (!response.isSuccessful) {
                            throw LyricsProblem(
                                kind = "failed",
                                message = "LRCLIB answered $code.",
                            )
                        }
                        refusals = 0
                        val body = response.body?.string().orEmpty().trim()
                        try {
                            if (body.startsWith("[")) JSONArray(body) else JSONObject(body)
                        } catch (_: Exception) {
                            throw LyricsProblem(
                                kind = "failed",
                                message = "LRCLIB returned an unreadable answer.",
                            )
                        }
                    }
                } catch (_: UnknownHostException) {
                    throw LyricsProblem(
                        kind = "offline",
                        message = "Cannot reach LRCLIB.",
                    )
                } catch (_: IOException) {
                    throw LyricsProblem(
                        kind = "failed",
                        message = "LRCLIB request failed.",
                    )
                }
            }
        }
    }

    private fun buildUrl(path: String, params: Map<String, String>): String {
        val builder = (base + path).toHttpUrl().newBuilder()
        for ((key, value) in params) builder.addQueryParameter(key, value)
        return builder.build().toString()
    }

    private fun buildDoc(json: JSONObject): JSONObject? {
        val attribution = JSONObject()
            .put("name", "LRCLIB")
            .put("url", "https://lrclib.net")
        val albumValue = json.opt("albumName")
        val matched = JSONObject()
            .put("title", json.text("trackName"))
            .put("artist", json.text("artistName"))
            .put(
                "album",
                if (albumValue == null || albumValue == JSONObject.NULL) JSONObject.NULL else json.text("albumName"),
            )
            .put("durationSec", numberOrZero(json, "duration"))

        if (json.optBoolean("instrumental", false)) {
            return JSONObject()
                .put("found", true)
                .put("provider", "lrclib")
                .put("attribution", attribution)
                .put("id", json.opt("id") ?: JSONObject.NULL)
                .put("synced", false)
                .put("instrumental", true)
                .put("hasWordSync", false)
                .put("lines", JSONArray())
                .put("plain", JSONArray())
                .put("matched", matched)
        }

        val syncedRaw = parseLrc(json.text("syncedLyrics"))
        var lines: List<LrcLine>? = syncedRaw
        var synced = syncedRaw != null && syncedRaw.isNotEmpty()
        if (!synced) {
            val lyricsFile = json.opt("lyricsfile")
            if (lyricsFile != null && lyricsFile != JSONObject.NULL) {
                try {
                    val doc = when {
                        lyricsFile is JSONObject -> lyricsFile
                        lyricsFile is String && lyricsFile.trim().startsWith("{") -> JSONObject(lyricsFile)
                        else -> null
                    }
                    if (doc != null) {
                        val raw = doc.opt("syncedLyrics") ?: doc.opt("lrc") ?: doc.opt("lyrics")
                        if (raw is String) {
                            val parsed = parseLrc(raw)
                            if (parsed != null) {
                                lines = parsed
                                synced = parsed.isNotEmpty()
                            }
                        }
                    }
                } catch (_: Exception) {
                    // Ignore malformed embedded lyrics documents.
                }
            }
        }

        val plain: List<String> = if (synced) {
            emptyList()
        } else {
            val plainLyrics = json.text("plainLyrics")
            if (plainLyrics.isEmpty()) emptyList() else trimBlankLines(LINE_BREAK.split(plainLyrics))
        }
        if (!synced && plain.isEmpty()) return null

        val hasWordSync = synced && lines != null && lines.any { it.words.isNotEmpty() }
        val plainArray = JSONArray()
        for (line in plain) plainArray.put(line)
        return JSONObject()
            .put("found", true)
            .put("provider", "lrclib")
            .put("attribution", attribution)
            .put("id", json.opt("id") ?: JSONObject.NULL)
            .put("synced", synced)
            .put("estimated", false)
            .put("instrumental", false)
            .put("hasWordSync", hasWordSync)
            .put("lines", if (synced) linesToJson(lines ?: emptyList()) else JSONArray())
            .put("plain", plainArray)
            .put("matched", matched)
    }

    private fun linesToJson(lines: List<LrcLine>): JSONArray {
        val result = JSONArray()
        for (line in lines) {
            val lineObject = JSONObject()
            lineObject.put("startMs", line.startMs)
            line.endMs?.let { lineObject.put("endMs", it) }
            lineObject.put("text", line.text)
            val wordsArray = JSONArray()
            for (word in line.words) {
                val wordObject = JSONObject()
                wordObject.put("startMs", word.startMs)
                word.endMs?.let { wordObject.put("endMs", it) }
                wordObject.put("text", word.text)
                wordsArray.put(wordObject)
            }
            lineObject.put("words", wordsArray)
            result.put(lineObject)
        }
        return result
    }

    private fun normText(input: String?): String {
        val value = input ?: ""
        val normalized = Normalizer.normalize(value, Normalizer.Form.NFD)
        val lower = COMBINING_RE.replace(normalized, "").lowercase(Locale.ROOT)
        var text = BRACKET_ROUND_RE.replace(lower, " ")
        text = BRACKET_SQUARE_RE.replace(text, " ")
        text = DASH_SUFFIX_RE.replace(text, " ")
        text = NON_WORD_RE.replace(text, " ")
        return text.trim()
    }

    private fun titleMatch(title: String, other: String): Double {
        val a = normText(title)
        val b = normText(other)
        if (a.isEmpty() || b.isEmpty()) return 0.0
        if (a == b) return 1.0
        if (a.contains(b) || b.contains(a)) return 0.8
        val setA = a.split(' ').toSet()
        val setB = b.split(' ').toSet()
        var hits = 0
        for (token in setA) {
            if (token in setB) hits++
        }
        return hits.toDouble() / max(setA.size, setB.size).toDouble()
    }

    private fun artistMatch(artist: String, other: String): Double {
        val a = normText(artist)
        val b = normText(other)
        if (a.isEmpty() || b.isEmpty()) return 0.0
        val tokensA = a.split(WHITESPACE_RE).filter { it.length > 1 }
        val tokensB = b.split(WHITESPACE_RE).filter { it.length > 1 }.toSet()
        if (tokensA.isEmpty()) return 0.0
        var hits = 0
        for (token in tokensA) {
            if (token in tokensB) hits++
        }
        if (b.contains(a) || a.contains(b)) return 1.0
        return hits.toDouble() / max(1, min(tokensA.size, tokensB.size)).toDouble()
    }

    private fun scoreRecord(json: JSONObject, want: Want): Double {
        val duration = want.durationSec.toDouble()
        val recordDuration = numberOrZero(json, "duration")
        val diff = if (duration <= 0.0 || recordDuration <= 0.0) {
            0.0
        } else {
            abs(duration - recordDuration)
        }
        if (duration > 0.0 && recordDuration > 0.0 && diff > max(10.0, duration * 0.06)) {
            return 0.0
        }
        val titleScore = titleMatch(want.title, json.text("trackName"))
        val artistScore = artistMatch(want.artist, json.text("artistName"))
        if (titleScore < 0.5 || artistScore < 0.34) return 0.0
        var score = artistScore * 28.0 + titleScore * 45.0
        if (
            json.text("syncedLyrics").trim().isNotEmpty() ||
            rawText(json.opt("lyricsfile")).trim().isNotEmpty()
        ) {
            score += 26.0
        }
        if (json.optBoolean("hasWordSync", false)) score += 8.0
        if (duration > 0.0 && recordDuration > 0.0) {
            score += max(0.0, 16.0 - diff * 2.2)
        }
        val album = want.album
        if (
            album != null &&
            json.text("albumName").isNotEmpty() &&
            normText(album) == normText(json.text("albumName"))
        ) {
            score += 6.0
        }
        return score
    }

    private fun numberOrZero(json: JSONObject, key: String): Double {
        val value = json.opt(key)
        if (value == null || value == JSONObject.NULL) return 0.0
        if (value is Number) return value.toDouble()
        if (value is String) return value.toDoubleOrNull() ?: 0.0
        return 0.0
    }

    private fun rawText(value: Any?): String {
        if (value == null || value == JSONObject.NULL) return ""
        return value.toString()
    }

    private fun trimBlankLines(lines: List<String>): List<String> {
        val trimmed = ArrayList<String>(lines.size)
        for (line in lines) trimmed.add(TRAILING_WS_RE.replace(line, ""))
        while (trimmed.isNotEmpty() && trimmed.first().trim().isEmpty()) {
            trimmed.removeAt(0)
        }
        while (trimmed.isNotEmpty() && trimmed.last().trim().isEmpty()) {
            trimmed.removeAt(trimmed.size - 1)
        }
        val result = ArrayList<String>()
        for (index in trimmed.indices) {
            val current = trimmed[index]
            val previous = if (index > 0) trimmed[index - 1] else null
            if (current.trim().isNotEmpty() || (previous != null && previous.trim().isNotEmpty())) {
                result.add(current)
            }
        }
        return result
    }

    private fun fracToMs(frac: String?): Long {
        if (frac == null || frac.isEmpty()) return 0L
        return (frac + "000").take(3).toLongOrNull() ?: 0L
    }

    private fun tsToMs(minutes: String, seconds: String, frac: String?): Long {
        return minutes.toLong() * 60000L + seconds.toLong() * 1000L + fracToMs(frac)
    }

    private fun parseWords(str: String): ParsedWords {
        val words = ArrayList<LrcWord>()
        var pos = 0
        var current: LrcWord? = null
        for (match in WORD_TS.findAll(str)) {
            val between = str.substring(pos, match.range.first)
            current?.let { it.text += between }
            pos = match.range.last + 1
            val minutes = match.groupValues[1]
            val seconds = match.groupValues[2]
            val frac = match.groupValues[3].ifEmpty { null }
            val word = LrcWord(tsToMs(minutes, seconds, frac), null, "")
            words.add(word)
            current = word
        }
        current?.let { it.text += str.substring(pos) }
        val plain = SPACE_TAB_RE.replace(WORD_TS.replace(str, ""), " ").trim()
        val cleaned = ArrayList<LrcWord>()
        for (word in words) {
            val text = WHITESPACE_RE.replace(word.text, " ").trim()
            if (text.isNotEmpty()) {
                cleaned.add(LrcWord(word.startMs, null, text))
            }
        }
        return ParsedWords(plain, cleaned)
    }

    private fun parseLrc(input: String?): List<LrcLine>? {
        if (input == null || input.isBlank()) return null
        val result = ArrayList<LrcLine>()
        var offset = 0L
        for (rawLine in LINE_BREAK.split(input)) {
            val line = rawLine.trim()
            if (line.isEmpty()) continue
            if (META_TAG.containsMatchIn(line)) {
                val match = OFFSET_TAG.find(line) ?: continue
                val parsed = match.groupValues[1].toLongOrNull()
                if (parsed != null) offset = parsed
                continue
            }
            val times = ArrayList<Long>()
            var pos = 0
            for (match in LINE_TS.findAll(line)) {
                if (match.range.first > pos) {
                    val between = line.substring(pos, match.range.first).trim()
                    if (between.isNotEmpty()) break
                }
                val minutes = match.groupValues[1]
                val seconds = match.groupValues[2]
                val frac = match.groupValues[3].ifEmpty { null }
                times.add(tsToMs(minutes, seconds, frac))
                pos = match.range.last + 1
            }
            if (times.isNotEmpty()) {
                val textPart = line.substring(pos)
                val parsedWords = parseWords(textPart)
                if (parsedWords.text.isNotEmpty() || parsedWords.words.isNotEmpty()) {
                    for (start in times) {
                        val shiftedWords = parsedWords.words.map { word ->
                            word.copy(startMs = word.startMs - offset, endMs = null)
                        }
                        result.add(LrcLine(start - offset, null, parsedWords.text, shiftedWords))
                    }
                }
            }
        }
        if (result.isEmpty()) return null
        if (result.size > 1) result.sortBy { it.startMs }

        val deduped = ArrayList<LrcLine>()
        for (line in result) {
            val previous = deduped.lastOrNull()
            if (previous == null || previous.startMs != line.startMs || previous.text != line.text) {
                deduped.add(
                    LrcLine(
                        startMs = max(0L, line.startMs),
                        endMs = null,
                        text = line.text,
                        words = line.words.toMutableList(),
                    ),
                )
            }
        }
        if (deduped.isEmpty()) return null

        val size = deduped.size
        for (index in 0 until size) {
            val line = deduped[index]
            var end: Long? = deduped.getOrNull(index + 1)?.startMs
            if (line.words.isNotEmpty()) {
                val words = line.words
                for (wordIndex in words.indices) {
                    val word = words[wordIndex]
                    val nextWord = words.getOrNull(wordIndex + 1)
                    word.startMs = max(0L, word.startMs)
                    word.endMs = nextWord?.startMs ?: end
                }
                val lastWord = words.last()
                if (end == null && lastWord.endMs != null) {
                    end = lastWord.endMs
                }
            }
            line.endMs = end
            val lineEnd = line.endMs
            if (lineEnd != null && lineEnd <= line.startMs) {
                line.endMs = null
            }
        }
        return deduped
    }

    private companion object {
        const val MIN_INTERVAL_MS = 250L
        const val MISS_TTL_MS = 1_800_000L
        const val SYNCED_TTL_MS = 21_600_000L

        val LINE_BREAK = Regex("\\r?\\n")
        val LINE_TS = Regex("\\[(\\d{1,3}):(\\d{2})(?:[.:](\\d{1,3}))?\\]")
        val WORD_TS = Regex("<(\\d{1,3}):(\\d{2})(?:[.:](\\d{1,3}))?>")
        val META_TAG = Regex("^\\[(ti|ar|al|au|by|offset|length|re|ve|tool|encoding|language|#):")
        val OFFSET_TAG = Regex("^\\[offset:\\s*([+-]?\\d+)\\s*\\]$")
        val COMBINING_RE = Regex("[\\u0300-\\u036f]")
        val BRACKET_ROUND_RE = Regex("\\((?:from|feat\\.?|ft\\.?|with|remaster(?:ed)?|live|version|edit|music video)[^)]*\\)")
        val BRACKET_SQUARE_RE = Regex("\\[[^\\]]*\\]")
        val DASH_SUFFIX_RE = Regex("\\s+-\\s+.*$")
        val NON_WORD_RE = Regex("[^a-z0-9\\u3040-\\u30ff\\u4e00-\\u9fff\\uac00-\\ud7af]+")
        val WHITESPACE_RE = Regex("\\s+")
        val SPACE_TAB_RE = Regex("[ \\t]+")
        val TRAILING_WS_RE = Regex("\\s+$")
    }
}
