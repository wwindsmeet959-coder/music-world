package com.ar.music.app.ui

import androidx.compose.animation.Crossfade
import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.LibraryMusic
import androidx.compose.material.icons.rounded.LightMode
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.ar.music.app.MainViewModel
import com.ar.music.app.ui.components.MiniPlayer
import com.ar.music.app.ui.glass.ARGlassPanel
import com.ar.music.app.ui.glass.ARStudioBackdrop
import com.ar.music.app.ui.glass.StudioIconPill
import com.ar.music.app.ui.screens.AboutCreatorScreen
import com.ar.music.app.ui.screens.HomeScreen
import com.ar.music.app.ui.screens.LaunchScreen
import com.ar.music.app.ui.screens.LibraryScreen
import com.ar.music.app.ui.screens.PlayerOverlayScreen
import com.ar.music.app.ui.screens.OnboardingScreen
import com.ar.music.app.ui.screens.ProfileScreen
import com.ar.music.app.ui.screens.SearchScreen
import com.ar.music.app.ui.screens.SettingsScreen
import com.ar.music.app.ui.theme.ARMusicTheme
import com.ar.music.app.ui.theme.ARSerif
import com.ar.music.app.ui.theme.LocalARPalette
import kotlinx.coroutines.delay

private enum class ARTab(val label: String) {
    Home("Home"),
    Search("Search"),
    Library("Library"),
    Profile("Profile")
}

@Composable
fun ARMusicApp(viewModel: MainViewModel = hiltViewModel()) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val systemDark = isSystemInDarkTheme()
    val darkTheme = when (state.settings.theme) {
        "dark" -> true
        "light" -> false
        else -> systemDark
    }

    ARMusicTheme(
        darkTheme = darkTheme,
        glassIntensity = state.settings.glassIntensity,
        frostIntensity = state.settings.frostIntensity,
        refractionIntensity = state.settings.refractionIntensity,
        reflectionIntensity = state.settings.reflectionIntensity,
        thicknessIntensity = state.settings.thicknessIntensity
    ) {
        var currentTab by rememberSaveable { mutableStateOf(ARTab.Home) }
        var settingsOpen by remember { mutableStateOf(false) }
        var aboutCreatorOpen by remember { mutableStateOf(false) }
        var playerOpen by remember { mutableStateOf(false) }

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
                            onSelectQueueTrack = viewModel::selectQueueTrack,
                            onRemoveQueueTrack = viewModel::removeQueueItem,
                            onClearUpcoming = viewModel::clearUpcoming,
                            onDownload = { viewModel.downloadTrack(active) },
                            onRetry = viewModel::retryPlayback,
                            onPrev = viewModel::playPrevious,
                            onNext = viewModel::playNext,
                            onSeek = viewModel::seekTo,
                            modifier = Modifier.statusBarsPadding().navigationBarsPadding()
                        )
                    }

                    else -> Box(modifier = Modifier.fillMaxSize().statusBarsPadding()) {
                        Column(modifier = Modifier.fillMaxSize()) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 16.dp, vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(36.dp)
                                        .clip(RoundedCornerShape(12.dp))
                                        .background(p.ink)
                                        .clickable { currentTab = ARTab.Home },
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text("AR", color = p.sky, fontFamily = ARSerif, fontSize = 16.sp)
                                }
                                ARGlassPanel(
                                    modifier = Modifier
                                        .weight(1f)
                                        .clickable { currentTab = ARTab.Search },
                                    cornerRadius = 999.dp,
                                    elevation = 4.dp
                                ) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(horizontal = 12.dp, vertical = 8.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Icon(Icons.Rounded.Search, contentDescription = null, tint = p.ink3, modifier = Modifier.size(16.dp))
                                        Text("Search songs, artists…", color = p.ink3, fontSize = 13.sp, maxLines = 1)
                                    }
                                }
                                StudioIconPill(onClick = viewModel::toggleTheme) {
                                    Icon(
                                        imageVector = if (p.isDark) Icons.Rounded.LightMode else Icons.Rounded.DarkMode,
                                        contentDescription = "Toggle theme",
                                        tint = p.ink,
                                        modifier = Modifier.size(17.dp)
                                    )
                                }
                                StudioIconPill(onClick = { settingsOpen = true }) {
                                    Icon(Icons.Rounded.Settings, contentDescription = "Settings", tint = p.ink, modifier = Modifier.size(17.dp))
                                }
                            }

                            Crossfade(
                                targetState = currentTab,
                                modifier = Modifier.weight(1f),
                                label = "ar_main_tab"
                            ) { tab ->
                                when (tab) {
                                    ARTab.Home -> HomeScreen(
                                        listenerFirstName = state.profile?.displayName?.substringBefore(" ")?.ifBlank { "Listener" } ?: "Listener",
                                        feed = state.homeFeed,
                                        selectedMood = state.selectedMood,
                                        currentTrackId = state.currentTrack?.id,
                                        isPlaying = state.isPlaying,
                                        recentTracks = state.recentTracks,
                                        likedIds = state.likedIds,
                                        onPlayTrack = { track, list -> viewModel.playTrack(track, list) },
                                        onToggleLike = { viewModel.toggleLike(it) },
                                        onAddToQueue = viewModel::addToQueue,
                                        onRefreshFeed = { viewModel.loadHome() },
                                        onOpenSearchWithQuery = { q, label ->
                                            currentTab = ARTab.Search
                                            viewModel.runSearch(q, label)
                                        },
                                        onMoodSelected = viewModel::selectMood,
                                        onPlayMoodRadio = { mood ->
                                            currentTab = ARTab.Home
                                            viewModel.startMoodRadio(mood)
                                        },
                                        onJumpToLibrary = { currentTab = ARTab.Library }
                                    )

                                    ARTab.Search -> SearchScreen(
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
                                        onPlayTrack = { track, list -> viewModel.playTrack(track, list) },
                                        onToggleLike = { viewModel.toggleLike(it) },
                                        onAddToQueue = viewModel::addToQueue
                                    )

                                    ARTab.Library -> LibraryScreen(
                                        likedTracks = state.likedTracks,
                                        recentTracks = state.recentTracks,
                                        playlists = state.playlists,
                                        playlistTracks = state.playlistTracks,
                                        downloads = state.downloads,
                                        downloadedIds = state.downloadedIds,
                                        currentTrackId = state.currentTrack?.id,
                                        likedIds = state.likedIds,
                                        onPlayTrack = { track, list -> viewModel.playTrack(track, list) },
                                        onToggleLike = { viewModel.toggleLike(it) },
                                        onAddToQueue = viewModel::addToQueue,
                                        onCreatePlaylist = viewModel::createPlaylist,
                                        onDeletePlaylist = viewModel::deletePlaylist,
                                        onRemoveFromPlaylist = viewModel::removeFromPlaylist,
                                        onDownload = viewModel::downloadTrack,
                                        onRemoveDownload = viewModel::removeDownload,
                                        onOpenArtistSearch = { artist ->
                                            currentTab = ARTab.Search
                                            viewModel.runSearch(artist, artist)
                                        }
                                    )

                                    ARTab.Profile -> ProfileScreen(
                                        profile = state.profile,
                                        profiles = state.profiles,
                                        likedTracks = state.likedTracks,
                                        recentTracks = state.recentTracks,
                                        playlists = state.playlists,
                                        onSelectProfile = viewModel::selectProfile,
                                        onSaveProfile = viewModel::saveProfile,
                                        onCreateProfile = viewModel::createProfile,
                                        onDeleteProfile = viewModel::deleteProfile,
                                        onOpenSettings = { settingsOpen = true },
                                        onOpenAboutCreator = { aboutCreatorOpen = true }
                                    )
                                }
                            }
                        }

                        Column(
                            modifier = Modifier
                                .align(Alignment.BottomCenter)
                                .navigationBarsPadding()
                                .padding(bottom = 12.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            state.currentTrack?.let { track ->
                                MiniPlayer(
                                    track = track,
                                    isPlaying = state.isPlaying,
                                    isLiked = track.id in state.likedIds,
                                    progressFraction = if (state.durationMs > 0) state.positionMs.toFloat() / state.durationMs else 0f,
                                    onOpenPlayer = { playerOpen = true },
                                    onToggleLike = { viewModel.toggleLike(track) },
                                    onTogglePlay = viewModel::togglePlayPause,
                                    onNext = viewModel::playNext
                                )
                            }
                            ARGlassPanel(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 14.dp),
                                cornerRadius = 30.dp,
                                elevation = 14.dp
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 8.dp, vertical = 7.dp),
                                    horizontalArrangement = Arrangement.SpaceEvenly,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    ARTab.entries.forEach { tab ->
                                        val selected = currentTab == tab
                                        val icon = when (tab) {
                                            ARTab.Home -> Icons.Rounded.Home
                                            ARTab.Search -> Icons.Rounded.Search
                                            ARTab.Library -> Icons.Rounded.LibraryMusic
                                            ARTab.Profile -> Icons.Rounded.Person
                                        }
                                        Column(
                                            modifier = Modifier
                                                .clip(RoundedCornerShape(20.dp))
                                                .background(if (selected) p.accentSoft else Color.Transparent)
                                                .clickable { currentTab = tab }
                                                .padding(horizontal = 16.dp, vertical = 6.dp),
                                            horizontalAlignment = Alignment.CenterHorizontally
                                        ) {
                                            Icon(icon, contentDescription = tab.label, tint = if (selected) p.accent else p.ink3, modifier = Modifier.size(21.dp))
                                            Text(tab.label, color = if (selected) p.accent else p.ink3, fontSize = 11.sp, fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal)
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                state.toast?.let { msg ->
                    ARGlassPanel(
                        modifier = Modifier
                            .align(Alignment.TopCenter)
                            .statusBarsPadding()
                            .padding(top = 62.dp),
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
