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
        "karaoke",
        "Karaoke",
        "Word-by-word fill sweeps across each line in sync with the song.",
    ),
    Triple(
        "apple",
        "Apple",
        "Bold focus line blooms and sharpens while neighbours soften away.",
    ),
    Triple(
        "holo",
        "Holo",
        "Iridescent chrome gradient with a travelling glass shimmer on the active words.",
    ),
    Triple(
        "classic",
        "Classic",
        "Editorial serif lyric sheet with a warm ink highlight — quiet and refined.",
    ),
    Triple(
        "minimal",
        "Minimal",
        "Monospaced centre column with a single accent marker on the current line.",
    ),
    Triple(
        "verse",
        "Verse",
        "The song as a page that's sung: each word lighting as it's sung, touch a line to go to it.",
    ),
    Triple(
        "constellations",
        "Constellations",
        "Each word as a star in a night sky.",
    ),
    Triple(
        "line",
        "Line",
        "The song written by hand as one unbroken line.",
    ),
)

fun lyricStyleLabel(id: String): String =
    LYRIC_STYLES.firstOrNull { it.first == id }?.second ?: "Karaoke"
