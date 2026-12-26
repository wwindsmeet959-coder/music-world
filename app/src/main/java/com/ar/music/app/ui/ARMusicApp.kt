package com.ar.music.app.ui

import android.Manifest
import android.app.Activity
import android.content.pm.PackageManager
import android.content.res.Configuration
import android.os.Build
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.provider.Settings
import androidx.core.content.FileProvider
import java.io.File
import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.PlaylistAdd
import androidx.compose.material.icons.rounded.QueuePlayNext
import androidx.compose.material.icons.rounded.Radio
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.ar.music.app.BuildConfig
import com.ar.music.app.MainViewModel
import com.ar.music.app.data.Track
import com.ar.music.app.data.remote.AppRelease
import com.ar.music.app.ui.components.DockTab
import com.ar.music.app.ui.components.PinnedSpringBottomChrome
import com.ar.music.app.ui.components.rememberSpringDockController
import com.ar.music.app.ui.glass.ARGlassPanel
import com.ar.music.app.ui.glass.ARStudioBackdrop
import com.ar.music.app.ui.glass.GlobalGlassTouchOverlay
import com.ar.music.app.ui.glass.GlassTouchController
import com.ar.music.app.ui.glass.LocalGlassTouchController
import com.ar.music.app.ui.glass.CoverArtBox
import com.ar.music.app.ui.glass.DualInkTitle
import com.ar.music.app.ui.glass.MonoEyebrow
import com.ar.music.app.ui.glass.StudioIconPill
import com.ar.music.app.ui.glass.rememberDynamicArtColors
import com.ar.music.app.ui.screens.AboutCreatorScreen
import com.ar.music.app.ui.screens.HomeScreen
import com.ar.music.app.ui.screens.LandscapeStandByScreen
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
import com.ar.music.app.ui.theme.ARThemeMode
import com.ar.music.app.ui.theme.LocalARPalette
import com.ar.music.app.ui.theme.LocalDynamicArtColors
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

private data class UpdateNote(
    val id: String,
    val badge: String,
    val title: String,
    val whereToCheck: String,
    val actionLabel: String
)

private val UPDATE_NOTES_BY_VERSION = mapOf(
    4 to listOf(
        UpdateNote(
            id = "home_glass",
            badge = "01 · UI & THEMES",
            title = "Web-Replica Wet Glass, Dual-Ink & 3 Themes",
            whereToCheck = "Curate header: tap OBSIDIAN / TITANIUM / ALABASTER, LIQ, and check the slim Vinyl & Editor's Pick cards.",
            actionLabel = "Check Curate →"
        ),
        UpdateNote(
            id = "dock_haptics",
            badge = "02 · NAVIGATION",
            title = "Movable Liquid-Glass Droplet Dock + Haptics",
            whereToCheck = "Drag finger across bottom bar to slide the glass droplet with haptics, or scroll down to morph into the left orb. Swipe Mini-Player left/right to skip.",
            actionLabel = "Try Dock →"
        ),
        UpdateNote(
            id = "lyrics_studio",
            badge = "03 · LYRICS",
            title = "Editorial Lyrics Studio (4 Modes + Quote PNG)",
            whereToCheck = "Now Playing → Lyrics: switch FOLIO, MONOLITH, MERIDIAN, BOOKLET, nudge Sync Offset, Match Lyrics, or export a 1080×1350 PNG Poster.",
            actionLabel = "Open Player →"
        ),
        UpdateNote(
            id = "eq_beat_wave",
            badge = "04 · AUDIO DSP",
            title = "Live Beat Wave, Hardware Bass Boost & Queue Reorder",
            whereToCheck = "Now Playing → EQ for 5-band sliders + Bass Boost + Live Beat Wave permission; Now Playing → Queue for ↑/↓ track reordering.",
            actionLabel = "Open EQ →"
        ),
        UpdateNote(
            id = "track_menu_downloads",
            badge = "05 · LIBRARY",
            title = "Track Action Sheet (•••) & Offline Downloads Playback",
            whereToCheck = "Tap ••• on any track for Play Next / Radio / Vault / Download. Go to Archive → Downloads and tap any saved track to play offline.",
            actionLabel = "Open Downloads →"
        ),
        UpdateNote(
            id = "creator_monograph",
            badge = "06 · CREATOR",
            title = "Nishant's Monograph Creator Dossier",
            whereToCheck = "Tap the N pill in Curate header (or Aura → About Nishant) to view the redesigned chapters, telemetry monoliths & appreciation counter.",
            actionLabel = "Open Dossier →"
        ),
        UpdateNote(
            id = "backup_settings",
            badge = "07 · PORTABILITY",
            title = "JSON Backup/Restore, Crossfade & Status Bar Fix",
            whereToCheck = "Top status bar icons now adapt cleanly to Dark/Light themes. Aura → Local Backup exports/restores JSON; Settings adds Crossfade.",
            actionLabel = "Open Aura →"
        )
    ),
    5 to listOf(
        UpdateNote(
            id = "adaptive_glass",
            badge = "01 · APPEARANCE",
            title = "Liquid Glass Now Adapts to Your Theme",
            whereToCheck = "Settings → Glass Theme. Glass strength, frost, refraction, reflection and edge depth now tune themselves for Obsidian, Titanium or Alabaster.",
            actionLabel = "Open Settings →"
        )
    ),
    6 to listOf(
        UpdateNote(
            id = "home_holo_lyrics",
            badge = "01 · LIVE LYRICS",
            title = "Holo Lyrics Now Follow the Song on Home",
            whereToCheck = "Play a song with timed lyrics to see the glowing current line in the Home player card. Settings → Lyric Styles lets you choose Sans, Serif or Mono.",
            actionLabel = "Open Home →"
        ),
        UpdateNote(
            id = "visible_play_pause",
            badge = "02 · PLAYBACK",
            title = "Clearer Play and Pause Control",
            whereToCheck = "The Home player card now has a high-contrast circular play/pause button.",
            actionLabel = "Open Home →"
        )
    ),
    7 to listOf(
        UpdateNote(
            id = "standby_landscape",
            badge = "01 · STANDBY",
            title = "Landscape Standby Stage",
            whereToCheck = "Rotate your phone to landscape — a standby clock, date, cover and timed lyrics take over the screen, with transport keys at hand.",
            actionLabel = "Try it: rotate →"
        ),
        UpdateNote(
            id = "player_reliability",
            badge = "02 · PLAYBACK",
            title = "Clear Buffering, Better Errors & Volume Control",
            whereToCheck = "Open Now Playing to see connection progress, a useful playback error, and the new in-player volume slider.",
            actionLabel = "Open Player →"
        ),
        UpdateNote(
            id = "home_player_card",
            badge = "03 · HOME PLAYER",
            title = "A Roomier Vinyl Card with Blended Live Lyrics",
            whereToCheck = "Curate: the larger cover and visibly spinning record sit beside borderless, theme-matched lyrics; the controls fit small screens better.",
            actionLabel = "Open Home →"
        )
    ),
    8 to listOf(
        UpdateNote(
            id = "standby_oled_bars",
            badge = "01 · STANDBY",
            title = "OLED Black Fills the Landscape Safe Areas",
            whereToCheck = "Rotate to landscape standby: the status and navigation bar areas now continue the OLED black background around the full screen.",
            actionLabel = "Try it: rotate →"
        ),
        UpdateNote(
            id = "player_morph",
            badge = "02 · PLAYER",
            title = "Full Player Grows Out of the Mini Player",
            whereToCheck = "Open Now Playing: the full player now fades, slides and scales up from the bottom bar, and shrinks back into it when closed.",
            actionLabel = "Open Player →"
        )
    ),
    9 to listOf(
        UpdateNote(
            id = "folio_sync",
            badge = "01 · LYRICS",
            title = "Lyrics Studio Sync No Longer Interrupts Scrolling",
            whereToCheck = "Open Lyrics Studio: auto-sync of listed lyrics now pauses only when you actually drag the list, so programmatic scrolling (e.g. jump to a lyric) does not pause playback updates.",
            actionLabel = "Open Lyrics Studio →"
        )
    ),
    10 to listOf(
        UpdateNote(
            id = "home_card_glass_crack",
            badge = "01 · HOME",
            title = "Home Player Card Cracks with a Long Press",
            whereToCheck = "Open Home: tap the vinyl player card for a subtle glass react; press and hold it to watch the glass crack and shatter, then self-heal.",
            actionLabel = "Open Home →"
        )
    ),
    11 to listOf(
        UpdateNote(
            id = "home_card_pebble_shatter",
            badge = "01 · HOME",
            title = "Home Player Card Triggers Global Ripple & Shatter",
            whereToCheck = "Open Home: tap the vinyl player card for a pebble-in-water ripple across the screen; press and hold to start jagged glass fracture, then a full shatter with shards.",
            actionLabel = "Open Home →"
        )
    ),
    12 to listOf(
        UpdateNote(
            id = "full_bleed_artwork",
            badge = "01 · PLAYER",
            title = "Cover Pane Can Go Full-bleed with Ambient Glow",
            whereToCheck = "Open Now Playing: the cover pane gains a full-bleed artwork background with a dark readability scrim and soft ambient light blooms when toggled from its toolbar icon.",
            actionLabel = "Open Player →"
        )
    ),
    13 to listOf(
        UpdateNote(
            id = "touch_guard",
            badge = "01 · PLAYER",
            title = "Touch Guard Blocks Leaks and Up Next Is Never Empty",
            whereToCheck = "Open Now Playing: the overlay now blocks accidental taps that would otherwise leak through to the home/search background; playing a single song or short search result fills Up Next from related tracks.",
            actionLabel = "Open Player →"
        )
    ),
    14 to listOf(
        UpdateNote(
            id = "taste_adapt",
            badge = "01 · RECOMMEND",
            title = "Adaptive Taste: Search Ranks and Suggestions Match Your Listening",
            whereToCheck = "Open Search: results are ranked by your taste profile (artists, moods, tokens from recent/liked tracks); Up Next suggestions adapt to those tastes and fill the queue as you listen.",
            actionLabel = "Try it: search →"
        )
    ),
    15 to listOf(
        UpdateNote(
            id = "crossfade_rules",
            badge = "01 · PLAYER",
            title = "Crossfade Follows AETHER Rules",
            whereToCheck = "Settings: crossfade choices 2-12 s; the outgoing song's volume now fades with the equal-power curve (cos/sin), and one-repeat never crossfades.",
            actionLabel = "Open Settings →"
        )
    )
)

/**
 * Opens a downloaded update APK with the system installer. Without the install permission
 * (Android 8+) the app-settings page is opened instead; any failure falls back to the
 * release page in the browser.
 */
private fun openApkInstaller(context: Context, file: File, fallbackUrl: String) {
    try {
        if (Build.VERSION.SDK_INT >= 26 && !context.packageManager.canRequestPackageInstalls()) {
            val settingsIntent = Intent(
                Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES,
                Uri.parse("package:${context.packageName}"),
            ).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            context.startActivity(settingsIntent)
            return
        }
        val uri = FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", file)
        val intent = Intent(Intent.ACTION_VIEW).apply {
            setDataAndType(uri, "application/vnd.android.package-archive")
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        context.startActivity(intent)
    } catch (_: Throwable) {
        try {
            if (fallbackUrl.isNotBlank()) {
                context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(fallbackUrl)))
            }
        } catch (_: Throwable) {
        }
    }
}

@Composable
fun ARMusicApp(viewModel: MainViewModel = hiltViewModel()) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val waveform by viewModel.audioWaveform.collectAsStateWithLifecycle()
    val sleepTimerMinutes by viewModel.sleepTimerMinutesLeft.collectAsStateWithLifecycle()
    val systemDark = isSystemInDarkTheme()

    val themeMode = when (state.settings.theme) {
        "dark" -> ARThemeMode.OBSIDIAN
        "titanium" -> ARThemeMode.TITANIUM
        "light" -> ARThemeMode.ALABASTER
        else -> if (systemDark) ARThemeMode.OBSIDIAN else ARThemeMode.ALABASTER
    }
    val isDarkBar = themeMode != ARThemeMode.ALABASTER

    val context = LocalContext.current
    val haptics = LocalHapticFeedback.current
    val scope = rememberCoroutineScope()

    // The update channel, asked on every launch: shown until updated (or dismissed for this
    // launch with "Later" — next launch asks again; once installed it is no longer newer).
    var pendingUpdate by remember { mutableStateOf<AppRelease?>(null) }
    var updateDismissed by remember { mutableStateOf(false) }
    var updateProgress by remember { mutableStateOf<Float?>(null) }
    var updateError by remember { mutableStateOf<String?>(null) }
    LaunchedEffect(Unit) {
        pendingUpdate = viewModel.checkForUpdate()
    }
    pendingUpdate?.takeIf { !updateDismissed }?.let { release ->
        AlertDialog(
            onDismissRequest = { updateDismissed = true },
            title = { Text(text = release.name.ifBlank { "Update available" }) },
            text = {
                Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
                    Text(text = "Version ${release.tag.removePrefix("v")} is ready. Here's what changed:")
                    if (release.notes.isNotBlank()) {
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(text = release.notes)
                    }
                    if (updateProgress != null) {
                        Spacer(modifier = Modifier.height(14.dp))
                        LinearProgressIndicator(progress = { updateProgress ?: 0f })
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(text = "Downloading update… ${((updateProgress ?: 0f) * 100).toInt()}%")
                    }
                    if (updateError != null) {
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(text = updateError ?: "")
                    }
                }
            },
            confirmButton = {
                TextButton(
                    enabled = updateProgress == null,
                    onClick = {
                        updateError = null
                        scope.launch {
                            updateProgress = 0f
                            val file = viewModel.downloadUpdate(release) { progress ->
                                updateProgress = progress
                            }
                            updateProgress = null
                            if (file != null) {
                                updateDismissed = true
                                openApkInstaller(context, file, release.htmlUrl)
                            } else {
                                updateError = "The download didn't finish. Check your connection and try again."
                            }
                        }
                    },
                ) { Text(text = if (updateProgress != null) "Downloading…" else "Update now") }
            },
            dismissButton = {
                TextButton(onClick = { updateDismissed = true }) { Text(text = "Later") }
            },
        )
    }

    // FIX: Always keep Android status bar & navigation bar icons crisp and readable in Obsidian, Titanium, and Alabaster!
    SideEffect {
        val activity = context as? ComponentActivity ?: return@SideEffect
        val transparent = android.graphics.Color.TRANSPARENT
        if (isDarkBar) {
            activity.enableEdgeToEdge(
                statusBarStyle = SystemBarStyle.dark(transparent),
                navigationBarStyle = SystemBarStyle.dark(transparent)
            )
        } else {
            activity.enableEdgeToEdge(
                statusBarStyle = SystemBarStyle.light(transparent, transparent),
                navigationBarStyle = SystemBarStyle.light(transparent, transparent)
            )
        }
    }

    // FIX: Runtime Permissions — POST_NOTIFICATIONS (Android 13+) + RECORD_AUDIO (Live Beat Wave Visualizer)
    var visualizerGranted by remember {
        mutableStateOf(
            ContextCompat.checkSelfPermission(context, Manifest.permission.RECORD_AUDIO) == PackageManager.PERMISSION_GRANTED
        )
    }

    val notificationPermLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { _ -> }

    val visualizerPermLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        visualizerGranted = granted
        viewModel.setVisualizerPermission(granted)
        if (granted) {
            viewModel.showToast("Live audio beat wave enabled")
        }
    }

    LaunchedEffect(Unit) {
        viewModel.setVisualizerPermission(visualizerGranted)
    }

    LaunchedEffect(state.showLaunch, state.showOnboarding) {
        if (!state.showLaunch && !state.showOnboarding && Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            val granted = ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.POST_NOTIFICATIONS
            ) == PackageManager.PERMISSION_GRANTED
            if (!granted) {
                notificationPermLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
            }
        }
    }

    val dynamicArt = rememberDynamicArtColors(
        state.currentTrack ?: state.recentTracks.firstOrNull() ?: state.homeFeed.featured
    )

    ARMusicTheme(
        themeMode = themeMode,
        liquidGlassEnabled = state.settings.glassIntensity >= 0.45f,
        dynamicArt = dynamicArt
    ) {
        val glassTouchController = remember { GlassTouchController() }
        val configuration = LocalConfiguration.current
        val isLandscape = configuration.orientation == Configuration.ORIENTATION_LANDSCAPE ||
            configuration.screenWidthDp > configuration.screenHeightDp

        var currentTab by rememberSaveable { mutableStateOf(DockTab.Home) }
        var libraryInitialTab by remember { mutableStateOf<String?>(null) }
        val tabBackStack = remember { mutableStateListOf<DockTab>() }
        var settingsOpen by remember { mutableStateOf(false) }
        var aboutCreatorOpen by remember { mutableStateOf(false) }
        var playerOpen by remember { mutableStateOf(false) }
        var activePlayerPane by remember { mutableStateOf("cover") } // cover | lyrics | eq | sleep | queue
        var quotePosterOpen by remember { mutableStateOf(false) }
        var trackActionTarget by remember { mutableStateOf<Track?>(null) }
        var trackForPlaylistPicker by remember { mutableStateOf<Track?>(null) }
        // New release notes appear once per version after launch; manual shortcuts can reopen them.
        var forceShowUpdateNotes by rememberSaveable { mutableStateOf(false) }
        var autoShownThisSession by rememberSaveable { mutableStateOf(false) }
        var showUpdateNotesPopup by rememberSaveable { mutableStateOf(false) }

        LaunchedEffect(
            state.showLaunch,
            state.showOnboarding,
            state.settings.lastSeenReleaseNotesVersionCode,
            state.settings.v4ChecklistShownOnce,
        ) {
            if (!state.showLaunch && !state.showOnboarding && !autoShownThisSession) {
                val seenVersion = state.settings.lastSeenReleaseNotesVersionCode.takeIf { it > 0 }
                    ?: if (state.settings.v4ChecklistShownOnce) 4 else 0
                val currentVersion = BuildConfig.VERSION_CODE
                if (seenVersion < currentVersion && UPDATE_NOTES_BY_VERSION[currentVersion].orEmpty().isNotEmpty()) {
                    autoShownThisSession = true
                    showUpdateNotesPopup = true
                } else if (state.settings.lastSeenReleaseNotesVersionCode != currentVersion) {
                    viewModel.updateSettings(state.settings.copy(lastSeenReleaseNotesVersionCode = currentVersion))
                }
            }
        }
        val dockController = rememberSpringDockController()

        // Home screen double-swipe exit guard (2.0s countdown + bounce + haptics)
        var exitArmedUntilMs by remember { mutableLongStateOf(0L) }
        var showExitGuardPill by remember { mutableStateOf(false) }
        val exitBarProgress = remember { Animatable(0f) }
        val homeBounceX = remember { Animatable(0f) }
        var exitGuardJob by remember { mutableStateOf<Job?>(null) }

        fun navigateToTab(target: DockTab) {
            if (target == currentTab) return
            tabBackStack.remove(currentTab)
            tabBackStack.add(currentTab)
            if (tabBackStack.size > 6) tabBackStack.removeAt(0)
            currentTab = target
            dockController.expand(lockScrollMs = 300L)
        }

        fun ensureTrackAndOpenPlayer(targetPane: String) {
            val active = state.currentTrack ?: state.recentTracks.firstOrNull() ?: state.homeFeed.featured
            if (active != null) {
                if (state.currentTrack == null) {
                    viewModel.playTrack(active, state.recentTracks.ifEmpty { listOf(active) })
                }
                activePlayerPane = targetPane
                playerOpen = true
            } else {
                viewModel.showToast("Play any song first to open Now Playing")
            }
        }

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
                showUpdateNotesPopup -> {
                    showUpdateNotesPopup = false
                    forceShowUpdateNotes = false
                    viewModel.updateSettings(state.settings.copy(lastSeenReleaseNotesVersionCode = BuildConfig.VERSION_CODE))
                }
                quotePosterOpen -> {
                    quotePosterOpen = false
                }
                trackForPlaylistPicker != null -> {
                    trackForPlaylistPicker = null
                }
                trackActionTarget != null -> {
                    trackActionTarget = null
                }
                playerOpen && activePlayerPane != "cover" -> {
                    activePlayerPane = "cover"
                }
                playerOpen -> {
                    playerOpen = false
                }
                aboutCreatorOpen -> {
                    aboutCreatorOpen = false
                }
                settingsOpen -> {
                    settingsOpen = false
                }
                currentTab != DockTab.Home -> {
                    val prev = if (tabBackStack.isNotEmpty()) {
                        tabBackStack.removeAt(tabBackStack.lastIndex)
                    } else {
                        DockTab.Home
                    }
                    currentTab = prev
                    dockController.expand(lockScrollMs = 300L)
                }
                else -> {
                    val now = System.currentTimeMillis()
                    if (now < exitArmedUntilMs) {
                        exitGuardJob?.cancel()
                        showExitGuardPill = false
                        (context as? Activity)?.finish()
                    } else {
                        exitArmedUntilMs = now + 2000L
                        showExitGuardPill = true
                        haptics.performHapticFeedback(HapticFeedbackType.LongPress)
                        exitGuardJob?.cancel()
                        exitGuardJob = scope.launch {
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
            CompositionLocalProvider(LocalGlassTouchController provides glassTouchController) {
            ARStudioBackdrop(ambientGlow = 0.85f) {
                val p = LocalARPalette.current
                val art = LocalDynamicArtColors.current

                // Track Overflow Action Sheet (••• -> Play Next, Start Radio, Add to Queue, Add to Vault, Download)
                trackActionTarget?.let { target ->
                    AlertDialog(
                        onDismissRequest = { trackActionTarget = null },
                        containerColor = p.bgTop,
                        title = {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                CoverArtBox(url = target.artworkUrl, title = target.title, size = 42.dp, cornerRadius = 10.dp)
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(target.title, color = p.ink, fontSize = 15.sp, fontWeight = FontWeight.SemiBold, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                    Text(target.artistLineDisplay, color = p.ink3, fontSize = 12.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                }
                            }
                        },
                        text = {
                            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                TrackActionOption(Icons.Rounded.QueuePlayNext, "Play Next") {
                                    viewModel.playNextTrack(target)
                                    trackActionTarget = null
                                }
                                TrackActionOption(Icons.Rounded.Radio, "Start Song Radio") {
                                    viewModel.playRadio(target)
                                    trackActionTarget = null
                                }
                                TrackActionOption(Icons.Rounded.Add, "Add to End of Queue") {
                                    viewModel.addToQueue(target)
                                    trackActionTarget = null
                                }
                                TrackActionOption(Icons.Rounded.PlaylistAdd, "Add to Vault Folder") {
                                    trackActionTarget = null
                                    trackForPlaylistPicker = target
                                }
                                TrackActionOption(
                                    Icons.Rounded.Download,
                                    if (target.id in state.downloadedIds) "Already Downloaded Offline" else "Download Offline"
                                ) {
                                    viewModel.downloadTrack(target)
                                    trackActionTarget = null
                                }
                            }
                        },
                        confirmButton = {
                            TextButton(onClick = { trackActionTarget = null }) {
                                Text("Close", color = art.primary, fontWeight = FontWeight.SemiBold)
                            }
                        }
                    )
                }

                // Add-to-Playlist Vault Folder Picker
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
                                Text("Close", color = art.primary, fontWeight = FontWeight.SemiBold)
                            }
                        }
                    )
                }

                if (isLandscape && !state.showLaunch && !state.showOnboarding) {
                    LandscapeStandByScreen(
                        track = state.currentTrack ?: state.recentTracks.firstOrNull() ?: state.homeFeed.featured,
                        isPlaying = state.isPlaying,
                        reducedMotion = state.settings.reducedMotion,
                        positionMs = state.positionMs,
                        lyrics = state.lyrics,
                        onTogglePlay = viewModel::togglePlayPause,
                        onPrev = viewModel::playPrevious,
                        onNext = viewModel::playNext,
                        modifier = Modifier
                    )
                } else when {
                    aboutCreatorOpen -> AboutCreatorScreen(
                        onClose = { aboutCreatorOpen = false },
                        modifier = Modifier.statusBarsPadding().navigationBarsPadding()
                    )

                    settingsOpen -> SettingsScreen(
                        settings = state.settings,
                        visualizerGranted = visualizerGranted,
                        onRequestVisualizerPermission = {
                            visualizerPermLauncher.launch(Manifest.permission.RECORD_AUDIO)
                        },
                        onOpenUpdateNotes = {
                            settingsOpen = false
                            forceShowUpdateNotes = true
                        },
                        onUpdate = viewModel::updateSettings,
                        onResetAll = viewModel::resetSettings,
                        onClose = { settingsOpen = false },
                        accountSignedIn = state.accountSignedIn,
                        onAccountResult = viewModel::refreshAccountState,
                        onSignOut = viewModel::signOut,
                        onSyncLiked = viewModel::syncLikedFromAccount,
                        modifier = Modifier.statusBarsPadding().navigationBarsPadding()
                    )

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
                                    lyrics = state.lyrics,
                                    isLoadingLyrics = state.isLoadingLyrics,
                                    onRetryLyrics = { viewModel.refetchLyrics() },
                                    positionMs = state.positionMs,
                                    holoLyricFont = state.settings.holoLyricFont,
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
                                    onMoreTrack = { trackActionTarget = it },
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
                                    onJumpToLibrary = {
                                        libraryInitialTab = null
                                        navigateToTab(DockTab.Library)
                                    },
                                    isLiquidGlass = state.settings.glassIntensity >= 0.45f,
                                    onToggleGlassMode = {
                                        val nextLiquid = state.settings.glassIntensity < 0.45f
                                        viewModel.updateSettings(
                                            state.settings.copy(
                                                glassIntensity = if (nextLiquid) 0.68f else 0.30f
                                            )
                                        )
                                    },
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
                                    onMoreTrack = { trackActionTarget = it }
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
                                    initialTab = libraryInitialTab,
                                    onPlayTrack = { track, list -> viewModel.playTrack(track, list) },
                                    onPlayDownloaded = { rec, all -> viewModel.playDownloadedRecord(rec, all) },
                                    onToggleLike = { viewModel.toggleLike(it) },
                                    onAddToQueue = viewModel::addToQueue,
                                    onMoreTrack = { trackActionTarget = it },
                                    onCreatePlaylist = viewModel::createPlaylist,
                                    onDeletePlaylist = viewModel::deletePlaylist,
                                    onRemoveFromPlaylist = viewModel::removeFromPlaylist,
                                    onDownload = viewModel::downloadTrack,
                                    onRemoveDownload = viewModel::removeDownload,
                                    localTracks = state.localTracks,
                                    localAudioGranted = state.localAudioGranted,
                                    onLocalPermissionResult = viewModel::onLocalPermissionResult,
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
                                    onExportBackup = viewModel::exportBackupToUri,
                                    onImportBackup = viewModel::importBackupFromUri,
                                    onOpenUpdateNotes = { forceShowUpdateNotes = true },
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
                            onPrev = viewModel::playPrevious,
                            onNext = viewModel::playNext,
                            modifier = Modifier.align(Alignment.BottomCenter)
                        )
                    }
                }

                // LAUNCH POPUP: "Where Work Is Done" Interactive Inspection Checklist
                if (showUpdateNotesPopup || forceShowUpdateNotes) {
                    UpdateNotesOverlay(
                        items = UPDATE_NOTES_BY_VERSION[BuildConfig.VERSION_CODE].orEmpty(),
                        versionName = BuildConfig.VERSION_NAME,
                        onJumpTo = { itemId ->
                            showUpdateNotesPopup = false
                            forceShowUpdateNotes = false
                            viewModel.updateSettings(state.settings.copy(lastSeenReleaseNotesVersionCode = BuildConfig.VERSION_CODE))
                            when (itemId) {
                                "adaptive_glass" -> {
                                    settingsOpen = true
                                }
                                "home_holo_lyrics", "visible_play_pause" -> {
                                    currentTab = DockTab.Home
                                }
                                "home_glass" -> {
                                    currentTab = DockTab.Home
                                    dockController.expand(lockScrollMs = 300L)
                                }
                                "dock_haptics" -> {
                                    currentTab = DockTab.Home
                                    dockController.expand(lockScrollMs = 300L)
                                    viewModel.showToast("Slide finger across bottom bar or scroll down!")
                                }
                                "lyrics_studio", "folio_sync" -> ensureTrackAndOpenPlayer("lyrics")
                                "home_card_glass_crack" -> {
                                    currentTab = DockTab.Home
                                }
                                "home_card_pebble_shatter" -> {
                                    currentTab = DockTab.Home
                                }
                                "full_bleed_artwork" -> ensureTrackAndOpenPlayer("cover")
                                "touch_guard" -> ensureTrackAndOpenPlayer("cover")
                                "eq_beat_wave" -> ensureTrackAndOpenPlayer("eq")
                                "track_menu_downloads" -> {
                                    libraryInitialTab = "Downloads"
                                    navigateToTab(DockTab.Library)
                                }
                                "creator_monograph" -> {
                                    aboutCreatorOpen = true
                                }
                                "backup_settings" -> {
                                    navigateToTab(DockTab.Profile)
                                }
                                "standby_landscape" -> {
                                    viewModel.showToast("Rotate your phone to landscape to see Standby")
                                }
                                "player_reliability", "player_morph" -> ensureTrackAndOpenPlayer("cover")
                                "home_player_card" -> {
                                    currentTab = DockTab.Home
                                }
                            }
                        },
                        onCloseOnce = {
                            showUpdateNotesPopup = false
                            forceShowUpdateNotes = false
                            viewModel.updateSettings(state.settings.copy(lastSeenReleaseNotesVersionCode = BuildConfig.VERSION_CODE))
                        },
                        onDontShowAgain = {
                            showUpdateNotesPopup = false
                            forceShowUpdateNotes = false
                            viewModel.updateSettings(state.settings.copy(lastSeenReleaseNotesVersionCode = BuildConfig.VERSION_CODE))
                        }
                    )
                }

                // Touch-blocking scrim so accidental taps cannot leak through to the home/search background
                if (playerOpen && state.currentTrack != null && !isLandscape && !state.showLaunch && !state.showOnboarding) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .clickable(
                                interactionSource = remember { MutableInteractionSource() },
                                indication = null,
                                onClick = {}
                            )
                    )
                }

                // Fluid Mini-Player <-> Full Player expand/shrink overlay
                AnimatedVisibility(
                    visible = playerOpen && state.currentTrack != null && !isLandscape && !state.showLaunch && !state.showOnboarding,
                    enter = fadeIn(tween(durationMillis = 260, easing = FastOutSlowInEasing)) +
                        slideInVertically(
                            animationSpec = tween(durationMillis = 360, easing = FastOutSlowInEasing),
                            initialOffsetY = { fullHeight -> (fullHeight * 0.22f).toInt() }
                        ) +
                        scaleIn(
                            animationSpec = tween(durationMillis = 360, easing = FastOutSlowInEasing),
                            initialScale = 0.86f,
                            transformOrigin = TransformOrigin(0.5f, 0.92f)
                        ),
                    exit = fadeOut(tween(durationMillis = 220, easing = FastOutSlowInEasing)) +
                        slideOutVertically(
                            animationSpec = tween(durationMillis = 300, easing = FastOutSlowInEasing),
                            targetOffsetY = { fullHeight -> (fullHeight * 0.22f).toInt() }
                        ) +
                        scaleOut(
                            animationSpec = tween(durationMillis = 300, easing = FastOutSlowInEasing),
                            targetScale = 0.84f,
                            transformOrigin = TransformOrigin(0.5f, 0.92f)
                        )
                ) {
                    val active = state.currentTrack ?: return@AnimatedVisibility
                    PlayerOverlayScreen(
                        track = active,
                        queue = state.queue,
                        bitrateLabel = state.bitrateLabel,
                        isPlaying = state.isPlaying,
                        isBuffering = state.isBuffering,
                        isLiked = active.id in state.likedIds,
                        isDownloaded = active.id in state.downloadedIds,
                        shuffleEnabled = state.shuffle,
                        repeatMode = state.repeat,
                        settings = state.settings,
                        positionMs = state.positionMs,
                        durationMs = state.durationMs,
                        audioWaveform = waveform,
                        visualizerGranted = visualizerGranted,
                        onRequestVisualizerPermission = {
                            visualizerPermLauncher.launch(Manifest.permission.RECORD_AUDIO)
                        },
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
                        onMoveQueueTrack = viewModel::moveQueueItem,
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

                // Full-screen Pebble-in-Water Ripple & Scattered Glass Shatter Overlay
                GlobalGlassTouchOverlay(controller = glassTouchController)

                // Double-Swipe Home Exit Guard Pill with 2.0s Depleting Hairline Bar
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
                                    .background(p.line)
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
}

@Composable
private fun TrackActionOption(
    icon: ImageVector,
    label: String,
    onClick: () -> Unit
) {
    val p = LocalARPalette.current
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .clickable(onClick = onClick)
            .padding(horizontal = 10.dp, vertical = 11.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Icon(icon, contentDescription = null, tint = p.ink, modifier = Modifier.size(19.dp))
        Text(label, color = p.ink, fontSize = 14.sp, fontWeight = FontWeight.Medium)
    }
}

@Composable
private fun UpdateNotesOverlay(
    items: List<UpdateNote>,
    versionName: String,
    onJumpTo: (String) -> Unit,
    onCloseOnce: () -> Unit,
    onDontShowAgain: () -> Unit
) {
    val p = LocalARPalette.current
    val art = LocalDynamicArtColors.current

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black.copy(alpha = 0.78f))
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(horizontal = 16.dp, vertical = 20.dp),
        contentAlignment = Alignment.Center
    ) {
        ARGlassPanel(
            modifier = Modifier.fillMaxWidth().fillMaxHeight(0.86f),
            cornerRadius = 28.dp,
            elevation = 20.dp
        ) {
            Column(
                modifier = Modifier.fillMaxSize().padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top
                ) {
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                        MonoEyebrow(text = "AR MUSIC v$versionName · WHAT'S NEW", color = art.primary)
                        DualInkTitle(
                            text = "What Changed",
                            fontSize = 23.sp,
                            lineHeight = 27.sp,
                            isHeader = true,
                            seed = 4
                        )
                        Text(
                            text = "Tap a card below to explore what changed in this release.",
                            color = p.ink2,
                            fontSize = 12.sp
                        )
                    }
                    StudioIconPill(onClick = onCloseOnce) {
                        Icon(Icons.Rounded.Close, contentDescription = "Close popup", tint = p.ink, modifier = Modifier.size(17.dp))
                    }
                }

                HorizontalDivider(color = p.line, thickness = 0.7.dp)

                LazyColumn(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(items, key = { it.id }) { item ->
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(18.dp))
                                .background(p.ink.copy(alpha = 0.055f))
                                .border(0.75.dp, p.glassBorder.copy(alpha = 0.75f), RoundedCornerShape(18.dp))
                                .clickable { onJumpTo(item.id) }
                                .padding(13.dp)
                        ) {
                            Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        Icon(Icons.Rounded.CheckCircle, contentDescription = null, tint = p.good, modifier = Modifier.size(14.dp))
                                        Text(item.badge, color = art.primary, fontFamily = ARMono, fontSize = 9.sp, letterSpacing = 1.1.sp, fontWeight = FontWeight.SemiBold)
                                    }
                                    Box(
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(999.dp))
                                            .background(p.ink)
                                            .padding(horizontal = 9.dp, vertical = 3.dp)
                                    ) {
                                        Text(item.actionLabel, color = p.sky, fontFamily = ARMono, fontSize = 8.5.sp, fontWeight = FontWeight.Bold)
                                    }
                                }
                                Text(item.title, color = p.ink, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
                                Text(item.whereToCheck, color = p.ink2, fontSize = 11.8.sp, lineHeight = 16.5.sp)
                            }
                        }
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TextButton(
                        onClick = onDontShowAgain,
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Don't show on launch", color = p.ink3, fontSize = 11.5.sp)
                    }
                    Button(
                        onClick = onCloseOnce,
                        colors = ButtonDefaults.buttonColors(containerColor = p.ink, contentColor = p.sky),
                        shape = RoundedCornerShape(999.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Start Checking", fontSize = 12.5.sp, fontWeight = FontWeight.SemiBold)
                    }
                }
            }
        }
    }
}
