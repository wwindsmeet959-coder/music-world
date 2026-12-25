package com.ar.music.app.ui

import android.app.Activity
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.platform.LocalContext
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
import com.ar.music.app.ui.theme.ARMono
import com.ar.music.app.ui.theme.ARMusicTheme
import com.ar.music.app.ui.theme.ARSerif
import com.ar.music.app.ui.theme.LocalARPalette
import com.ar.music.app.ui.theme.LocalDynamicArtColors
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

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
        val context = LocalContext.current
        val scope = rememberCoroutineScope()

        var currentTab by rememberSaveable { mutableStateOf(DockTab.Home) }
        val tabBackStack = remember { mutableStateListOf<DockTab>() }
        var settingsOpen by remember { mutableStateOf(false) }
        var aboutCreatorOpen by remember { mutableStateOf(false) }
        var playerOpen by remember { mutableStateOf(false) }
        var activePlayerPane by remember { mutableStateOf("cover") } // cover | lyrics | eq | sleep | queue
        var quotePosterOpen by remember { mutableStateOf(false) }
        var trackForPlaylistPicker by remember { mutableStateOf<Track?>(null) }
        val dockController = rememberSpringDockController()

        // Home screen double-swipe exit protection (2.0s countdown + subtle resistance bounce)
        var exitArmedUntilMs by remember { mutableLongStateOf(0L) }
        var showExitGuardPill by remember { mutableStateOf(false) }
        val exitBarProgress = remember { Animatable(0f) }
        val homeBounceX = remember { Animatable(0f) }
        var exitGuardJob by remember { mutableStateOf<Job?>(null) }

        fun navigateToTab(target: DockTab) {
            if (target == currentTab) return
            if (currentTab != target) {
                tabBackStack.remove(currentTab)
                tabBackStack.add(currentTab)
                if (tabBackStack.size > 6) tabBackStack.removeAt(0)
            }
            currentTab = target
            dockController.expand(lockScrollMs = 300L)
        }

        // Reset player sub-pane when current track disappears
        LaunchedEffect(state.currentTrack) {
            if (state.currentTrack == null) {
                playerOpen = false
                activePlayerPane = "cover"
                quotePosterOpen = false
            }
        }

        // STRICT SINGLE-STEP BACK NAVIGATION + HOME DOUBLE-SWIPE EXIT GUARD
        BackHandler(enabled = !state.showLaunch && !state.showOnboarding) {
            when {
                // 1. Innermost modal: Editorial Quote Poster
                quotePosterOpen -> {
                    quotePosterOpen = false
                }
                // 2. Add-to-Playlist picker dialog
                trackForPlaylistPicker != null -> {
                    trackForPlaylistPicker = null
                }
                // 3. Inside Now Playing sub-pane (Lyrics Studio / EQ / Sleep / Queue) -> return to Cover
                playerOpen && activePlayerPane != "cover" -> {
                    activePlayerPane = "cover"
                }
                // 4. Inside Now Playing Cover -> close player back to underlying tab
                playerOpen -> {
                    playerOpen = false
                }
                // 5. Settings or About Creator overlay -> close only that overlay
                aboutCreatorOpen -> {
                    aboutCreatorOpen = false
                }
                settingsOpen -> {
                    settingsOpen = false
                }
                // 6. Non-Home tab -> step back ONE tab in history (or return to Curate/Home)
                currentTab != DockTab.Home -> {
                    val prev = if (tabBackStack.isNotEmpty()) {
                        tabBackStack.removeAt(tabBackStack.lastIndex)
                    } else {
                        DockTab.Home
                    }
                    currentTab = prev
                    dockController.expand(lockScrollMs = 300L)
                }
                // 7. Home root (Curate) -> DOUBLE-SWIPE EXIT GUARD (prevents accidental exit!)
                else -> {
                    val now = System.currentTimeMillis()
                    if (now < exitArmedUntilMs) {
                        exitGuardJob?.cancel()
                        showExitGuardPill = false
                        (context as? Activity)?.finish()
                    } else {
                        exitArmedUntilMs = now + 2000L
                        showExitGuardPill = true
                        exitGuardJob?.cancel()
                        exitGuardJob = scope.launch {
                            // Subtle tactile horizontal resistance bounce
                            launch {
                                homeBounceX.snapTo(18f)
                                homeBounceX.animateTo(0f, spring(dampingRatio = 0.55f, stiffness = 420f))
                            }
                            exitBarProgress.snapTo(1f)
                            exitBarProgress.animateTo(0f, tween(durationMillis = 2000, easing = LinearEasing))
                            showExitGuardPill = false
                            exitArmedUntilMs = 0L
                        }
                    }
                }
            }
        }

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
                val art = LocalDynamicArtColors.current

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
                            activePane = activePlayerPane,
                            onActivePaneChange = { activePlayerPane = it },
                            quotePosterOpen = quotePosterOpen,
                            onQuotePosterOpenChange = { quotePosterOpen = it },
                            onClose = {
                                activePlayerPane = "cover"
                                quotePosterOpen = false
                                playerOpen = false
                            },
                            onTogglePlay = viewModel::togglePlayPause,
                            onToggleLike = { viewModel.toggleLike(active) },
                            onToggleShuffle = viewModel::toggleShuffle,
                            onToggleRepeat = viewModel::toggleRepeat,
                            onCycleSpeed = viewModel::cyclePlaybackSpeed,
                            onVolumeChange = viewModel::setVolume,
                            onSelectLyricStyle = viewModel::setLyricStyle,
                            onRefetchLyrics = viewModel::refetchLyrics,
                            onShowToast = viewModel::showToast,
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
                            .graphicsLayer { translationX = homeBounceX.value }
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
                                    onOpenPlayer = {
                                        if (state.currentTrack != null) {
                                            activePlayerPane = "cover"
                                            playerOpen = true
                                        }
                                    },
                                    onToggleLike = { viewModel.toggleLike(it) },
                                    onAddToQueue = viewModel::addToQueue,
                                    onMoreTrack = { trackForPlaylistPicker = it },
                                    onRefreshFeed = { viewModel.loadHome() },
                                    onOpenSearchWithQuery = { q, label ->
                                        navigateToTab(DockTab.Search)
                                        viewModel.runSearch(q, label)
                                    },
                                    onMoodSelected = viewModel::selectMood,
                                    onPlayMoodRadio = { mood ->
                                        navigateToTab(DockTab.Home)
                                        viewModel.startMoodRadio(mood)
                                    },
                                    onJumpToLibrary = { navigateToTab(DockTab.Library) },
                                    isLiquidGlass = state.settings.glassIntensity >= 0.45f,
                                    onToggleGlassMode = {
                                        val nextLiquid = state.settings.glassIntensity < 0.45f
                                        viewModel.updateSettings(
                                            state.settings.copy(
                                                glassIntensity = if (nextLiquid) 0.68f else 0.30f,
                                                reflectionIntensity = if (nextLiquid) 0.70f else 0.20f
                                            )
                                        )
                                    },
                                    onToggleTheme = viewModel::toggleTheme,
                                    onOpenSettings = { settingsOpen = true }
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
                                        navigateToTab(DockTab.Search)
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
                            onSelectTab = { navigateToTab(it) },
                            currentTrack = state.currentTrack,
                            isPlaying = state.isPlaying,
                            reducedMotion = state.settings.reducedMotion,
                            progressFraction = if (state.durationMs > 0) state.positionMs.toFloat() / state.durationMs else 0f,
                            onOpenPlayer = {
                                activePlayerPane = "cover"
                                playerOpen = true
                            },
                            onTogglePlay = viewModel::togglePlayPause,
                            onNext = viewModel::playNext,
                            modifier = Modifier.align(Alignment.BottomCenter)
                        )
                    }
                }

                // Double-Swipe Home Exit Guard Floating Pill with 2.0s Depleting Hairline Bar
                AnimatedVisibility(
                    visible = showExitGuardPill,
                    enter = fadeIn(tween(160)) + slideInVertically { -it / 2 },
                    exit = fadeOut(tween(180)) + slideOutVertically { -it / 2 },
                    modifier = Modifier
                        .align(Alignment.TopCenter)
                        .statusBarsPadding()
                        .padding(top = 18.dp)
                ) {
                    ARGlassPanel(cornerRadius = 999.dp, elevation = 16.dp) {
                        Column(
                            modifier = Modifier.padding(horizontal = 18.dp, vertical = 10.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "Swipe back again to exit",
                                color = p.ink,
                                fontSize = 12.5.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                            Spacer(modifier = Modifier.height(5.dp))
                            Box(
                                modifier = Modifier
                                    .width(142.dp)
                                    .height(2.dp)
                                    .clip(RoundedCornerShape(999.dp))
                                    .background(Color.White.copy(alpha = 0.14f))
                            ) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth(exitBarProgress.value.coerceIn(0f, 1f))
                                        .fillMaxHeight()
                                        .background(Brush.horizontalGradient(listOf(art.primary, art.secondary)))
                                )
                            }
                        }
                    }
                }

                // Standard floating Obsidian Glass Toast
                state.toast?.let { msg ->
                    if (!showExitGuardPill) {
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
}
