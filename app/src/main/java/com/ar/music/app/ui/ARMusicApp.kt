package com.ar.music.app.ui

import androidx.compose.animation.Crossfade
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.ar.music.app.MainViewModel
import com.ar.music.app.data.Track
import com.ar.music.app.ui.components.DockTab
import com.ar.music.app.ui.components.PinnedSpringBottomChrome
import com.ar.music.app.ui.components.rememberSpringDockController
import com.ar.music.app.ui.glass.ARGlassPanel
import com.ar.music.app.ui.glass.ARStudioBackdrop
import com.ar.music.app.ui.glass.rememberDynamicArtColors
import com.ar.music.app.ui.screens.AboutCreatorScreen
import com.ar.music.app.ui.screens.HomeScreen
import com.ar.music.app.ui.screens.LaunchScreen
import com.ar.music.app.ui.screens.LibraryScreen
import com.ar.music.app.ui.screens.OnboardingScreen
import com.ar.music.app.ui.screens.PlayerOverlayScreen
import com.ar.music.app.ui.screens.ProfileScreen
import com.ar.music.app.ui.screens.SearchScreen
import com.ar.music.app.ui.screens.SettingsScreen
import com.ar.music.app.ui.theme.ARMusicTheme
import com.ar.music.app.ui.theme.ARSerif
import com.ar.music.app.ui.theme.LocalARPalette
import kotlinx.coroutines.delay

@Composable
fun ARMusicApp(viewModel: MainViewModel = hiltViewModel()) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val waveform by viewModel.audioWaveform.collectAsStateWithLifecycle()
    val sleepTimerMinutes by viewModel.sleepTimerMinutesLeft.collectAsStateWithLifecycle()
    val systemDark = isSystemInDarkTheme()
    val darkTheme = when (state.settings.theme) {
        "dark" -> true
        "light" -> false
        else -> systemDark
    }
    val dynamicArt = rememberDynamicArtColors(
        state.currentTrack ?: state.recentTracks.firstOrNull() ?: state.homeFeed.featured
    )

    ARMusicTheme(
        darkTheme = darkTheme,
        glassIntensity = state.settings.glassIntensity,
        frostIntensity = state.settings.frostIntensity,
        refractionIntensity = state.settings.refractionIntensity,
        reflectionIntensity = state.settings.reflectionIntensity,
        thicknessIntensity = state.settings.thicknessIntensity,
        dynamicArt = dynamicArt
    ) {
        var currentTab by rememberSaveable { mutableStateOf(DockTab.Home) }
        var settingsOpen by remember { mutableStateOf(false) }
        var aboutCreatorOpen by remember { mutableStateOf(false) }
        var playerOpen by remember { mutableStateOf(false) }
        var trackForPlaylistPicker by remember { mutableStateOf<Track?>(null) }
        var liquidGlass by rememberSaveable { mutableStateOf(true) }
        val dockController = rememberSpringDockController()

        LaunchedEffect(state.toast) {
            if (state.toast != null) {
                delay(2200)
                viewModel.clearToast()
            }
        }

        if (state.showLaunch) {
            LaunchScreen(
                durationSec = state.settings.launchDuration,
                onFinish = viewModel::finishLaunch
            )
        } else if (state.showOnboarding) {
            OnboardingScreen(
                initialInterfaceLanguage = state.settings.interfaceLanguage,
                initialMusicLanguage = state.settings.preferredMusicLanguage,
                onComplete = viewModel::completeOnboarding
            )
        } else {
            ARStudioBackdrop(ambientGlow = 0.85f) {
                val p = LocalARPalette.current

                // Add-to-playlist modal picker triggered from any track row or Now Playing
                trackForPlaylistPicker?.let { pickedTrack ->
                    AlertDialog(
                        onDismissRequest = { trackForPlaylistPicker = null },
                        containerColor = p.bgTop,
                        title = { Text("Add to Vault Folder", fontFamily = ARSerif, fontSize = 23.sp, color = p.ink) },
                        text = {
                            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text(pickedTrack.title, color = p.ink2, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                                if (state.playlists.isEmpty()) {
                                    Text("No playlists yet. Create one in the Archive tab first.", color = p.ink3, fontSize = 13.sp)
                                } else {
                                    state.playlists.forEach { pl ->
                                        Row(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .clip(RoundedCornerShape(14.dp))
                                                .clickable {
                                                    viewModel.addTrackToPlaylist(pl, pickedTrack)
                                                    trackForPlaylistPicker = null
                                                }
                                                .padding(horizontal = 10.dp, vertical = 10.dp),
                                            horizontalArrangement = Arrangement.SpaceBetween
                                        ) {
                                            Text(pl.name, color = p.ink, fontSize = 14.sp, fontWeight = FontWeight.Medium)
                                            Text("${pl.trackIds.size} tracks", color = p.ink3, fontSize = 12.sp)
                                        }
                                    }
                                }
                            }
                        },
                        confirmButton = {
                            TextButton(onClick = { trackForPlaylistPicker = null }) {
                                Text("Close", color = p.accent, fontWeight = FontWeight.SemiBold)
                            }
                        }
                    )
                }

                when {
                    aboutCreatorOpen -> AboutCreatorScreen(
                        onClose = { aboutCreatorOpen = false },
                        modifier = Modifier.statusBarsPadding().navigationBarsPadding()
                    )

                    settingsOpen -> SettingsScreen(
                        settings = state.settings,
                        onUpdate = viewModel::updateSettings,
                        onResetAll = viewModel::resetSettings,
                        onClose = { settingsOpen = false },
                        modifier = Modifier.statusBarsPadding().navigationBarsPadding()
                    )

                    playerOpen && state.currentTrack != null -> {
                        val active = state.currentTrack!!
                        PlayerOverlayScreen(
                            track = active,
                            queue = state.queue,
                            bitrateLabel = state.bitrateLabel,
                            isPlaying = state.isPlaying,
                            isLiked = active.id in state.likedIds,
                            isDownloaded = active.id in state.downloadedIds,
                            shuffleEnabled = state.shuffle,
                            repeatMode = state.repeat,
                            settings = state.settings,
                            positionMs = state.positionMs,
                            durationMs = state.durationMs,
                            audioWaveform = waveform,
                            sleepTimerMinutesLeft = sleepTimerMinutes,
                            lyrics = state.lyrics,
                            isLoadingLyrics = state.isLoadingLyrics,
                            playbackError = state.playbackError,
                            onClose = { playerOpen = false },
                            onTogglePlay = viewModel::togglePlayPause,
                            onToggleLike = { viewModel.toggleLike(active) },
                            onToggleShuffle = viewModel::toggleShuffle,
                            onToggleRepeat = viewModel::toggleRepeat,
                            onCycleSpeed = viewModel::cyclePlaybackSpeed,
                            onVolumeChange = viewModel::setVolume,
                            onSelectLyricStyle = viewModel::setLyricStyle,
                            onUpdateSettings = viewModel::updateSettings,
                            onSetSleepTimer = viewModel::setSleepTimer,
                            onSelectQueueTrack = viewModel::selectQueueTrack,
                            onRemoveQueueTrack = viewModel::removeQueueItem,
                            onClearUpcoming = viewModel::clearUpcoming,
                            onAddToPlaylist = { trackForPlaylistPicker = it },
                            onDownload = { viewModel.downloadTrack(active) },
                            onRetry = viewModel::retryPlayback,
                            onPrev = viewModel::playPrevious,
                            onNext = viewModel::playNext,
                            onSeek = viewModel::seekTo,
                            modifier = Modifier.statusBarsPadding().navigationBarsPadding()
                        )
                    }

                    else -> Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .statusBarsPadding()
                            .nestedScroll(dockController.nestedScrollConnection)
                    ) {
                        Crossfade(
                            targetState = currentTab,
                            modifier = Modifier.fillMaxSize(),
                            label = "vesper_main_tab"
                        ) { tab ->
                            when (tab) {
                                DockTab.Home -> HomeScreen(
                                    listenerFirstName = state.profile?.displayName?.substringBefore(" ")?.ifBlank { "Listener" } ?: "Listener",
                                    feed = state.homeFeed,
                                    selectedMood = state.selectedMood,
                                    currentTrack = state.currentTrack,
                                    isPlaying = state.isPlaying,
                                    reducedMotion = state.settings.reducedMotion,
                                    recentTracks = state.recentTracks,
                                    likedIds = state.likedIds,
                                    onPlayTrack = { track, list -> viewModel.playTrack(track, list) },
                                    onTogglePlayPause = viewModel::togglePlayPause,
                                    onOpenPlayer = { if (state.currentTrack != null) playerOpen = true },
                                    onToggleLike = { viewModel.toggleLike(it) },
                                    onAddToQueue = viewModel::addToQueue,
                                    onMoreTrack = { trackForPlaylistPicker = it },
                                    onRefreshFeed = { viewModel.loadHome() },
                                    onOpenSearchWithQuery = { q, label ->
                                        currentTab = DockTab.Search
                                        viewModel.runSearch(q, label)
                                    },
                                    onMoodSelected = viewModel::selectMood,
                                    onPlayMoodRadio = { mood ->
                                        currentTab = DockTab.Home
                                        viewModel.startMoodRadio(mood)
                                    },
                                    onJumpToLibrary = { currentTab = DockTab.Library },
                                    isLiquidGlass = liquidGlass,
                                    onToggleGlassMode = { liquidGlass = !liquidGlass },
                                    onToggleTheme = viewModel::toggleTheme,
                                    onOpenSettings = { settingsOpen = true },
                                    onOpenAboutCreator = { aboutCreatorOpen = true }
                                )

                                DockTab.Search -> SearchScreen(
                                    query = state.searchQuery,
                                    headingLabel = state.searchHeading,
                                    recentSearches = state.recentSearches,
                                    results = state.searchResults,
                                    isSearching = state.isSearching,
                                    currentTrackId = state.currentTrack?.id,
                                    likedIds = state.likedIds,
                                    onQueryChange = viewModel::setSearchQuery,
                                    onRunSearch = viewModel::runSearch,
                                    onClearSearch = viewModel::clearSearch,
                                    onClearRecentSearches = viewModel::clearRecentSearches,
                                    // A song found by searching is followed by its radio (the random
                                    // queue), not by the other search results (AETHER's playRadio).
                                    onPlayTrack = { track, _ -> viewModel.playRadio(track) },
                                    onToggleLike = { viewModel.toggleLike(it) },
                                    onAddToQueue = viewModel::addToQueue,
                                    onMoreTrack = { trackForPlaylistPicker = it }
                                )

                                DockTab.Library -> LibraryScreen(
                                    likedTracks = state.likedTracks,
                                    recentTracks = state.recentTracks,
                                    playlists = state.playlists,
                                    playlistTracks = state.playlistTracks,
                                    downloads = state.downloads,
                                    downloadedIds = state.downloadedIds,
                                    downloadProgress = state.downloadProgress,
                                    currentTrackId = state.currentTrack?.id,
                                    likedIds = state.likedIds,
                                    onPlayTrack = { track, list -> viewModel.playTrack(track, list) },
                                    onToggleLike = { viewModel.toggleLike(it) },
                                    onAddToQueue = viewModel::addToQueue,
                                    onMoreTrack = { trackForPlaylistPicker = it },
                                    onCreatePlaylist = viewModel::createPlaylist,
                                    onDeletePlaylist = viewModel::deletePlaylist,
                                    onRemoveFromPlaylist = viewModel::removeFromPlaylist,
                                    onDownload = viewModel::downloadTrack,
                                    onRemoveDownload = viewModel::removeDownload,
                                    onOpenArtistSearch = { artist ->
                                        currentTab = DockTab.Search
                                        viewModel.runSearch(artist, artist)
                                    }
                                )

                                DockTab.Profile -> ProfileScreen(
                                    profile = state.profile,
                                    profiles = state.profiles,
                                    settings = state.settings,
                                    likedTracks = state.likedTracks,
                                    recentTracks = state.recentTracks,
                                    playlists = state.playlists,
                                    downloadsCount = state.downloads.size,
                                    avatarFileProvider = viewModel::avatarFileFor,
                                    onStageAvatar = viewModel::stageAvatar,
                                    onSelectProfile = viewModel::selectProfile,
                                    onSaveProfile = viewModel::saveProfile,
                                    onCreateProfile = viewModel::createProfile,
                                    onDeleteProfile = viewModel::deleteProfile,
                                    onUpdateSettings = viewModel::updateSettings,
                                    onPlayTrack = { track, list -> viewModel.playTrack(track, list) },
                                    onOpenSettings = { settingsOpen = true },
                                    onOpenAboutCreator = { aboutCreatorOpen = true }
                                )
                            }
                        }

                        PinnedSpringBottomChrome(
                            controller = dockController,
                            currentTab = currentTab,
                            onSelectTab = {
                                currentTab = it
                                dockController.expand(lockScrollMs = 300L)
                            },
                            currentTrack = state.currentTrack,
                            isPlaying = state.isPlaying,
                            reducedMotion = state.settings.reducedMotion,
                            progressFraction = if (state.durationMs > 0) state.positionMs.toFloat() / state.durationMs else 0f,
                            onOpenPlayer = { playerOpen = true },
                            onTogglePlay = viewModel::togglePlayPause,
                            onNext = viewModel::playNext,
                            modifier = Modifier.align(Alignment.BottomCenter)
                        )
                    }
                }

                state.toast?.let { msg ->
                    ARGlassPanel(
                        modifier = Modifier
                            .align(Alignment.TopCenter)
                            .statusBarsPadding()
                            .padding(top = 18.dp),
                        cornerRadius = 999.dp,
                        elevation = 12.dp
                    ) {
                        Text(
                            text = msg,
                            color = p.ink,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Medium,
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                        )
                    }
                }
            }
        }
    }
}
