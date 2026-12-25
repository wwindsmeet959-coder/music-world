package com.ar.music.app.data

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import com.ar.music.app.data.db.ProfileDao
import com.ar.music.app.data.db.ProfileEntity
import com.ar.music.app.data.db.toEntity
import com.ar.music.app.data.db.toModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileOutputStream
import java.util.Locale
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton
import kotlin.math.max
import kotlin.math.min
import kotlin.random.Random

@Singleton
class ProfileRepository @Inject constructor(
    @ApplicationContext private val context: Context,
    private val dao: ProfileDao,
) {
    val profiles: Flow<List<UserProfile>> = dao.observeAll().map { entities ->
        entities.map { it.toModel() }
    }

    private val picturesDir: File
        get() = File(context.filesDir, "profile_pics").apply { mkdirs() }

    private fun newId(): String {
        val time = System.currentTimeMillis().toString(36)
        val random = Random.nextInt(Int.MAX_VALUE).toString(36)
        return "pf-$time-$random"
    }

    fun avatarFile(fileName: String?): File? {
        if (fileName.isNullOrBlank()) return null
        val file = File(picturesDir, fileName)
        return if (file.exists()) file else null
    }

    fun deleteAvatarFile(fileName: String?) {
        if (fileName.isNullOrBlank()) return
        try {
            File(picturesDir, fileName).delete()
        } catch (_: Throwable) {
        }
    }

    fun discardStaged(staged: String?) {
        if (staged == null || !staged.startsWith("staging-")) return
        try {
            File(picturesDir, staged).delete()
        } catch (_: Throwable) {
        }
    }

    suspend fun find(id: String): UserProfile? =
        dao.findById(id)?.toModel()

    suspend fun findByUsername(username: String): UserProfile? =
        dao.findByUsername(normalizeUsername(username))?.toModel()

    suspend fun delete(id: String) = withContext(Dispatchers.IO) {
        val model = dao.findById(id)?.toModel()
        deleteAvatarFile(model?.avatarFile)
        dao.delete(id)
    }

    suspend fun reset(id: String): UserProfile? = withContext(Dispatchers.IO) {
        val model = dao.findById(id)?.toModel() ?: return@withContext null
        deleteAvatarFile(model.avatarFile)
        val updated = model.copy(
            bio = "",
            location = "",
            avatarFile = null,
            themeKey = "ember",
            genres = emptyList(),
            favoriteArtists = emptyList(),
            isPrivate = false,
            showListeningHistory = true,
            showRecentlyPlayed = true,
            showProfilePicture = true,
            updatedAt = System.currentTimeMillis(),
        )
        dao.upsert(updated.toEntity())
        updated
    }

    suspend fun save(draft: ProfileDraft): ProfileSaveResult = withContext(Dispatchers.IO) {
        val username = normalizeUsername(draft.username)
        validateDisplayName(draft.displayName)?.let { error ->
            return@withContext ProfileSaveResult(ok = false, error = error)
        }
        validateUsername(username)?.let { error ->
            return@withContext ProfileSaveResult(ok = false, error = error)
        }
        val bio = draft.bio.trim()
        if (bio.length > PROFILE_BIO_MAX) {
            return@withContext ProfileSaveResult(
                ok = false,
                error = "Bio can be at most $PROFILE_BIO_MAX characters.",
            )
        }
        val location = draft.location.trim()
        if (location.length > PROFILE_LOCATION_MAX) {
            return@withContext ProfileSaveResult(
                ok = false,
                error = "Location can be at most $PROFILE_LOCATION_MAX characters.",
            )
        }

        val model = draft.id?.let { id -> dao.findById(id)?.toModel() }
        if (draft.id != null && model == null) {
            return@withContext ProfileSaveResult(
                ok = false,
                error = "That profile no longer exists.",
            )
        }

        val existingUsername = dao.findByUsername(username)
        if (existingUsername != null && existingUsername.id != model?.id) {
            val displayName = existingUsername.displayName.trim().ifBlank { "another profile" }
            return@withContext ProfileSaveResult(
                ok = false,
                error = "“@$username” is already used by $displayName on this device.",
            )
        }

        val now = System.currentTimeMillis()
        val id = model?.id ?: newId()
        val oldAvatarFile = model?.avatarFile
        var newAvatarFile = oldAvatarFile
        if (draft.pendingAvatarFile != null) {
            val targetName = "avatar-$id-$now.jpg"
            val renamed = try {
                File(picturesDir, draft.pendingAvatarFile)
                    .renameTo(File(picturesDir, targetName))
            } catch (_: Throwable) {
                false
            }
            newAvatarFile = if (renamed) targetName else draft.pendingAvatarFile
        } else if (draft.removeAvatar) {
            newAvatarFile = null
        }

        val genres = draft.genres
            .map { it.trim() }
            .filter { it in PROFILE_GENRES }
            .distinct()
            .take(PROFILE_MAX_GENRES)

        val seenArtists = HashSet<String>()
        val favoriteArtists = draft.favoriteArtists
            .map { it.trim().take(PROFILE_ARTIST_MAX_LEN) }
            .filter { it.isNotEmpty() }
            .filter { seenArtists.add(it.lowercase(Locale.ROOT)) }
            .take(PROFILE_MAX_ARTISTS)

        val themeKey = PROFILE_THEMES
            .firstOrNull { it.key == draft.themeKey }
            ?.key
            ?: "ember"

        val profile = UserProfile(
            id = id,
            username = username,
            displayName = draft.displayName.trim(),
            bio = bio,
            location = location,
            avatarFile = newAvatarFile,
            themeKey = themeKey,
            genres = genres,
            favoriteArtists = favoriteArtists,
            isPrivate = draft.isPrivate,
            showListeningHistory = draft.showListeningHistory,
            showRecentlyPlayed = draft.showRecentlyPlayed,
            showProfilePicture = draft.showProfilePicture,
            createdAt = model?.createdAt ?: now,
            updatedAt = now,
        )

        try {
            dao.upsert(profile.toEntity())
        } catch (_: Throwable) {
            if (draft.pendingAvatarFile != null && newAvatarFile != oldAvatarFile) {
                deleteAvatarFile(newAvatarFile)
            }
            return@withContext ProfileSaveResult(
                ok = false,
                error = "Could not save this profile. Try again.",
            )
        }

        if (oldAvatarFile != null && oldAvatarFile != newAvatarFile) {
            deleteAvatarFile(oldAvatarFile)
        }
        ProfileSaveResult(ok = true, profile = profile)
    }

    suspend fun stageAvatar(uri: Uri): String? = withContext(Dispatchers.IO) {
        try {
            val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
            val boundsStream = context.contentResolver.openInputStream(uri)
                ?: return@withContext null
            boundsStream.use { BitmapFactory.decodeStream(it, null, bounds) }
            if (bounds.outWidth <= 0 || bounds.outHeight <= 0) return@withContext null

            var sampleSize = 1
            while (max(bounds.outWidth, bounds.outHeight) / sampleSize > 1024) {
                sampleSize *= 2
            }

            val options = BitmapFactory.Options().apply {
                inSampleSize = sampleSize
                inPreferredConfig = Bitmap.Config.ARGB_8888
            }
            val stream = context.contentResolver.openInputStream(uri)
                ?: return@withContext null
            val decoded = stream.use { BitmapFactory.decodeStream(it, null, options) }
                ?: return@withContext null

            val minSide = min(decoded.width, decoded.height)
            val cropped = if (decoded.width != decoded.height) {
                Bitmap.createBitmap(
                    decoded,
                    (decoded.width - minSide) / 2,
                    (decoded.height - minSide) / 2,
                    minSide,
                    minSide,
                )
            } else {
                decoded
            }
            val scaled = if (minSide > 512) {
                Bitmap.createScaledBitmap(cropped, 512, 512, true)
            } else {
                cropped
            }

            val fileName = "staging-" + UUID.randomUUID().toString().take(8) + ".jpg"
            FileOutputStream(File(picturesDir, fileName)).use { out ->
                scaled.compress(Bitmap.CompressFormat.JPEG, 86, out)
            }

            if (scaled !== decoded) scaled.recycle()
            if (cropped !== decoded && cropped !== scaled) cropped.recycle()
            decoded.recycle()

            fileName
        } catch (_: Throwable) {
            null
        }
    }
}
