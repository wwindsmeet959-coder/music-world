package com.ar.music.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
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
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.KeyboardArrowDown
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.FavoriteBorder
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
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
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ar.music.app.data.LyricsDoc
import com.ar.music.app.data.Settings
import com.ar.music.app.data.Track
import com.ar.music.app.data.formatDuration
import com.ar.music.app.ui.glass.ARGlassPanel
import com.ar.music.app.ui.glass.CoverArtBox
import com.ar.music.app.ui.glass.GlassChip
import com.ar.music.app.ui.glass.StudioIconPill
import com.ar.music.app.ui.theme.ARMono
import com.ar.music.app.ui.theme.ARSerif
import com.ar.music.app.ui.theme.LocalARPalette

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
    onSelectQueueTrack: (Track) -> Unit,
    onRemoveQueueTrack: (Int) -> Unit = {},
    onClearUpcoming: () -> Unit = {},
    onDownload: () -> Unit,
    onRetry: () -> Unit,
    onPrev: () -> Unit,
    onNext: () -> Unit,
    onSeek: (Long) -> Unit,
    modifier: Modifier = Modifier
) {
    val p = LocalARPalette.current
    var activePane by remember(track.id) { mutableStateOf("cover") }
    var dragPosition by remember(track.id) { mutableStateOf<Float?>(null) }

    Column(
        modifier = modifier.fillMaxSize().padding(horizontal = 20.dp, vertical = 10.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            StudioIconPill(onClick = onClose) {
                Icon(Icons.Rounded.KeyboardArrowDown, contentDescription = "Close player", tint = p.ink, modifier = Modifier.size(24.dp))
            }
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("NOW PLAYING · AR STREAM", color = p.ink3, fontFamily = ARMono, fontSize = 10.sp, letterSpacing = 1.4.sp, fontWeight = FontWeight.SemiBold)
                Text(bitrateLabel, color = p.ink2, fontSize = 11.5.sp)
            }
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                PaneChip("Lyrics", activePane == "lyrics") { activePane = if (activePane == "lyrics") "cover" else "lyrics" }
                PaneChip("Queue", activePane == "queue") { activePane = if (activePane == "queue") "cover" else "queue" }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        when (activePane) {
            "queue" -> {
                ARGlassPanel(modifier = Modifier.fillMaxWidth().weight(1f), cornerRadius = 28.dp) {
                    LazyColumn(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        item {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text("IN THE QUEUE (${queue.size} TRACKS)", color = p.ink3, fontFamily = ARMono, fontSize = 10.sp, letterSpacing = 1.2.sp, modifier = Modifier.weight(1f))
                                if (queue.size > 1) {
                                    Text(
                                        "Clear upcoming",
                                        color = p.accent,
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
                                    .background(if (current) p.accentSoft else p.glassBg.copy(alpha = 0.25f))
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
                                    Text(qTrack.title, color = if (current) p.accent else p.ink, fontSize = 14.sp, fontWeight = FontWeight.SemiBold, maxLines = 1, overflow = TextOverflow.Ellipsis)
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
                        onSelectStyle = onSelectLyricStyle
                    )
                }
            }

            else -> {
                val pal = track.palette
                val accent = paletteColor(pal.accent)
                val deep = paletteColor(pal.deep)
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .clip(RoundedCornerShape(32.dp))
                        .background(Brush.linearGradient(listOf(paletteColor(pal.base).copy(alpha = 0.32f), deep.copy(alpha = 0.22f), p.glassBg))),
                    contentAlignment = Alignment.Center
                ) {
                    CoverArtBox(url = track.artworkUrl, title = track.title, size = 250.dp, cornerRadius = 30.dp)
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
                    Text("Retry", color = p.accent, fontSize = 12.sp, fontWeight = FontWeight.SemiBold, modifier = Modifier.clickable { onRetry() })
                }
            }
        }

        // Title row
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(track.title, color = p.ink, fontFamily = ARSerif, fontSize = 24.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                Text(track.artistLineDisplay, color = p.ink2, fontSize = 13.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
            }
            IconButton(onClick = onDownload) {
                Icon(
                    Icons.Rounded.Download,
                    contentDescription = if (isDownloaded) "Downloaded" else "Download",
                    tint = if (isDownloaded) p.good else p.ink3,
                    modifier = Modifier.size(20.dp)
                )
            }
            IconButton(onClick = onToggleLike) {
                Icon(
                    if (isLiked) Icons.Rounded.Favorite else Icons.Rounded.FavoriteBorder,
                    contentDescription = "Like",
                    tint = if (isLiked) p.accent else p.ink3,
                    modifier = Modifier.size(22.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(6.dp))

        val total = (if (durationMs > 0) durationMs else track.durationSec * 1000L).coerceAtLeast(1L)
        val shownPosition = (dragPosition ?: (positionMs.toFloat() / total)).coerceIn(0f, 1f)
        Slider(
            value = shownPosition,
            onValueChange = { dragPosition = it },
            onValueChangeFinished = {
                dragPosition?.let { onSeek((it * total).toLong().coerceIn(0L, total)) }
                dragPosition = null
            },
            valueRange = 0f..1f,
            modifier = Modifier.fillMaxWidth(),
            colors = SliderDefaults.colors(thumbColor = p.accent, activeTrackColor = p.accent, inactiveTrackColor = p.line)
        )
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(formatDuration((shownPosition * total / 1000).toInt()), color = p.ink3, fontFamily = ARMono, fontSize = 11.sp)
            Text(formatDuration((total / 1000).toInt()), color = p.ink3, fontFamily = ARMono, fontSize = 11.sp)
        }

        Spacer(modifier = Modifier.height(6.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onToggleShuffle) {
                Icon(Icons.Rounded.Shuffle, contentDescription = "Shuffle", tint = if (shuffleEnabled) p.accent else p.ink3, modifier = Modifier.size(22.dp))
            }
            IconButton(onClick = onPrev) {
                Icon(Icons.Rounded.SkipPrevious, contentDescription = "Previous track", tint = p.ink, modifier = Modifier.size(30.dp))
            }
            Box(
                modifier = Modifier.size(64.dp).clip(CircleShape).background(p.ink).clickable { onTogglePlay() },
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    if (isPlaying) Icons.Rounded.Pause else Icons.Rounded.PlayArrow,
                    contentDescription = "Play or pause",
                    tint = p.sky,
                    modifier = Modifier.size(32.dp)
                )
            }
            IconButton(onClick = onNext) {
                Icon(Icons.Rounded.SkipNext, contentDescription = "Next track", tint = p.ink, modifier = Modifier.size(30.dp))
            }
            IconButton(onClick = onToggleRepeat) {
                Icon(
                    if (repeatMode == "one") Icons.Rounded.RepeatOne else Icons.Rounded.Repeat,
                    contentDescription = "Repeat ${if (repeatMode == "off") "off" else repeatMode}",
                    tint = if (repeatMode == "off") p.ink3 else p.accent,
                    modifier = Modifier.size(22.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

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
                colors = SliderDefaults.colors(thumbColor = p.accent, activeTrackColor = p.accent, inactiveTrackColor = p.line)
            )
            GlassChip("${settings.playbackSpeed}x", false, onCycleSpeed)
        }
    }
}

@Composable
private fun PaneChip(label: String, active: Boolean, onClick: () -> Unit) {
    val p = LocalARPalette.current
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(999.dp))
            .background(if (active) p.ink else p.glassBg)
            .clickable { onClick() }
            .padding(horizontal = 10.dp, vertical = 6.dp)
    ) {
        Text(label, color = if (active) p.sky else p.ink2, fontSize = 11.5.sp, fontWeight = FontWeight.SemiBold)
    }
}

@Composable
private fun LyricsPane(
    lyrics: LyricsDoc?,
    isLoading: Boolean,
    positionMs: Long,
    lyricStyle: String,
    onSelectStyle: (String) -> Unit
) {
    val p = LocalARPalette.current
    val listState = rememberLazyListState()
    val lines = lyrics?.lines.orEmpty()
    val activeIndex = remember(lines, positionMs) {
        lines.indexOfLast { positionMs >= it.startMs && (it.endMs <= it.startMs || positionMs < it.endMs) }
            .let { if (it >= 0) it else lines.indexOfLast { positionMs >= it.startMs }.coerceAtLeast(0) }
    }
    LaunchedEffect(activeIndex, lines.size) {
        if (lines.isNotEmpty()) listState.animateScrollToItem(activeIndex.coerceIn(0, lines.lastIndex))
    }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text(
            "LYRICS · ${lyrics?.provider ?: "LRCLIB"}",
            color = p.ink3,
            fontFamily = ARMono,
            fontSize = 10.sp,
            letterSpacing = 1.2.sp
        )
        Spacer(modifier = Modifier.height(8.dp))
        LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            items(listOf("karaoke", "apple", "holo", "classic", "minimal", "verse", "constellations", "line"), key = { it }) { key ->
                val label = key.replaceFirstChar { it.uppercase() }
                GlassChip(label, lyricStyle == key, { onSelectStyle(key) })
            }
        }
        Spacer(modifier = Modifier.height(10.dp))
        when {
            isLoading -> Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("Checking LRCLIB…", color = p.ink3, fontSize = 13.sp)
            }
            lyrics == null || (lines.isEmpty() && lyrics.plain.isEmpty()) -> Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(lyrics?.message ?: "Lyrics could not be loaded right now.", color = p.ink3, fontSize = 13.sp)
            }
            lines.isNotEmpty() -> LazyColumn(
                state = listState,
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(lines.size) { index ->
                    val line = lines[index]
                    val active = index == activeIndex
                    Text(
                        text = line.text,
                        color = if (active) p.accent else p.ink2.copy(alpha = 0.72f),
                        fontFamily = ARSerif,
                        fontSize = if (active) 24.sp else 19.sp,
                        lineHeight = if (active) 30.sp else 25.sp,
                        fontWeight = if (active) FontWeight.SemiBold else FontWeight.Normal,
                        textAlign = TextAlign.Start,
                        modifier = Modifier.fillMaxWidth()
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

private fun paletteColor(hex: String): Color =
    runCatching { Color(android.graphics.Color.parseColor(hex)) }.getOrDefault(Color(0xFF808080))
