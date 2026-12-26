package com.ar.music.app.playback

import android.content.ContentUris
import android.content.Context
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.provider.MediaStore
import androidx.core.content.ContextCompat
import androidx.media3.common.MediaItem
import androidx.media3.common.MediaMetadata
import com.ar.music.app.data.Track
import com.ar.music.app.data.db.DownloadDao
import com.ar.music.app.data.db.PlaylistDao
import com.ar.music.app.data.db.TrackDao
import com.ar.music.app.data.db.toTrack
import com.ar.music.app.data.prefs.UserPrefsStore
import com.ar.music.app.data.remote.ArApi
import com.ar.music.app.data.remote.streamUri
import kotlinx.coroutines.flow.first
import kotlinx.serialization.json.Json

/**
 * The browse tree Android Auto (and any media browser) walks: Recently played, Liked Songs,
 * Playlists, Downloads and On This Phone — the same catalogue the app itself plays, resolved
 * through the same stream/local URIs, so a track picked in the car plays exactly as picked
 * on the phone.
 */
internal class LibraryTree(
    private val context: Context,
    private val trackDao: TrackDao,
    private val playlistDao: PlaylistDao,
    private val downloadDao: DownloadDao,
    private val prefs: UserPrefsStore,
    private val api: ArApi,
    private val downloads: OfflineDownloadManager,
) {

    fun rootItem(): MediaItem = folder(ROOT, "AR Music")

    fun folderItem(mediaId: String): MediaItem? = when {
        mediaId == ROOT -> rootItem()
        mediaId == FOLDER_RECENT -> folder(FOLDER_RECENT, "Recently played")
        mediaId == FOLDER_LIKED -> folder(FOLDER_LIKED, "Liked Songs")
        mediaId == FOLDER_PLAYLISTS -> folder(FOLDER_PLAYLISTS, "Playlists")
        mediaId == FOLDER_DOWNLOADS -> folder(FOLDER_DOWNLOADS, "Downloads")
        mediaId == FOLDER_LOCAL -> folder(FOLDER_LOCAL, "On This Phone")
        mediaId.startsWith(PLAYLIST_PREFIX) -> null // titled by the caller via playlistFolder
        else -> null
    }

    suspend fun playlistFolder(mediaId: String): MediaItem? {
        if (!mediaId.startsWith(PLAYLIST_PREFIX)) return null
        val entity = playlistDao.observeAll().first().firstOrNull { it.id == mediaId.removePrefix(PLAYLIST_PREFIX) }
            ?: return null
        val count = playlistTrackIds(entity.trackIdsJson).size
        return folder(mediaId, entity.name, if (count == 1) "1 song" else "$count songs")
    }

    suspend fun children(parentId: String): List<MediaItem> = when {
        parentId == ROOT -> listOf(
            folder(FOLDER_RECENT, "Recently played"),
            folder(FOLDER_LIKED, "Liked Songs"),
            folder(FOLDER_PLAYLISTS, "Playlists"),
            folder(FOLDER_DOWNLOADS, "Downloads"),
            folder(FOLDER_LOCAL, "On This Phone"),
        )
        parentId == FOLDER_RECENT -> tracksByIds(prefs.library.first().recentlyPlayedIds)
        parentId == FOLDER_LIKED -> tracksByIds(prefs.library.first().likedTrackIds)
        parentId == FOLDER_PLAYLISTS -> playlistDao.observeAll().first().map { entity ->
            val count = playlistTrackIds(entity.trackIdsJson).size
            folder(PLAYLIST_PREFIX + entity.id, entity.name, if (count == 1) "1 song" else "$count songs")
        }
        parentId.startsWith(PLAYLIST_PREFIX) -> {
            val entity = playlistDao.observeAll().first()
                .firstOrNull { it.id == parentId.removePrefix(PLAYLIST_PREFIX) }
            if (entity == null) emptyList() else tracksByIds(playlistTrackIds(entity.trackIdsJson))
        }
        parentId == FOLDER_DOWNLOADS -> {
            val entities = downloadDao.observeAll().first()
            tracksByIds(entities.map { it.trackId })
        }
        parentId == FOLDER_LOCAL -> localTracks().map { mediaItem(it) }
        else -> emptyList()
    }

    suspend fun item(mediaId: String): MediaItem? {
        folderItem(mediaId)?.let { return it }
        playlistFolder(mediaId)?.let { return it }
        val track = trackDao.byIds(listOf(mediaId)).firstOrNull()?.toTrack() ?: return null
        return mediaItem(track)
    }

    suspend fun search(query: String): List<MediaItem> {
        val trimmed = query.trim()
        if (trimmed.isEmpty()) return emptyList()
        val tracks = try {
            api.search(trimmed, 20)
        } catch (_: Throwable) {
            emptyList()
        }
        return tracks.map { mediaItem(it) }
    }

    private suspend fun tracksByIds(ids: List<String>): List<MediaItem> {
        if (ids.isEmpty()) return emptyList()
        val byId = trackDao.byIds(ids).associateBy { it.id }
        return ids.mapNotNull { byId[it] }.map { mediaItem(it.toTrack()) }
    }

    private fun playlistTrackIds(json: String): List<String> =
        runCatching { Json.decodeFromString<List<String>>(json) }.getOrDefault(emptyList())

    private fun folder(id: String, title: String, subtitle: String? = null): MediaItem =
        MediaItem.Builder()
            .setMediaId(id)
            .setMediaMetadata(
                MediaMetadata.Builder()
                    .setTitle(title)
                    .setSubtitle(subtitle)
                    .setIsBrowsable(true)
                    .setIsPlayable(false)
                    .setMediaType(MediaMetadata.MEDIA_TYPE_FOLDER_MIXED)
                    .build(),
            )
            .build()

    private fun mediaItem(track: Track): MediaItem {
        val uri = when {
            track.id.startsWith("local-") -> ContentUris.withAppendedId(
                MediaStore.Audio.Media.EXTERNAL_CONTENT_URI,
                track.id.removePrefix("local-").toLongOrNull() ?: -1L,
            )
            else -> downloads.offlineUri(track.id)
                ?: Uri.parse(streamUri((track.videoId ?: track.id.removePrefix("ytm-")).trim()))
        }
        return MediaItem.Builder()
            .setMediaId(track.id)
            .setUri(uri)
            .setMediaMetadata(
                MediaMetadata.Builder()
                    .setTitle(track.title)
                    .setArtist(track.artistLineDisplay)
                    .setAlbumTitle(track.albumTitle)
                    .setArtworkUri(track.artworkUrl?.let { runCatching { Uri.parse(it) }.getOrNull() })
                    .setIsBrowsable(false)
                    .setIsPlayable(true)
                    .setMediaType(MediaMetadata.MEDIA_TYPE_MUSIC)
                    .build(),
            )
            .build()
    }

    private fun localTracks(): List<Track> {
        val permission = if (Build.VERSION.SDK_INT >= 33) {
            android.Manifest.permission.READ_MEDIA_AUDIO
        } else {
            android.Manifest.permission.READ_EXTERNAL_STORAGE
        }
        if (ContextCompat.checkSelfPermission(context, permission) != PackageManager.PERMISSION_GRANTED) {
            return emptyList()
        }
        val out = ArrayList<Track>()
        try {
            context.contentResolver.query(
                MediaStore.Audio.Media.EXTERNAL_CONTENT_URI,
                arrayOf(
                    MediaStore.Audio.Media._ID,
                    MediaStore.Audio.Media.TITLE,
                    MediaStore.Audio.Media.ARTIST,
                    MediaStore.Audio.Media.ALBUM,
                    MediaStore.Audio.Media.DURATION,
                ),
                null,
                null,
                MediaStore.Audio.Media.TITLE + " ASC",
            )?.use { cursor ->
                val idIndex = cursor.getColumnIndex(MediaStore.Audio.Media._ID)
                val titleIndex = cursor.getColumnIndex(MediaStore.Audio.Media.TITLE)
                val artistIndex = cursor.getColumnIndex(MediaStore.Audio.Media.ARTIST)
                val albumIndex = cursor.getColumnIndex(MediaStore.Audio.Media.ALBUM)
                val durationIndex = cursor.getColumnIndex(MediaStore.Audio.Media.DURATION)
                if (idIndex < 0 || titleIndex < 0) return emptyList()
                while (cursor.moveToNext()) {
                    val msId = cursor.getLong(idIndex)
                    if (msId <= 0L) continue
                    val title = cursor.getString(titleIndex)?.trim()?.ifEmpty { null } ?: "Unknown title"
                    val artist = if (artistIndex >= 0) cursor.getString(artistIndex)?.trim() else null
                    val artistLine = artist?.takeIf { it.isNotBlank() && it != "<unknown>" } ?: "Unknown artist"
                    val album = if (albumIndex >= 0) cursor.getString(albumIndex)?.trim() else null
                    val durationMs = if (durationIndex >= 0) cursor.getLong(durationIndex) else 0L
                    out += Track(
                        id = "local-$msId",
                        videoId = null,
                        title = title,
                        artists = artistLine.split(",").map { it.trim() }.filter { it.isNotEmpty() },
                        artistLine = artistLine,
                        albumTitle = album?.takeIf { it.isNotBlank() } ?: "Single",
                        durationSec = ((durationMs + 500L) / 1000L).toInt().coerceAtLeast(0),
                        providerId = "local",
                        paletteKey = com.ar.music.app.data.FALLBACK_PALETTE_KEY,
                    )
                }
            }
        } catch (_: Throwable) {
            return out
        }
        return out
    }

    companion object {
        const val ROOT = "root"
        const val FOLDER_RECENT = "recent"
        const val FOLDER_LIKED = "liked"
        const val FOLDER_PLAYLISTS = "playlists"
        const val FOLDER_DOWNLOADS = "downloads"
        const val FOLDER_LOCAL = "local"
        const val PLAYLIST_PREFIX = "playlist/"
    }
}
