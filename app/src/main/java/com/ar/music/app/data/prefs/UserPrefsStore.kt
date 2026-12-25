package com.ar.music.app.data.prefs

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.ar.music.app.data.LibrarySnapshot
import com.ar.music.app.data.PlaybackSnapshot
import com.ar.music.app.data.Settings
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.serialization.decodeFromString
import kotlinx.serialization.json.Json
import javax.inject.Inject
import javax.inject.Singleton

internal val Context.arDataStore: DataStore<Preferences> by preferencesDataStore(name = "ar_music_prefs")

@Singleton
class UserPrefsStore @Inject constructor(
    private val dataStore: DataStore<Preferences>,
    private val json: Json,
) {
    private val settingsKey = stringPreferencesKey("settings_json")
    private val libraryKey = stringPreferencesKey("library_json")
    private val playbackKey = stringPreferencesKey("playback_json")
    private val activeProfileKey = stringPreferencesKey("active_profile_id")

    val settings: Flow<Settings> = dataStore.data.map { prefs ->
        decode<Settings>(prefs[settingsKey]) ?: Settings()
    }

    val library: Flow<LibrarySnapshot> = dataStore.data.map { prefs ->
        decode<LibrarySnapshot>(prefs[libraryKey]) ?: LibrarySnapshot()
    }

    val playback: Flow<PlaybackSnapshot> = dataStore.data.map { prefs ->
        decode<PlaybackSnapshot>(prefs[playbackKey]) ?: PlaybackSnapshot()
    }

    val activeProfileId: Flow<String?> = dataStore.data.map { prefs ->
        prefs[activeProfileKey]
    }

    private inline fun <reified T> decode(raw: String?): T? {
        if (raw.isNullOrBlank()) return null
        return try {
            json.decodeFromString<T>(raw)
        } catch (_: Throwable) {
            null
        }
    }

    suspend fun saveSettings(value: Settings) {
        dataStore.edit { prefs ->
            prefs[settingsKey] = json.encodeToString(Settings.serializer(), value)
        }
    }

    suspend fun updateSettings(transform: (Settings) -> Settings) {
        dataStore.edit { prefs ->
            val current = decode<Settings>(prefs[settingsKey]) ?: Settings()
            val next = transform(current)
            prefs[settingsKey] = json.encodeToString(Settings.serializer(), next)
        }
    }

    suspend fun saveLibrary(value: LibrarySnapshot) {
        dataStore.edit { prefs ->
            prefs[libraryKey] = json.encodeToString(LibrarySnapshot.serializer(), value)
        }
    }

    suspend fun updateLibrary(transform: (LibrarySnapshot) -> LibrarySnapshot) {
        dataStore.edit { prefs ->
            val current = decode<LibrarySnapshot>(prefs[libraryKey]) ?: LibrarySnapshot()
            val next = transform(current)
            prefs[libraryKey] = json.encodeToString(LibrarySnapshot.serializer(), next)
        }
    }

    suspend fun savePlayback(value: PlaybackSnapshot) {
        dataStore.edit { prefs ->
            prefs[playbackKey] = json.encodeToString(PlaybackSnapshot.serializer(), value)
        }
    }

    suspend fun saveActiveProfileId(id: String?) {
        dataStore.edit { prefs ->
            if (id.isNullOrBlank()) {
                prefs.remove(activeProfileKey)
            } else {
                prefs[activeProfileKey] = id
            }
        }
    }
}
