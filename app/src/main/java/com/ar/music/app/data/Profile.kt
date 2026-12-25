package com.ar.music.app.data

import java.util.Locale

const val PROFILE_ARTIST_MAX_LEN = 30
const val PROFILE_BIO_MAX = 160
const val PROFILE_LOCATION_MAX = 40
const val PROFILE_MAX_ARTISTS = 8
const val PROFILE_MAX_GENRES = 6

data class UserProfile(
    val id: String,
    val username: String,
    val displayName: String,
    val bio: String = "",
    val location: String = "",
    val avatarFile: String? = null,
    val themeKey: String = "ember",
    val genres: List<String> = emptyList(),
    val favoriteArtists: List<String> = emptyList(),
    val isPrivate: Boolean = false,
    val showListeningHistory: Boolean = true,
    val showRecentlyPlayed: Boolean = true,
    val showProfilePicture: Boolean = true,
    val createdAt: Long = 0L,
    val updatedAt: Long = 0L,
)

data class ProfileDraft(
    val id: String? = null,
    val username: String = "",
    val displayName: String = "",
    val bio: String = "",
    val location: String = "",
    val existingAvatarFile: String? = null,
    val pendingAvatarFile: String? = null,
    val removeAvatar: Boolean = false,
    val themeKey: String = "ember",
    val genres: List<String> = emptyList(),
    val favoriteArtists: List<String> = emptyList(),
    val isPrivate: Boolean = false,
    val showListeningHistory: Boolean = true,
    val showRecentlyPlayed: Boolean = true,
    val showProfilePicture: Boolean = true,
)

data class ProfileSaveResult(
    val ok: Boolean,
    val profile: UserProfile? = null,
    val error: String? = null,
)

data class ProfileTheme(
    val key: String,
    val label: String,
    val c1: Long,
    val c2: Long,
    val c3: Long,
)

val PROFILE_THEMES: List<ProfileTheme> = listOf(
    ProfileTheme("ember", "Ember", 4292896059L, 4289019676L, 4284162611L),
    ProfileTheme("aurora", "Aurora", 4281240459L, 4282080169L, 4280954212L),
    ProfileTheme("dusk", "Dusk", 4287257845L, 4283117187L, 4280949581L),
    ProfileTheme("rose", "Rose", 4292433274L, 4288294743L, 4283046451L),
    ProfileTheme("forest", "Forest", 4282289754L, 4280246085L, 4279515697L),
    ProfileTheme("gold", "Gold", 4292257867L, 4288309790L, 4283053075L),
    ProfileTheme("mono", "Mono", 4285229936L, 4281216563L, 4279505942L),
)

val PROFILE_GENRES: List<String> = listOf(
    "Pop",
    "Hip-Hop",
    "R&B",
    "Rock",
    "Indie",
    "Electronic",
    "Bollywood",
    "Punjabi",
    "Jazz",
    "Classical",
    "Lo-fi",
    "Metal",
    "Folk",
    "Ambient",
    "Soul",
    "Country",
)

fun consentLine(): String =
    "Profiles are stored only on this device. They are not uploaded and cannot be seen by other AR MUSIC users."

fun normalizeUsername(raw: String): String = raw.trim().lowercase(Locale.ROOT)

fun profileInitials(displayName: String, username: String): String {
    val name = displayName.trim().ifEmpty { username.trim() }
    val words = name.split(Regex("\\s+")).filter { it.isNotBlank() }
    if (words.size >= 2) {
        return (words[0].take(1) + words[1].take(1)).uppercase(Locale.ROOT)
    }
    if (name.length >= 2) {
        return name.take(2).uppercase(Locale.ROOT)
    }
    if (name.isEmpty()) {
        return "AR"
    }
    return name.take(1).uppercase(Locale.ROOT)
}

fun profileTheme(key: String): ProfileTheme =
    PROFILE_THEMES.firstOrNull { it.key == key } ?: PROFILE_THEMES.first()

fun validateDisplayName(raw: String): String? {
    val name = raw.trim()
    return when {
        name.isEmpty() -> "Add a display name."
        name.length > 40 -> "Display names can be at most 40 characters."
        else -> null
    }
}

fun validateUsername(raw: String): String? {
    val username = normalizeUsername(raw)
    if (username.isEmpty()) return "Choose a username."
    if (username.length < 3) return "Usernames need at least 3 characters."
    if (username.length > 20) return "Usernames can be at most 20 characters."
    if (!username[0].isLetterOrDigit()) return "Start with a letter or number."
    for (ch in username) {
        if ((!ch.isLetterOrDigit() || ch.code >= 128) && ch != '_' && ch != '.') {
            return "Use only a–z, 0–9, dots and underscores."
        }
    }
    if (username.endsWith(".") || username.contains("..")) {
        return "Dots cannot be consecutive or at the end."
    }
    return null
}
