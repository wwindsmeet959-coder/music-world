package com.ar.music.app.data

import android.graphics.Color as AndroidColor
import kotlinx.serialization.Serializable
import java.util.Locale
import kotlin.math.roundToLong

const val FALLBACK_PALETTE_KEY = "slate"

@Serializable
data class Track(
    val id: String,
    val videoId: String? = null,
    val title: String,
    val artists: List<String> = emptyList(),
    val artistLine: String = "",
    val albumTitle: String = "Single",
    val durationSec: Int = 0,
    val artworkUrl: String? = null,
    val plays: String? = null,
    val explicit: Boolean = false,
    val mood: String = "normal",
    val providerId: String = "aether",
    val paletteKey: String = FALLBACK_PALETTE_KEY,
    val artStyle: String = "orbit",
    val isDemo: Boolean = false,
    /** How the service wants this song started within its playlist (AETHER's Track.context). */
    val playPlaylistId: String? = null,
    val playParams: String? = null,
) {
    val albumId: String
        get() = "ytm-album-" + hash36(
            albumTitle.lowercase(Locale.ROOT) + "|" + artistLine.lowercase(Locale.ROOT)
        )

    val artistId: String
        get() = "ytm-artist-" + hash36(primaryArtist.lowercase(Locale.ROOT))

    val artistLineDisplay: String
        get() {
            if (artistLine.isNotBlank()) return artistLine
            val joined = artists.joinToString(", ")
            return if (joined.isBlank()) "Unknown artist" else joined
        }

    val moodLabel: String
        get() = com.ar.music.app.data.moodLabel(mood)

    val palette: Palette
        get() = paletteFor(paletteKey)

    val primaryArtist: String
        get() = artists.firstOrNull() ?: "Unknown artist"
}

data class Album(
    val id: String,
    val title: String,
    val artistId: String,
    val artistName: String,
    val trackIds: List<String>,
    val paletteKey: String,
    val artStyle: String,
    val artworkUrl: String? = null,
)

data class Artist(
    val id: String,
    val name: String,
    val trackIds: List<String>,
    val artworkUrl: String? = null,
    val paletteKey: String,
    val artStyle: String,
)

@Serializable
data class UserPlaylist(
    val id: String,
    val name: String,
    val description: String = "Personal playlist",
    val trackIds: List<String> = emptyList(),
    val paletteKey: String = "coral",
    val artStyle: String = "ripple",
    val createdAt: Long = 0L,
)

data class DownloadRecord(
    val trackId: String,
    val videoId: String,
    val title: String,
    val artist: String,
    val filePath: String,
    val mimeType: String? = null,
    val quality: String? = null,
    val sizeBytes: Long = 0L,
    val createdAt: Long = 0L,
)

data class Palette(
    val key: String,
    val ink: String,
    val base: String,
    val deep: String,
    val accent: String,
    val glow: String,
    val paper: String,
)

data class MoodDef(
    val id: String,
    val label: String,
    val blurb: String,
)

val MOOD_IDS: List<String> = listOf(
    "sad",
    "romantic",
    "party",
    "happy",
    "chill",
    "focus",
    "workout",
    "devotional",
    "nostalgic",
    "intense",
    "normal",
)

private val MOOD_LIST: List<MoodDef> = listOf(
    MoodDef("sad", "Sad", "Heartbreak, tears, letting go"),
    MoodDef("romantic", "Romance", "Love songs and slow dances"),
    MoodDef("party", "Party", "Dance floors, DJs and celebrations"),
    MoodDef("chill", "Chill", "Lo-fi, acoustic and slow evenings"),
    MoodDef("happy", "Feel good", "Sunshine, smiles and good vibes"),
    MoodDef("focus", "Focus", "Study, work and deep concentration"),
    MoodDef("workout", "Workout", "Gym, running and high energy"),
    MoodDef("devotional", "Devotional", "Bhajans, Sufi, qawwali and prayers"),
    MoodDef("intense", "Intense", "Rock, rap, rage and gaming"),
    MoodDef("nostalgic", "Nostalgic", "Old classics and throwbacks"),
    MoodDef("normal", "Normal", "Everyday hits and popular songs"),
)

val MOOD_DEFS: Map<String, MoodDef> = MOOD_LIST.associateBy { it.id }

val PALETTES: List<Palette> = listOf(
    Palette("coral", "#231512", "#F7D9C4", "#EE9B78", "#E8623C", "#FFD8A8", "#FFF8EF"),
    Palette("cobalt", "#0B1730", "#BBD7F2", "#5E93D8", "#1F5BC4", "#FFE9B8", "#F4F9FF"),
    Palette("olive", "#1E2416", "#DDE3C4", "#A5B27A", "#5E6B3A", "#F4C98B", "#FBF9EF"),
    Palette("teal", "#07201F", "#B8E2DC", "#47A9A2", "#0E7B7A", "#F8D8A0", "#F1FBF9"),
    Palette("rose", "#2B171C", "#F3D4D2", "#D99391", "#A63E4A", "#F8E2BE", "#FFF8F6"),
    Palette("amber", "#281A0C", "#F6D9A8", "#E0A14A", "#B4621A", "#FFF0C9", "#FFF9EC"),
    Palette("saffron", "#2A1B06", "#FFE08A", "#FFB33E", "#E65A1F", "#FFF4C7", "#FFFBEF"),
    Palette(FALLBACK_PALETTE_KEY, "#141C26", "#CBD6E2", "#7F95AE", "#3B5372", "#F4E1B7", "#F6F9FC"),
    Palette("forest", "#102019", "#C9DCCB", "#6D9C80", "#245B43", "#F1D9A7", "#F7FBF7"),
    Palette("mono", "#141414", "#E9E7E1", "#B8B4AB", "#F2442E", "#F4F0E6", "#FCFBF7"),
    Palette("plum", "#21161F", "#E4D0DF", "#B58BB2", "#76436F", "#F6DDBF", "#FCF7FB"),
    Palette("mint", "#0D2521", "#D5EFE3", "#8FD0B6", "#2C8C72", "#FBE8B5", "#F7FDFA"),
)

private val PALETTE_MAP: Map<String, Palette> = PALETTES.associateBy { it.key }

val ART_STYLES: List<String> = listOf(
    "orbit",
    "ripple",
    "horizon",
    "bloom",
    "veil",
    "tide",
    "fold",
    "paper",
    "solar",
    "monolith",
    "totem",
    "echo",
)

fun albumsFromTracks(tracks: Collection<Track>): List<Album> =
    tracks.groupBy { it.albumId }.map { (albumId, group) ->
        val first = group.first()
        Album(
            id = albumId,
            title = first.albumTitle.ifBlank { "Single" },
            artistId = first.artistId,
            artistName = first.primaryArtist,
            trackIds = group.map { it.id },
            paletteKey = first.paletteKey,
            artStyle = first.artStyle,
            artworkUrl = group.firstNotNullOfOrNull { it.artworkUrl },
        )
    }

fun artistsFromTracks(tracks: Collection<Track>): List<Artist> =
    tracks.groupBy { it.artistId }.map { (artistId, group) ->
        val first = group.first()
        Artist(
            id = artistId,
            name = first.primaryArtist,
            trackIds = group.map { it.id },
            artworkUrl = group.firstNotNullOfOrNull { it.artworkUrl },
            paletteKey = first.paletteKey,
            artStyle = first.artStyle,
        )
    }

/**
 * Parses an Android color string into a Compose-style packed sRGB color value.
 * Falls back to gray (0xFF808080) when the string cannot be parsed.
 */
fun String.asColor(): Long =
    try {
        AndroidColor.parseColor(this).toLong() shl 32
    } catch (_: Throwable) {
        (0xFF808080L shl 32)
    }

fun formatBytes(bytes: Long): String = when {
    bytes <= 0L -> ""
    bytes >= 1_048_576L -> "%.1f MB".format(bytes / 1_048_576.0)
    else -> maxOf(1L, (bytes / 1024.0).roundToLong()).toString() + " KB"
}

fun formatTimeSec(seconds: Number): String = formatDuration(seconds)

fun formatDuration(seconds: Number): String {
    val value = seconds.toDouble()
    val total = if (value.isInfinite() || value.isNaN() || value <= 0.0) 0L else value.toLong()
    return "%d:%02d".format(total / 60, total % 60)
}

fun hash36(input: String): String {
    var hash = 5381
    for (ch in input) {
        hash = (hash shl 5) + hash + ch.code
    }
    return (hash.toLong() and 0xFFFFFFFFL).toString(36)
}

fun moodLabel(mood: String): String = MOOD_DEFS[mood]?.label ?: "Normal"

fun paletteFor(key: String): Palette =
    PALETTE_MAP[key] ?: PALETTE_MAP.getValue(FALLBACK_PALETTE_KEY)
