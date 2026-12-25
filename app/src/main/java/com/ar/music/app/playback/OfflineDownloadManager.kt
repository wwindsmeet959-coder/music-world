package com.ar.music.app.playback

import android.content.ContentValues
import android.content.Context
import android.net.Uri
import android.os.Build
import android.os.Environment
import android.provider.MediaStore
import android.util.Log
import com.ar.music.app.data.DownloadRecord
import com.ar.music.app.data.Track
import com.ar.music.app.data.db.DownloadDao
import com.ar.music.app.data.db.DownloadEntity
import com.ar.music.app.data.db.toModel
import com.ar.music.app.data.remote.ArApi
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileInputStream
import java.util.Locale
import java.util.concurrent.ConcurrentHashMap
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Downloads playable audio into `filesDir/downloads` and keeps metadata in Room through
 * [DownloadDao]. Download progress and the set of downloaded track ids are exposed as
 * [StateFlow]s for the UI layer.
 */
@Singleton
class OfflineDownloadManager @Inject constructor(
    @ApplicationContext private val context: Context,
    private val api: ArApi,
    private val downloadDao: DownloadDao,
) {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private val activeJobs = ConcurrentHashMap<String, Job>()

    private val _progress = MutableStateFlow<Map<String, Float>>(emptyMap())
    val progress: StateFlow<Map<String, Float>> = _progress.asStateFlow()

    private val _downloadedIds = MutableStateFlow<Set<String>>(emptySet())
    val downloadedIds: StateFlow<Set<String>> = _downloadedIds.asStateFlow()

    private val _downloads = MutableStateFlow<List<DownloadRecord>>(emptyList())
    val downloads: StateFlow<List<DownloadRecord>> = _downloads.asStateFlow()

    init {
        scope.launch {
            downloadDao.observeAll().collect { entities ->
                val records = entities.map { it.toModel() }
                _downloads.value = records
                _downloadedIds.value = records.mapTo(LinkedHashSet()) { it.trackId }
            }
        }
    }

    /**
     * Downloads [track] and returns the stored [DownloadRecord]. Progress is reported both via
     * the [progress] StateFlow and [onProgress].
     */
    suspend fun download(
        track: Track,
        onProgress: (Float) -> Unit = {},
    ): DownloadRecord {
        val trackId = track.id
        activeJobs.remove(trackId)?.cancel()

        val job = scope.async {
            performDownload(track, onProgress)
        }
        activeJobs[trackId] = job

        return try {
            job.await()
        } catch (e: CancellationException) {
            job.cancel()
            throw e
        } finally {
            if (activeJobs[trackId] === job) {
                activeJobs.remove(trackId)
            }
        }
    }

    /**
     * Cancels an in-flight download for [trackId], if any.
     */
    fun cancel(trackId: String) {
        activeJobs.remove(trackId)?.cancel()
        _progress.update { it - trackId }
    }

    /**
     * Deletes the download record and file for [trackId], returning the removed record.
     */
    suspend fun delete(trackId: String): DownloadRecord? = withContext(Dispatchers.IO) {
        activeJobs.remove(trackId)?.cancel()
        _progress.update { it - trackId }

        val record = downloadDao.byTrackId(trackId)?.toModel()
        if (record != null) {
            try {
                File(record.filePath).delete()
            } catch (_: Throwable) {
            }
        }
        downloadDao.delete(trackId)

        _downloads.update { list -> list.filterNot { it.trackId == trackId } }
        _downloadedIds.update { it - trackId }
        record
    }

    /**
     * Alias for [delete] matching the "remove download" UI action.
     */
    suspend fun remove(trackId: String): DownloadRecord? = delete(trackId)

    /**
     * Returns the stored download record for [trackId], if present.
     */
    suspend fun downloadRecord(trackId: String): DownloadRecord? = withContext(Dispatchers.IO) {
        downloadDao.byTrackId(trackId)?.toModel()
    }

    fun isDownloaded(trackId: String): Boolean = trackId in _downloadedIds.value

    /**
     * Returns the local file for a downloaded track if it exists on disk.
     */
    fun offlineFile(trackId: String): File? {
        val record = _downloads.value.firstOrNull { it.trackId == trackId } ?: return null
        val file = File(record.filePath)
        return file.takeIf { it.exists() }
    }

    /**
     * Returns a file:// [Uri] for local playback of a downloaded track.
     */
    fun offlineUri(trackId: String): Uri? = offlineFile(trackId)?.let(Uri::fromFile)

    private suspend fun performDownload(
        track: Track,
        onProgress: (Float) -> Unit,
    ): DownloadRecord {
        val trackId = track.id
        _progress.update { it + (trackId to 0f) }

        val rawVideoId = track.videoId?.takeIf { it.isNotBlank() }
            ?: trackId.removePrefix("ytm-")
        val videoId = rawVideoId.trim()
        val dir = downloadsDir()
        val tempFile = File(dir, "$videoId.download")

        return try {
            val downloaded = api.downloadToFile(track, tempFile) { value ->
                val clamped = value.coerceIn(0f, 1f)
                _progress.update { it + (trackId to clamped) }
                onProgress(clamped)
            }

            val extension = extensionFor(downloaded.mimeType)
            val destination = File(dir, "$videoId.$extension")
            if (destination.exists()) {
                destination.delete()
            }
            if (!downloaded.file.renameTo(destination)) {
                downloaded.file.copyTo(destination, overwrite = true)
                downloaded.file.delete()
            }

            publishToDeviceDownloads(destination, track, downloaded.mimeType, extension)

            val record = DownloadRecord(
                trackId = trackId,
                videoId = videoId,
                title = track.title,
                artist = track.artistLineDisplay,
                filePath = destination.absolutePath,
                mimeType = downloaded.mimeType,
                quality = downloaded.quality ?: "High quality",
                sizeBytes = destination.length(),
                createdAt = System.currentTimeMillis(),
            )
            downloadDao.upsert(record.toEntity())

            _downloads.update { existing ->
                existing.filterNot { it.trackId == trackId } + record
            }
            _downloadedIds.update { it + trackId }
            runCatching { onProgress(1f) }
            record
        } catch (e: CancellationException) {
            cleanupPartialFiles(dir, videoId)
            throw e
        } catch (e: Throwable) {
            cleanupPartialFiles(dir, videoId)
            throw e
        } finally {
            _progress.update { it - trackId }
        }
    }

    private fun cleanupPartialFiles(dir: File, videoId: String) {
        runCatching { File(dir, "$videoId.download").delete() }
        runCatching { File(dir, "$videoId.download.part").delete() }
    }

    private fun downloadsDir(): File =
        File(context.filesDir, "downloads").apply { mkdirs() }

    private fun extensionFor(mimeType: String?): String {
        val lower = mimeType.orEmpty().lowercase(Locale.ROOT)
        return when {
            lower.contains("webm") -> "webm"
            lower.contains("mp4") ||
                lower.contains("m4a") ||
                lower.contains("aac") -> "m4a"
            lower.contains("mpeg") || lower.contains("mp3") -> "mp3"
            lower.contains("ogg") -> "ogg"
            else -> "webm"
        }
    }

    private fun DownloadRecord.toEntity(): DownloadEntity = DownloadEntity(
        trackId = trackId,
        videoId = videoId,
        title = title,
        artist = artist,
        filePath = filePath,
        mimeType = mimeType,
        quality = quality,
        sizeBytes = sizeBytes,
        createdAt = createdAt,
    )

    private fun publishToDeviceDownloads(
        file: File,
        track: Track,
        mimeType: String?,
        extension: String,
    ) {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.Q) return
        val resolver = context.contentResolver
        var insertedUri: Uri? = null
        try {
            val rawName = "${track.title} - ${track.artistLineDisplay}"
            val sanitized = buildString(rawName.length) {
                for (ch in rawName) {
                    if (ch.code < 0x20 || ch in "/\\:*?\"<>|") append(' ') else append(ch)
                }
            }.trim().take(100).ifBlank { "AR Music song" }

            val values = ContentValues().apply {
                put(MediaStore.MediaColumns.DISPLAY_NAME, "$sanitized.$extension")
                put(MediaStore.MediaColumns.MIME_TYPE, mimeType ?: "audio/mpeg")
                put(
                    MediaStore.MediaColumns.RELATIVE_PATH,
                    "${Environment.DIRECTORY_DOWNLOADS}/AR MUSIC",
                )
                put(MediaStore.MediaColumns.IS_PENDING, 1)
            }

            insertedUri = resolver.insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, values)
                ?: return
            resolver.openOutputStream(insertedUri)?.use { output ->
                FileInputStream(file).use { input ->
                    input.copyTo(output, DEFAULT_BUFFER_SIZE)
                }
            }

            val ready = ContentValues().apply {
                put(MediaStore.MediaColumns.IS_PENDING, 0)
            }
            resolver.update(insertedUri, ready, null, null)
        } catch (t: Throwable) {
            Log.w(TAG, "Unable to publish download to MediaStore", t)
            insertedUri?.let { uri ->
                runCatching { resolver.delete(uri, null, null) }
            }
        }
    }

    private companion object {
        const val TAG = "OfflineDownloadManager"
    }
}
