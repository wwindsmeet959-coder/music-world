package com.ar.music.app.ui.screens

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Bedtime
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.Equalizer
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.FavoriteBorder
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.FullscreenExit
import androidx.compose.material.icons.rounded.Fullscreen
import androidx.compose.animation.fadeOut
import androidx.compose.animation.fadeIn
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.material.icons.rounded.KeyboardArrowDown
import androidx.compose.material.icons.rounded.KeyboardArrowUp
import androidx.compose.material.icons.rounded.Lyrics
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.PlaylistAdd
import androidx.compose.material.icons.rounded.QueueMusic
import androidx.compose.material.icons.rounded.Repeat
import androidx.compose.material.icons.rounded.RepeatOne
import androidx.compose.material.icons.rounded.Shuffle
import androidx.compose.material.icons.rounded.SkipNext
import androidx.compose.material.icons.rounded.SkipPrevious
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material.icons.rounded.VolumeOff
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.ColorMatrix
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.ar.music.app.data.LyricsDoc
import com.ar.music.app.data.Settings
import com.ar.music.app.data.Track
import com.ar.music.app.data.formatDuration
import com.ar.music.app.ui.components.DynamicWaveScrubber
import com.ar.music.app.ui.components.EditorialLyricsStudio
import com.ar.music.app.ui.glass.ARGlassPanel
import com.ar.music.app.ui.glass.CoverArtBox
import com.ar.music.app.ui.glass.DualInkTitle
import com.ar.music.app.ui.glass.GlassChip
import com.ar.music.app.ui.glass.StudioIconPill
import com.ar.music.app.ui.theme.ARMono
import com.ar.music.app.ui.theme.ARSerif
import com.ar.music.app.ui.theme.LocalARPalette
import com.ar.music.app.ui.theme.LocalDynamicArtColors
import kotlinx.coroutines.launch
import kotlin.math.abs

private enum class CoverFilter(val label: String) {
    ORIGINAL("ORIG"),
    MONO("MONO"),
    HALFTONE("HALFTONE"),
    DITHER("DITHER"),
    NOIR("NOIR")
}

private val EQ_BAND_LABELS = listOf("60Hz", "240Hz", "1kHz", "3.5kHz", "9kHz")

/**
 * Soft light from the cover itself, orbiting behind it (AETHER's cover light): two radial
 * glows in the artwork's own colours, drifting slowly while the stage is seen. Still when
 * reduced motion is on.
 */
@Composable
private fun CoverAmbientGlow(modifier: Modifier = Modifier, reducedMotion: Boolean = false) {
    val art = LocalDynamicArtColors.current
    val transition = rememberInfiniteTransition(label = "coverGlow")
    val phase by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(9000, easing = LinearEasing), RepeatMode.Reverse),
        label = "phase",
    )
    val t = if (reducedMotion) 0.35f else phase
    Canvas(modifier = modifier) {
        val cx = size.width / 2f
        val cy = size.height / 2f
        val radius = kotlin.math.max(size.width, size.height) * 0.62f
        val angle = t * 2f * kotlin.math.PI.toFloat()
        val first = Offset(
            cx + kotlin.math.cos(angle) * size.width * 0.16f,
            cy + kotlin.math.sin(angle) * size.height * 0.16f,
        )
        val second = Offset(
            cx - kotlin.math.cos(angle) * size.width * 0.20f,
            cy - kotlin.math.sin(angle) * size.height * 0.13f,
        )
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(art.primary.copy(alpha = 0.55f), Color.Transparent),
                center = first,
                radius = radius,
            ),
            radius = radius,
            center = first,
        )
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(art.glow.copy(alpha = 0.45f), Color.Transparent),
                center = second,
                radius = radius * 0.85f,
            ),
            radius = radius * 0.85f,
            center = second,
        )
    }
}

@Composable
fun PlayerOverlayScreen(
    track: Track,
    queue: List<Track>,
    bitrateLabel: String,
    isPlaying: Boolean,
    isBuffering: Boolean,
    isLiked: Boolean,
    isDownloaded: Boolean,
    shuffleEnabled: Boolean,
    repeatMode: String,
    settings: Settings,
    positionMs: Long,
    durationMs: Long,
    audioWaveform: FloatArray,
    visualizerGranted: Boolean,
    onRequestVisualizerPermission: () -> Unit,
    sleepTimerMinutesLeft: Int?,
    lyrics: LyricsDoc?,
    isLoadingLyrics: Boolean,
    playbackError: String?,
    activePane: String,
    onActivePaneChange: (String) -> Unit,
    quotePosterOpen: Boolean,
    onQuotePosterOpenChange: (Boolean) -> Unit,
    onClose: () -> Unit,
    onTogglePlay: () -> Unit,
    onToggleLike: () -> Unit,
    onToggleShuffle: () -> Unit,
    onToggleRepeat: () -> Unit,
    onCycleSpeed: () -> Unit,
    onVolumeChange: (Float) -> Unit,
    onSelectLyricStyle: (String) -> Unit,
    onRefetchLyrics: (String?, String?) -> Unit,
    onShowToast: (String) -> Unit,
    onUpdateSettings: (Settings) -> Unit,
    onSetSleepTimer: (Int?) -> Unit,
    onSelectQueueTrack: (Track) -> Unit,
    onMoveQueueTrack: (Int, Int) -> Unit = { _, _ -> },
    onRemoveQueueTrack: (Int) -> Unit = {},
    onClearUpcoming: () -> Unit = {},
    onAddToPlaylist: (Track) -> Unit = {},
    onDownload: () -> Unit,
    onRetry: () -> Unit,
    onPrev: () -> Unit,
    onNext: () -> Unit,
    onSeek: (Long) -> Unit,
    modifier: Modifier = Modifier
) {
    if (activePane == "lyrics") {
        EditorialLyricsStudio(
            track = track,
            lyrics = lyrics,
            isLoading = isLoadingLyrics,
            isPlaying = isPlaying,
            positionMs = positionMs,
            durationMs = durationMs,
            playbackSpeed = settings.playbackSpeed,
            lyricStyle = settings.lyricStyle,
            quotePosterOpen = quotePosterOpen,
            onQuotePosterOpenChange = onQuotePosterOpenChange,
            onSelectStyle = onSelectLyricStyle,
            onSeekToMs = onSeek,
            onTogglePlay = onTogglePlay,
            onRefetchLyrics = onRefetchLyrics,
            onShowToast = onShowToast,
            onClose = { onActivePaneChange("cover") },
            modifier = modifier
        )
        return
    }

    val p = LocalARPalette.current
    val art = LocalDynamicArtColors.current
    val haptics = LocalHapticFeedback.current
    val scope = rememberCoroutineScope()
    var coverFilter by remember { mutableStateOf(CoverFilter.ORIGINAL) }
    var fullBleedArtwork by remember { mutableStateOf(false) }
    var dragFraction by remember(track.id) { mutableStateOf<Float?>(null) }
    var volumeDraft by remember(settings.volume, settings.muted) {
        mutableFloatStateOf(if (settings.muted) 0f else settings.volume.coerceIn(0f, 1f))
    }
    val compactPlayer = LocalConfiguration.current.screenHeightDp < 720
    val coverWidthFraction = if (compactPlayer) 0.66f else 0.84f

    // Cover swipe-to-skip (horizontal) & pull-down-to-dismiss (vertical) springs
    val coverDragX = remember { Animatable(0f) }
    val overlayDragY = remember { Animatable(0f) }

    val dragProgress = (overlayDragY.value / 720f).coerceIn(0f, 1f)
    val dragScale = 1f - dragProgress * 0.14f

    Box(
        modifier = modifier
            .fillMaxSize()
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = {}
            )
            .graphicsLayer {
                translationY = overlayDragY.value.coerceAtLeast(0f)
                scaleX = dragScale
                scaleY = dragScale
            }
            .clip(RoundedCornerShape((dragProgress * 32f).dp))
            .background(
                Brush.verticalGradient(
                    listOf(
                        art.glow.copy(alpha = if (p.isDark) 0.42f else 0.16f),
                        p.bgTop,
                        p.bgBottom
                    )
                )
            )
    ) {
        // Full-bleed artwork background + soft colored ambient light wash
        AnimatedVisibility(
            visible = fullBleedArtwork && activePane == "cover",
            enter = fadeIn(tween(340)),
            exit = fadeOut(tween(260))
        ) {
            Box(modifier = Modifier.fillMaxSize()) {
                FilteredCoverArt(
                    url = track.artworkUrl,
                    title = track.title,
                    filter = coverFilter,
                    modifier = Modifier.fillMaxSize()
                )
                // Soft ambient colored light blooms (crimson/primary/glow) for mood depth
                CoverAmbientGlow(
                    modifier = Modifier.fillMaxSize(),
                    reducedMotion = settings.reducedMotion
                )
                // Dark readability scrim behind title, scrubber & transport controls
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                listOf(
                                    Color.Black.copy(alpha = 0.42f),
                                    art.glow.copy(alpha = 0.28f),
                                    Color.Black.copy(alpha = 0.68f),
                                    Color.Black.copy(alpha = 0.88f)
                                )
                            )
                        )
                )
            }
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp, vertical = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Top bar: Close | Studio Telemetry | Add to Playlist
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                StudioIconPill(onClick = onClose) {
                    Icon(Icons.Rounded.KeyboardArrowDown, contentDescription = "Close player", tint = p.ink, modifier = Modifier.size(22.dp))
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        "NOW PLAYING · STUDIO",
                        color = art.primary,
                        fontFamily = ARMono,
                        fontSize = 10.sp,
                        letterSpacing = 1.5.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                    if (isBuffering) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                            CircularProgressIndicator(color = art.primary, modifier = Modifier.size(11.dp), strokeWidth = 1.4.dp)
                            Text("CONNECTING TO AUDIO", color = p.ink2, fontFamily = ARMono, fontSize = 8.sp, letterSpacing = 0.5.sp, maxLines = 1)
                        }
                    } else {
                        Text(bitrateLabel, color = p.ink2, fontSize = 11.5.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                    }
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                    if (activePane == "cover") {
                        StudioIconPill(onClick = {
                            haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                            fullBleedArtwork = !fullBleedArtwork
                        }) {
                            Icon(
                                imageVector = if (fullBleedArtwork) Icons.Rounded.FullscreenExit else Icons.Rounded.Fullscreen,
                                contentDescription = if (fullBleedArtwork) "Exit full artwork" else "Full artwork",
                                tint = if (fullBleedArtwork) art.primary else p.ink,
                                modifier = Modifier.size(19.dp)
                            )
                        }
                    }
                    StudioIconPill(onClick = { onAddToPlaylist(track) }) {
                        Icon(Icons.Rounded.PlaylistAdd, contentDescription = "Add to playlist", tint = p.ink, modifier = Modifier.size(19.dp))
                    }
                }
            }

            Spacer(modifier = Modifier.height(if (compactPlayer) 7.dp else 14.dp))

            // Center Stage
            when (activePane) {
                "queue" -> {
                    ARGlassPanel(modifier = Modifier.fillMaxWidth().weight(1f), cornerRadius = 26.dp) {
                        LazyColumn(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            item {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text("UP NEXT (${queue.size} TRACKS)", color = art.primary, fontFamily = ARMono, fontSize = 10.sp, letterSpacing = 1.2.sp, modifier = Modifier.weight(1f))
                                    if (queue.size > 1) {
                                        Text(
                                            "Clear upcoming",
                                            color = art.secondary,
                                            fontSize = 12.sp,
                                            fontWeight = FontWeight.SemiBold,
                                            modifier = Modifier.clickable { onClearUpcoming() }.padding(horizontal = 4.dp, vertical = 2.dp)
                                        )
                                    }
                                }
                                Spacer(modifier = Modifier.height(6.dp))
                            }
                            if (queue.isEmpty()) {
                                item { Text("The queue is empty. Play a song to start a radio queue.", color = p.ink3, fontSize = 13.sp) }
                            }
                            itemsIndexed(queue, key = { qIndex, qTrack -> "q_${qIndex}_${qTrack.id}" }) { qIndex, qTrack ->
                                val current = qTrack.id == track.id
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(14.dp))
                                        .background(if (current) art.primary.copy(alpha = 0.16f) else p.glassBg.copy(alpha = 0.30f))
                                        .clickable {
                                            onActivePaneChange("cover")
                                            onSelectQueueTrack(qTrack)
                                        }
                                        .padding(10.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    CoverArtBox(url = qTrack.artworkUrl, title = qTrack.title, size = 38.dp, cornerRadius = 10.dp)
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(qTrack.title, color = if (current) art.primary else p.ink, fontSize = 13.5.sp, fontWeight = FontWeight.SemiBold, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                        Text(qTrack.artistLineDisplay, color = p.ink3, fontSize = 11.5.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                    }
                                    if (!current) {
                                        // Live Queue Reorder (↑ / ↓) wired to MainViewModel.moveQueueItem
                                        if (qIndex > 0) {
                                            IconButton(
                                                onClick = {
                                                    haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                                    onMoveQueueTrack(qIndex, qIndex - 1)
                                                },
                                                modifier = Modifier.size(28.dp)
                                            ) {
                                                Icon(Icons.Rounded.KeyboardArrowUp, contentDescription = "Move up", tint = p.ink2, modifier = Modifier.size(18.dp))
                                            }
                                        }
                                        if (qIndex < queue.lastIndex) {
                                            IconButton(
                                                onClick = {
                                                    haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                                    onMoveQueueTrack(qIndex, qIndex + 1)
                                                },
                                                modifier = Modifier.size(28.dp)
                                            ) {
                                                Icon(Icons.Rounded.KeyboardArrowDown, contentDescription = "Move down", tint = p.ink2, modifier = Modifier.size(18.dp))
                                            }
                                        }
                                        IconButton(onClick = { onRemoveQueueTrack(qIndex) }, modifier = Modifier.size(28.dp)) {
                                            Icon(Icons.Rounded.Close, contentDescription = "Remove from queue", tint = p.ink3, modifier = Modifier.size(16.dp))
                                        }
                                    } else {
                                        Text(formatDuration(qTrack.durationSec), color = art.primary, fontFamily = ARMono, fontSize = 10.5.sp)
                                    }
                                }
                            }
                        }
                    }
                }

                "eq" -> {
                    ARGlassPanel(modifier = Modifier.fillMaxWidth().weight(1f), cornerRadius = 26.dp) {
                        InlineEqualizerPane(
                            settings = settings,
                            visualizerGranted = visualizerGranted,
                            onRequestVisualizerPermission = onRequestVisualizerPermission,
                            onUpdateSettings = onUpdateSettings
                        )
                    }
                }

                "sleep" -> {
                    ARGlassPanel(modifier = Modifier.fillMaxWidth().weight(1f), cornerRadius = 26.dp) {
                        SleepTimerPane(
                            minutesLeft = sleepTimerMinutesLeft,
                            onSelectMinutes = {
                                onSetSleepTimer(it)
                                onActivePaneChange("cover")
                            }
                        )
                    }
                }

                else -> {
                    // Swipeable Artwork Stage (swipe left/right to skip, drag down to dismiss)
                    Column(
                        modifier = Modifier.fillMaxWidth().weight(1f),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                        CoverAmbientGlow(
                            modifier = Modifier.fillMaxWidth(coverWidthFraction).aspectRatio(1f),
                            reducedMotion = settings.reducedMotion,
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(0.84f)
                                .aspectRatio(1f)
                                .graphicsLayer {
                                    translationX = coverDragX.value
                                    rotationZ = (coverDragX.value * 0.03f).coerceIn(-8f, 8f)
                                }
                                .pointerInput(track.id) {
                                    var sumX = 0f
                                    var sumY = 0f
                                    detectDragGestures(
                                        onDragStart = { sumX = 0f; sumY = 0f },
                                        onDrag = { change, dragAmount ->
                                            change.consume()
                                            sumX += dragAmount.x
                                            sumY += dragAmount.y
                                            if (abs(sumX) >= abs(sumY)) {
                                                scope.launch { coverDragX.snapTo(sumX.coerceIn(-180f, 180f) * 0.65f) }
                                            } else if (sumY > 0f) {
                                                scope.launch { overlayDragY.snapTo(sumY.coerceIn(0f, 340f) * 0.72f) }
                                            }
                                        },
                                        onDragEnd = {
                                            if (abs(sumX) >= abs(sumY)) {
                                                if (sumX < -85f) {
                                                    haptics.performHapticFeedback(HapticFeedbackType.LongPress)
                                                    onNext()
                                                } else if (sumX > 85f) {
                                                    haptics.performHapticFeedback(HapticFeedbackType.LongPress)
                                                    onPrev()
                                                }
                                                scope.launch { coverDragX.animateTo(0f, spring(dampingRatio = 0.72f, stiffness = 360f)) }
                                            } else {
                                                if (sumY > 140f) {
                                                    scope.launch { overlayDragY.snapTo(0f) }
                                                    onClose()
                                                } else {
                                                    scope.launch { overlayDragY.animateTo(0f, spring(dampingRatio = 0.75f, stiffness = 340f)) }
                                                }
                                            }
                                        },
                                        onDragCancel = {
                                            scope.launch {
                                                coverDragX.animateTo(0f, spring())
                                                overlayDragY.animateTo(0f, spring())
                                            }
                                        }
                                    )
                                }
                                .shadow(26.dp, RoundedCornerShape(30.dp), ambientColor = art.primary, spotColor = art.glow)
                                .clip(RoundedCornerShape(30.dp))
                                .background(art.glow.copy(alpha = 0.25f))
                                .border(1.1.dp, p.glassSpecular.copy(alpha = 0.45f), RoundedCornerShape(30.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            FilteredCoverArt(
                                url = track.artworkUrl,
                                title = track.title,
                                filter = coverFilter,
                                modifier = Modifier.fillMaxSize()
                            )
                        }
                        }
                        Spacer(modifier = Modifier.height(12.dp))
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            items(CoverFilter.entries) { f ->
                                val selected = f == coverFilter
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(999.dp))
                                        .background(if (selected) p.ink else p.glassBg.copy(alpha = 0.55f))
                                        .border(0.75.dp, if (selected) Color.Transparent else p.glassBorder, RoundedCornerShape(999.dp))
                                        .clickable { coverFilter = f }
                                        .padding(horizontal = 10.dp, vertical = 4.dp)
                                ) {
                                    Text(
                                        text = f.label,
                                        color = if (selected) p.sky else p.ink3,
                                        fontFamily = ARMono,
                                        fontSize = 9.5.sp,
                                        letterSpacing = 1.sp,
                                        fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
                                    )
                                }
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(if (compactPlayer) 7.dp else 14.dp))

            if (playbackError != null) {
                ARGlassPanel(modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp), cornerRadius = 18.dp) {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(playbackError, color = p.ink2, fontSize = 12.sp, lineHeight = 16.sp, modifier = Modifier.weight(1f))
                        Text("Retry", color = art.primary, fontSize = 12.sp, fontWeight = FontWeight.SemiBold, modifier = Modifier.clickable { onRetry() })
                    }
                }
            }

            // Metadata Row (Dual-Ink Track Title!)
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                    DualInkTitle(
                        text = track.title,
                        fontSize = 21.sp,
                        lineHeight = 25.sp,
                        isHeader = true,
                        seed = track.id.hashCode(),
                        maxWords = 4
                    )
                    Text(
                        track.artistLineDisplay,
                        color = p.ink2,
                        fontSize = 13.sp,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                IconButton(onClick = onDownload) {
                    Icon(
                        Icons.Rounded.Download,
                        contentDescription = if (isDownloaded) "Downloaded" else "Download",
                        tint = if (isDownloaded) p.good else p.ink3,
                        modifier = Modifier.size(21.dp)
                    )
                }
                IconButton(onClick = onToggleLike) {
                    Icon(
                        if (isLiked) Icons.Rounded.Favorite else Icons.Rounded.FavoriteBorder,
                        contentDescription = "Like",
                        tint = if (isLiked) art.primary else p.ink3,
                        modifier = Modifier.size(23.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            // Dynamic Artwork-Colored Straight-Line-to-Wave Scrubber
            val total = (if (durationMs > 0) durationMs else track.durationSec * 1000L).coerceAtLeast(1L)
            val liveFraction = (positionMs.toFloat() / total).coerceIn(0f, 1f)
            val shownPosition = (dragFraction ?: liveFraction).coerceIn(0f, 1f)

            DynamicWaveScrubber(
                fraction = shownPosition,
                isPlaying = isPlaying,
                reducedMotion = settings.reducedMotion,
                audioWaveform = audioWaveform,
                onScrubChange = { dragFraction = it },
                onScrubFinish = { target ->
                    onSeek((target * total).toLong().coerceIn(0L, total))
                    dragFraction = null
                }
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(formatDuration((shownPosition * total / 1000).toInt()), color = p.ink3, fontFamily = ARMono, fontSize = 11.sp)
                if (!visualizerGranted && settings.visualizer) {
                    Row(
                        modifier = Modifier
                            .clip(RoundedCornerShape(999.dp))
                            .clickable(onClick = onRequestVisualizerPermission)
                            .padding(horizontal = 6.dp, vertical = 2.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(Icons.Rounded.GraphicEq, contentDescription = null, tint = art.primary, modifier = Modifier.size(12.dp))
                        Text("ENABLE LIVE BEAT WAVE", color = art.primary, fontFamily = ARMono, fontSize = 8.5.sp, letterSpacing = 0.8.sp)
                    }
                }
                Text(formatDuration((total / 1000).toInt()), color = p.ink3, fontFamily = ARMono, fontSize = 11.sp)
            }

            Spacer(modifier = Modifier.height(6.dp))

            // Horizontal Sculptural Transport Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onToggleShuffle) {
                    Icon(Icons.Rounded.Shuffle, contentDescription = "Shuffle", tint = if (shuffleEnabled) art.primary else p.ink3, modifier = Modifier.size(22.dp))
                }
                IconButton(onClick = onPrev) {
                    Icon(Icons.Rounded.SkipPrevious, contentDescription = "Previous track", tint = p.ink, modifier = Modifier.size(32.dp))
                }
                Box(
                    modifier = Modifier
                        .size(64.dp)
                        .shadow(20.dp, CircleShape, ambientColor = art.primary, spotColor = art.primary)
                        .clip(CircleShape)
                        .background(Brush.linearGradient(listOf(art.primary, art.secondary)))
                        .clickable {
                            haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                            onTogglePlay()
                        },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        if (isPlaying) Icons.Rounded.Pause else Icons.Rounded.PlayArrow,
                        contentDescription = "Play or pause",
                        tint = Color.Black,
                        modifier = Modifier.size(33.dp)
                    )
                }
                IconButton(onClick = onNext) {
                    Icon(Icons.Rounded.SkipNext, contentDescription = "Next track", tint = p.ink, modifier = Modifier.size(32.dp))
                }
                IconButton(onClick = onToggleRepeat) {
                    Icon(
                        if (repeatMode == "one") Icons.Rounded.RepeatOne else Icons.Rounded.Repeat,
                        contentDescription = "Repeat",
                        tint = if (repeatMode == "off") p.ink3 else art.primary,
                        modifier = Modifier.size(22.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // 4-Action Glass Pill Strip: Lyrics Studio | EQ + Bass | Sleep Timer | Queue
            ARGlassPanel(modifier = Modifier.fillMaxWidth(), cornerRadius = 22.dp, elevation = 8.dp) {
                Row(
                    modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()).padding(horizontal = 6.dp, vertical = 6.dp),
                    horizontalArrangement = Arrangement.spacedBy(5.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    StudioActionPill(
                        icon = Icons.Rounded.Lyrics,
                        label = "Lyrics",
                        active = activePane == "lyrics",
                        onClick = { onActivePaneChange("lyrics") }
                    )
                    StudioActionPill(
                        icon = Icons.Rounded.Equalizer,
                        label = if (settings.equalizerEnabled || settings.bassBoostEnabled) "EQ · ON" else "EQ",
                        active = activePane == "eq" || settings.equalizerEnabled || settings.bassBoostEnabled,
                        onClick = { onActivePaneChange(if (activePane == "eq") "cover" else "eq") }
                    )
                    StudioActionPill(
                        icon = Icons.Rounded.Bedtime,
                        label = sleepTimerMinutesLeft?.let { "${it}m" } ?: "Sleep",
                        active = activePane == "sleep" || sleepTimerMinutesLeft != null,
                        onClick = { onActivePaneChange(if (activePane == "sleep") "cover" else "sleep") }
                    )
                    StudioActionPill(
                        icon = Icons.Rounded.QueueMusic,
                        label = "Queue",
                        active = activePane == "queue",
                        onClick = { onActivePaneChange(if (activePane == "queue") "cover" else "queue") }
                    )
                }
            }

            Spacer(modifier = Modifier.height(4.dp))

            // Compact in-app volume plus the playback-speed control.
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = if (volumeDraft <= 0.001f) Icons.Rounded.VolumeOff else Icons.Rounded.VolumeUp,
                    contentDescription = "Volume",
                    tint = p.ink2,
                    modifier = Modifier.size(17.dp)
                )
                Slider(
                    value = volumeDraft,
                    onValueChange = { volumeDraft = it },
                    onValueChangeFinished = { onVolumeChange(volumeDraft) },
                    valueRange = 0f..1f,
                    modifier = Modifier.weight(1f).height(28.dp),
                    colors = SliderDefaults.colors(
                        thumbColor = art.primary,
                        activeTrackColor = art.primary,
                        inactiveTrackColor = p.line,
                    ),
                )
                Text("${(volumeDraft * 100).toInt()}%", color = p.ink3, fontFamily = ARMono, fontSize = 8.5.sp, modifier = Modifier.width(27.dp))
                GlassChip("${settings.playbackSpeed}x", false, onCycleSpeed)
            }
        }
    }
}

@Composable
private fun StudioActionPill(
    icon: ImageVector,
    label: String,
    active: Boolean,
    onClick: () -> Unit
) {
    val p = LocalARPalette.current
    val art = LocalDynamicArtColors.current
    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(16.dp))
            .background(if (active) art.primary.copy(alpha = 0.20f) else Color.Transparent)
            .clickable(onClick = onClick)
            .padding(horizontal = 10.dp, vertical = 7.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(5.dp)
    ) {
        Icon(icon, contentDescription = label, tint = if (active) art.primary else p.ink2, modifier = Modifier.size(16.dp))
        Text(
            text = label,
            color = if (active) art.primary else p.ink2,
            fontSize = 11.5.sp,
            fontWeight = if (active) FontWeight.SemiBold else FontWeight.Medium
        )
    }
}

@Composable
private fun FilteredCoverArt(
    url: String?,
    title: String,
    filter: CoverFilter,
    modifier: Modifier = Modifier
) {
    val p = LocalARPalette.current
    val art = LocalDynamicArtColors.current
    val colorFilter = remember(filter) {
        when (filter) {
            CoverFilter.ORIGINAL -> null
            CoverFilter.MONO -> ColorFilter.colorMatrix(ColorMatrix().apply { setToSaturation(0f) })
            CoverFilter.NOIR -> ColorFilter.colorMatrix(
                ColorMatrix(
                    floatArrayOf(
                        1.25f, 0f, 0f, 0f, -24f,
                        0f, 1.15f, 0f, 0f, -24f,
                        0f, 0f, 1.35f, 0f, -14f,
                        0f, 0f, 0f, 1f, 0f
                    )
                )
            )
            CoverFilter.HALFTONE -> ColorFilter.colorMatrix(
                ColorMatrix(
                    floatArrayOf(
                        1.1f, 0.1f, 0f, 0f, -10f,
                        0f, 1.05f, 0.05f, 0f, -10f,
                        0.05f, 0f, 1.1f, 0f, -10f,
                        0f, 0f, 0f, 1f, 0f
                    )
                )
            )
            CoverFilter.DITHER -> ColorFilter.colorMatrix(ColorMatrix().apply { setToSaturation(0.25f) })
        }
    }

    Box(modifier = modifier, contentAlignment = Alignment.Center) {
        if (!url.isNullOrBlank()) {
            AsyncImage(
                model = url,
                contentDescription = title,
                contentScale = ContentScale.Crop,
                colorFilter = colorFilter,
                modifier = Modifier.fillMaxSize()
            )
        } else {
            Icon(Icons.Rounded.MusicNote, contentDescription = null, tint = art.primary, modifier = Modifier.size(72.dp))
        }

        if (filter == CoverFilter.HALFTONE || filter == CoverFilter.DITHER) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val step = if (filter == CoverFilter.HALFTONE) 10.dp.toPx() else 6.dp.toPx()
                val radius = if (filter == CoverFilter.HALFTONE) 2.2.dp.toPx() else 1.2.dp.toPx()
                val dotColor = if (filter == CoverFilter.HALFTONE) Color.Black.copy(alpha = 0.28f) else p.ink.copy(alpha = 0.14f)
                var y = step / 2f
                var row = 0
                while (y < size.height) {
                    var x = if (row % 2 == 0) step / 2f else step
                    while (x < size.width) {
                        drawCircle(color = dotColor, radius = radius, center = Offset(x, y))
                        x += step
                    }
                    y += step
                    row++
                }
            }
        }
    }
}

@Composable
private fun InlineEqualizerPane(
    settings: Settings,
    visualizerGranted: Boolean,
    onRequestVisualizerPermission: () -> Unit,
    onUpdateSettings: (Settings) -> Unit
) {
    val p = LocalARPalette.current
    val art = LocalDynamicArtColors.current
    val bands = if (settings.equalizer.size == Settings.EQ_BANDS) settings.equalizer else Settings.EQ_FLAT

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(18.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text("5-BAND DSP & BASS BOOST", color = art.primary, fontFamily = ARMono, fontSize = 9.5.sp, letterSpacing = 1.4.sp, fontWeight = FontWeight.SemiBold)
                Text("Sound Engine", color = p.ink, fontFamily = ARSerif, fontSize = 25.sp)
            }
            Switch(
                checked = settings.equalizerEnabled,
                onCheckedChange = { onUpdateSettings(settings.copy(equalizerEnabled = it)) }
            )
        }

        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            val presets = listOf(
                "Flat" to Settings.EQ_FLAT,
                "Warm" to Settings.EQ_WARM,
                "Bright" to Settings.EQ_BRIGHT,
                "Bass Boost" to Settings.EQ_BASS
            )
            items(presets) { (label, presetBands) ->
                GlassChip(
                    text = label,
                    selected = settings.equalizer == presetBands && settings.equalizerEnabled,
                    onClick = { onUpdateSettings(settings.copy(equalizerEnabled = true, equalizer = presetBands)) }
                )
            }
        }

        bands.forEachIndexed { idx, gain ->
            val db = (gain * 12f).toInt()
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(EQ_BAND_LABELS.getOrElse(idx) { "B$idx" }, color = p.ink2, fontFamily = ARMono, fontSize = 10.5.sp, modifier = Modifier.width(42.dp))
                Slider(
                    value = gain.coerceIn(-1f, 1f),
                    onValueChange = { next ->
                        val updated = bands.toMutableList()
                        updated[idx] = next.coerceIn(-1f, 1f)
                        onUpdateSettings(settings.copy(equalizerEnabled = true, equalizer = updated))
                    },
                    valueRange = -1f..1f,
                    modifier = Modifier.weight(1f),
                    colors = SliderDefaults.colors(thumbColor = art.primary, activeTrackColor = art.primary, inactiveTrackColor = p.line)
                )
                Text(
                    text = "${if (db >= 0) "+" else ""}${db}dB",
                    color = if (db == 0) p.ink3 else art.primary,
                    fontFamily = ARMono,
                    fontSize = 10.5.sp,
                    textAlign = TextAlign.End,
                    modifier = Modifier.width(38.dp)
                )
            }
        }

        HorizontalDivider(color = p.line, thickness = 0.7.dp)

        // Hardware Bass Boost DSP (unlocked from AudioEffectsManager.applyBassBoost)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text("Hardware Bass Boost", color = p.ink, fontSize = 13.5.sp, fontWeight = FontWeight.SemiBold)
                Text("${(settings.bassBoostStrength * 100).toInt()}% depth", color = p.ink3, fontFamily = ARMono, fontSize = 10.sp)
            }
            Switch(
                checked = settings.bassBoostEnabled,
                onCheckedChange = { onUpdateSettings(settings.copy(bassBoostEnabled = it)) }
            )
        }
        Slider(
            value = settings.bassBoostStrength.coerceIn(0f, 1f),
            onValueChange = { onUpdateSettings(settings.copy(bassBoostEnabled = true, bassBoostStrength = it)) },
            valueRange = 0f..1f,
            colors = SliderDefaults.colors(thumbColor = art.primary, activeTrackColor = art.primary, inactiveTrackColor = p.line)
        )

        if (!visualizerGranted) {
            GlassChip(
                text = "Enable Live Audio Beat Wave",
                selected = false,
                onClick = onRequestVisualizerPermission
            )
        }
    }
}

@Composable
private fun SleepTimerPane(
    minutesLeft: Int?,
    onSelectMinutes: (Int?) -> Unit
) {
    val p = LocalARPalette.current
    val art = LocalDynamicArtColors.current
    Column(
        modifier = Modifier.fillMaxSize().padding(20.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(Icons.Rounded.Bedtime, contentDescription = null, tint = art.primary, modifier = Modifier.size(36.dp))
        Spacer(modifier = Modifier.height(10.dp))
        Text("SLEEP TIMER", color = art.primary, fontFamily = ARMono, fontSize = 10.sp, letterSpacing = 1.5.sp, fontWeight = FontWeight.SemiBold)
        Text(
            text = minutesLeft?.let { "Pausing in $it min" } ?: "Pause playback automatically",
            color = p.ink,
            fontFamily = ARSerif,
            fontSize = 26.sp,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(18.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            listOf(15, 30, 45, 60).forEach { mins ->
                GlassChip(text = "${mins}m", selected = minutesLeft == mins, onClick = { onSelectMinutes(mins) })
            }
        }
        if (minutesLeft != null) {
            Spacer(modifier = Modifier.height(14.dp))
            GlassChip(text = "Turn off timer", selected = false, onClick = { onSelectMinutes(null) })
        }
    }
}
