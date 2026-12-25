package com.ar.music.app.data

import kotlinx.serialization.Serializable

@Serializable
data class ExportLibraryLists(
    val likedTrackIds: List<String>,
    val savedAlbumIds: List<String>,
    val followedArtistIds: List<String>,
    val downloadedTrackIds: List<String>,
    val userPlaylists: List<UserPlaylist>,
    val recentlyPlayedIds: List<String>,
    val recentSearches: List<String>,
)

@Serializable
data class ExportProfile(
    val name: String = "Alex Mercer",
    val plan: String = "Glass Member",
)

@Serializable
data class ExportQueue(
    val trackIds: List<String>,
    val index: Int,
    val shuffle: Boolean,
    val repeat: String,
)

@Serializable
data class ImportedLibrary(
    val likedTrackIds: List<String>? = null,
    val savedAlbumIds: List<String>? = null,
    val followedArtistIds: List<String>? = null,
    val recentlyPlayedIds: List<String>? = null,
    val recentSearches: List<String>? = null,
    val userPlaylists: List<ImportedPlaylist>? = null,
)

@Serializable
data class ImportedPayload(
    val settings: Settings? = null,
    val library: ImportedLibrary? = null,
    val queue: ImportedQueue? = null,
)

@Serializable
data class ImportedPlaylist(
    val name: String,
    val description: String? = null,
    val trackIds: List<String>? = null,
    val artStyle: String? = null,
    val createdAt: Long = 0L,
)

@Serializable
data class ImportedQueue(
    val trackIds: List<String>? = null,
    val index: Int = 0,
    val shuffle: Boolean = false,
    val repeat: String = "off",
)

@Serializable
data class LibraryExport(
    val exportedAt: String,
    val app: String = "AR MUSIC",
    val profile: ExportProfile = ExportProfile(),
    val settings: Settings,
    val library: ExportLibraryLists,
    val queue: ExportQueue,
)
