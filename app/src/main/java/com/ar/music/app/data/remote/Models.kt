package com.ar.music.app.data.remote

import org.json.JSONArray
import org.json.JSONObject
import java.io.File

const val STREAM_SCHEME = "armusic"
const val STREAM_HOST = "stream"

fun streamUri(videoId: String): String = "$STREAM_SCHEME://$STREAM_HOST/$videoId"

data class RawTrack(
    val videoId: String = "",
    val title: String = "",
    val artists: List<String> = emptyList(),
    val artistLine: String = "",
    val albumTitle: String = "Single",
    val durationSec: Int = 0,
    val artworkUrl: String? = null,
    val plays: String? = null,
    val explicit: Boolean = false,
    val mood: String = "normal",
    /** How the service wants this song started within its playlist (AETHER's PlayContext). */
    val playPlaylistId: String? = null,
    val playParams: String? = null,
)

data class HeaderInfo(
    val title: String = "",
    val subtitle: String = "",
    val artistLine: String = "",
    val artists: List<String> = emptyList(),
    val artworkUrl: String? = null,
    val year: Int? = null,
)

data class BrowseCard(
    val browseId: String = "",
    val kind: String = "",
    val title: String = "",
    val label: String = "",
    val artworkUrl: String? = null,
    val artistLine: String = "",
    val artists: List<String> = emptyList(),
    val year: Int? = null,
    val explicit: Boolean = false,
)

data class Shelf(val title: String = "", val items: List<ShelfItem> = emptyList())

sealed class ShelfItem {
    data class Song(val track: RawTrack) : ShelfItem()
    data class Card(val card: BrowseCard) : ShelfItem()
}

data class CollectionPage(
    val browseId: String = "",
    val header: HeaderInfo? = null,
    val shelves: List<Shelf> = emptyList(),
    val tracks: List<RawTrack> = emptyList(),
)

data class ArtistPage(
    val browseId: String = "",
    val header: HeaderInfo? = null,
    val shelves: List<Shelf> = emptyList(),
    val topSongs: List<RawTrack> = emptyList(),
    val albums: List<BrowseCard> = emptyList(),
)

data class TrendingResult(
    val chartTitle: String = "Popular right now",
    val tracks: List<RawTrack> = emptyList(),
)

data class LatestResult(val year: Int = 0, val tracks: List<RawTrack> = emptyList())

data class RadioResult(val mood: String = "normal", val tracks: List<RawTrack> = emptyList())

data class ResolvedStream(
    val videoId: String,
    val url: String,
    val userAgent: String,
    val mimeType: String = "audio/mp4",
    val bitrateKbps: Int? = null,
    val codec: String? = null,
    val contentLength: Long? = null,
    val expiresAtMs: Long? = null,
    val itag: Int? = null,
    val sampleRateHz: Int? = null,
    val servedVia: String? = null,
    /** The format's own loudness (dB) as the service reports it, for ReplayGain-style leveling. */
    val loudnessDb: Double? = null,
)

sealed class StreamOutcome {
    data class Ok(val stream: ResolvedStream) : StreamOutcome()
    data class Err(val error: StreamFailure) : StreamOutcome()
}

data class StreamFailure(
    val type: String = "network",
    val reason: String = "",
    val status: Int? = null,
    val retryAfterMs: Long? = null,
)

data class DownloadedAudio(
    val file: File,
    val mimeType: String = "audio/mp4",
    val quality: String = "",
    val sizeBytes: Long = 0L,
)

class LyricsProblem(
    val kind: String,
    val retryAfterMs: Long? = null,
    message: String? = null,
) : Exception(message)

class MusicException(
    val kind: String,
    val status: Int? = null,
    val retryAfterMs: Long? = null,
    message: String? = null,
) : Exception(message)

class ArApiException(
    val code: String,
    val status: Int? = null,
    message: String? = null,
) : java.io.IOException(message)

fun JSONObject.optStringOrNull(key: String): String? {
    val value = opt(key)
    if (value == null || value == JSONObject.NULL) return null
    return value.toString()
}

fun JSONObject.optDoubleOrNull(key: String): Double? {
    val value = opt(key)
    if (value == null || value == JSONObject.NULL) return null
    return when (value) {
        is Number -> value.toDouble()
        is String -> value.toDoubleOrNull()
        else -> null
    }
}

fun JSONObject.optLongOrNull(key: String): Long? {
    val value = opt(key)
    if (value == null || value == JSONObject.NULL) return null
    return when (value) {
        is Number -> value.toLong()
        is String -> value.toLongOrNull() ?: value.toDoubleOrNull()?.toLong()
        else -> null
    }
}

fun JSONObject.optIntOrNull(key: String): Int? {
    val value = opt(key)
    if (value == null || value == JSONObject.NULL) return null
    return when (value) {
        is Number -> value.toInt()
        is String -> value.toIntOrNull() ?: value.toDoubleOrNull()?.toInt()
        else -> null
    }
}

/** Returns the string form of a JSON value, or an empty string when absent/null. */
fun JSONObject.text(key: String): String {
    val value = opt(key)
    if (value == null || value == JSONObject.NULL) return ""
    return value.toString()
}

fun JSONObject.textOrNull(key: String): String? = text(key).ifEmpty { null }

fun JSONObject.obj(key: String): JSONObject? = optJSONObject(key)

fun JSONObject.arr(key: String): JSONArray? = optJSONArray(key)

fun JSONObject.bool(key: String): Boolean = optBoolean(key, false)

fun JSONArray.objects(): List<JSONObject> {
    if (length() == 0) return emptyList()
    val result = ArrayList<JSONObject>(length())
    for (index in 0 until length()) {
        optJSONObject(index)?.let { result.add(it) }
    }
    return result
}

fun JSONArray.strings(): List<String> {
    if (length() == 0) return emptyList()
    val result = ArrayList<String>(length())
    for (index in 0 until length()) {
        val value = opt(index)
        if (value is String) result.add(value)
    }
    return result
}
