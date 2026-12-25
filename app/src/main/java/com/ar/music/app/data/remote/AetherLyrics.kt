package com.ar.music.app.data.remote

import com.ar.music.app.data.LyricsDoc
import com.ar.music.app.data.LyricCue
import com.ar.music.app.data.LyricWordCue
import com.ar.music.app.data.Track
import com.ar.music.app.data.lyrics.BiniLyrics
import com.ar.music.app.data.lyrics.BetterLyrics
import com.ar.music.app.data.lyrics.KuGou
import com.ar.music.app.data.lyrics.LrcRed
import com.ar.music.app.data.lyrics.Lyrics
import com.ar.music.app.data.lyrics.LyricsChain
import com.ar.music.app.data.lyrics.LyricsHttp
import com.ar.music.app.data.lyrics.LrclibProvider
import com.ar.music.app.data.lyrics.LyricsProvider
import com.ar.music.app.data.lyrics.LyricsPlus
import com.ar.music.app.data.lyrics.LyricsRequest
import com.ar.music.app.data.lyrics.ProviderAnswer
import com.ar.music.app.data.lyrics.Unison
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import java.io.IOException

/**
 * OkHttp-backed [LyricsHttp]: the AETHER lyrics providers speak plain HTTP GETs and want a short
 * timeout, like the other clients in this project.
 */
class OkHttpLyricsHttp(private val client: OkHttpClient) : LyricsHttp {
    override suspend fun get(url: String): Pair<Int, String> = withContext(Dispatchers.IO) {
        try {
            val request = Request.Builder()
                .url(url)
                .header("User-Agent", "AR-MUSIC/1.0 (Android; lyrics via AETHER providers)")
                .build()
            client.newCall(request).execute().use { response ->
                if (response.isSuccessful) Pair(response.code, response.body?.string() ?: "") else Pair(response.code, "")
            }
        } catch (e: Exception) {
            throw IOException("lyrics request failed", e)
        }
    }
}

/** All seven AETHER libraries, in AETHER's order: lrc.red, BiniLyrics, BetterLyrics, LyricsPlus, Unison, LRCLIB, KuGou. */
fun aetherProviders(client: OkHttpClient): List<LyricsProvider> = listOf(
    LrcRed(OkHttpLyricsHttp(client)),
    BiniLyrics(OkHttpLyricsHttp(client)),
    BetterLyrics(OkHttpLyricsHttp(client)),
    LyricsPlus(OkHttpLyricsHttp(client)),
    Unison(OkHttpLyricsHttp(client)),
    LrclibProvider(OkHttpLyricsHttp(client)),
    KuGou(OkHttpLyricsHttp(client)),
)

/** Ask the AETHER libraries for [track]'s lyrics; LRCLIB is left to [LrcLibClient], which already runs. */
suspend fun lookupAether(track: Track, client: OkHttpClient): ProviderAnswer {
    val album = track.albumTitle
    val request = LyricsRequest(
        key = track.id,
        title = track.title,
        artist = track.artistLineDisplay,
        album = if (album.isBlank() || album == "Single") null else album,
        durationMs = track.durationSec * 1000L,
    )
    val providers = aetherProviders(client)
    val chain = LyricsChain({ providers })
    return chain.lookup(request)
}

/** The chain's answer as a [LyricsDoc], for the lyrics screen. */
fun aetherDoc(track: Track, answer: ProviderAnswer): LyricsDoc = when (answer) {
    is ProviderAnswer.NotFound -> LyricsDoc(
        trackId = track.id,
        status = "not_found",
        source = "none",
    )
    is ProviderAnswer.Offline -> LyricsDoc(
        trackId = track.id,
        status = "error",
        source = "none",
        message = "Could not reach the lyrics services.",
    )
    is ProviderAnswer.Failed -> LyricsDoc(
        trackId = track.id,
        status = "error",
        source = "none",
        message = "The lyrics services did not answer properly.",
    )
    is ProviderAnswer.RateLimited -> LyricsDoc(
        trackId = track.id,
        status = "error",
        source = "none",
        message = "A lyrics service asked us to slow down.",
    )
    is ProviderAnswer.Found -> when (val lyrics = answer.lyrics) {
        is Lyrics.Instrumental -> LyricsDoc(
            trackId = track.id,
            status = "instrumental",
            source = "aether",
            provider = answer.credit?.name ?: "AETHER libraries",
            attributionName = answer.credit?.name,
            attributionUrl = answer.credit?.url,
            instrumental = true,
        )
        is Lyrics.Plain -> LyricsDoc(
            trackId = track.id,
            status = "plain",
            source = "aether",
            provider = answer.credit?.name ?: "AETHER libraries",
            attributionName = answer.credit?.name,
            attributionUrl = answer.credit?.url,
            plain = lyrics.lines.filter { it.isNotBlank() },
        )
        is Lyrics.Synced -> {
            val lines = lyrics.lines.mapIndexed { index, line ->
                val nextStart = if (index + 1 < lyrics.lines.size) lyrics.lines[index + 1].startMs else null
                val lineEnd = line.endMs ?: nextStart ?: (line.startMs + 4000L)
                val wordCues = line.words.mapIndexed { wordIndex, word ->
                    val wordEnd = word.endMs
                        ?: (if (wordIndex + 1 < line.words.size) line.words[wordIndex + 1].startMs else null)
                        ?: lineEnd
                    LyricWordCue(
                        startMs = word.startMs.toInt(),
                        endMs = wordEnd.toInt(),
                        text = word.text,
                    )
                }
                LyricCue(
                    startMs = line.startMs.toInt(),
                    endMs = lineEnd.toInt(),
                    text = line.text,
                    words = wordCues,
                )
            }
            LyricsDoc(
                trackId = track.id,
                status = "synced",
                source = "aether",
                provider = answer.credit?.name ?: "AETHER libraries",
                attributionName = answer.credit?.name,
                attributionUrl = answer.credit?.url,
                lines = lines,
                hasWordSync = lyrics.wordTimed,
            )
        }
    }
}
