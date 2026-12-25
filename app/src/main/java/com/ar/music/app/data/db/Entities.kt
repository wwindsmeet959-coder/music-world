package com.ar.music.app.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tracks")
data class TrackEntity(
    @PrimaryKey val id: String,
    val videoId: String?,
    val title: String,
    val artistsJson: String,
    val artistLine: String,
    val albumTitle: String,
    val durationSec: Int,
    val artworkUrl: String?,
    val plays: String?,
    val explicit: Boolean,
    val mood: String,
    val providerId: String,
    val paletteKey: String,
    val artStyle: String,
    val isDemo: Boolean
)

@Entity(tableName = "downloads")
data class DownloadEntity(
    @PrimaryKey val trackId: String,
    val videoId: String,
    val title: String,
    val artist: String,
    val filePath: String,
    val mimeType: String?,
    val quality: String?,
    val sizeBytes: Long,
    val createdAt: Long
)

@Entity(tableName = "user_playlists")
data class PlaylistEntity(
    @PrimaryKey val id: String,
    val name: String,
    val description: String,
    val trackIdsJson: String,
    val paletteKey: String,
    val artStyle: String,
    val createdAt: Long
)

@Entity(tableName = "profiles")
data class ProfileEntity(
    @PrimaryKey val id: String,
    val username: String,
    val displayName: String,
    val bio: String,
    val location: String,
    val avatarFile: String?,
    val themeKey: String,
    val genresJson: String,
    val artistsJson: String,
    val isPrivate: Boolean,
    val showListeningHistory: Boolean,
    val showRecentlyPlayed: Boolean,
    val showProfilePicture: Boolean,
    val createdAt: Long,
    val updatedAt: Long
)
