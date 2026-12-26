package com.ar.music.app.data.remote

import com.ar.music.app.data.ART_STYLES
import com.ar.music.app.data.LyricCue
import com.ar.music.app.data.LyricWordCue
import com.ar.music.app.data.LyricsDoc
import com.ar.music.app.data.PALETTES
import com.ar.music.app.data.Track
import com.ar.music.app.data.detectMoodId
import com.ar.music.app.data.hash36
import com.ar.music.app.data.isMoodId
import android.content.Context
import com.ar.music.app.data.lyrics.EmbeddedLyrics
import com.ar.music.app.data.lyrics.LyricsAttribution
import com.ar.music.app.data.lyrics.ProviderAnswer
import com.ar.music.app.data.moodFromQuery
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import org.json.JSONArray
import org.json.JSONObject
import java.io.File
import java.io.FileOutputStream
import java.io.IOException
import java.util.Locale
import javax.inject.Inject
import javax.inject.Singleton
import kotlin.math.roundToInt

/**
 * High-level gateway for music discovery, lyrics lookup and offline downloads.
 *
 * Wraps the blocking InnerTube and stream-resolution clients on [Dispatchers.IO] and
 * converts their failures into user-presentable [ArApiException]s.
 */
/** A published release on the update channel (GitHub Releases), as the app reads it. */
data class AppRelease(
    val tag: String,
    val name: String,
    val notes: String,
    val apkUrl: String?,
    val htmlUrl: String,
)

@Singleton
class ArApi @Inject constructor(
    @ApplicationContext private val appContext: Context,
    private val client: OkHttpClient,
    private val music: YtMusicClient,
    private val resolver: StreamResolver,
    private val lrc: LrcLibClient,
) {

    fun audioUrl(track: Track): String {
        val videoId = (track.videoId ?: track.id.removePrefix("ytm-")).trim()
        return streamUri(videoId)
    }

    fun qualityLabel(stream: ResolvedStream): String {
        val codec = stream.codec.orEmpty().lowercase(Locale.ROOT)
        val label = when {
            "opus" in codec -> "Opus"
            "aac" in codec -> "AAC"
            codec.isNotEmpty() -> codec.uppercase(Locale.ROOT)
            else -> "Audio"
        }
        val bitrate = stream.bitrateKbps
        return if (bitrate == null) {
            "High quality ($label)"
        } else {
            "High quality ($label $bitrate kbps)"
        }
    }

    fun toTrack(raw: RawTrack, moodHint: String? = null): Track {
        val videoId = raw.videoId.trim()
        val title = raw.title.trim()
        val artists = raw.artists
            .map { it.trim() }
            .filter { it.isNotEmpty() }
            .ifEmpty { listOf("Unknown artist") }
        var artistLine = raw.artistLine.trim()
        if (artistLine.isBlank()) {
            artistLine = artists.joinToString(", ")
        }
        var albumTitle = raw.albumTitle.trim()
        if (albumTitle.isBlank()) {
            albumTitle = "Single"
        }
        val mood = raw.mood.takeIf { isMoodId(it) }
            ?: moodHint?.takeIf { isMoodId(it) }
            ?: detectMoodId("$title $albumTitle $artistLine ${artists.joinToString(" ")}")
        val paletteIndex = (hash36(videoId).toLong(36) % PALETTES.size.toLong()).toInt()
        val artStyleIndex = (hash36("$videoId:art").toLong(36) % ART_STYLES.size.toLong()).toInt()
        return Track(
            id = "ytm-$videoId",
            videoId = videoId,
            title = title,
            artists = artists,
            artistLine = artistLine,
            albumTitle = albumTitle,
            durationSec = maxOf(0, raw.durationSec),
            artworkUrl = raw.artworkUrl?.takeUnless { it.isBlank() },
            plays = raw.plays?.takeUnless { it.isBlank() },
            explicit = raw.explicit,
            mood = mood,
            providerId = "aether",
            paletteKey = PALETTES[paletteIndex].key,
            artStyle = ART_STYLES[artStyleIndex],
            isDemo = false,
            playPlaylistId = raw.playPlaylistId?.takeIf { it.isNotBlank() },
            playParams = raw.playParams?.takeIf { it.isNotBlank() },
        )
    }

    /**
     * The newest release on the update channel (GitHub Releases, stable): its tag, name, notes
     * (what changed) and the APK download address. Null when nothing answers.
     */
    suspend fun latestRelease(): AppRelease? = withContext(Dispatchers.IO) {
        try {
            val request = Request.Builder()
                .url("https://api.github.com/repos/wwindsmeet959-coder/music-world-releases/releases/latest")
                .header("Accept", "application/vnd.github+json")
                .get()
                .build()
            client.newCall(request).execute().use { response ->
                if (!response.isSuccessful) return@use null
                val json = JSONObject(response.body?.string().orEmpty())
                var apkUrl: String? = null
                val assets = json.optJSONArray("assets")
                if (assets != null) {
                    for (index in 0 until assets.length()) {
                        val asset = assets.optJSONObject(index) ?: continue
                        val assetName = asset.optString("name")
                        if (assetName.endsWith(".apk")) {
                            val url = asset.optString("browser_download_url").takeIf { it.isNotEmpty() }
                            if (assetName == "app-release.apk") {
                                apkUrl = url
                                break
                            }
                            if (apkUrl == null) apkUrl = url
                        }
                    }
                }
                AppRelease(
                    tag = json.optString("tag_name"),
                    name = json.optString("name"),
                    notes = json.optString("body"),
                    apkUrl = apkUrl,
                    htmlUrl = json.optString("html_url"),
                )
            }
        } catch (e: CancellationException) {
            throw e
        } catch (_: Throwable) {
            null
        }
    }

    suspend fun health(): Boolean = withContext(Dispatchers.IO) {
        music.ping()
    }

    suspend fun latest(limit: Int = 12): List<Track> = withContext(Dispatchers.IO) {
        try {
            val raw = music.getLatestSongs(limit).tracks
            dedupe(raw.map { toTrack(it) })
        } catch (e: MusicException) {
            throw mapMusicError(e, "Could not load fresh music right now. Try again shortly.")
        }
    }

    suspend fun trending(limit: Int = 12): Pair<List<Track>, String> = withContext(Dispatchers.IO) {
        try {
            val result = music.getTrendingSongs(limit)
            val tracks = dedupe(result.tracks.map { toTrack(it) })
            tracks to result.chartTitle.ifBlank { "Popular right now" }
        } catch (e: MusicException) {
            throw mapMusicError(e, "Could not load fresh music right now. Try again shortly.")
        }
    }

    suspend fun search(query: String, limit: Int = 24): List<Track> {
        val q = query.trim()
        if (q.isEmpty()) return emptyList()
        val safeLimit = limit.coerceIn(1, 40)
        return withContext(Dispatchers.IO) {
            try {
                val mood = moodFromQuery(q)
                val raw = music.searchSongs(q, safeLimit)
                dedupe(raw.map { toTrack(it, mood) })
            } catch (e: MusicException) {
                throw mapMusicError(e, "Search is unavailable right now. Try again shortly.")
            }
        }
    }

    suspend fun suggest(query: String): List<String> {
        val q = query.trim()
        if (q.length < 2) return emptyList()
        return withContext(Dispatchers.IO) {
            try {
                music.searchSuggestions(q)
            } catch (e: CancellationException) {
                throw e
            } catch (_: Throwable) {
                emptyList()
            }
        }
    }

    suspend fun radio(
        mood: String = "normal",
        limit: Int = 16,
        exclude: List<String> = emptyList(),
    ): List<Track> {
        val cleanExclude = exclude
            .map { it.removePrefix("ytm-").trim() }
            .filter { it.isNotEmpty() }
            .take(90)
            .distinct()
            .toSet()
        return withContext(Dispatchers.IO) {
            try {
                val moodParam = if (isMoodId(mood)) mood else "normal"
                val raw = music.getRadioTracks(moodParam, limit, cleanExclude).tracks
                dedupe(raw.map { toTrack(it, mood) })
            } catch (e: MusicException) {
                throw mapMusicError(e, "Could not load fresh music right now. Try again shortly.")
            }
        }
    }

    suspend fun recommendations(
        moods: List<String> = emptyList(),
        artists: List<String> = emptyList(),
        exclude: List<String> = emptyList(),
        limit: Int = 14,
    ): List<Track> {
        val cleanExclude = exclude
            .map { it.removePrefix("ytm-").trim() }
            .filter { it.isNotEmpty() }
            .take(60)
            .distinct()
        return withContext(Dispatchers.IO) {
            try {
                val raw = music.getRecommendations(moods, artists, cleanExclude, limit)
                dedupe(raw.map { toTrack(it) })
            } catch (e: MusicException) {
                throw mapMusicError(e, "Could not load recommendations right now.")
            }
        }
    }

    /**
     * Words already inside a device file's own tags (FLAC/MP3/M4A/Ogg), read on the phone and
     * sent nowhere. Null when the file carries none, so online libraries are asked as usual.
     */
    private suspend fun embeddedLocalDoc(track: Track): LyricsDoc? = withContext(Dispatchers.IO) {
        val msId = track.id.removePrefix("local-").toLongOrNull() ?: return@withContext null
        val uri = android.content.ContentUris.withAppendedId(
            android.provider.MediaStore.Audio.Media.EXTERNAL_CONTENT_URI,
            msId,
        )
        val core = runCatching {
            appContext.contentResolver.openInputStream(uri)?.use { input ->
                EmbeddedLyrics.read(input.buffered(64 * 1024))
            }
        }.getOrNull() ?: return@withContext null
        aetherDoc(
            track,
            ProviderAnswer.Found(core, LyricsAttribution("On this phone", "")),
        )
    }

    suspend fun lyrics(track: Track): LyricsDoc {
        if (track.id.startsWith("local-")) {
            embeddedLocalDoc(track)?.let { return it }
        }
        val album = track.albumTitle
        val albumParam = if (album.isBlank() || album == "Single") "" else album
        return try {
            val json = lrc.lookupLyrics(
                title = track.title,
                artist = track.artistLineDisplay,
                album = albumParam,
                durationSec = track.durationSec,
            )
            if (json.optBoolean("found", false) || json.optBoolean("instrumental", false)) {
                parseLyrics(track, json)
            } else {
                // LRCLIB has nothing: ask all the AETHER libraries (lrc.red, BiniLyrics, BetterLyrics,
                // LyricsPlus, Unison, LRCLIB, KuGou) as one chain.
                val answer = lookupAether(track, client)
                aetherDoc(track, answer)
            }
        } catch (_: LyricsProblem) {
            // LRCLIB failed (offline, rate limited): still ask the AETHER libraries.
            val answer = lookupAether(track, client)
            return aetherDoc(track, answer)
        }
    }

    /**
     * What follows [track]: its radio, whatever it was chosen from — what plays on after it, not the
     * rest of its list (AETHER's `suggestionsAfter`). The track's own watch context is cleared, so
     * the service answers with the song's radio. Never throws: empty when nothing answers.
     */
    suspend fun suggestionsAfter(track: Track): List<Track> {
        val videoId = (track.videoId ?: track.id.removePrefix("ytm-")).trim()
        if (videoId.isEmpty()) return emptyList()
        return try {
            val raw = withContext(Dispatchers.IO) { music.upNext(videoId, null, null) }
            raw.filter { it.videoId != videoId }
                .map { toTrack(it) }
                .distinctBy { it.id }
        } catch (e: CancellationException) {
            throw e
        } catch (_: Throwable) {
            emptyList()
        }
    }

    @Suppress("UNREACHABLE_CODE")
    suspend fun downloadToFile(
        track: Track,
        dest: File,
        onProgress: (Float) -> Unit = {},
    ): DownloadedAudio = withContext(Dispatchers.IO) {
        val videoId = (track.videoId ?: track.id.removePrefix("ytm-")).trim()
        dest.parentFile?.mkdirs()
        val part = File(dest.parentFile, dest.name + ".part")
        var stream = resolveStream(videoId)
        var attempt = 0
        while (true) {
            try {
                val request = Request.Builder()
                    .url(stream.url)
                    .header("User-Agent", stream.userAgent)
                    .header("Accept-Encoding", "identity")
                    .header("Accept", "*/*")
                    .get()
                    .build()
                val response = client.newCall(request).execute()
                try {
                    val code = response.code
                    if ((code == 403 || code == 404 || code == 410) && attempt == 0) {
                        attempt++
                        resolver.forgetStream(videoId)
                        stream = resolveStream(videoId)
                    } else {
                        if (!response.isSuccessful) {
                            throw ArApiException(
                                "upstream",
                                502,
                                "The download source answered $code. Try again shortly.",
                            )
                        }
                        val body = response.body
                            ?: throw ArApiException("empty", null, "The download returned an empty file.")
                        val total = body.contentLength().takeIf { it > 0L }
                            ?: stream.contentLength
                            ?: -1L
                        var bytesRead = 0L
                        var lastProgressAt = 0L
                        body.byteStream().use { input ->
                            FileOutputStream(part).use { output ->
                                val buffer = ByteArray(DOWNLOAD_BUFFER_BYTES)
                                while (true) {
                                    val read = input.read(buffer)
                                    if (read < 0) break
                                    output.write(buffer, 0, read)
                                    bytesRead += read
                                    val now = System.currentTimeMillis()
                                    if (now - lastProgressAt > PROGRESS_INTERVAL_MS) {
                                        val progress = if (total > 0L) {
                                            (bytesRead.toFloat() / total.toFloat()).coerceIn(0f, 1f)
                                        } else {
                                            -1f
                                        }
                                        onProgress(progress)
                                        lastProgressAt = now
                                    }
                                }
                            }
                        }
                        if (bytesRead <= 0L) {
                            throw ArApiException("empty", null, "The download returned an empty file.")
                        }
                        if (dest.exists()) dest.delete()
                        if (!part.renameTo(dest)) {
                            part.copyTo(dest, overwrite = true)
                            part.delete()
                        }
                        onProgress(1.0f)
                        return@withContext DownloadedAudio(
                            file = dest,
                            mimeType = stream.mimeType,
                            quality = qualityLabel(stream),
                            sizeBytes = dest.length(),
                        )
                    }
                } finally {
                    response.close()
                }
            } catch (e: ArApiException) {
                part.delete()
                throw e
            } catch (e: IOException) {
                if (attempt != 0) {
                    part.delete()
                    throw ArApiException(
                        "network",
                        503,
                        "Could not download this track. Check your connection and try again.",
                    )
                }
                attempt++
                try {
                    resolver.forgetStream(videoId)
                    stream = resolveStream(videoId)
                } catch (e2: ArApiException) {
                    part.delete()
                    throw e2
                }
            }
        }
        error("unreachable")
    }

    private fun dedupe(tracks: List<Track>): List<Track> {
        val seen = HashSet<String?>()
        return tracks.filter { seen.add(it.videoId) }
    }

    fun accountSignedIn(): Boolean = music.isSignedIn()

    fun signOut() = music.saveSessionCookie(null)

    /** Likes/unlikes [track] in the signed-in account. Failures are the caller's to surface. */
    suspend fun setLiked(track: Track, liked: Boolean) {
        val videoId = (track.videoId ?: track.id.removePrefix("ytm-")).trim()
        if (videoId.isEmpty()) return
        withContext(Dispatchers.IO) { music.like(videoId, liked) }
    }

    /** Every song the account has liked, as tracks. Empty when signed out or unreachable. */
    suspend fun importLikedSongs(): List<Track> = withContext(Dispatchers.IO) {
        try {
            music.likedSongs().map { toTrack(it) }.distinctBy { it.id }
        } catch (e: CancellationException) {
            throw e
        } catch (_: Throwable) {
            emptyList()
        }
    }

    /** The resolved stream for [track] (for showing its measured quality), or null. */
    suspend fun streamInfo(track: Track): ResolvedStream? = withContext(Dispatchers.IO) {
        val videoId = (track.videoId ?: track.id.removePrefix("ytm-")).trim()
        if (videoId.isEmpty()) {
            null
        } else {
            try {
                resolveStream(videoId)
            } catch (e: CancellationException) {
                throw e
            } catch (_: Throwable) {
                null
            }
        }
    }

    /** Downloads [url] (an update APK) to [dest], reporting progress 0..1. False on failure. */
    suspend fun downloadApk(url: String, dest: File, onProgress: (Float) -> Unit): Boolean =
        withContext(Dispatchers.IO) {
            try {
                val request = Request.Builder().url(url).get().build()
                client.newCall(request).execute().use { response ->
                    if (!response.isSuccessful) return@use false
                    val body = response.body ?: return@use false
                    val total = body.contentLength()
                    body.byteStream().use { input ->
                        dest.outputStream().use { output ->
                            val buffer = ByteArray(64 * 1024)
                            var done = 0L
                            var read = input.read(buffer)
                            while (read != -1) {
                                output.write(buffer, 0, read)
                                done += read
                                if (total > 0L) onProgress(done.toFloat() / total)
                                read = input.read(buffer)
                            }
                        }
                    }
                    true
                }
            } catch (e: CancellationException) {
                throw e
            } catch (_: Throwable) {
                false
            }
        }

    private fun resolveStream(videoId: String): ResolvedStream =
        when (val outcome = resolver.resolve(videoId)) {
            is StreamOutcome.Ok -> outcome.stream
            is StreamOutcome.Err -> throw mapStreamError(outcome.error)
        }

    private fun mapMusicError(error: MusicException, fallbackMessage: String): ArApiException =
        when (error.kind) {
            "rate_limited" -> ArApiException(
                "rate_limited",
                429,
                "The music service is rate-limiting requests right now. Try again shortly.",
            )
            "offline" -> ArApiException(
                "offline",
                503,
                "Could not reach the music service. Check your connection and try again.",
            )
            "not_found" -> ArApiException(
                "not_found",
                404,
                "That page could not be found.",
            )
            "network" -> ArApiException(
                "network",
                503,
                "Could not reach the music service. Check your connection and try again.",
            )
            else -> ArApiException("unavailable", 502, fallbackMessage)
        }

    private fun mapStreamError(error: StreamFailure): ArApiException =
        when (error.type) {
            "rate_limited" -> ArApiException(
                "rate_limited",
                429,
                "The music service is rate-limiting requests right now. Try again shortly.",
            )
            "offline" -> ArApiException(
                "offline",
                503,
                "Cannot reach the music service. Check your connection and try again.",
            )
            "server" -> ArApiException(
                "unavailable",
                502,
                "This track is temporarily unavailable.",
            )
            "not_playable" -> ArApiException(
                "not_playable",
                422,
                "This song cannot be streamed right now.",
            )
            "not_found" -> ArApiException(
                "not_found",
                404,
                "That song could not be found.",
            )
            else -> ArApiException(
                "network",
                503,
                "Could not reach the music service to resolve this song.",
            )
        }

    private fun parseLyrics(track: Track, json: JSONObject): LyricsDoc {
        val attribution = json.optJSONObject("attribution")
        val attributionName = attribution?.optString("name")?.takeIf { it.isNotBlank() }
        val attributionUrl = attribution?.optString("url")?.takeIf { it.isNotBlank() }
        if (!json.optBoolean("found", false)) {
            val message = if (json.optString("reason") == "metadata") {
                "This track needs a title and artist before lyrics can be found."
            } else {
                null
            }
            return LyricsDoc(
                trackId = track.id,
                status = "not_found",
                source = "none",
                message = message,
            )
        }
        if (json.optBoolean("instrumental", false)) {
            return LyricsDoc(
                trackId = track.id,
                status = "instrumental",
                source = "lrclib",
                provider = "LRCLIB",
                attributionName = attributionName,
                attributionUrl = attributionUrl,
                instrumental = true,
            )
        }
        val linesArray = json.optJSONArray("lines")
        val cues = if (linesArray == null || linesArray.length() <= 0) {
            emptyList()
        } else {
            finalizeCues(linesArray, track.durationSec)
        }
        if (!json.optBoolean("synced", false) || cues.isEmpty()) {
            val plainArray = json.optJSONArray("plain")
            val plain = if (plainArray != null) {
                val result = ArrayList<String>(plainArray.length())
                for (index in 0 until plainArray.length()) {
                    val line = plainArray.optString(index)
                    if (line.isNotBlank()) result.add(line)
                }
                result
            } else {
                emptyList()
            }
            if (plain.isEmpty()) {
                return LyricsDoc(
                    trackId = track.id,
                    status = "not_found",
                    source = "none",
                )
            }
            return LyricsDoc(
                trackId = track.id,
                status = "plain",
                source = "lrclib",
                provider = "LRCLIB",
                attributionName = attributionName ?: "LRCLIB",
                attributionUrl = attributionUrl ?: "https://lrclib.net",
                plain = plain,
            )
        }
        val hasWordSync = if (json.optBoolean("hasWordSync", false)) {
            cues.any { cue ->
                cue.words.isNotEmpty() &&
                    cue.words.any { it.startMs >= 0 } &&
                    cue.words.size > 1
            }
        } else {
            false
        }
        return LyricsDoc(
            trackId = track.id,
            status = "synced",
            source = "lrclib",
            provider = "LRCLIB",
            attributionName = attributionName ?: "LRCLIB",
            attributionUrl = attributionUrl ?: "https://lrclib.net",
            lines = cues,
            hasWordSync = hasWordSync,
        )
    }

    private fun finalizeCues(lines: JSONArray, durationSec: Int): List<LyricCue> {
        val durationMs = maxOf(1, durationSec) * 1000
        val count = lines.length()
        val starts = ArrayList<Int>(count)
        for (index in 0 until count) {
            val line = lines.optJSONObject(index)
            starts.add(maxOf(0, line?.optInt("startMs", 0) ?: 0))
        }
        val cues = ArrayList<LyricCue>(count)
        for (index in 0 until count) {
            val line = lines.optJSONObject(index) ?: continue
            val startMs = starts.getOrElse(index) { 0 }
            val nextStart = if (index + 1 < count) {
                maxOf(startMs + 200, starts[index + 1])
            } else {
                null
            }
            var endMs = when {
                line.has("endMs") && !line.isNull("endMs") -> line.optInt("endMs", 0)
                nextStart != null -> nextStart
                durationMs > startMs + 800 -> durationMs
                else -> startMs + 4200
            }
            if (endMs <= startMs) {
                endMs = startMs + 2400
            }
            val text = WHITESPACE.replace(line.optString("text"), " ").trim()
            val wordsArray = line.optJSONArray("words")
            val words = if (wordsArray == null || wordsArray.length() <= 0) {
                estimateWords(startMs, endMs, text)
            } else {
                val result = ArrayList<LyricWordCue>()
                for (wordIndex in 0 until wordsArray.length()) {
                    val word = wordsArray.optJSONObject(wordIndex) ?: continue
                    val wordStart = maxOf(0, word.optInt("startMs", 0))
                    val nextWord = wordsArray.optJSONObject(wordIndex + 1)
                    val wordEnd = if (!word.has("endMs") || word.isNull("endMs")) {
                        if (nextWord != null) {
                            nextWord.optInt("startMs", 0)
                        } else {
                            minOf(endMs, wordStart + 420)
                        }
                    } else {
                        word.optInt("endMs", 0)
                    }
                    val wordText = word.optString("text").trim()
                    if (wordText.isNotEmpty()) {
                        result.add(
                            LyricWordCue(
                                startMs = wordStart,
                                endMs = maxOf(wordStart + 40, wordEnd),
                                text = wordText,
                            ),
                        )
                    }
                }
                result
            }
            cues.add(
                LyricCue(
                    startMs = startMs,
                    endMs = endMs,
                    text = text,
                    words = words,
                ),
            )
        }
        return cues
    }

    private fun estimateWords(startMs: Int, endMs: Int, text: String): List<LyricWordCue> {
        val words = WHITESPACE.split(text).filter { it.isNotBlank() }
        if (words.isEmpty()) return emptyList()
        val totalLength = words.sumOf { it.length }.coerceAtLeast(1)
        val spanMs = maxOf(1, endMs - startMs)
        val result = ArrayList<LyricWordCue>(words.size)
        var cursor = startMs.toDouble()
        words.forEachIndexed { index, word ->
            val fraction = maxOf(1, word.length).toDouble() / totalLength.toDouble()
            val share = fraction * spanMs.toDouble()
            val cueStart = cursor.roundToInt()
            val cueEnd = if (index == words.lastIndex) {
                spanMs.toDouble() + startMs.toDouble()
            } else {
                cursor + share
            }
            cursor += share
            result.add(
                LyricWordCue(
                    startMs = cueStart,
                    endMs = maxOf(cueStart + 60, cueEnd.roundToInt()),
                    text = word,
                ),
            )
        }
        return result
    }

    private companion object {
        const val DOWNLOAD_BUFFER_BYTES = 64 * 1024
        const val PROGRESS_INTERVAL_MS = 180L
        val WHITESPACE = Regex("\\s+")
    }
}
