package com.ar.music.app

import android.content.ComponentName
import android.content.Context
import android.os.Bundle
import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.media3.common.C
import androidx.media3.common.MediaItem
import androidx.media3.common.MediaMetadata
import androidx.media3.common.PlaybackException
import androidx.media3.common.PlaybackParameters
import androidx.media3.common.Player
import androidx.media3.session.MediaController
import androidx.media3.session.SessionToken
import com.ar.music.app.data.DownloadRecord
import java.util.Date
import java.text.SimpleDateFormat
import kotlinx.serialization.json.Json
import com.ar.music.app.data.LibraryExport
import com.ar.music.app.data.ImportedPayload
import com.ar.music.app.data.ExportQueue
import com.ar.music.app.data.ExportProfile
import com.ar.music.app.data.ExportLibraryLists
import com.ar.music.app.data.LibrarySnapshot
import com.ar.music.app.data.LyricsDoc
import com.ar.music.app.data.PlaybackSnapshot
import com.ar.music.app.data.ProfileDraft
import com.ar.music.app.data.Settings
import com.ar.music.app.data.Track
import com.ar.music.app.data.TasteEngine
import com.ar.music.app.data.UserPlaylist
import com.ar.music.app.data.UserProfile
import com.ar.music.app.data.db.PlaylistDao
import com.ar.music.app.data.db.TrackDao
import com.ar.music.app.data.db.toEntity
import com.ar.music.app.data.db.toModel
import com.ar.music.app.data.db.toTrack
import com.ar.music.app.data.moodLabel
import com.ar.music.app.data.prefs.UserPrefsStore
import com.ar.music.app.data.remote.AppRelease
import com.ar.music.app.data.remote.ArApi
import com.ar.music.app.data.remote.ArApiException
import com.ar.music.app.playback.AudioEffectsManager
import com.ar.music.app.playback.LaunchSound
import com.ar.music.app.playback.OfflineDownloadManager
import com.ar.music.app.playback.PlaybackService
import com.ar.music.app.playback.Station
import com.ar.music.app.ui.HomeFeedUi
import com.ar.music.app.ui.MoodChip
import com.ar.music.app.ui.ShelfUi
import com.google.common.util.concurrent.ListenableFuture
import com.google.common.util.concurrent.MoreExecutors
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File
import java.util.Locale
import javax.inject.Inject
import kotlin.random.Random

/** How many songs are kept waiting after the one playing (AETHER's SuggestAhead). */
private const val SUGGEST_AHEAD = 10

private val MUSIC_LANGUAGE_NAMES_BY_CODE = mapOf("hi" to "Hindi", "pa" to "Punjabi", "en" to "English", "ta" to "Tamil", "te" to "Telugu", "bn" to "Bengali", "mr" to "Marathi", "ml" to "Malayalam", "gu" to "Gujarati", "ur" to "Urdu", "ja" to "Japanese", "ko" to "Korean", "es" to "Spanish")


private fun playbackFailureMessage(error: PlaybackException): String {
    val code = error.errorCodeName.removePrefix("ERROR_CODE_")
    val reason = when {
        code.contains("NETWORK") || code.contains("TIMEOUT") -> "The network connection failed. Check your connection."
        code.contains("HTTP") -> "The streaming service rejected the audio request."
        code.contains("DECODING") || code.contains("PARSING") -> "This audio stream could not be read by the player."
        code.contains("DRM") -> "This stream uses unsupported playback protection."
        else -> "The player stopped unexpectedly."
    }
    return "$reason ($code). Tap Retry, or try another track."
}

data class MainUiState(
    val showLaunch: Boolean = true,
    val showOnboarding: Boolean = false,
    val settings: Settings = Settings(),
    val profile: UserProfile? = null,
    val profiles: List<UserProfile> = emptyList(),
    val currentTrack: Track? = null,
    val queue: List<Track> = emptyList(),
    val queueIndex: Int = -1,
    val bitrateLabel: String = "AR Stream · Studio Audio",
    val isPlaying: Boolean = false,
    val isBuffering: Boolean = false,
    val shuffle: Boolean = false,
    val repeat: String = "off",
    val likedIds: Set<String> = emptySet(),
    val likedTracks: List<Track> = emptyList(),
    val recentTracks: List<Track> = emptyList(),
    val downloadedIds: Set<String> = emptySet(),
    val downloads: List<DownloadRecord> = emptyList(),
    val downloadProgress: Map<String, Float> = emptyMap(),
    val playlists: List<UserPlaylist> = emptyList(),
    val playlistTracks: Map<String, List<Track>> = emptyMap(),
    val positionMs: Long = 0L,
    val durationMs: Long = 0L,
    val lyrics: LyricsDoc? = null,
    val isLoadingLyrics: Boolean = false,
    val playbackError: String? = null,
    val homeFeed: HomeFeedUi = HomeFeedUi(isLoading = true),
    val selectedMood: String? = null,
    val searchQuery: String = "",
    val searchHeading: String? = null,
    val recentSearches: List<String> = emptyList(),
    val searchResults: List<Track> = emptyList(),
    val isSearching: Boolean = false,
    val toast: String? = null,
    val localTracks: List<Track> = emptyList(),
    val localAudioGranted: Boolean = false,
    val accountSignedIn: Boolean = false,
)

@HiltViewModel
class MainViewModel @Inject constructor(
    @ApplicationContext private val app: Context,
    private val prefs: UserPrefsStore,
    private val api: ArApi,
    private val profileRepo: com.ar.music.app.data.ProfileRepository,
    private val trackDao: TrackDao,
    private val playlistDao: PlaylistDao,
    private val downloadManager: OfflineDownloadManager,
    private val effects: AudioEffectsManager,
) : ViewModel() {

    private val _state = MutableStateFlow(MainUiState())
    val state: StateFlow<MainUiState> = _state.asStateFlow()

    val audioWaveform: StateFlow<FloatArray> = effects.waveform

    private val _sleepTimerMinutesLeft = MutableStateFlow<Int?>(null)
    val sleepTimerMinutesLeft: StateFlow<Int?> = _sleepTimerMinutesLeft.asStateFlow()
    private var sleepTimerJob: Job? = null

    private var librarySnapshot = LibrarySnapshot()
    private var playbackSnapshot = PlaybackSnapshot()
    private val trackCache = LinkedHashMap<String, Track>()
    private var libraryLoaded = false
    private var playbackLoaded = false
    private var playbackRestored = false
    private var activeProfileId: String? = null
    private var profilesList: List<UserProfile> = emptyList()

    private var homeJob: Job? = null
    private var searchJob: Job? = null
    private var lyricsJob: Job? = null
    private var toastJob: Job? = null

    // The queue's own asking (AETHER's AutoPlay): one radio lookup per song, as it begins.
    private var suggestJob: Job? = null
    private var suggestedAfterId: String? = null

    // A song counts as played past 30 s, or half of it if shorter (AETHER's rule).
    private var countedTrackId: String? = null

    private var controllerFuture: ListenableFuture<MediaController>? = null
    private var controller: MediaController? = null
    private var pendingStart: Pair<List<Track>, Int>? = null

    private val playerListener = object : Player.Listener {
        override fun onIsPlayingChanged(isPlaying: Boolean) {
            _state.update { it.copy(isPlaying = isPlaying) }
            if (!isPlaying) {
                suggestJob?.cancel()
            } else {
                topUpQueue()
            }
        }

        override fun onPlaybackStateChanged(playbackState: Int) {
            _state.update {
                it.copy(
                    isBuffering = playbackState == Player.STATE_BUFFERING,
                    isPlaying = if (playbackState == Player.STATE_ENDED) false else it.isPlaying,
                )
            }
        }

        override fun onMediaItemTransition(mediaItem: MediaItem?, reason: Int) {
            syncFromController()
        }

        override fun onPlayerError(error: PlaybackException) {
            _state.update {
                it.copy(
                    isPlaying = false,
                    isBuffering = false,
                    playbackError = playbackFailureMessage(error),
                )
            }
        }
    }

    init {
        connectController()
        observeDatabase()
        observeDownloads()
        loadInitialState()
        startTicker()
        loadLocalSongs()
        _state.update { it.copy(accountSignedIn = api.accountSignedIn()) }
    }

    // ---------------------------------------------------------------------------------------
    // Wiring
    // ---------------------------------------------------------------------------------------

    private fun connectController() {
        try {
            val token = SessionToken(app, ComponentName(app, PlaybackService::class.java))
            val future = MediaController.Builder(app, token).buildAsync()
            controllerFuture = future
            future.addListener({
                try {
                    val c = future.get()
                    controller = c
                    c.addListener(playerListener)
                    applySettingsToController(_state.value.settings)
                    pendingStart?.let { (tracks, index) ->
                        pendingStart = null
                        if (tracks.isNotEmpty()) startQueue(tracks, index)
                    }
                } catch (_: Throwable) {
                    controller = null
                }
            }, MoreExecutors.directExecutor())
        } catch (_: Throwable) {
            controller = null
        }
    }

    private fun observeDatabase() {
        viewModelScope.launch {
            trackDao.observeAll().collect { entities ->
                val map = LinkedHashMap<String, Track>()
                entities.forEach { entity -> map[entity.id] = entity.toTrack() }
                trackCache.clear()
                trackCache.putAll(map)
                if (!libraryLoaded) libraryLoaded = true
                applyLibraryToState()
                tryRestorePlayback()
            }
        }
        viewModelScope.launch {
            playlistDao.observeAll().collect { entities ->
                val playlists = entities.map { it.toModel() }
                _state.update {
                    it.copy(
                        playlists = playlists,
                        playlistTracks = playlists.associate { pl ->
                            pl.id to pl.trackIds.mapNotNull { id -> trackCache[id] }
                        },
                    )
                }
            }
        }
        viewModelScope.launch {
            profileRepo.profiles.collect { list ->
                profilesList = list
                syncActiveProfile()
            }
        }
    }

    private fun observeDownloads() {
        viewModelScope.launch {
            downloadManager.downloads.collect { list -> _state.update { it.copy(downloads = list) } }
        }
        viewModelScope.launch {
            downloadManager.downloadedIds.collect { ids -> _state.update { it.copy(downloadedIds = ids) } }
        }
        viewModelScope.launch {
            downloadManager.progress.collect { progress -> _state.update { it.copy(downloadProgress = progress) } }
        }
    }

    private fun loadInitialState() {
        viewModelScope.launch {
            val settings = prefs.settings.first()
            _state.update { it.copy(settings = settings, showOnboarding = !settings.onboardingCompleted) }
            applySettingsToController(settings)
            if (!settings.launchAnimation) {
                _state.update { it.copy(showLaunch = false) }
            } else if (settings.launchSound && !settings.muted) {
                LaunchSound.play(app, 1f)
            }
        }
        viewModelScope.launch {
            librarySnapshot = prefs.library.first()
            libraryLoaded = true
            applyLibraryToState()
            tryRestorePlayback()
        }
        viewModelScope.launch {
            playbackSnapshot = prefs.playback.first()
            playbackLoaded = true
            tryRestorePlayback()
        }
        viewModelScope.launch {
            activeProfileId = prefs.activeProfileId.first()
            syncActiveProfile()
        }
        loadHome()
    }

    private fun startTicker() {
        viewModelScope.launch {
            while (isActive) {
                val c = controller
                if (c != null && c.isPlaying) {
                    val trackDuration = _state.value.currentTrack?.durationSec?.times(1000L) ?: 0L
                    val duration = c.duration.takeIf { it > 0L && it != C.TIME_UNSET } ?: trackDuration
                    val position = c.currentPosition.coerceAtLeast(0L)
                    _state.update {
                        it.copy(
                            positionMs = position,
                            durationMs = duration.takeIf { d -> d > 0L } ?: it.durationMs,
                        )
                    }
                    // Counted as played past its first moments: 30 s, or half of it if shorter.
                    val current = _state.value.currentTrack
                    if (current != null && countedTrackId != current.id && duration > 0L) {
                        val threshold = minOf(30_000L, duration / 2L)
                        if (position >= threshold) {
                            countedTrackId = current.id
                            markPlayed(current)
                        }
                    }
                }
                delay(if (c != null && c.isPlaying) 500L else 1200L)
            }
        }
    }

    // ---------------------------------------------------------------------------------------
    // State helpers
    // ---------------------------------------------------------------------------------------

    private fun toast(message: String) {
        _state.update { it.copy(toast = message) }
        toastJob?.cancel()
        toastJob = viewModelScope.launch {
            delay(2200)
            _state.update { if (it.toast == message) it.copy(toast = null) else it }
        }
    }

    fun clearToast() {
        toastJob?.cancel()
        _state.update { it.copy(toast = null) }
    }

    fun finishLaunch() {
        _state.update { it.copy(showLaunch = false, showOnboarding = !it.settings.onboardingCompleted) }
    }

    fun completeOnboarding(interfaceLanguage: String, musicLanguage: String) {
        val next = _state.value.settings.copy(
            interfaceLanguage = interfaceLanguage,
            preferredMusicLanguage = musicLanguage,
            onboardingCompleted = true,
        )
        updateSettings(next)
        _state.update { it.copy(showOnboarding = false) }
        toast("Your listening space is ready")
    }

    private fun cacheTrack(track: Track) {
        trackCache[track.id] = track
        viewModelScope.launch(Dispatchers.IO) {
            try {
                trackDao.upsert(track.toEntity())
            } catch (_: Throwable) {
            }
        }
    }

    private fun applyLibraryToState() {
        _state.update { st ->
            st.copy(
                likedIds = librarySnapshot.likedTrackIds.toSet(),
                likedTracks = librarySnapshot.likedTrackIds.mapNotNull { trackCache[it] },
                recentTracks = librarySnapshot.recentlyPlayedIds.mapNotNull { trackCache[it] },
                recentSearches = librarySnapshot.recentSearches,
            )
        }
    }

    private fun persistLibrary() {
        val snapshot = librarySnapshot
        viewModelScope.launch {
            try {
                prefs.saveLibrary(snapshot)
            } catch (_: Throwable) {
            }
        }
    }

    private fun persistPlayback() {
        val s = _state.value
        val snapshot = PlaybackSnapshot(
            queue = s.queue.map { it.id },
            queueIndex = s.queueIndex.coerceAtLeast(0),
            currentTrackId = s.currentTrack?.id.orEmpty(),
            shuffle = s.shuffle,
            repeat = s.repeat,
            radioActive = s.selectedMood != null,
            radioMood = s.selectedMood ?: "normal",
        )
        viewModelScope.launch {
            try {
                prefs.savePlayback(snapshot)
            } catch (_: Throwable) {
            }
        }
    }

    private fun tryRestorePlayback() {
        if (playbackRestored || !playbackLoaded || !libraryLoaded) return
        playbackRestored = true
        val snapshot = playbackSnapshot
        if (snapshot.queue.isEmpty()) {
            if (snapshot.shuffle) _state.update { it.copy(shuffle = true) }
            if (snapshot.repeat in listOf("off", "all", "one")) {
                _state.update { it.copy(repeat = snapshot.repeat) }
            }
            return
        }
        val queue = snapshot.queue.mapNotNull { trackCache[it] }
        if (queue.isEmpty()) return
        val targetId = snapshot.currentTrackId
        val index = queue.indexOfFirst { it.id == targetId }.let { idx ->
            when {
                idx >= 0 -> idx
                snapshot.queueIndex in queue.indices -> snapshot.queueIndex
                else -> 0
            }
        }
        val current = queue[index]
        _state.update {
            it.copy(
                queue = queue,
                queueIndex = index,
                currentTrack = current,
                durationMs = current.durationSec * 1000L,
                shuffle = snapshot.shuffle,
                repeat = snapshot.repeat.takeIf { r -> r in listOf("off", "all", "one") } ?: "off",
            )
        }
    }

    private fun syncActiveProfile() {
        val chosen = profilesList.firstOrNull { it.id == activeProfileId } ?: profilesList.firstOrNull()
        _state.update { it.copy(profile = chosen, profiles = profilesList) }
    }

    private fun refreshPlaylistTracksInState() {
        _state.update { st ->
            st.copy(
                playlistTracks = st.playlists.associate { pl ->
                    pl.id to pl.trackIds.mapNotNull { id -> trackCache[id] }
                },
            )
        }
    }

    // ---------------------------------------------------------------------------------------
    // Settings & playback configuration
    // ---------------------------------------------------------------------------------------

    fun updateSettings(next: Settings) {
        val languageChanged = _state.value.settings.preferredMusicLanguage != next.preferredMusicLanguage
        _state.update { it.copy(settings = next) }
        viewModelScope.launch {
            try {
                prefs.saveSettings(next)
            } catch (_: Throwable) {
            }
        }
        applySettingsToController(next)
        if (languageChanged) loadHome(force = true)
    }

    fun resetSettings() {
        val current = _state.value.settings
        updateSettings(
            Settings().copy(
                interfaceLanguage = current.interfaceLanguage,
                preferredMusicLanguage = current.preferredMusicLanguage,
                onboardingCompleted = current.onboardingCompleted,
                updateChannel = current.updateChannel,
            )
        )
        toast("Settings restored to defaults")
    }

    fun toggleTheme() {
        val next = when (_state.value.settings.theme) {
            "dark" -> "titanium"
            "titanium" -> "light"
            else -> "dark"
        }
        updateSettings(_state.value.settings.copy(theme = next))
    }

    private fun applySettingsToController(settings: Settings) {
        val c = controller
        if (c != null) {
            try {
                // Volume (with ReplayGain leveling and the crossfade ramp) lives in the service;
                // the controller only sends the settings over. Speed and pitch go together.
                val args = PlaybackService.setAudioArgs(
                    volume = if (settings.muted) 0f else settings.volume,
                    replayGain = settings.replayGain,
                    crossfadeMs = settings.crossfade * 1000,
                    skipSilence = settings.skipSilence,
                )
                c.sendCustomCommand(
                    PlaybackService.setAudioCommand(
                        volume = if (settings.muted) 0f else settings.volume,
                        replayGain = settings.replayGain,
                        crossfadeMs = settings.crossfade * 1000,
                        skipSilence = settings.skipSilence,
                    ),
                    args,
                )
                c.playbackParameters = PlaybackParameters(
                    settings.playbackSpeed.coerceAtLeast(0.25f),
                    settings.pitch.coerceIn(0.5f, 1.5f),
                )
                c.repeatMode = repeatModeFor(_state.value.repeat)
                c.shuffleModeEnabled = _state.value.shuffle
            } catch (_: Throwable) {
            }
        }
        try {
            effects.applyEqualizer(settings.equalizerEnabled, settings.equalizer)
            effects.applyBassBoost(settings.bassBoostEnabled, settings.bassBoostStrength)
            effects.setVisualizerWanted(settings.visualizer && !settings.reducedMotion)
        } catch (_: Throwable) {
        }
    }

    private fun repeatModeFor(repeat: String): Int = when (repeat) {
        "all" -> Player.REPEAT_MODE_ALL
        "one" -> Player.REPEAT_MODE_ONE
        else -> Player.REPEAT_MODE_OFF
    }

    // ---------------------------------------------------------------------------------------
    // Home feed
    // ---------------------------------------------------------------------------------------

    fun loadHome(force: Boolean = false) {
        if (homeJob?.isActive == true && !force) return
        if (force) homeJob?.cancel()
        _state.update { it.copy(homeFeed = it.homeFeed.copy(isLoading = true, error = null)) }
        homeJob = viewModelScope.launch {
            val mood = _state.value.selectedMood ?: "normal"
            val topArtists = (_state.value.likedTracks + _state.value.recentTracks)
                .map { it.primaryArtist }
                .filter { it.isNotBlank() && !it.equals("Unknown artist", ignoreCase = true) }
                .distinct()
                .take(6)
            try {
                val result = coroutineScope {
                    val trendingDeferred = async { api.trending(limit = 15) }
                    val recommendationsDeferred = async {
                        api.recommendations(
                            moods = listOf(mood),
                            artists = topArtists,
                            exclude = emptyList(),
                            limit = 16,
                        )
                    }
                    val latestDeferred = async { api.latest(limit = 12) }
                    val preferredCode = _state.value.settings.preferredMusicLanguage
                    val preferredName = MUSIC_LANGUAGE_NAMES_BY_CODE[preferredCode]
                    val languageMixDeferred = async {
                        if (preferredName.isNullOrBlank() || preferredCode == "all") emptyList()
                        else try {
                            api.search("$preferredName songs", 18)
                        } catch (e: CancellationException) {
                            throw e
                        } catch (_: Throwable) {
                            emptyList()
                        }
                    }
                    val trendingPair = trendingDeferred.await()
                    val recommendations = recommendationsDeferred.await()
                    val latest = latestDeferred.await()
                    val languageMix = languageMixDeferred.await()
                    Triple(trendingPair, recommendations, latest to languageMix)
                }
                val (trendingPair, recommendations, latestAndLanguageMix) = result
                val (latest, languageMix) = latestAndLanguageMix
                val preferred = _state.value.settings.preferredMusicLanguage
                val trendingTracks = filterPreferredLanguage(trendingPair.first, preferred)
                val chartTitle = trendingPair.second
                val seen = HashSet<String>()
                val languageRecommendations = filterPreferredLanguage(languageMix + recommendations, preferred)
                val dedupedRecommendations = languageRecommendations.filter { seen.add(it.id) }.take(24)
                val languageLatest = filterPreferredLanguage(latest, preferred)
                val shelves = buildList {
                    if (dedupedRecommendations.isNotEmpty()) {
                        add(
                            ShelfUi(
                                title = "Made for you",
                                subtitle = "picked for ${moodLabel(mood).lowercase(Locale.ROOT)} listening",
                                tracks = dedupedRecommendations,
                            )
                        )
                    }
                    if (languageLatest.isNotEmpty()) {
                        add(
                            ShelfUi(
                                title = "Fresh this week",
                                subtitle = "new releases · ${chartTitle.lowercase(Locale.ROOT)}",
                                tracks = languageLatest,
                            )
                        )
                    }
                }
                val trending = if (dedupedRecommendations.isEmpty()) trendingTracks else trendingTracks
                _state.update { st ->
                    st.copy(
                        homeFeed = HomeFeedUi(
                            featured = dedupedRecommendations.firstOrNull() ?: trending.firstOrNull() ?: languageLatest.firstOrNull(),
                            shelves = shelves,
                            trending = trending,
                            latest = languageLatest,
                            moods = emptyList(),
                            isLoading = false,
                            error = null,
                        )
                    )
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _state.update {
                    it.copy(
                        homeFeed = it.homeFeed.copy(
                            isLoading = false,
                            error = e.message ?: "Could not load fresh music right now. Try again shortly.",
                        )
                    )
                }
            }
        }
    }

    private fun filterPreferredLanguage(tracks: List<Track>, language: String): List<Track> {
        if (language == "all" || tracks.isEmpty()) return tracks
        val script = when (language) {
            "hi" -> Regex("[\u0900-\u097F]")
            "pa" -> Regex("[\u0A00-\u0A7F]")
            "bn" -> Regex("[\u0980-\u09FF]")
            "ta" -> Regex("[\u0B80-\u0BFF]")
            "te" -> Regex("[\u0C00-\u0C7F]")
            "ml" -> Regex("[\u0D00-\u0D7F]")
            "gu" -> Regex("[\u0A80-\u0AFF]")
            "mr" -> Regex("[\u0900-\u097F]")
            "ur" -> Regex("[\u0600-\u06FF]")
            "ja" -> Regex("[\u3040-\u30FF\u4E00-\u9FFF]")
            "ko" -> Regex("[\uAC00-\uD7AF]")
            "zh" -> Regex("[\u4E00-\u9FFF]")
            else -> null
        }
        // Latin-script catalogs cannot be reliably language-classified from metadata alone.
        // Keep all tracks rather than hiding valid transliterated songs.
        return if (script == null) tracks else tracks.filter { script.containsMatchIn("${it.title} ${it.artistLineDisplay}") }
            .ifEmpty { tracks }
    }

    fun selectMood(mood: String) {
        val current = _state.value.selectedMood
        val next = if (current == mood) null else mood
        _state.update { it.copy(selectedMood = next) }
        loadHome()
    }

    fun startMoodRadio(mood: String) {
        viewModelScope.launch {
            try {
                val s = _state.value
                val preferred = s.settings.preferredMusicLanguage
                val languageName = MUSIC_LANGUAGE_NAMES_BY_CODE[preferred]
                val familiarArtists = (s.likedTracks + s.recentTracks)
                    .map { it.primaryArtist }
                    .filter { it.isNotBlank() && !it.equals("Unknown artist", ignoreCase = true) }
                    .distinct()
                    .take(5)
                val fetched = api.radio(mood = mood, limit = 24, exclude = emptyList())
                val personalized = try {
                    api.recommendations(
                        moods = listOf(mood),
                        artists = familiarArtists,
                        exclude = emptyList(),
                        limit = 18
                    )
                } catch (e: CancellationException) {
                    throw e
                } catch (_: Throwable) {
                    emptyList()
                }
                val languageMix = if (languageName.isNullOrBlank() || preferred == "all") emptyList()
                    else try {
                        api.search("$languageName ${moodLabel(mood)} songs", 18)
                    } catch (e: CancellationException) {
                        throw e
                    } catch (_: Throwable) {
                        emptyList()
                    }
                val merged = (languageMix + personalized + fetched)
                    .distinctBy { it.id }
                val tracks = filterPreferredLanguage(merged, preferred).shuffled().take(18)
                if (tracks.isEmpty()) {
                    toast("No songs found for ${moodLabel(mood)} right now.")
                    return@launch
                }
                startQueue(tracks, 0)
                toast("Your ${moodLabel(mood)} mix is ready")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                toast(e.message ?: "Could not start mood radio right now.")
            }
        }
    }

    // ---------------------------------------------------------------------------------------
    // Search
    // ---------------------------------------------------------------------------------------

    fun setSearchQuery(query: String) {
        _state.update { it.copy(searchQuery = query, searchHeading = null) }
    }

    fun runSearch(rawQuery: String, heading: String?) {
        val q = rawQuery.trim()
        searchJob?.cancel()
        _state.update {
            it.copy(
                searchQuery = q,
                searchHeading = heading,
                isSearching = q.isNotEmpty(),
                searchResults = if (q.isEmpty()) emptyList() else it.searchResults,
            )
        }
        if (q.isEmpty()) return
        val updatedRecent = (listOf(q) + librarySnapshot.recentSearches.filterNot { it.equals(q, ignoreCase = true) }).take(8)
        librarySnapshot = librarySnapshot.copy(recentSearches = updatedRecent)
        applyLibraryToState()
        persistLibrary()
        searchJob = viewModelScope.launch {
            try {
                val rawResults = api.search(q, 30)
                val profile = TasteEngine.buildProfile(_state.value.recentTracks, _state.value.likedTracks)
                val results = TasteEngine.rankSearchResults(rawResults, profile)
                _state.update { it.copy(searchResults = results, isSearching = false) }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _state.update { it.copy(searchResults = emptyList(), isSearching = false) }
                toast(e.message ?: "Search is unavailable right now. Try again shortly.")
            }
        }
    }

    fun clearSearch() {
        searchJob?.cancel()
        _state.update {
            it.copy(searchQuery = "", searchHeading = null, searchResults = emptyList(), isSearching = false)
        }
    }

    fun clearRecentSearches() {
        librarySnapshot = librarySnapshot.copy(recentSearches = emptyList())
        applyLibraryToState()
        persistLibrary()
    }

    // ---------------------------------------------------------------------------------------
    // Library: likes, queue, downloads
    // ---------------------------------------------------------------------------------------

    fun toggleLike(track: Track) {
        cacheTrack(track)
        val wasLiked = track.id in librarySnapshot.likedTrackIds
        val nextIds = if (wasLiked) {
            librarySnapshot.likedTrackIds.filterNot { it == track.id }
        } else {
            listOf(track.id) + librarySnapshot.likedTrackIds.filterNot { it == track.id }
        }
        librarySnapshot = librarySnapshot.copy(likedTrackIds = nextIds)
        applyLibraryToState()
        persistLibrary()
        toast(if (wasLiked) "Removed from Liked Songs" else "Added to Liked Songs")
        if (api.accountSignedIn()) {
            viewModelScope.launch {
                runCatching { api.setLiked(track, !wasLiked) }
            }
        }
    }

    /** Re-reads whether a YouTube Music session is held (after the sign-in page returns). */
    fun refreshAccountState() {
        val signedIn = api.accountSignedIn()
        _state.update { it.copy(accountSignedIn = signedIn) }
        if (signedIn) syncLikedFromAccount()
    }

    fun signOut() {
        api.signOut()
        _state.update { it.copy(accountSignedIn = false) }
        toast("Signed out of YouTube Music")
    }

    /** Merges the account's liked songs into Liked Songs (account order first). */
    fun syncLikedFromAccount() {
        viewModelScope.launch {
            val imported = api.importLikedSongs()
            if (imported.isEmpty()) {
                toast("No liked songs found in your account — sign-in may have expired.")
                return@launch
            }
            imported.forEach { cacheTrack(it) }
            val importedIds = imported.map { it.id }
            val merged = importedIds + librarySnapshot.likedTrackIds.filterNot { it in importedIds }
            librarySnapshot = librarySnapshot.copy(likedTrackIds = merged)
            applyLibraryToState()
            persistLibrary()
            toast("Synced ${imported.size} liked songs from your account")
        }
    }

    fun addToQueue(track: Track) {
        cacheTrack(track)
        val s = _state.value
        if (s.currentTrack == null) {
            startQueue(listOf(track), 0)
            return
        }
        val existingIndex = s.queue.indexOfFirst { it.id == track.id }
        val nextQueue = if (existingIndex >= 0) s.queue else s.queue + track
        _state.update { it.copy(queue = nextQueue) }
        if (existingIndex < 0) {
            controller?.addMediaItem(buildMediaItem(track))
        }
        persistPlayback()
        toast("Added \"${track.title}\" to queue")
    }

    fun playTrack(track: Track, list: List<Track> = emptyList()) {
        val s = _state.value
        val source = list.ifEmpty { listOf(track) }
        val preferred = s.settings.preferredMusicLanguage
        val languageQueue = filterPreferredLanguage(source, preferred)
        val queueSource = if (languageQueue.any { it.id == track.id }) languageQueue else source
        var queue = if (queueSource.any { it.id == track.id }) queueSource else listOf(track) + queueSource

        // Guarantee Up Next is never empty when playing a single song or short search result
        if (queue.size <= 1) {
            val fallbackPool = (
                s.searchResults +
                s.homeFeed.trending +
                s.homeFeed.latest +
                s.homeFeed.shelves.flatMap { it.tracks } +
                s.recentTracks
            ).filter { it.id != track.id }.distinctBy { it.id }
            if (fallbackPool.isNotEmpty()) {
                queue = queue + fallbackPool.take(24)
            }
        }
        val index = queue.indexOfFirst { it.id == track.id }.coerceAtLeast(0)
        startQueue(queue, index)
    }

    fun selectQueueTrack(track: Track) {
        val s = _state.value
        val index = s.queue.indexOfFirst { it.id == track.id }
        val c = controller
        if (index >= 0 && c != null) {
            c.seekTo(index, 0L)
            c.play()
            syncFromController()
        } else if (index >= 0) {
            startQueue(s.queue, index)
        }
    }

    /** Plays one song and what the catalogue says is like it, whatever list it came from. */
    fun playRadio(track: Track) {
        startQueue(listOf(track.copy(playPlaylistId = null, playParams = null)), 0)
    }

    /** Plays [track] next: inserted right after the song playing (AETHER's PlaybackConnection.playNext). */
    fun playNextTrack(track: Track) {
        cacheTrack(track)
        val s = _state.value
        if (s.currentTrack == null || s.queue.isEmpty()) {
            startQueue(listOf(track), 0)
            return
        }
        val currentIndex = s.queueIndex.coerceIn(s.queue.indices)
        val without = s.queue.filterIndexed { index, t -> !(index != currentIndex && t.id == track.id) }
        val existingAt = s.queue.indexOfFirst { it.id == track.id }
        val insertAt = (currentIndex + 1).coerceIn(0, without.size)
        val nextQueue = without.toMutableList().apply { add(insertAt, track) }
        _state.update { it.copy(queue = nextQueue) }
        val c = controller
        if (c != null) {
            if (existingAt >= 0 && existingAt != currentIndex) {
                c.removeMediaItem(existingAt)
            }
            c.addMediaItem(insertAt, buildMediaItem(track))
        }
        persistPlayback()
        toast("Will play next: \"${track.title}\"")
    }

    /** Moves the queue's [from] song to [to] (AETHER's queue sheet move). */
    fun moveQueueItem(from: Int, to: Int) {
        val s = _state.value
        if (from !in s.queue.indices || to !in s.queue.indices || from == to) return
        val mutable = s.queue.toMutableList()
        val moved = mutable.removeAt(from)
        mutable.add(to, moved)
        val current = s.queueIndex
        val nextIndex = when {
            from == current -> to
            from < current && to >= current -> current - 1
            from > current && to <= current -> current + 1
            else -> current
        }
        _state.update { it.copy(queue = mutable, queueIndex = nextIndex) }
        controller?.moveMediaItem(from, to)
        persistPlayback()
    }

    /** Takes the queue's [index] song out (never the one playing). */
    fun removeQueueItem(index: Int) {
        val s = _state.value
        if (index !in s.queue.indices || index == s.queueIndex) return
        val nextQueue = s.queue.filterIndexed { i, _ -> i != index }
        val nextIndex = if (index < s.queueIndex) s.queueIndex - 1 else s.queueIndex
        _state.update { it.copy(queue = nextQueue, queueIndex = nextIndex) }
        controller?.removeMediaItem(index)
        persistPlayback()
    }

    /** Clears everything waiting after the song playing (AETHER's clearUpcoming). */
    fun clearUpcoming() {
        val s = _state.value
        if (s.queue.isEmpty()) return
        val current = s.queueIndex.coerceIn(s.queue.indices)
        if (current + 1 >= s.queue.size) return
        _state.update { it.copy(queue = s.queue.take(current + 1)) }
        controller?.removeMediaItems(current + 1, s.queue.size)
        persistPlayback()
        toast("Upcoming songs cleared")
    }

    // --- What plays on (AETHER's AutoPlay) ---------------------------------------------------

    /**
     * Keeps [SUGGEST_AHEAD] songs waiting after the one playing, asking its catalogue for what
     * follows it whenever fewer are left. Seeded on the song playing now, so what's suggested moves
     * with the music; never a song already queued, nor the same recording as another upload of it,
     * nor more than a few by any one artist ([Station]). Run as each song begins; never while the
     * queue repeats.
     */
    private fun topUpQueue() {
        val s = _state.value
        val c = controller ?: return
        if (!c.isPlaying || c.playbackState == Player.STATE_ENDED || c.playbackState == Player.STATE_IDLE) return
        if (s.repeat != "off" || s.queue.isEmpty()) return
        val current = s.currentTrack ?: return
        if (songsAhead(c) > 1) return
        if (suggestedAfterId == current.id || suggestJob?.isActive == true) return
        suggestedAfterId = current.id
        suggestJob = viewModelScope.launch {
            val profile = TasteEngine.buildProfile(_state.value.recentTracks, _state.value.likedTracks)
            val suggested = try {
                val baseSuggestions = api.suggestionsAfter(current)
                val tasteArtists = TasteEngine.topArtists(profile, limit = 3)
                val tasteMoods = TasteEngine.topMoods(profile, limit = 2)
                val extra = if (profile.isAdapted && (tasteArtists.isNotEmpty() || tasteMoods.isNotEmpty())) {
                    try {
                        api.recommendations(
                            moods = tasteMoods.ifEmpty { listOf(current.mood) },
                            artists = tasteArtists,
                            exclude = emptyList(),
                            limit = 10
                        )
                    } catch (_: Throwable) {
                        emptyList()
                    }
                } else emptyList()
                TasteEngine.adaptCandidates(baseSuggestions + extra, profile)
            } catch (e: CancellationException) {
                throw e
            } catch (_: Throwable) {
                emptyList()
            }
            val now = _state.value
            val ctrl = controller ?: return@launch
            if (!ctrl.isPlaying || ctrl.playbackState == Player.STATE_ENDED || ctrl.playbackState == Player.STATE_IDLE) return@launch
            val at = ctrl.currentMediaItemIndex
            if (at !in now.queue.indices || now.queue[at].id != current.id) return@launch
            if (now.repeat != "off") return@launch
            val room = SUGGEST_AHEAD - songsAhead(ctrl)
            if (room <= 0) return@launch
            val fresh = Station.extend(now.queue, suggested, room, seed = current)
            if (fresh.isEmpty()) return@launch
            fresh.forEach { cacheTrack(it) }
            _state.update { st ->
                if (st.currentTrack?.id == current.id) st.copy(queue = st.queue + fresh) else st
            }
            ctrl.addMediaItems(fresh.map { buildMediaItem(it) })
            persistPlayback()
        }
    }

    /** How many songs follow the one playing, in the order they'll play (shuffled or not). */
    private fun songsAhead(c: MediaController): Int {
        val timeline = c.currentTimeline
        if (timeline.isEmpty) return 0
        var count = 0
        var at = c.currentMediaItemIndex
        while (count < SUGGEST_AHEAD) {
            at = timeline.getNextWindowIndex(at, Player.REPEAT_MODE_OFF, c.shuffleModeEnabled)
            if (at == C.INDEX_UNSET) break
            count++
        }
        return count
    }

    // ---------------------------------------------------------------------------------------
    // On this phone: the device's own audio (MediaStore), played through the same queue/player.
    // ---------------------------------------------------------------------------------------

    fun onLocalPermissionResult(granted: Boolean) {
        _state.update { it.copy(localAudioGranted = granted) }
        if (granted) loadLocalSongs()
    }

    fun loadLocalSongs() {
        viewModelScope.launch(Dispatchers.IO) {
            val tracks = queryLocalAudio()
            _state.update { it.copy(localTracks = tracks, localAudioGranted = tracks.isNotEmpty() || it.localAudioGranted) }
        }
    }

    private fun hasLocalAudioPermission(): Boolean {
        val permission = if (android.os.Build.VERSION.SDK_INT >= 33) {
            android.Manifest.permission.READ_MEDIA_AUDIO
        } else {
            android.Manifest.permission.READ_EXTERNAL_STORAGE
        }
        return androidx.core.content.ContextCompat.checkSelfPermission(app, permission) ==
            android.content.pm.PackageManager.PERMISSION_GRANTED
    }

    private fun queryLocalAudio(): List<Track> {
        if (!hasLocalAudioPermission()) return emptyList()
        val uri = android.provider.MediaStore.Audio.Media.EXTERNAL_CONTENT_URI
        val projection = arrayOf(
            android.provider.MediaStore.Audio.Media._ID,
            android.provider.MediaStore.Audio.Media.TITLE,
            android.provider.MediaStore.Audio.Media.ARTIST,
            android.provider.MediaStore.Audio.Media.ALBUM,
            android.provider.MediaStore.Audio.Media.DURATION,
        )
        val out = ArrayList<Track>()
        try {
            app.contentResolver.query(
                uri,
                projection,
                null,
                null,
                android.provider.MediaStore.Audio.Media.TITLE + " ASC",
            )?.use { cursor ->
                val idIndex = cursor.getColumnIndex(android.provider.MediaStore.Audio.Media._ID)
                val titleIndex = cursor.getColumnIndex(android.provider.MediaStore.Audio.Media.TITLE)
                val artistIndex = cursor.getColumnIndex(android.provider.MediaStore.Audio.Media.ARTIST)
                val albumIndex = cursor.getColumnIndex(android.provider.MediaStore.Audio.Media.ALBUM)
                val durationIndex = cursor.getColumnIndex(android.provider.MediaStore.Audio.Media.DURATION)
                if (idIndex < 0 || titleIndex < 0) return emptyList()
                while (cursor.moveToNext()) {
                    val msId = cursor.getLong(idIndex)
                    if (msId <= 0L) continue
                    val title = cursor.getString(titleIndex)?.trim()?.ifEmpty { null }
                        ?: "Unknown title"
                    val artist = if (artistIndex >= 0) cursor.getString(artistIndex)?.trim() else null
                    val artistLine = artist?.takeIf { it.isNotBlank() && it != "<unknown>" }
                        ?: "Unknown artist"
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

    private fun buildMediaItem(track: Track): MediaItem {
        val uri = when {
            track.id.startsWith("local-") -> {
                downloadManager.offlineUri(track.id)?.toString()
                    ?: android.content.ContentUris.withAppendedId(
                        android.provider.MediaStore.Audio.Media.EXTERNAL_CONTENT_URI,
                        track.id.removePrefix("local-").toLongOrNull() ?: -1L,
                    ).toString()
            }
            else -> downloadManager.offlineUri(track.id)?.toString() ?: api.audioUrl(track)
        }
        val metadata = MediaMetadata.Builder()
            .setTitle(track.title)
            .setArtist(track.artistLineDisplay)
            .setAlbumTitle(track.albumTitle)
            .apply {
                track.artworkUrl?.takeIf { it.isNotBlank() }?.let { setArtworkUri(android.net.Uri.parse(it)) }
            }
            .build()
        return MediaItem.Builder()
            .setMediaId(track.id)
            .setUri(uri)
            .setMediaMetadata(metadata)
            .build()
    }

    private fun startQueue(queue: List<Track>, index: Int) {
        if (queue.isEmpty()) return
        val safeIndex = index.coerceIn(0, queue.lastIndex)
        val track = queue[safeIndex]
        queue.forEach { cacheTrack(it) }
        _state.update {
            it.copy(
                queue = queue,
                queueIndex = safeIndex,
                currentTrack = track,
                positionMs = 0L,
                durationMs = track.durationSec * 1000L,
                playbackError = null,
                isBuffering = true,
                isPlaying = true,
                bitrateLabel = "AR Stream · Studio Audio",
            )
        }
        countedTrackId = null
        persistPlayback()
        loadLyrics(track)
        refreshStreamLabel(track)

        val c = controller
        if (c == null) {
            pendingStart = queue to safeIndex
            connectControllerIfNeeded()
            return
        }
        val items = queue.map { buildMediaItem(it) }
        c.setMediaItems(items, safeIndex, 0L)
        c.prepare()
        c.play()
        applySettingsToController(_state.value.settings)
        topUpQueue()
    }

    private fun connectControllerIfNeeded() {
        if (controller == null && controllerFuture == null) connectController()
    }

    private fun markPlayed(track: Track) {
        cacheTrack(track)
        val next = (listOf(track.id) + librarySnapshot.recentlyPlayedIds.filterNot { it == track.id }).take(30)
        librarySnapshot = librarySnapshot.copy(recentlyPlayedIds = next)
        applyLibraryToState()
        persistLibrary()
    }

    private fun syncFromController() {
        val c = controller ?: return
        val s = _state.value
        if (s.queue.isEmpty()) return
        val index = c.currentMediaItemIndex
        if (index !in s.queue.indices) return
        val track = s.queue[index]
        val changed = s.currentTrack?.id != track.id
        val duration = c.duration.takeIf { it > 0L && it != C.TIME_UNSET } ?: (track.durationSec * 1000L)
        _state.update {
            it.copy(
                queueIndex = index,
                currentTrack = track,
                durationMs = duration,
                positionMs = if (changed) 0L else it.positionMs,
                playbackError = null,
                isBuffering = c.playbackState == Player.STATE_BUFFERING,
            )
        }
        if (changed) {
            countedTrackId = null
            loadLyrics(track)
            persistPlayback()
            refreshStreamLabel(track)
            topUpQueue()
        }
    }

    fun togglePlayPause() {
        val c = controller ?: run {
            val s = _state.value
            if (s.currentTrack != null && s.queue.isNotEmpty()) startQueue(s.queue, s.queueIndex.coerceAtLeast(0))
            return
        }
        when {
            c.isPlaying -> c.pause()
            c.playbackState == Player.STATE_IDLE || c.playbackState == Player.STATE_ENDED -> {
                if (c.mediaItemCount == 0) {
                    val s = _state.value
                    if (s.queue.isNotEmpty()) startQueue(s.queue, s.queueIndex.coerceAtLeast(0))
                    return
                }
                c.prepare()
                c.play()
            }
            else -> c.play()
        }
    }

    fun playNext() {
        val c = controller
        val s = _state.value
        if (c == null || s.queue.isEmpty()) return
        if (c.hasNextMediaItem()) {
            c.seekToNextMediaItem()
        } else if (s.repeat == "all") {
            c.seekTo(0, 0L)
            c.play()
        }
    }

    fun playPrevious() {
        val c = controller ?: return
        if (_state.value.queue.isEmpty()) return
        if (c.currentPosition > 3000L) {
            c.seekTo(0L)
            _state.update { it.copy(positionMs = 0L) }
        } else if (c.hasPreviousMediaItem()) {
            c.seekToPreviousMediaItem()
        } else {
            c.seekTo(0, 0L)
        }
    }

    fun toggleShuffle() {
        val next = !_state.value.shuffle
        _state.update { it.copy(shuffle = next) }
        controller?.shuffleModeEnabled = next
        persistPlayback()
    }

    fun toggleRepeat() {
        val current = _state.value.repeat
        val next = when (current) {
            "off" -> "all"
            "all" -> "one"
            else -> "off"
        }
        _state.update { it.copy(repeat = next) }
        controller?.repeatMode = repeatModeFor(next)
        persistPlayback()
        toast("Repeat ${if (next == "off") "off" else next}")
    }

    /**
     * The update channel's newest release, when it is newer than this build (stable channel only).
     * Asked on every launch: an update dismissed with "Later" is asked again next launch, and once
     * the new version is installed it is no longer newer, so it is never asked again.
     */
    suspend fun checkForUpdate(): AppRelease? {
        if (_state.value.settings.updateChannel != "stable") return null
        val release = try {
            api.latestRelease()
        } catch (e: CancellationException) {
            throw e
        } catch (_: Throwable) {
            null
        } ?: return null
        return release.takeIf { isNewerVersion(release.tag, BuildConfig.VERSION_NAME) }
    }

    /** Downloads the update APK to cache, reporting progress; the file when it arrives whole. */
    suspend fun downloadUpdate(release: AppRelease, onProgress: (Float) -> Unit): File? {
        val url = release.apkUrl ?: release.htmlUrl
        if (url.isBlank()) return null
        val dest = File(app.cacheDir, "update-${release.tag}.apk")
        val ok = api.downloadApk(url, dest, onProgress)
        return dest.takeIf { ok && it.exists() && it.length() > 0L }
    }

    /**
     * Puts the measured stream quality on Now Playing ("Opus · 160 kbps · 48 kHz") instead of a
     * fixed label: resolved once per song (the resolver caches it for the player itself).
     */
    private fun refreshStreamLabel(track: Track) {
        viewModelScope.launch {
            val info = api.streamInfo(track) ?: return@launch
            val codecLabel = when {
                info.codec.equals("opus", ignoreCase = true) -> "Opus"
                info.codec.equals("aac-he", ignoreCase = true) -> "AAC-HE"
                info.codec.equals("aac", ignoreCase = true) -> "AAC"
                !info.codec.isNullOrBlank() -> info.codec.uppercase()
                else -> info.mimeType.substringAfter("/").substringBefore(";").uppercase()
            }
            val parts = listOfNotNull(
                codecLabel.takeIf { it.isNotBlank() },
                info.bitrateKbps?.takeIf { it > 0 }?.let { "$it kbps" },
                info.sampleRateHz?.takeIf { it > 0 }?.let { "${it / 1000} kHz" },
            )
            if (parts.isEmpty()) return@launch
            _state.update {
                if (it.currentTrack?.id == track.id) it.copy(bitrateLabel = parts.joinToString(" · ")) else it
            }
        }
    }

    private fun isNewerVersion(candidateTag: String, currentVersion: String): Boolean {
        fun parts(version: String): List<Int> =
            version.trim().removePrefix("v").split('-', '.', '_').mapNotNull { it.toIntOrNull() }
        val candidate = parts(candidateTag)
        val current = parts(currentVersion)
        if (candidate.isEmpty() || current.isEmpty()) return false
        for (index in 0 until maxOf(candidate.size, current.size)) {
            val left = candidate.getOrElse(index) { 0 }
            val right = current.getOrElse(index) { 0 }
            if (left != right) return left > right
        }
        return false
    }

    fun cyclePlaybackSpeed() {
        val speeds = Settings.SPEEDS
        val current = _state.value.settings.playbackSpeed
        val idx = speeds.indexOfFirst { kotlin.math.abs(it - current) < 0.001f }
        val next = speeds[(idx + 1).mod(speeds.size)]
        updateSettings(_state.value.settings.copy(playbackSpeed = next))
    }

    fun setVolume(volume: Float) {
        val level = volume.coerceIn(0f, 1f)
        updateSettings(_state.value.settings.copy(volume = level, muted = level <= 0.001f))
    }

    fun setLyricStyle(style: String) {
        updateSettings(_state.value.settings.copy(lyricStyle = style))
    }

    fun seekTo(positionMs: Long) {
        val c = controller ?: return
        val clamped = positionMs.coerceAtLeast(0L)
        c.seekTo(clamped)
        _state.update { it.copy(positionMs = clamped) }
    }

    fun retryPlayback() {
        val s = _state.value
        val c = controller
        _state.update { it.copy(playbackError = null) }
        if (c == null) {
            if (s.queue.isNotEmpty()) startQueue(s.queue, s.queueIndex.coerceAtLeast(0))
            return
        }
        if (c.mediaItemCount == 0 && s.queue.isNotEmpty()) {
            startQueue(s.queue, s.queueIndex.coerceAtLeast(0))
        } else {
            c.prepare()
            c.play()
        }
    }

    private fun loadLyrics(track: Track) {
        lyricsJob?.cancel()
        _state.update { it.copy(lyrics = null, isLoadingLyrics = true) }
        lyricsJob = viewModelScope.launch {
            val doc = try {
                api.lyrics(track)
            } catch (e: CancellationException) {
                throw e
            } catch (_: Exception) {
                LyricsDoc(
                    trackId = track.id,
                    status = "error",
                    source = "none",
                    message = "Lyrics could not be loaded right now.",
                )
            }
            _state.update { if (it.currentTrack?.id == track.id) it.copy(lyrics = doc, isLoadingLyrics = false) else it }
        }
    }

    // ---------------------------------------------------------------------------------------
    // Downloads
    // ---------------------------------------------------------------------------------------

    fun downloadTrack(track: Track) {
        val s = _state.value
        if (track.id in s.downloadedIds) {
            toast("Already available offline")
            return
        }
        if (track.id in s.downloadProgress) {
            toast("Downloading \"${track.title}\"…")
            return
        }
        cacheTrack(track)
        viewModelScope.launch {
            try {
                downloadManager.download(track)
                toast("\"${track.title}\" saved for offline listening")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                toast(e.message ?: "Couldn't download this track right now.")
            }
        }
    }

    fun removeDownload(track: Track) {
        viewModelScope.launch {
            try {
                downloadManager.remove(track.id)
                toast("Removed download")
            } catch (e: CancellationException) {
                throw e
            } catch (_: Exception) {
                toast("Couldn't remove this download right now.")
            }
        }
    }

    // ---------------------------------------------------------------------------------------
    // Playlists
    // ---------------------------------------------------------------------------------------

    fun createPlaylist(name: String) {
        val trimmed = name.trim()
        if (trimmed.isEmpty()) return
        val palette = com.ar.music.app.data.PALETTES.random()
        val artStyle = com.ar.music.app.data.ART_STYLES.random()
        val playlist = UserPlaylist(
            id = "pl-${System.currentTimeMillis().toString(36)}-${Random.nextInt(46656).toString(36)}",
            name = trimmed,
            description = "Personal playlist",
            trackIds = emptyList(),
            paletteKey = palette.key,
            artStyle = artStyle,
            createdAt = System.currentTimeMillis(),
        )
        viewModelScope.launch {
            try {
                withContext(Dispatchers.IO) { playlistDao.upsert(playlist.toEntity()) }
                refreshPlaylistTracksInState()
                toast("Playlist \"$trimmed\" created")
            } catch (e: CancellationException) {
                throw e
            } catch (_: Exception) {
                toast("Couldn't create this playlist right now.")
            }
        }
    }

    fun deletePlaylist(playlist: UserPlaylist) {
        viewModelScope.launch {
            try {
                withContext(Dispatchers.IO) { playlistDao.delete(playlist.id) }
                toast("Playlist \"${playlist.name}\" deleted")
            } catch (e: CancellationException) {
                throw e
            } catch (_: Exception) {
                toast("Couldn't delete this playlist right now.")
            }
        }
    }

    fun removeFromPlaylist(playlist: UserPlaylist, track: Track) {
        val updated = playlist.copy(trackIds = playlist.trackIds.filterNot { it == track.id })
        viewModelScope.launch {
            try {
                withContext(Dispatchers.IO) { playlistDao.upsert(updated.toEntity()) }
                refreshPlaylistTracksInState()
                toast("Removed from \"${playlist.name}\"")
            } catch (e: CancellationException) {
                throw e
            } catch (_: Exception) {
                toast("Couldn't update this playlist right now.")
            }
        }
    }

    // ---------------------------------------------------------------------------------------
    // Profiles
    // ---------------------------------------------------------------------------------------

    fun selectProfile(id: String) {
        activeProfileId = id
        syncActiveProfile()
        viewModelScope.launch {
            try {
                prefs.saveActiveProfileId(id)
            } catch (_: Throwable) {
            }
        }
    }

    fun createProfile(draft: ProfileDraft) {
        viewModelScope.launch {
            val result = profileRepo.save(draft.copy(id = null))
            if (result.ok && result.profile != null) {
                activeProfileId = result.profile.id
                syncActiveProfile()
                prefs.saveActiveProfileId(result.profile.id)
                toast("Profile created")
            } else {
                toast(result.error ?: "Could not save this profile. Try again.")
            }
        }
    }

    fun saveProfile(draft: ProfileDraft) {
        viewModelScope.launch {
            val result = profileRepo.save(draft)
            if (result.ok) {
                toast("Profile updated")
            } else {
                toast(result.error ?: "Could not save this profile. Try again.")
            }
        }
    }

    fun deleteProfile(id: String) {
        viewModelScope.launch {
            try {
                profileRepo.delete(id)
                if (activeProfileId == id) {
                    activeProfileId = null
                    prefs.saveActiveProfileId(null)
                    syncActiveProfile()
                }
                toast("Profile deleted")
            } catch (e: CancellationException) {
                throw e
            } catch (_: Exception) {
                toast("Couldn't delete this profile right now.")
            }
        }
    }


    // ---------------------------------------------------------------------------------------
    // Sleep timer, playlist additions & avatar helpers
    // ---------------------------------------------------------------------------------------

    fun setSleepTimer(minutes: Int?) {
        sleepTimerJob?.cancel()
        if (minutes == null || minutes <= 0) {
            _sleepTimerMinutesLeft.value = null
            toast("Sleep timer cleared")
            return
        }
        _sleepTimerMinutesLeft.value = minutes
        toast("Sleep timer set for $minutes min")
        sleepTimerJob = viewModelScope.launch {
            var remaining = minutes
            while (remaining > 0) {
                delay(60_000L)
                remaining -= 1
                _sleepTimerMinutesLeft.value = remaining
            }
            _sleepTimerMinutesLeft.value = null
            controller?.pause()
            toast("Sleep timer paused playback")
        }
    }

    fun addTrackToPlaylist(playlist: UserPlaylist, track: Track) {
        if (track.id in playlist.trackIds) {
            toast("Already in \"${playlist.name}\"")
            return
        }
        cacheTrack(track)
        val updated = playlist.copy(trackIds = playlist.trackIds + track.id)
        viewModelScope.launch {
            try {
                withContext(Dispatchers.IO) { playlistDao.upsert(updated.toEntity()) }
                refreshPlaylistTracksInState()
                toast("Added to \"${playlist.name}\"")
            } catch (e: CancellationException) {
                throw e
            } catch (_: Exception) {
                toast("Couldn't update this playlist right now.")
            }
        }
    }

    fun avatarFileFor(fileName: String?): File? = profileRepo.avatarFile(fileName)

    suspend fun stageAvatar(uri: Uri): String? = profileRepo.stageAvatar(uri)


    fun showToast(message: String) {
        toast(message)
    }

    fun refetchLyrics(titleOverride: String? = null, artistOverride: String? = null) {
        val current = _state.value.currentTrack ?: return
        val queryTrack = current.copy(
            title = titleOverride?.trim()?.takeIf { it.isNotEmpty() } ?: current.title,
            artistLine = artistOverride?.trim()?.takeIf { it.isNotEmpty() } ?: current.artistLine,
            artists = artistOverride?.trim()?.takeIf { it.isNotEmpty() }?.let { listOf(it) } ?: current.artists,
        )
        lyricsJob?.cancel()
        _state.update { it.copy(isLoadingLyrics = true) }
        lyricsJob = viewModelScope.launch {
            val doc = try {
                api.lyrics(queryTrack)
            } catch (e: CancellationException) {
                throw e
            } catch (_: Exception) {
                LyricsDoc(
                    trackId = current.id,
                    status = "error",
                    source = "none",
                    message = "Lyrics could not be loaded right now.",
                )
            }
            _state.update {
                if (it.currentTrack?.id == current.id) {
                    it.copy(lyrics = doc, isLoadingLyrics = false)
                } else {
                    it
                }
            }
        }
    }


    // ---------------------------------------------------------------------------------------
    // v4: Visualizer permission, offline downloads play, JSON Backup/Restore
    // ---------------------------------------------------------------------------------------

    private val backupJson = Json {
        prettyPrint = true
        encodeDefaults = true
        ignoreUnknownKeys = true
        isLenient = true
        coerceInputValues = true
    }

    fun setVisualizerPermission(permitted: Boolean) {
        try {
            effects.setVisualizerPermission(permitted)
            val s = _state.value.settings
            effects.setVisualizerWanted(s.visualizer && !s.reducedMotion)
        } catch (_: Throwable) {
        }
    }

    fun playDownloadedRecord(record: DownloadRecord, allDownloads: List<DownloadRecord>) {
        val tracks = allDownloads.map { rec ->
            trackCache[rec.trackId] ?: Track(
                id = rec.trackId,
                videoId = rec.videoId.ifBlank { rec.trackId.removePrefix("ytm-") },
                title = rec.title,
                artists = listOf(rec.artist.ifBlank { "Unknown artist" }),
                artistLine = rec.artist.ifBlank { "Unknown artist" },
            )
        }
        val target = tracks.firstOrNull { it.id == record.trackId } ?: return
        playTrack(target, tracks)
    }

    fun exportBackupToUri(uri: Uri) {
        viewModelScope.launch {
            try {
                val st = _state.value
                val stamp = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.US).format(Date())
                val payload = LibraryExport(
                    exportedAt = stamp,
                    profile = ExportProfile(
                        name = st.profile?.displayName ?: "Listener",
                        plan = "AR Liquid Glass",
                    ),
                    settings = st.settings,
                    library = ExportLibraryLists(
                        likedTrackIds = librarySnapshot.likedTrackIds,
                        savedAlbumIds = librarySnapshot.savedAlbumIds,
                        followedArtistIds = librarySnapshot.followedArtistIds,
                        downloadedTrackIds = st.downloadedIds.toList(),
                        userPlaylists = st.playlists,
                        recentlyPlayedIds = librarySnapshot.recentlyPlayedIds,
                        recentSearches = librarySnapshot.recentSearches,
                    ),
                    queue = ExportQueue(
                        trackIds = st.queue.map { it.id },
                        index = st.queueIndex.coerceAtLeast(0),
                        shuffle = st.shuffle,
                        repeat = st.repeat,
                    ),
                )
                val encoded = backupJson.encodeToString(LibraryExport.serializer(), payload)
                withContext(Dispatchers.IO) {
                    app.contentResolver.openOutputStream(uri)?.use { out ->
                        out.write(encoded.toByteArray(Charsets.UTF_8))
                    } ?: error("Could not open destination file")
                }
                toast("Backup exported cleanly")
            } catch (e: CancellationException) {
                throw e
            } catch (_: Exception) {
                toast("Couldn't export backup right now.")
            }
        }
    }

    fun importBackupFromUri(uri: Uri) {
        viewModelScope.launch {
            try {
                val raw = withContext(Dispatchers.IO) {
                    app.contentResolver.openInputStream(uri)?.bufferedReader(Charsets.UTF_8)?.use { it.readText() }
                } ?: error("Could not read backup file")
                val imported = backupJson.decodeFromString(ImportedPayload.serializer(), raw)
                imported.settings?.let { updateSettings(it.copy(onboardingCompleted = true)) }
                imported.library?.let { lib ->
                    librarySnapshot = librarySnapshot.copy(
                        likedTrackIds = lib.likedTrackIds ?: librarySnapshot.likedTrackIds,
                        savedAlbumIds = lib.savedAlbumIds ?: librarySnapshot.savedAlbumIds,
                        followedArtistIds = lib.followedArtistIds ?: librarySnapshot.followedArtistIds,
                        recentlyPlayedIds = lib.recentlyPlayedIds ?: librarySnapshot.recentlyPlayedIds,
                        recentSearches = lib.recentSearches ?: librarySnapshot.recentSearches,
                    )
                    prefs.saveLibrary(librarySnapshot)
                    applyLibraryToState()
                    lib.userPlaylists.orEmpty().forEach { pl ->
                        val model = UserPlaylist(
                            id = "pl-${System.currentTimeMillis().toString(36)}-${Random.nextInt(46656).toString(36)}",
                            name = pl.name.ifBlank { "Imported Vault" },
                            description = pl.description ?: "Restored playlist",
                            trackIds = pl.trackIds.orEmpty(),
                            artStyle = pl.artStyle ?: "ripple",
                            createdAt = if (pl.createdAt > 0L) pl.createdAt else System.currentTimeMillis(),
                        )
                        withContext(Dispatchers.IO) { playlistDao.upsert(model.toEntity()) }
                    }
                    refreshPlaylistTracksInState()
                }
                toast("Backup restored successfully")
            } catch (e: CancellationException) {
                throw e
            } catch (_: Exception) {
                toast("Invalid or unreadable backup file.")
            }
        }
    }

    override fun onCleared() {
        try {
            controller?.removeListener(playerListener)
            controller?.release()
        } catch (_: Throwable) {
        }
        controller = null
        super.onCleared()
    }
}
