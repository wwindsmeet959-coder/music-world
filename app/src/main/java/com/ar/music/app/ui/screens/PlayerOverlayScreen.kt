package com.ar.music.app.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Bedtime
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.Equalizer
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.FavoriteBorder
import androidx.compose.material.icons.rounded.KeyboardArrowDown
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
import androidx.compose.material.icons.rounded.VolumeOff
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.ColorMatrix
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontStyle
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
import com.ar.music.app.ui.glass.ARGlassPanel
import com.ar.music.app.ui.glass.CoverArtBox
import com.ar.music.app.ui.glass.GlassChip
import com.ar.music.app.ui.glass.StudioIconPill
import com.ar.music.app.ui.theme.ARMono
import com.ar.music.app.ui.theme.ARSerif
import com.ar.music.app.ui.theme.LocalARPalette
import com.ar.music.app.ui.theme.LocalDynamicArtColors
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

private enum class CoverFilter(val label: String) {
    ORIGINAL("ORIG"),
    MONO("MONO"),
    HALFTONE("HALFTONE"),
    DITHER("DITHER"),
    NOIR("NOIR")
}

private val EQ_BAND_LABELS = listOf("60Hz", "240Hz", "1kHz", "3.5kHz", "9kHz")

@Composable
fun PlayerOverlayScreen(
    track: Track,
    queue: List<Track>,
    bitrateLabel: String,
    isPlaying: Boolean,
    isLiked: Boolean,
    isDownloaded: Boolean,
    shuffleEnabled: Boolean,
    repeatMode: String,
    settings: Settings,
    positionMs: Long,
    durationMs: Long,
    audioWaveform: FloatArray,
    sleepTimerMinutesLeft: Int?,
    lyrics: LyricsDoc?,
    isLoadingLyrics: Boolean,
    playbackError: String?,
    onClose: () -> Unit,
    onTogglePlay: () -> Unit,
    onToggleLike: () -> Unit,
    onToggleShuffle: () -> Unit,
    onToggleRepeat: () -> Unit,
    onCycleSpeed: () -> Unit,
    onVolumeChange: (Float) -> Unit,
    onSelectLyricStyle: (String) -> Unit,
    onUpdateSettings: (Settings) -> Unit,
    onSetSleepTimer: (Int?) -> Unit,
    onSelectQueueTrack: (Track) -> Unit,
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
    val p = LocalARPalette.current
    val art = LocalDynamicArtColors.current
    var activePane by remember(track.id) { mutableStateOf("cover") } // cover | lyrics | eq | sleep | queue
    var coverFilter by remember { mutableStateOf(CoverFilter.ORIGINAL) }
    var dragFraction by remember(track.id) { mutableStateOf<Float?>(null) }

    Box(
        modifier = modifier
            .fillMaxSize()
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
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp, vertical = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Top bar: Close | Studio Telemetry | Cover Filter / Add to Playlist
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                StudioIconPill(onClick = onClose) {
                    Icon(Icons.Rounded.KeyboardArrowDown, contentDescription = "Close player", tint = p.ink, modifier = Modifier.size(24.dp))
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
                    Text(bitrateLabel, color = p.ink2, fontSize = 11.5.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                }
                StudioIconPill(onClick = { onAddToPlaylist(track) }) {
                    Icon(Icons.Rounded.PlaylistAdd, contentDescription = "Add to playlist", tint = p.ink, modifier = Modifier.size(20.dp))
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Main Interactive Center Stage
            when (activePane) {
                "queue" -> {
                    ARGlassPanel(modifier = Modifier.fillMaxWidth().weight(1f), cornerRadius = 28.dp) {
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
                                        .background(if (current) art.primary.copy(alpha = 0.16f) else p.glassBg.copy(alpha = 0.28f))
                                        .clickable {
                                            activePane = "cover"
                                            onSelectQueueTrack(qTrack)
                                        }
                                        .padding(10.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    CoverArtBox(url = qTrack.artworkUrl, title = qTrack.title, size = 38.dp, cornerRadius = 10.dp)
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(qTrack.title, color = if (current) art.primary else p.ink, fontSize = 14.sp, fontWeight = FontWeight.SemiBold, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                        Text(qTrack.artistLineDisplay, color = p.ink3, fontSize = 12.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                    }
                                    Text(formatDuration(qTrack.durationSec), color = p.ink3, fontFamily = ARMono, fontSize = 11.sp)
                                    if (!current) {
                                        IconButton(onClick = { onRemoveQueueTrack(qIndex) }, modifier = Modifier.size(32.dp)) {
                                            Icon(imageVector = Icons.Rounded.Close, contentDescription = "Remove from queue", tint = p.ink3, modifier = Modifier.size(17.dp))
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                "lyrics" -> {
                    ARGlassPanel(modifier = Modifier.fillMaxWidth().weight(1f), cornerRadius = 28.dp) {
                        LyricsPane(
                            lyrics = lyrics,
                            isLoading = isLoadingLyrics,
                            positionMs = positionMs,
                            lyricStyle = settings.lyricStyle,
                            onSelectStyle = onSelectLyricStyle,
                            onSeekToMs = onSeek
                        )
                    }
                }

                "eq" -> {
                    ARGlassPanel(modifier = Modifier.fillMaxWidth().weight(1f), cornerRadius = 28.dp) {
                        InlineEqualizerPane(
                            settings = settings,
                            onUpdateSettings = onUpdateSettings
                        )
                    }
                }

                "sleep" -> {
                    ARGlassPanel(modifier = Modifier.fillMaxWidth().weight(1f), cornerRadius = 28.dp) {
                        SleepTimerPane(
                            minutesLeft = sleepTimerMinutesLeft,
                            onSelectMinutes = {
                                onSetSleepTimer(it)
                                activePane = "cover"
                            }
                        )
                    }
                }

                else -> {
                    // Artwork Stage with 5 live Print Filters + Dynamic Halo
                    Column(
                        modifier = Modifier.fillMaxWidth().weight(1f),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(0.84f)
                                .aspectRatio(1f)
                                .shadow(26.dp, RoundedCornerShape(30.dp), ambientColor = art.primary, spotColor = art.glow)
                                .clip(RoundedCornerShape(30.dp))
                                .background(art.glow.copy(alpha = 0.25f))
                                .border(1.2.dp, p.glassSpecular.copy(alpha = 0.5f), RoundedCornerShape(30.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            FilteredCoverArt(
                                url = track.artworkUrl,
                                title = track.title,
                                filter = coverFilter,
                                modifier = Modifier.fillMaxSize()
                            )
                        }
                        Spacer(modifier = Modifier.height(12.dp))
                        // 5 Live Print Filter Pills
                        LazyRow(
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            items(CoverFilter.entries) { f ->
                                val selected = f == coverFilter
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(999.dp))
                                        .background(if (selected) art.primary.copy(alpha = 0.22f) else p.glassBg.copy(alpha = 0.45f))
                                        .border(
                                            0.8.dp,
                                            if (selected) art.primary else p.glassBorder,
                                            RoundedCornerShape(999.dp)
                                        )
                                        .clickable { coverFilter = f }
                                        .padding(horizontal = 10.dp, vertical = 4.dp)
                                ) {
                                    Text(
                                        text = f.label,
                                        color = if (selected) art.primary else p.ink3,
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

            Spacer(modifier = Modifier.height(14.dp))

            if (playbackError != null) {
                ARGlassPanel(modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp), cornerRadius = 18.dp) {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(playbackError, color = p.ink2, fontSize = 12.sp, modifier = Modifier.weight(1f))
                        Text("Retry", color = art.primary, fontSize = 12.sp, fontWeight = FontWeight.SemiBold, modifier = Modifier.clickable { onRetry() })
                    }
                }
            }

            // Metadata Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        track.title,
                        color = p.ink,
                        fontFamily = ARSerif,
                        fontSize = 26.sp,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        track.artistLineDisplay,
                        color = p.ink2,
                        fontSize = 13.5.sp,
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

            Spacer(modifier = Modifier.height(8.dp))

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
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(formatDuration((shownPosition * total / 1000).toInt()), color = p.ink3, fontFamily = ARMono, fontSize = 11.sp)
                Text(formatDuration((total / 1000).toInt()), color = p.ink3, fontFamily = ARMono, fontSize = 11.sp)
            }

            Spacer(modifier = Modifier.height(8.dp))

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
                        .size(66.dp)
                        .shadow(20.dp, CircleShape, ambientColor = art.primary, spotColor = art.primary)
                        .clip(CircleShape)
                        .background(Brush.linearGradient(listOf(art.primary, art.secondary)))
                        .clickable { onTogglePlay() },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        if (isPlaying) Icons.Rounded.Pause else Icons.Rounded.PlayArrow,
                        contentDescription = "Play or pause",
                        tint = Color.Black,
                        modifier = Modifier.size(34.dp)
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

            Spacer(modifier = Modifier.height(10.dp))

            // 4-Action Glass Pill Strip: Lyrics | 5-Band EQ | Sleep Timer | Queue
            ARGlassPanel(modifier = Modifier.fillMaxWidth(), cornerRadius = 22.dp, elevation = 8.dp) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 6.dp, vertical = 6.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    StudioActionPill(
                        icon = Icons.Rounded.Lyrics,
                        label = "Lyrics",
                        active = activePane == "lyrics",
                        onClick = { activePane = if (activePane == "lyrics") "cover" else "lyrics" }
                    )
                    StudioActionPill(
                        icon = Icons.Rounded.Equalizer,
                        label = if (settings.equalizerEnabled) "EQ · ON" else "EQ",
                        active = activePane == "eq" || settings.equalizerEnabled,
                        onClick = { activePane = if (activePane == "eq") "cover" else "eq" }
                    )
                    StudioActionPill(
                        icon = Icons.Rounded.Bedtime,
                        label = sleepTimerMinutesLeft?.let { "${it}m" } ?: "Sleep",
                        active = activePane == "sleep" || sleepTimerMinutesLeft != null,
                        onClick = { activePane = if (activePane == "sleep") "cover" else "sleep" }
                    )
                    StudioActionPill(
                        icon = Icons.Rounded.QueueMusic,
                        label = "Queue",
                        active = activePane == "queue",
                        onClick = { activePane = if (activePane == "queue") "cover" else "queue" }
                    )
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            // Volume + Speed Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    if (settings.muted || settings.volume <= 0f) Icons.Rounded.VolumeOff else Icons.Rounded.VolumeUp,
                    contentDescription = "Volume",
                    tint = p.ink3,
                    modifier = Modifier.size(18.dp)
                )
                Slider(
                    value = settings.volume.coerceIn(0f, 1f),
                    onValueChange = onVolumeChange,
                    modifier = Modifier.weight(1f),
                    colors = SliderDefaults.colors(thumbColor = art.primary, activeTrackColor = art.primary, inactiveTrackColor = p.line)
                )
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
    onUpdateSettings: (Settings) -> Unit
) {
    val p = LocalARPalette.current
    val art = LocalDynamicArtColors.current
    val bands = if (settings.equalizer.size == Settings.EQ_BANDS) settings.equalizer else Settings.EQ_FLAT

    Column(
        modifier = Modifier.fillMaxSize().padding(18.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text("5-BAND PARAMETRIC DSP", color = art.primary, fontFamily = ARMono, fontSize = 10.sp, letterSpacing = 1.4.sp, fontWeight = FontWeight.SemiBold)
                Text("Equalizer", color = p.ink, fontFamily = ARSerif, fontSize = 26.sp)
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

        Spacer(modifier = Modifier.height(4.dp))

        Column(
            modifier = Modifier.fillMaxWidth().weight(1f),
            verticalArrangement = Arrangement.SpaceEvenly
        ) {
            bands.forEachIndexed { idx, gain ->
                val db = (gain * 12f).toInt()
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = EQ_BAND_LABELS.getOrElse(idx) { "B$idx" },
                        color = p.ink2,
                        fontFamily = ARMono,
                        fontSize = 11.sp,
                        modifier = Modifier.width(44.dp)
                    )
                    Slider(
                        value = gain.coerceIn(-1f, 1f),
                        onValueChange = { next ->
                            val updated = bands.toMutableList()
                            updated[idx] = next.coerceIn(-1f, 1f)
                            onUpdateSettings(settings.copy(equalizerEnabled = true, equalizer = updated))
                        },
                        valueRange = -1f..1f,
                        modifier = Modifier.weight(1f),
                        colors = SliderDefaults.colors(
                            thumbColor = art.primary,
                            activeTrackColor = art.primary,
                            inactiveTrackColor = p.line
                        )
                    )
                    Text(
                        text = "${if (db >= 0) "+" else ""}${db}dB",
                        color = if (db == 0) p.ink3 else art.primary,
                        fontFamily = ARMono,
                        fontSize = 11.sp,
                        textAlign = TextAlign.End,
                        modifier = Modifier.width(40.dp)
                    )
                }
            }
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
                GlassChip(
                    text = "${mins}m",
                    selected = minutesLeft == mins,
                    onClick = { onSelectMinutes(mins) }
                )
            }
        }
        if (minutesLeft != null) {
            Spacer(modifier = Modifier.height(14.dp))
            GlassChip(text = "Turn off timer", selected = false, onClick = { onSelectMinutes(null) })
        }
    }
}

@Composable
private fun LyricsPane(
    lyrics: LyricsDoc?,
    isLoading: Boolean,
    positionMs: Long,
    lyricStyle: String,
    onSelectStyle: (String) -> Unit,
    onSeekToMs: (Long) -> Unit
) {
    val p = LocalARPalette.current
    val art = LocalDynamicArtColors.current
    val listState = rememberLazyListState()
    val lines = lyrics?.lines.orEmpty()
    val activeIndex = remember(lines, positionMs) {
        lines.indexOfLast { positionMs >= it.startMs && (it.endMs <= it.startMs || positionMs < it.endMs) }
            .let { if (it >= 0) it else lines.indexOfLast { positionMs >= it.startMs }.coerceAtLeast(0) }
    }
    LaunchedEffect(activeIndex, lines.size, lyricStyle) {
        if (lines.isNotEmpty() && lyricStyle != "constellations") {
            listState.animateScrollToItem(activeIndex.coerceIn(0, lines.lastIndex))
        }
    }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text(
            "LYRICS · ${lyrics?.provider ?: "LRCLIB"}",
            color = art.primary,
            fontFamily = ARMono,
            fontSize = 10.sp,
            letterSpacing = 1.2.sp,
            fontWeight = FontWeight.SemiBold
        )
        Spacer(modifier = Modifier.height(8.dp))
        LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            items(listOf("constellations", "karaoke", "apple", "holo", "classic", "minimal", "verse", "line"), key = { it }) { key ->
                val label = key.replaceFirstChar { it.uppercase() }
                GlassChip(label, lyricStyle == key, { onSelectStyle(key) })
            }
        }
        Spacer(modifier = Modifier.height(12.dp))
        when {
            isLoading -> Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("Checking LRCLIB…", color = p.ink3, fontSize = 13.sp)
            }
            lyrics == null || (lines.isEmpty() && lyrics.plain.isEmpty()) -> Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(lyrics?.message ?: "Lyrics could not be loaded right now.", color = p.ink3, fontSize = 13.sp, textAlign = TextAlign.Center)
            }
            lyricStyle == "constellations" && lines.isNotEmpty() -> {
                val activeLine = lines.getOrElse(activeIndex) { lines.first() }.text
                val nextLine = lines.getOrNull(activeIndex + 1)?.text.orEmpty()
                ConstellationsLyricCanvas(
                    activeLine = activeLine,
                    nextLine = nextLine,
                    modifier = Modifier.fillMaxSize()
                )
            }
            lines.isNotEmpty() -> LazyColumn(
                state = listState,
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(lines.size) { index ->
                    val line = lines[index]
                    val active = index == activeIndex
                    Text(
                        text = line.text,
                        color = when {
                            active && lyricStyle == "holo" -> art.secondary
                            active -> art.primary
                            else -> p.ink2.copy(alpha = if (lyricStyle == "apple") 0.42f else 0.65f)
                        },
                        fontFamily = if (lyricStyle == "minimal") ARMono else ARSerif,
                        fontStyle = if (lyricStyle == "line" && active) FontStyle.Italic else FontStyle.Normal,
                        fontSize = when {
                            lyricStyle == "minimal" -> if (active) 16.sp else 13.sp
                            active -> 25.sp
                            else -> 19.sp
                        },
                        lineHeight = if (active) 31.sp else 25.sp,
                        fontWeight = if (active) FontWeight.SemiBold else FontWeight.Normal,
                        textAlign = if (lyricStyle == "minimal") TextAlign.Center else TextAlign.Start,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(10.dp))
                            .clickable { onSeekToMs(line.startMs.toLong()) }
                            .padding(vertical = 2.dp)
                    )
                }
            }
            else -> LazyColumn(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(lyrics.plain) { line ->
                    Text(line, color = p.ink2, fontFamily = ARSerif, fontSize = 19.sp, lineHeight = 26.sp)
                }
            }
        }
    }
}

@Composable
private fun ConstellationsLyricCanvas(
    activeLine: String,
    nextLine: String,
    modifier: Modifier = Modifier
) {
    val art = LocalDynamicArtColors.current
    val p = LocalARPalette.current
    var drift by remember { mutableFloatStateOf(0f) }

    LaunchedEffect(Unit) {
        var last = 0L
        while (true) {
            withFrameNanos { now ->
                if (last != 0L) {
                    val dt = ((now - last) / 1_000_000_000f).coerceIn(0f, 0.05f)
                    drift = (drift + dt * 0.9f) % (2f * PI.toFloat())
                }
                last = now
            }
        }
    }

    val words = remember(activeLine) {
        activeLine.split(Regex("\\s+")).filter { it.isNotBlank() }.take(8)
    }
    val paint = remember {
        android.graphics.Paint(android.graphics.Paint.ANTI_ALIAS_FLAG).apply {
            textAlign = android.graphics.Paint.Align.CENTER
            textSize = 36f
        }
    }

    Box(modifier = modifier) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            // Ambient background stars
            for (s in 0 until 24) {
                val sx = ((s * 73 % 97) / 97f) * size.width
                val sy = ((s * 41 % 89) / 89f) * size.height
                val twinkle = 0.25f + 0.35f * sin(drift * 2f + s).coerceIn(-1f, 1f)
                drawCircle(
                    color = Color.White.copy(alpha = twinkle.coerceIn(0.1f, 0.6f)),
                    radius = (1.2f + (s % 3) * 0.7f).dp.toPx(),
                    center = Offset(sx, sy)
                )
            }

            // Constellation word nodes & linking lines
            if (words.isNotEmpty()) {
                val pts = words.mapIndexed { idx, _ ->
                    val frac = if (words.size == 1) 0.5f else idx.toFloat() / (words.size - 1)
                    val x = size.width * (0.14f + 0.72f * frac)
                    val waveY = sin(frac * PI.toFloat() * 2.1f + drift) * (size.height * 0.16f)
                    val y = size.height * 0.44f + waveY + cos(idx * 1.7f) * 14f
                    Offset(x, y)
                }

                for (i in 0 until pts.lastIndex) {
                    drawLine(
                        color = art.primary.copy(alpha = 0.38f),
                        start = pts[i],
                        end = pts[i + 1],
                        strokeWidth = 1.4.dp.toPx()
                    )
                }

                pts.forEachIndexed { idx, pt ->
                    drawCircle(color = art.primary.copy(alpha = 0.28f), radius = 11.dp.toPx(), center = pt)
                    drawCircle(color = art.secondary, radius = 3.5.dp.toPx(), center = pt)
                    paint.color = android.graphics.Color.argb(
                        245,
                        (p.ink.red * 255).toInt(),
                        (p.ink.green * 255).toInt(),
                        (p.ink.blue * 255).toInt()
                    )
                    drawContext.canvas.nativeCanvas.drawText(words[idx], pt.x, pt.y - 16.dp.toPx(), paint)
                }
            }
        }
        if (nextLine.isNotBlank()) {
            Text(
                text = nextLine,
                color = p.ink3,
                fontFamily = ARSerif,
                fontStyle = FontStyle.Italic,
                fontSize = 15.sp,
                textAlign = TextAlign.Center,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(horizontal = 16.dp, vertical = 10.dp)
            )
        }
    }
}
