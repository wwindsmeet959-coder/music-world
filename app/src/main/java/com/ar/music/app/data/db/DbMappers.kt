package com.ar.music.app.data.db

import com.ar.music.app.data.DownloadRecord
import com.ar.music.app.data.Track
import com.ar.music.app.data.UserPlaylist
import com.ar.music.app.data.UserProfile
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

private fun encodeStringList(values: List<String>): String =
    Json.encodeToString(values)

private fun decodeStringList(raw: String): List<String> =
    runCatching { Json.decodeFromString<List<String>>(raw) }.getOrDefault(emptyList())

fun Track.toEntity(): TrackEntity = TrackEntity(
    id = id,
    videoId = videoId,
    title = title,
    artistsJson = encodeStringList(artists),
    artistLine = artistLine,
    albumTitle = albumTitle,
    durationSec = durationSec,
    artworkUrl = artworkUrl,
    plays = plays,
    explicit = explicit,
    mood = mood,
    providerId = providerId,
    paletteKey = paletteKey,
    artStyle = artStyle,
    isDemo = isDemo
)

fun TrackEntity.toTrack(): Track = Track(
    id = id,
    videoId = videoId,
    title = title,
    artists = decodeStringList(artistsJson),
    artistLine = artistLine,
    albumTitle = albumTitle,
    durationSec = durationSec,
    artworkUrl = artworkUrl,
    plays = plays,
    explicit = explicit,
    mood = mood,
    providerId = providerId,
    paletteKey = paletteKey,
    artStyle = artStyle,
    isDemo = isDemo
)

fun DownloadEntity.toModel(): DownloadRecord = DownloadRecord(
    trackId = trackId,
    videoId = videoId,
    title = title,
    artist = artist,
    filePath = filePath,
    mimeType = mimeType,
    quality = quality,
    sizeBytes = sizeBytes,
    createdAt = createdAt
)

fun UserPlaylist.toEntity(): PlaylistEntity = PlaylistEntity(
    id = id,
    name = name,
    description = description,
    trackIdsJson = encodeStringList(trackIds),
    paletteKey = paletteKey,
    artStyle = artStyle,
    createdAt = createdAt
)

fun PlaylistEntity.toModel(): UserPlaylist = UserPlaylist(
    id = id,
    name = name,
    description = description,
    trackIds = decodeStringList(trackIdsJson),
    paletteKey = paletteKey,
    artStyle = artStyle,
    createdAt = createdAt
)

fun ProfileEntity.toModel(): UserProfile = UserProfile(
    id = id,
    username = username,
    displayName = displayName,
    bio = bio,
    location = location,
    avatarFile = avatarFile,
    themeKey = themeKey,
    genres = decodeStringList(genresJson),
    favoriteArtists = decodeStringList(artistsJson),
    isPrivate = isPrivate,
    showListeningHistory = showListeningHistory,
    showRecentlyPlayed = showRecentlyPlayed,
    showProfilePicture = showProfilePicture,
    createdAt = createdAt,
    updatedAt = updatedAt
)

fun UserProfile.toEntity(): ProfileEntity = ProfileEntity(
    id = id,
    username = username,
    displayName = displayName,
    bio = bio,
    location = location,
    avatarFile = avatarFile,
    themeKey = themeKey,
    genresJson = encodeStringList(genres),
    artistsJson = encodeStringList(favoriteArtists),
    isPrivate = isPrivate,
    showListeningHistory = showListeningHistory,
    showRecentlyPlayed = showRecentlyPlayed,
    showProfilePicture = showProfilePicture,
    createdAt = createdAt,
    updatedAt = updatedAt
)
