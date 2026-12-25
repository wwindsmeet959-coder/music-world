package com.ar.music.app.data

import kotlinx.serialization.Serializable

@Serializable
data class PlaybackSnapshot(
    val queue: List<String> = emptyList(),
    val queueIndex: Int = 0,
    val currentTrackId: String = "",
    val shuffle: Boolean = false,
    val repeat: String = "off",
    val radioActive: Boolean = false,
    val radioMood: String = "normal",
)

@Serializable
data class LibrarySnapshot(
    val likedTrackIds: List<String> = emptyList(),
    val savedAlbumIds: List<String> = emptyList(),
    val followedArtistIds: List<String> = emptyList(),
    val recentlyPlayedIds: List<String> = emptyList(),
    val recentSearches: List<String> = emptyList(),
)
