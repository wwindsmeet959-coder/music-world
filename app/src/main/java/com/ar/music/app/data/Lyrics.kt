package com.ar.music.app.data

data class LyricWordCue(
    val startMs: Int,
    val endMs: Int,
    val text: String,
)

data class LyricCue(
    val startMs: Int,
    val endMs: Int,
    val text: String,
    val words: List<LyricWordCue>,
)

data class LyricsDoc(
    val trackId: String,
    val status: String,
    val source: String,
    val provider: String = "LRCLIB",
    val attributionName: String? = null,
    val attributionUrl: String? = null,
    val lines: List<LyricCue> = emptyList(),
    val plain: List<String> = emptyList(),
    val hasWordSync: Boolean = false,
    val instrumental: Boolean = false,
    val message: String? = null,
)

val LYRIC_STYLES: List<Triple<String, String, String>> = listOf(
    Triple(
        "folio",
        "Folio",
        "Editorial serif flow with optical ink illumination and depth-of-field focus.",
    ),
    Triple(
        "monolith",
        "Monolith",
        "Theatrical single-verse cinema stage with live millisecond timecode.",
    ),
    Triple(
        "meridian",
        "Meridian",
        "Architectural light-map plotting each sung word along a precision vector arc.",
    ),
    Triple(
        "booklet",
        "Booklet",
        "Archival vinyl gatefold liner sheet with numbered stanzas and reading spine.",
    ),
)

fun normalizeLyricStyle(id: String): String = when (id.lowercase()) {
    "folio", "karaoke", "apple", "holo" -> "folio"
    "monolith", "minimal", "line" -> "monolith"
    "meridian", "constellations" -> "meridian"
    "booklet", "classic", "verse" -> "booklet"
    else -> "folio"
}

fun lyricStyleLabel(id: String): String {
    val norm = normalizeLyricStyle(id)
    return LYRIC_STYLES.firstOrNull { it.first == norm }?.second ?: "Folio"
}
