package com.ar.music.app.ui

import com.ar.music.app.data.Track

/** UI-side aggregates derived from the remote API layer. */
data class HomeFeedUi(
    val featured: Track? = null,
    val shelves: List<ShelfUi> = emptyList(),
    val trending: List<Track> = emptyList(),
    val latest: List<Track> = emptyList(),
    val moods: List<MoodChip> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)

data class ShelfUi(
    val title: String,
    val subtitle: String = "",
    val tracks: List<Track> = emptyList()
)

data class MoodChip(
    val key: String,
    val label: String,
    val query: String = label
)

object EditorialCopy {
    val trendingQueries = listOf(
        "Arijit Singh", "Coldplay", "Taylor Swift", "Prateek Kuhad",
        "Shreya Ghoshal", "Ed Sheeran", "Diljit Dosanjh", "A. R. Rahman"
    )

    val moods = listOf(
        MoodChip("lofi", "Lo-Fi Chill", "hindi lofi chill"),
        MoodChip("romance", "Bollywood Romance", "arijit singh romantic"),
        MoodChip("indie", "Indie Acoustic", "prateek kuhad acoustic"),
        MoodChip("punjabi", "Punjabi Hits", "diljit dosanjh hits"),
        MoodChip("focus", "Focus Ambient", "instrumental ambient focus"),
        MoodChip("night", "Late Night Drive", "late night hindi chill"),
        MoodChip("retro", "Retro Classics", "a r rahman 90s hits"),
        MoodChip("pop", "Pop Anthems", "coldplay ed sheeran pop")
    )

    const val CREATOR_NAME = "Nishant"
    const val CREATOR_ROLE = "Founder & Creator of AR MUSIC"
    const val VERSION_LABEL = "1.0.0 (build 1)"

    val story = listOf(
        "AR MUSIC was created by Nishant, an independent young developer who started building this project at just 17 years old.",
        "Driven by a passion for music, technology and beautiful user experiences, Nishant set out to create a music platform that combines immersive Liquid Glass design, smooth animations and a powerful music-listening experience.",
        "AR MUSIC represents his vision of making music feel more personal, beautiful and enjoyable.",
        "What started as an idea became a project built through experimentation, learning, creativity and continuous improvement."
    )
    const val vision = "To build a premium music experience that brings beautiful design, powerful technology and the joy of music together."
    const val message = "Thank you for being part of the AR MUSIC journey. Every listener and every bit of feedback helps this project grow."
}
