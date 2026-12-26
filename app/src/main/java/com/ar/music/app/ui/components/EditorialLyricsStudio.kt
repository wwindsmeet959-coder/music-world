package com.ar.music.app.ui.components

import android.content.ContentValues
import android.content.Context
import android.graphics.Bitmap
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.RectF
import android.graphics.Shader
import android.graphics.Typeface
import android.graphics.drawable.BitmapDrawable
import android.os.Build
import android.os.Environment
import android.provider.MediaStore
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.interaction.collectIsDraggedAsState
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.FormatQuote
import androidx.compose.material.icons.rounded.KeyboardArrowDown
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.res.ResourcesCompat
import coil.imageLoader
import coil.request.ImageRequest
import coil.request.SuccessResult
import com.ar.music.app.R
import com.ar.music.app.data.LyricCue
import com.ar.music.app.data.LyricWordCue
import com.ar.music.app.data.LyricsDoc
import com.ar.music.app.data.Track
import com.ar.music.app.data.normalizeLyricStyle
import com.ar.music.app.ui.glass.ARGlassPanel
import com.ar.music.app.ui.glass.CoverArtBox
import com.ar.music.app.ui.glass.StudioIconPill
import com.ar.music.app.ui.theme.ARMono
import com.ar.music.app.ui.theme.ARSerif
import com.ar.music.app.ui.theme.DynamicArtColors
import com.ar.music.app.ui.theme.LocalARPalette
import com.ar.music.app.ui.theme.LocalDynamicArtColors
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileOutputStream
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.max
import kotlin.math.sin

private val EDITORIAL_MODES = listOf(
    "folio" to "FOLIO",
    "monolith" to "MONOLITH",
    "meridian" to "MERIDIAN",
    "booklet" to "BOOKLET"
)

private val ROMAN_NUMERALS = listOf("I", "II", "III", "IV", "V", "VI", "VII", "VIII", "IX", "X", "XI", "XII")

@Composable
fun EditorialLyricsStudio(
    track: Track,
    lyrics: LyricsDoc?,
    isLoading: Boolean,
    isPlaying: Boolean,
    positionMs: Long,
    durationMs: Long,
    playbackSpeed: Float,
    lyricStyle: String,
    quotePosterOpen: Boolean,
    onQuotePosterOpenChange: (Boolean) -> Unit,
    onSelectStyle: (String) -> Unit,
    onSeekToMs: (Long) -> Unit,
    onTogglePlay: () -> Unit,
    onRefetchLyrics: (String?, String?) -> Unit,
    onShowToast: (String) -> Unit,
    onClose: () -> Unit,
    modifier: Modifier = Modifier
) {
    val p = LocalARPalette.current
    val art = LocalDynamicArtColors.current
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    val mode = normalizeLyricStyle(lyricStyle)
    var syncOffsetMs by remember(track.id) { mutableLongStateOf(0L) }
    var quoteSelectMode by remember(track.id) { mutableStateOf(false) }
    val selectedLineIndices = remember(track.id) { mutableStateListOf<Int>() }
    var matchDialogOpen by remember { mutableStateOf(false) }

    // 60fps smooth clock interpolator anchored to MediaController positionMs
    var anchorPosMs by remember(track.id) { mutableLongStateOf(positionMs) }
    var anchorWallNanos by remember(track.id) { mutableLongStateOf(System.nanoTime()) }
    var smoothPosMs by remember(track.id) { mutableLongStateOf(positionMs) }

    LaunchedEffect(positionMs) {
        anchorPosMs = positionMs
        anchorWallNanos = System.nanoTime()
        smoothPosMs = positionMs
    }

    LaunchedEffect(isPlaying, playbackSpeed, track.id) {
        if (!isPlaying) return@LaunchedEffect
        while (true) {
            withFrameNanos { now ->
                val elapsedMs = ((now - anchorWallNanos) / 1_000_000.0 * playbackSpeed.coerceAtLeast(0.25f)).toLong()
                val next = (anchorPosMs + elapsedMs).coerceAtLeast(0L)
                smoothPosMs = if (durationMs > 0L) next.coerceAtMost(durationMs) else next
            }
        }
    }

    val effectiveMs = (smoothPosMs + syncOffsetMs).coerceAtLeast(0L)
    val lines = lyrics?.lines.orEmpty()
    val plainLines = lyrics?.plain.orEmpty()

    val activeIndex = remember(lines, effectiveMs) {
        if (lines.isEmpty()) -1 else {
            val exact = lines.indexOfLast {
                effectiveMs >= it.startMs && (it.endMs <= it.startMs || effectiveMs < it.endMs)
            }
            if (exact >= 0) exact else lines.indexOfLast { effectiveMs >= it.startMs }.coerceAtLeast(0)
        }
    }

    // Refetch / Match Lyrics Dialog
    if (matchDialogOpen) {
        var customTitle by remember(track.id) { mutableStateOf(track.title) }
        var customArtist by remember(track.id) { mutableStateOf(track.artistLineDisplay) }
        AlertDialog(
            onDismissRequest = { matchDialogOpen = false },
            containerColor = Color(0xFF0E1015),
            title = {
                Text("Match Synced Lyrics", fontFamily = ARSerif, fontSize = 24.sp, color = Color(0xFFF6F5F2))
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        "Refine track title or artist to re-query LRCLIB & AETHER word-synced providers.",
                        color = Color(0xFFA6A49F),
                        fontSize = 12.5.sp
                    )
                    OutlinedTextField(
                        value = customTitle,
                        onValueChange = { customTitle = it },
                        label = { Text("Track title") },
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = customArtist,
                        onValueChange = { customArtist = it },
                        label = { Text("Artist") },
                        singleLine = true
                    )
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    matchDialogOpen = false
                    onRefetchLyrics(customTitle, customArtist)
                }) { Text("Fetch Lyrics", color = art.primary, fontWeight = FontWeight.SemiBold) }
            },
            dismissButton = {
                TextButton(onClick = { matchDialogOpen = false }) { Text("Cancel") }
            }
        )
    }

    // Editorial Quote Poster Modal (1080x1350 PNG Exporter)
    if (quotePosterOpen) {
        val quoteLines = remember(selectedLineIndices.toList(), lines, plainLines, activeIndex) {
            val sorted = selectedLineIndices.sorted()
            when {
                sorted.isNotEmpty() && lines.isNotEmpty() -> sorted.mapNotNull { lines.getOrNull(it)?.text }
                sorted.isNotEmpty() && plainLines.isNotEmpty() -> sorted.mapNotNull { plainLines.getOrNull(it) }
                lines.isNotEmpty() && activeIndex >= 0 -> listOfNotNull(
                    lines.getOrNull(activeIndex)?.text,
                    lines.getOrNull(activeIndex + 1)?.text
                )
                plainLines.isNotEmpty() -> plainLines.take(2)
                else -> listOf(track.title)
            }
        }
        EditorialQuotePosterModal(
            track = track,
            quoteLines = quoteLines,
            onDismiss = {
                onQuotePosterOpenChange(false)
                quoteSelectMode = false
                selectedLineIndices.clear()
            },
            onSavePng = {
                scope.launch {
                    val savedPath = saveQuotePosterPng(context, track, quoteLines, art)
                    if (savedPath != null) {
                        onShowToast("Poster saved to Pictures/AR Music")
                    } else {
                        onShowToast("Could not save poster image")
                    }
                }
            }
        )
    }

    // Immersive Smoked Obsidian Editorial Stage with Desaturated Atmospheric Wash + Film Grain
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFF040507))
            .background(
                Brush.verticalGradient(
                    listOf(
                        art.glow.copy(alpha = 0.28f),
                        Color(0xFF07080B).copy(alpha = 0.92f),
                        Color(0xFF030406)
                    )
                )
            )
    ) {
        // Ultra-subtle organic architectural film grain (0.035 opacity, zero clutter)
        Canvas(modifier = Modifier.fillMaxSize()) {
            val dotColor = Color.White.copy(alpha = 0.032f)
            var seed = 1337
            val count = 140
            for (i in 0 until count) {
                seed = (seed * 1103515245 + 12345) and 0x7FFFFFFF
                val x = (seed % 1000) / 1000f * size.width
                seed = (seed * 1103515245 + 12345) and 0x7FFFFFFF
                val y = (seed % 1000) / 1000f * size.height
                drawCircle(color = dotColor, radius = 0.9.dp.toPx(), center = Offset(x, y))
            }
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 18.dp, vertical = 10.dp)
        ) {
            // Top Editorial Bar: Close | Track + Live Sync Badge | Play/Pause Pill
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                StudioIconPill(onClick = onClose) {
                    Icon(
                        Icons.Rounded.KeyboardArrowDown,
                        contentDescription = "Close Lyrics Studio",
                        tint = Color(0xFFF6F5F2),
                        modifier = Modifier.size(22.dp)
                    )
                }
                Column(modifier = Modifier.weight(1f)) {
                    val badge = when {
                        isLoading -> "SEARCHING PROVIDERS"
                        lyrics?.hasWordSync == true -> "${lyrics.provider.uppercase()} · WORD SYNC"
                        lines.isNotEmpty() -> "${lyrics?.provider?.uppercase() ?: "LRCLIB"} · LIVE SYNC"
                        plainLines.isNotEmpty() -> "${lyrics?.provider?.uppercase() ?: "LRCLIB"} · ARCHIVE TEXT"
                        else -> "EDITORIAL LYRICS"
                    }
                    Text(
                        text = badge,
                        color = art.primary,
                        fontFamily = ARMono,
                        fontSize = 9.5.sp,
                        letterSpacing = 1.4.sp,
                        fontWeight = FontWeight.SemiBold,
                        maxLines = 1
                    )
                    Text(
                        text = "${track.title} — ${track.artistLineDisplay}",
                        color = Color(0xFFE7E5E0),
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Medium,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                Box(
                    modifier = Modifier
                        .size(38.dp)
                        .clip(CircleShape)
                        .background(art.primary.copy(alpha = 0.16f))
                        .border(0.9.dp, art.primary.copy(alpha = 0.45f), CircleShape)
                        .clickable(onClick = onTogglePlay),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = if (isPlaying) Icons.Rounded.Pause else Icons.Rounded.PlayArrow,
                        contentDescription = "Play or pause",
                        tint = Color(0xFFF6F5F2),
                        modifier = Modifier.size(19.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Hairline Glass Segmented Mode Switcher: FOLIO | MONOLITH | MERIDIAN | BOOKLET
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(999.dp))
                    .background(Color(0xFF12141A).copy(alpha = 0.85f))
                    .border(0.8.dp, Color.White.copy(alpha = 0.14f), RoundedCornerShape(999.dp))
                    .padding(4.dp),
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                EDITORIAL_MODES.forEach { (key, label) ->
                    val selected = mode == key
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(999.dp))
                            .background(
                                if (selected) {
                                    Brush.verticalGradient(
                                        listOf(
                                            Color.White.copy(alpha = 0.18f),
                                            art.primary.copy(alpha = 0.16f)
                                        )
                                    )
                                } else {
                                    Brush.verticalGradient(listOf(Color.Transparent, Color.Transparent))
                                }
                            )
                            .border(
                                width = if (selected) 0.8.dp else 0.dp,
                                color = if (selected) Color.White.copy(alpha = 0.34f) else Color.Transparent,
                                shape = RoundedCornerShape(999.dp)
                            )
                            .clickable { onSelectStyle(key) }
                            .padding(vertical = 8.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = label,
                            color = if (selected) Color(0xFFF8F7F4) else Color(0xFF83827F),
                            fontFamily = ARMono,
                            fontSize = 10.sp,
                            letterSpacing = 1.2.sp,
                            fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Medium,
                            maxLines = 1
                        )
                    }
                }
            }

            if (quoteSelectMode) {
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .background(art.primary.copy(alpha = 0.14f))
                        .border(0.8.dp, art.primary.copy(alpha = 0.38f), RoundedCornerShape(16.dp))
                        .padding(horizontal = 14.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = if (selectedLineIndices.isEmpty()) "Tap 1–4 lines to compose poster"
                        else "${selectedLineIndices.size}/4 lines selected",
                        color = Color(0xFFF6F5F2),
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(
                            text = "Cancel",
                            color = Color(0xFFA2A09B),
                            fontSize = 12.sp,
                            modifier = Modifier.clickable {
                                quoteSelectMode = false
                                selectedLineIndices.clear()
                            }
                        )
                        if (selectedLineIndices.isNotEmpty()) {
                            Text(
                                text = "Preview →",
                                color = art.primary,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.SemiBold,
                                modifier = Modifier.clickable { onQuotePosterOpenChange(true) }
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Main Editorial Lyrics Viewport
            Box(modifier = Modifier.fillMaxWidth().weight(1f)) {
                when {
                    isLoading -> {
                        Column(
                            modifier = Modifier.align(Alignment.Center),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            CircularProgressIndicator(color = art.primary, strokeWidth = 1.8.dp, modifier = Modifier.size(26.dp))
                            Text(
                                "SYNCHRONIZING WITH LRCLIB…",
                                color = Color(0xFF9C9A95),
                                fontFamily = ARMono,
                                fontSize = 10.5.sp,
                                letterSpacing = 1.4.sp
                            )
                        }
                    }

                    lines.isEmpty() && plainLines.isEmpty() -> {
                        Column(
                            modifier = Modifier.align(Alignment.Center).padding(horizontal = 24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Text(
                                text = "No synced sheet found.",
                                color = Color(0xFFF3F1EC),
                                fontFamily = ARSerif,
                                fontSize = 26.sp,
                                textAlign = TextAlign.Center
                            )
                            Text(
                                text = lyrics?.message ?: "Try refining the title or artist to search LRCLIB and AETHER providers.",
                                color = Color(0xFF92908B),
                                fontSize = 13.sp,
                                textAlign = TextAlign.Center,
                                lineHeight = 19.sp
                            )
                            Button(
                                onClick = { matchDialogOpen = true },
                                colors = ButtonDefaults.buttonColors(containerColor = art.primary, contentColor = Color.Black),
                                shape = RoundedCornerShape(999.dp)
                            ) {
                                Icon(Icons.Rounded.Refresh, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(Modifier.width(6.dp))
                                Text("Match Lyrics", fontWeight = FontWeight.SemiBold)
                            }
                        }
                    }

                    lines.isNotEmpty() -> {
                        when (mode) {
                            "monolith" -> MonolithStageView(
                                lines = lines,
                                activeIndex = activeIndex,
                                effectiveMs = effectiveMs,
                                durationMs = durationMs,
                                onSeekToMs = onSeekToMs
                            )
                            "meridian" -> MeridianVectorView(
                                lines = lines,
                                activeIndex = activeIndex,
                                effectiveMs = effectiveMs,
                                onSeekToMs = onSeekToMs
                            )
                            "booklet" -> BookletLinerView(
                                lines = lines,
                                activeIndex = activeIndex,
                                effectiveMs = effectiveMs,
                                quoteSelectMode = quoteSelectMode,
                                selectedIndices = selectedLineIndices,
                                onToggleSelect = { idx -> toggleQuoteLine(selectedLineIndices, idx) },
                                onSeekToMs = onSeekToMs
                            )
                            else -> FolioDepthView(
                                lines = lines,
                                activeIndex = activeIndex,
                                effectiveMs = effectiveMs,
                                quoteSelectMode = quoteSelectMode,
                                selectedIndices = selectedLineIndices,
                                onToggleSelect = { idx -> toggleQuoteLine(selectedLineIndices, idx) },
                                onSeekToMs = onSeekToMs
                            )
                        }
                    }

                    else -> {
                        // Plain lyrics archive rendering in crisp Instrument Serif
                        LazyColumn(
                            modifier = Modifier.fillMaxSize(),
                            contentPadding = PaddingValues(vertical = 18.dp),
                            verticalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            itemsIndexed(plainLines) { idx, line ->
                                val picked = idx in selectedLineIndices
                                Text(
                                    text = line,
                                    color = if (picked) art.primary else Color(0xFFDAD8D3),
                                    fontFamily = ARSerif,
                                    fontSize = 22.sp,
                                    lineHeight = 30.sp,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(10.dp))
                                        .background(if (picked) art.primary.copy(alpha = 0.14f) else Color.Transparent)
                                        .clickable(enabled = quoteSelectMode) {
                                            toggleQuoteLine(selectedLineIndices, idx)
                                        }
                                        .padding(horizontal = 6.dp, vertical = 2.dp)
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Pro Lyric Micro-Tools Bar: Sync Offset (-0.25s / 0.00s / +0.25s) | MATCH | QUOTE
            ARGlassPanel(modifier = Modifier.fillMaxWidth(), cornerRadius = 22.dp, elevation = 10.dp) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 10.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    // Millisecond Sync Offset controls
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        MicroToolPill(label = "-0.25s", active = false) {
                            syncOffsetMs = (syncOffsetMs - 250L).coerceIn(-10_000L, 10_000L)
                        }
                        val secStr = "%+.2fs".format(syncOffsetMs / 1000f)
                        MicroToolPill(
                            label = if (syncOffsetMs == 0L) "SYNC 0s" else secStr,
                            active = syncOffsetMs != 0L
                        ) {
                            syncOffsetMs = 0L
                            onShowToast("Lyrics sync offset reset")
                        }
                        MicroToolPill(label = "+0.25s", active = false) {
                            syncOffsetMs = (syncOffsetMs + 250L).coerceIn(-10_000L, 10_000L)
                        }
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        MicroToolPill(label = "MATCH", active = false) {
                            matchDialogOpen = true
                        }
                        MicroToolPill(
                            label = if (quoteSelectMode && selectedLineIndices.isNotEmpty()) "POSTER" else "QUOTE",
                            active = quoteSelectMode
                        ) {
                            if (quoteSelectMode && selectedLineIndices.isNotEmpty()) {
                                onQuotePosterOpenChange(true)
                            } else if (mode == "monolith" || mode == "meridian") {
                                onQuotePosterOpenChange(true)
                            } else {
                                quoteSelectMode = !quoteSelectMode
                                if (!quoteSelectMode) selectedLineIndices.clear()
                            }
                        }
                    }
                }
            }
        }
    }
}

private fun toggleQuoteLine(list: MutableList<Int>, idx: Int) {
    if (idx in list) {
        list.remove(idx)
    } else if (list.size < 4) {
        list.add(idx)
    }
}

// ------------------------------------------------------------------
// MODE 1: FOLIO — Museum-Grade Vertical Flow + Optical Ink Sweep + Optical Depth-of-Field
// ------------------------------------------------------------------
@Composable
private fun FolioDepthView(
    lines: List<LyricCue>,
    activeIndex: Int,
    effectiveMs: Long,
    quoteSelectMode: Boolean,
    selectedIndices: List<Int>,
    onToggleSelect: (Int) -> Unit,
    onSeekToMs: (Long) -> Unit
) {
    val art = LocalDynamicArtColors.current
    val listState = rememberLazyListState()
    val scope = rememberCoroutineScope()
    var manualScroll by remember { mutableStateOf(false) }
    val isDragged by listState.interactionSource.collectIsDraggedAsState()

    // Only pause auto-sync when the user actually drags the list — NOT on programmatic animateScrollToItem!
    LaunchedEffect(isDragged) {
        if (isDragged) {
            manualScroll = true
        }
    }

    LaunchedEffect(activeIndex, manualScroll) {
        if (!manualScroll && activeIndex >= 0 && activeIndex < lines.size) {
            listState.animateScrollToItem(
                index = (activeIndex - 1).coerceAtLeast(0),
                scrollOffset = 0
            )
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        LazyColumn(
            state = listState,
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(top = 48.dp, bottom = 140.dp),
            verticalArrangement = Arrangement.spacedBy(22.dp)
        ) {
            itemsIndexed(lines, key = { idx, c -> "folio_${idx}_${c.startMs}" }) { index, cue ->
                val isActive = index == activeIndex
                val dist = if (activeIndex < 0) 0 else abs(index - activeIndex)
                val picked = index in selectedIndices
                val nextStartMs = lines.getOrNull(index + 1)?.startMs?.toLong()

                val blurDp = when {
                    manualScroll || quoteSelectMode || isActive -> 0.dp
                    dist == 1 -> 1.1.dp
                    else -> 2.1.dp
                }
                val alphaVal = when {
                    quoteSelectMode -> if (picked) 1f else 0.72f
                    manualScroll -> if (isActive) 1f else 0.76f
                    isActive -> 1f
                    dist == 1 -> 0.44f
                    else -> 0.24f
                }

                val blurMod = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S && blurDp > 0.dp) {
                    Modifier.blur(blurDp)
                } else {
                    Modifier
                }

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(14.dp))
                        .background(if (picked) art.primary.copy(alpha = 0.14f) else Color.Transparent)
                        .clickable {
                            if (quoteSelectMode) {
                                onToggleSelect(index)
                            } else {
                                manualScroll = false
                                onSeekToMs(cue.startMs.toLong())
                            }
                        }
                        .padding(vertical = 4.dp, horizontal = 4.dp)
                        .then(blurMod)
                        .alpha(alphaVal),
                    verticalAlignment = Alignment.Top
                ) {
                    // Hairline left margin active marker
                    Box(
                        modifier = Modifier
                            .padding(top = 8.dp, end = 14.dp)
                            .width(2.dp)
                            .height(if (isActive) 34.dp else 0.dp)
                            .clip(RoundedCornerShape(999.dp))
                            .background(Brush.verticalGradient(listOf(art.primary, art.secondary)))
                    )

                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        if (isActive || manualScroll) {
                            Text(
                                text = formatTimecode(cue.startMs.toLong()),
                                color = if (isActive) art.primary else Color(0xFF6B6A67),
                                fontFamily = ARMono,
                                fontSize = 9.5.sp,
                                letterSpacing = 1.2.sp
                            )
                        }
                        if (isActive) {
                            Text(
                                text = opticalInkAnnotatedLine(cue, nextStartMs, effectiveMs, art),
                                fontFamily = ARSerif,
                                fontSize = 29.sp,
                                lineHeight = 36.sp,
                                fontWeight = FontWeight.Normal
                            )
                        } else {
                            Text(
                                text = cue.text,
                                color = if (picked) art.primary else Color(0xFFDCDAD4),
                                fontFamily = ARSerif,
                                fontSize = 23.sp,
                                lineHeight = 30.sp,
                                fontWeight = FontWeight.Normal
                            )
                        }
                    }

                    if (quoteSelectMode && picked) {
                        Icon(
                            Icons.Rounded.Check,
                            contentDescription = "Selected",
                            tint = art.primary,
                            modifier = Modifier.padding(top = 6.dp).size(18.dp)
                        )
                    }
                }
            }
        }

        // Minimal floating RESUME SYNC pill when manually scrolled
        if (manualScroll && activeIndex >= 0) {
            Box(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 12.dp)
                    .clip(RoundedCornerShape(999.dp))
                    .background(Color(0xFF15171F).copy(alpha = 0.92f))
                    .border(0.9.dp, art.primary.copy(alpha = 0.55f), RoundedCornerShape(999.dp))
                    .clickable {
                        manualScroll = false
                        scope.launch {
                            listState.animateScrollToItem((activeIndex - 1).coerceAtLeast(0))
                        }
                    }
                    .padding(horizontal = 16.dp, vertical = 8.dp)
            ) {
                Text(
                    text = "RESUME SYNC",
                    color = art.primary,
                    fontFamily = ARMono,
                    fontSize = 10.sp,
                    letterSpacing = 1.4.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}

// ------------------------------------------------------------------
// MODE 2: MONOLITH — Theatrical Cinema Single-Verse Centerpiece
// ------------------------------------------------------------------
@Composable
private fun MonolithStageView(
    lines: List<LyricCue>,
    activeIndex: Int,
    effectiveMs: Long,
    durationMs: Long,
    onSeekToMs: (Long) -> Unit
) {
    val art = LocalDynamicArtColors.current
    val idx = activeIndex.coerceIn(0, lines.lastIndex)
    val prevCue = lines.getOrNull(idx - 1)
    val activeCue = lines[idx]
    val nextCue = lines.getOrNull(idx + 1)
    val nextStartMs = nextCue?.startMs?.toLong()

    val lineEndMs = resolveLineEndMs(activeCue, nextStartMs)
    val lineProgress = if (lineEndMs > activeCue.startMs) {
        ((effectiveMs - activeCue.startMs).toFloat() / (lineEndMs - activeCue.startMs).toFloat()).coerceIn(0f, 1f)
    } else 0f

    Column(
        modifier = Modifier.fillMaxSize().padding(horizontal = 10.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Previous verse fading above
        if (prevCue != null) {
            Text(
                text = prevCue.text,
                color = Color(0xFF9C9A95).copy(alpha = 0.34f),
                fontFamily = ARSerif,
                fontStyle = FontStyle.Italic,
                fontSize = 18.sp,
                lineHeight = 25.sp,
                textAlign = TextAlign.Center,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier
                    .clickable { onSeekToMs(prevCue.startMs.toLong()) }
                    .padding(horizontal = 12.dp)
            )
            Spacer(modifier = Modifier.height(26.dp))
        }

        // Live JetBrains Mono millisecond timecode
        Text(
            text = formatTimecode(effectiveMs),
            color = art.primary,
            fontFamily = ARMono,
            fontSize = 11.sp,
            letterSpacing = 2.sp,
            fontWeight = FontWeight.Medium
        )
        Spacer(modifier = Modifier.height(14.dp))

        // Centerpiece razor-sharp active verse with optical ink sweep
        Text(
            text = opticalInkAnnotatedLine(activeCue, nextStartMs, effectiveMs, art),
            fontFamily = ARSerif,
            fontSize = 33.sp,
            lineHeight = 42.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth().padding(horizontal = 6.dp)
        )

        Spacer(modifier = Modifier.height(22.dp))

        // Whisper-thin horizontal progress filament
        Box(
            modifier = Modifier
                .fillMaxWidth(0.56f)
                .height(1.8.dp)
                .clip(RoundedCornerShape(999.dp))
                .background(Color.White.copy(alpha = 0.14f))
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(lineProgress)
                    .fillMaxHeight()
                    .background(Brush.horizontalGradient(listOf(art.primary, art.secondary)))
            )
        }

        // Next verse emerging below
        if (nextCue != null) {
            Spacer(modifier = Modifier.height(26.dp))
            Text(
                text = nextCue.text,
                color = Color(0xFFB5B3AE).copy(alpha = 0.44f),
                fontFamily = ARSerif,
                fontSize = 19.sp,
                lineHeight = 26.sp,
                textAlign = TextAlign.Center,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier
                    .clickable { onSeekToMs(nextCue.startMs.toLong()) }
                    .padding(horizontal = 12.dp)
            )
        }

        if (durationMs > 0L) {
            Spacer(modifier = Modifier.height(24.dp))
            Text(
                text = "VERSE %02d / %02d".format(idx + 1, lines.size),
                color = Color(0xFF6B6A67),
                fontFamily = ARMono,
                fontSize = 9.5.sp,
                letterSpacing = 1.6.sp
            )
        }
    }
}

// ------------------------------------------------------------------
// MODE 3: MERIDIAN — Swiss-Editorial Architectural Vector Light-Map (ZERO Cartoon!)
// ------------------------------------------------------------------
@Composable
private fun MeridianVectorView(
    lines: List<LyricCue>,
    activeIndex: Int,
    effectiveMs: Long,
    onSeekToMs: (Long) -> Unit
) {
    val art = LocalDynamicArtColors.current
    val context = LocalContext.current
    val idx = activeIndex.coerceIn(0, lines.lastIndex)
    val activeCue = lines[idx]
    val nextCue = lines.getOrNull(idx + 1)
    val words = remember(activeCue, nextCue) {
        resolveTimedWords(activeCue, nextCue?.startMs?.toLong())
    }

    val serifTypeface = remember(context) {
        runCatching { ResourcesCompat.getFont(context, R.font.instrument_serif_regular) }.getOrNull()
            ?: Typeface.SERIF
    }
    val monoTypeface = remember(context) {
        runCatching { ResourcesCompat.getFont(context, R.font.jetbrains_mono) }.getOrNull()
            ?: Typeface.MONOSPACE
    }

    val wordPaint = remember(serifTypeface) {
        Paint(Paint.ANTI_ALIAS_FLAG).apply {
            typeface = serifTypeface
            textAlign = Paint.Align.CENTER
        }
    }
    val idxPaint = remember(monoTypeface) {
        Paint(Paint.ANTI_ALIAS_FLAG).apply {
            typeface = monoTypeface
            textAlign = Paint.Align.CENTER
            textSize = 22f
        }
    }

    // Subtle serene orbital phase
    var phase by remember { mutableFloatStateOf(0f) }
    LaunchedEffect(Unit) {
        var last = 0L
        while (true) {
            withFrameNanos { now ->
                if (last != 0L) {
                    val dt = ((now - last) / 1_000_000_000f).coerceIn(0f, 0.05f)
                    phase = (phase + dt * 0.45f) % (2f * PI.toFloat())
                }
                last = now
            }
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height
            val cx = w / 2f
            val cy = h * 0.46f

            // Precision architectural meridian hairlines (Swiss editorial grid)
            val gridColor = Color.White.copy(alpha = 0.06f)
            drawLine(gridColor, Offset(w * 0.06f, cy), Offset(w * 0.94f, cy), strokeWidth = 0.75.dp.toPx())
            drawCircle(gridColor, radius = minOf(w, h) * 0.36f, center = Offset(cx, cy), style = Stroke(0.75.dp.toPx()))
            drawCircle(gridColor.copy(alpha = 0.04f), radius = minOf(w, h) * 0.22f, center = Offset(cx, cy), style = Stroke(0.65.dp.toPx()))

            val visibleWords = words.take(9)
            if (visibleWords.isNotEmpty()) {
                val n = visibleWords.size
                // Plot each word along a serene logarithmic architectural arc
                val pts = visibleWords.mapIndexed { i, _ ->
                    val frac = if (n == 1) 0.5f else i.toFloat() / (n - 1).toFloat()
                    val x = w * (0.12f + 0.76f * frac)
                    val arc = -sin(frac * PI.toFloat()) * (h * 0.14f)
                    val stagger = if (i % 2 == 0) -14.dp.toPx() else 16.dp.toPx()
                    val breathe = sin(phase + i * 0.65f) * 3.dp.toPx()
                    Offset(x, cy + arc + stagger + breathe)
                }

                // Determine active sung word index & fractional progress
                var activeWordIdx = visibleWords.indexOfLast { effectiveMs >= it.startMs }.coerceAtLeast(0)
                if (activeWordIdx >= visibleWords.size) activeWordIdx = visibleWords.lastIndex

                // Draw ultra-fine 0.75dp silver-glass connecting vector segments
                for (i in 0 until pts.lastIndex) {
                    val lit = i < activeWordIdx
                    drawLine(
                        color = if (lit) art.primary.copy(alpha = 0.55f) else Color.White.copy(alpha = 0.16f),
                        start = pts[i],
                        end = pts[i + 1],
                        strokeWidth = if (lit) 1.dp.toPx() else 0.75.dp.toPx(),
                        cap = StrokeCap.Round
                    )
                }

                // Draw precision 2dp architectural reticle nodes + concentric crosshair around active word
                pts.forEachIndexed { i, pt ->
                    val cue = visibleWords[i]
                    val fill = wordFillProgress(cue, effectiveMs)
                    val isCurrent = i == activeWordIdx

                    if (isCurrent) {
                        val ringR = 13.dp.toPx()
                        drawCircle(
                            color = art.primary.copy(alpha = 0.55f),
                            radius = ringR,
                            center = pt,
                            style = Stroke(0.9.dp.toPx())
                        )
                        // Minimalist architectural crosshair ticks
                        val tick = 4.dp.toPx()
                        drawLine(art.primary.copy(alpha = 0.75f), Offset(pt.x - ringR - tick, pt.y), Offset(pt.x - ringR + 2f, pt.y), 0.9.dp.toPx())
                        drawLine(art.primary.copy(alpha = 0.75f), Offset(pt.x + ringR - 2f, pt.y), Offset(pt.x + ringR + tick, pt.y), 0.9.dp.toPx())
                        drawLine(art.primary.copy(alpha = 0.75f), Offset(pt.x, pt.y - ringR - tick), Offset(pt.x, pt.y - ringR + 2f), 0.9.dp.toPx())
                        drawLine(art.primary.copy(alpha = 0.75f), Offset(pt.x, pt.y + ringR - 2f), Offset(pt.x, pt.y + ringR + tick), 0.9.dp.toPx())
                    }

                    drawCircle(
                        color = if (fill > 0.05f) lerpColor(Color(0xFF9C9A95), art.secondary, fill) else Color.White.copy(alpha = 0.34f),
                        radius = if (isCurrent) 2.8.dp.toPx() else 2.dp.toPx(),
                        center = pt
                    )

                    // Crisp Instrument Serif word typography above/below node
                    val labelColor = lerpColor(Color(0xFF686764), Color(0xFFF8F7F4), fill)
                    wordPaint.color = labelColor.toArgb()
                    wordPaint.textSize = if (isCurrent) 54f else 42f
                    val yOffset = if (i % 2 == 0) -22.dp.toPx() else 32.dp.toPx()
                    drawContext.canvas.nativeCanvas.drawText(cue.text, pt.x, pt.y + yOffset, wordPaint)

                    if (isCurrent) {
                        idxPaint.color = art.primary.copy(alpha = 0.75f).toArgb()
                        drawContext.canvas.nativeCanvas.drawText("%02d".format(i + 1), pt.x, pt.y + (if (i % 2 == 0) 24.dp.toPx() else -18.dp.toPx()), idxPaint)
                    }
                }
            }
        }

        // Bottom caption: live timecode + full active verse + next verse
        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(
                text = "MERIDIAN · ${formatTimecode(effectiveMs)}",
                color = art.primary,
                fontFamily = ARMono,
                fontSize = 9.5.sp,
                letterSpacing = 1.6.sp
            )
            if (nextCue != null) {
                Text(
                    text = nextCue.text,
                    color = Color(0xFF8E8C88),
                    fontFamily = ARSerif,
                    fontStyle = FontStyle.Italic,
                    fontSize = 16.sp,
                    textAlign = TextAlign.Center,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.clickable { onSeekToMs(nextCue.startMs.toLong()) }
                )
            }
        }
    }
}

// ------------------------------------------------------------------
// MODE 4: BOOKLET — Archival Vinyl Gatefold Liner Sheet
// ------------------------------------------------------------------
@Composable
private fun BookletLinerView(
    lines: List<LyricCue>,
    activeIndex: Int,
    effectiveMs: Long,
    quoteSelectMode: Boolean,
    selectedIndices: List<Int>,
    onToggleSelect: (Int) -> Unit,
    onSeekToMs: (Long) -> Unit
) {
    val art = LocalDynamicArtColors.current
    val listState = rememberLazyListState()
    val progress = if (lines.isNotEmpty() && activeIndex >= 0) {
        (activeIndex + 1).toFloat() / lines.size.toFloat()
    } else 0f

    LaunchedEffect(activeIndex) {
        if (!quoteSelectMode && activeIndex >= 0 && activeIndex < lines.size) {
            listState.animateScrollToItem((activeIndex - 2).coerceAtLeast(0))
        }
    }

    Row(modifier = Modifier.fillMaxSize()) {
        // Left hairline archival reading-progress spine
        Box(
            modifier = Modifier
                .padding(top = 12.dp, bottom = 12.dp, end = 14.dp)
                .width(1.5.dp)
                .fillMaxHeight()
                .background(Color.White.copy(alpha = 0.10f))
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .fillMaxHeight(progress.coerceIn(0.04f, 1f))
                    .background(Brush.verticalGradient(listOf(art.primary, art.secondary)))
            )
        }

        LazyColumn(
            state = listState,
            modifier = Modifier.weight(1f).fillMaxHeight(),
            contentPadding = PaddingValues(top = 8.dp, bottom = 120.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            itemsIndexed(lines, key = { idx, c -> "booklet_${idx}_${c.startMs}" }) { index, cue ->
                val isActive = index == activeIndex
                val isPast = activeIndex >= 0 && index < activeIndex
                val picked = index in selectedIndices
                val nextStartMs = lines.getOrNull(index + 1)?.startMs?.toLong()

                // Roman numeral stanza divider every 4 lines
                if (index % 4 == 0) {
                    val stanza = index / 4
                    val roman = ROMAN_NUMERALS.getOrElse(stanza) { "${stanza + 1}" }
                    if (index > 0) Spacer(modifier = Modifier.height(10.dp))
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.padding(bottom = 2.dp)
                    ) {
                        Text(
                            text = roman,
                            color = art.primary.copy(alpha = 0.78f),
                            fontFamily = ARMono,
                            fontSize = 9.5.sp,
                            letterSpacing = 1.6.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                        HorizontalDivider(color = Color.White.copy(alpha = 0.08f), thickness = 0.6.dp)
                    }
                }

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(10.dp))
                        .background(if (picked) art.primary.copy(alpha = 0.14f) else Color.Transparent)
                        .clickable {
                            if (quoteSelectMode) onToggleSelect(index) else onSeekToMs(cue.startMs.toLong())
                        }
                        .padding(horizontal = 4.dp, vertical = 3.dp)
                ) {
                    if (isActive) {
                        Text(
                            text = opticalInkAnnotatedLine(cue, nextStartMs, effectiveMs, art),
                            fontFamily = ARSerif,
                            fontSize = 22.sp,
                            lineHeight = 30.sp
                        )
                    } else {
                        Text(
                            text = cue.text,
                            color = when {
                                picked -> art.primary
                                isPast -> Color(0xFFC9C7C1).copy(alpha = 0.76f)
                                else -> Color(0xFF7B7A76)
                            },
                            fontFamily = ARSerif,
                            fontSize = 20.sp,
                            lineHeight = 28.sp
                        )
                    }
                }
            }
        }
    }
}

// ------------------------------------------------------------------
// Editorial Quote Poster Preview Modal + High-Res 1080x1350 PNG Exporter
// ------------------------------------------------------------------
@Composable
private fun EditorialQuotePosterModal(
    track: Track,
    quoteLines: List<String>,
    onDismiss: () -> Unit,
    onSavePng: () -> Unit
) {
    val art = LocalDynamicArtColors.current
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black.copy(alpha = 0.86f))
            .clickable(onClick = onDismiss)
            .padding(horizontal = 22.dp, vertical = 32.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().clickable(enabled = false) {},
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // 4:5 Museum-Grade Obsidian Glass Typography Poster Preview
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(0.8f)
                    .clip(RoundedCornerShape(28.dp))
                    .background(
                        Brush.verticalGradient(
                            listOf(
                                Color(0xFF14161D),
                                art.glow.copy(alpha = 0.34f),
                                Color(0xFF07080B)
                            )
                        )
                    )
                    .border(
                        1.dp,
                        Brush.verticalGradient(listOf(Color.White.copy(alpha = 0.38f), Color.White.copy(alpha = 0.08f))),
                        RoundedCornerShape(28.dp)
                    )
                    .padding(24.dp)
            ) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        CoverArtBox(url = track.artworkUrl, title = track.title, size = 48.dp, cornerRadius = 12.dp)
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = track.title,
                                color = Color(0xFFF6F5F2),
                                fontFamily = ARSerif,
                                fontSize = 20.sp,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = track.artistLineDisplay.uppercase(),
                                color = art.primary,
                                fontFamily = ARMono,
                                fontSize = 9.5.sp,
                                letterSpacing = 1.2.sp,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }

                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        quoteLines.forEach { line ->
                            Text(
                                text = line,
                                color = Color(0xFFF8F7F4),
                                fontFamily = ARSerif,
                                fontSize = if (quoteLines.size <= 2) 28.sp else 22.sp,
                                lineHeight = if (quoteLines.size <= 2) 35.sp else 28.sp
                            )
                        }
                    }

                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        HorizontalDivider(color = Color.White.copy(alpha = 0.18f), thickness = 0.7.dp)
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("AR MUSIC · FOLIO EDITION", color = Color(0xFF9C9A95), fontFamily = ARMono, fontSize = 9.sp, letterSpacing = 1.5.sp)
                            Text("SOUND, HELD IN GLASS", color = art.primary, fontFamily = ARMono, fontSize = 9.sp, letterSpacing = 1.2.sp)
                        }
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Button(
                    onClick = onDismiss,
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1A1C24), contentColor = Color(0xFFF6F5F2)),
                    shape = RoundedCornerShape(999.dp),
                    modifier = Modifier.weight(1f).height(48.dp)
                ) {
                    Text("Close", fontWeight = FontWeight.Medium)
                }
                Button(
                    onClick = onSavePng,
                    colors = ButtonDefaults.buttonColors(containerColor = art.primary, contentColor = Color.Black),
                    shape = RoundedCornerShape(999.dp),
                    modifier = Modifier.weight(1.4f).height(48.dp)
                ) {
                    Icon(Icons.Rounded.Download, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text("Save PNG Poster", fontWeight = FontWeight.SemiBold)
                }
            }
        }
    }
}

private suspend fun saveQuotePosterPng(
    context: Context,
    track: Track,
    quoteLines: List<String>,
    art: DynamicArtColors
): String? = withContext(Dispatchers.IO) {
    runCatching {
        val width = 1080
        val height = 1350
        val bmp = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888)
        val canvas = android.graphics.Canvas(bmp)

        val bgPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            shader = LinearGradient(
                0f, 0f, 0f, height.toFloat(),
                intArrayOf(0xFF14161D.toInt(), art.glow.copy(alpha = 0.55f).toArgb(), 0xFF06070A.toInt()),
                floatArrayOf(0f, 0.48f, 1f),
                Shader.TileMode.CLAMP
            )
        }
        canvas.drawRect(0f, 0f, width.toFloat(), height.toFloat(), bgPaint)

        // Subtle grain dots
        val grainPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = 0x0CFFFFFF }
        var seed = 4242
        for (i in 0 until 600) {
            seed = (seed * 1103515245 + 12345) and 0x7FFFFFFF
            val gx = (seed % width).toFloat()
            seed = (seed * 1103515245 + 12345) and 0x7FFFFFFF
            val gy = (seed % height).toFloat()
            canvas.drawCircle(gx, gy, 1.5f, grainPaint)
        }

        // Load artwork bitmap if available
        val artBmp = track.artworkUrl?.let { url ->
            runCatching {
                val req = ImageRequest.Builder(context).data(url).allowHardware(false).size(256).build()
                val res = context.imageLoader.execute(req) as? SuccessResult
                (res?.drawable as? BitmapDrawable)?.bitmap
            }.getOrNull()
        }

        val serif = runCatching { ResourcesCompat.getFont(context, R.font.instrument_serif_regular) }.getOrNull() ?: Typeface.SERIF
        val mono = runCatching { ResourcesCompat.getFont(context, R.font.jetbrains_mono) }.getOrNull() ?: Typeface.MONOSPACE

        // Header artwork & track metadata
        if (artBmp != null) {
            val dest = RectF(84f, 88f, 224f, 228f)
            canvas.drawBitmap(artBmp, null, dest, Paint(Paint.FILTER_BITMAP_FLAG))
        }
        val titlePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            typeface = serif
            textSize = 54f
            color = 0xFFF6F5F2.toInt()
        }
        val artistPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            typeface = mono
            textSize = 26f
            color = art.primary.toArgb()
        }
        val textLeft = if (artBmp != null) 258f else 84f
        canvas.drawText(track.title.take(30), textLeft, 152f, titlePaint)
        canvas.drawText(track.artistLineDisplay.uppercase().take(36), textLeft, 198f, artistPaint)

        // Wrapped editorial quote lines
        val quotePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            typeface = serif
            textSize = if (quoteLines.size <= 2) 86f else 68f
            color = 0xFFF8F7F4.toInt()
        }
        val maxTextW = width - 168f
        val wrapped = mutableListOf<String>()
        quoteLines.forEach { rawLine ->
            val words = rawLine.split(" ")
            var cur = ""
            words.forEach { w ->
                val test = if (cur.isEmpty()) w else "$cur $w"
                if (quotePaint.measureText(test) <= maxTextW) {
                    cur = test
                } else {
                    if (cur.isNotEmpty()) wrapped.add(cur)
                    cur = w
                }
            }
            if (cur.isNotEmpty()) wrapped.add(cur)
        }

        val lineH = quotePaint.textSize * 1.24f
        var y = (height / 2f) - (wrapped.size * lineH) / 2f + quotePaint.textSize * 0.5f
        wrapped.take(9).forEach { wLine ->
            canvas.drawText(wLine, 84f, y, quotePaint)
            y += lineH
        }

        // Hairline footer rule
        val rulePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = 0x33FFFFFF
            strokeWidth = 2f
        }
        canvas.drawLine(84f, height - 156f, width - 84f, height - 156f, rulePaint)

        val footPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            typeface = mono
            textSize = 24f
            color = 0xFF9C9A95.toInt()
        }
        canvas.drawText("AR MUSIC · FOLIO EDITION", 84f, height - 102f, footPaint)
        footPaint.color = art.primary.toArgb()
        footPaint.textAlign = Paint.Align.RIGHT
        canvas.drawText("SOUND, HELD IN GLASS", width - 84f, height - 102f, footPaint)

        val fileName = "AR_Music_Quote_${System.currentTimeMillis()}.png"
        val outPath: String? = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            val values = ContentValues().apply {
                put(MediaStore.Images.Media.DISPLAY_NAME, fileName)
                put(MediaStore.Images.Media.MIME_TYPE, "image/png")
                put(MediaStore.Images.Media.RELATIVE_PATH, "${Environment.DIRECTORY_PICTURES}/AR Music")
            }
            val uri = context.contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values)
            if (uri != null) {
                context.contentResolver.openOutputStream(uri)?.use { out ->
                    bmp.compress(Bitmap.CompressFormat.PNG, 100, out)
                }
                uri.toString()
            } else null
        } else {
            val dir = File(context.getExternalFilesDir(Environment.DIRECTORY_PICTURES), "AR Music").apply { mkdirs() }
            val file = File(dir, fileName)
            FileOutputStream(file).use { out -> bmp.compress(Bitmap.CompressFormat.PNG, 100, out) }
            file.absolutePath
        }
        bmp.recycle()
        outPath
    }.getOrNull()
}

// ------------------------------------------------------------------
// Optical Ink Word Illumination & Timing Helpers
// ------------------------------------------------------------------
private fun resolveLineEndMs(cue: LyricCue, nextStartMs: Long?): Long {
    return when {
        cue.endMs > cue.startMs -> cue.endMs.toLong()
        nextStartMs != null && nextStartMs > cue.startMs -> nextStartMs
        else -> cue.startMs.toLong() + 4200L
    }
}

private fun resolveTimedWords(cue: LyricCue, nextStartMs: Long?): List<LyricWordCue> {
    if (cue.words.isNotEmpty()) return cue.words
    val parts = cue.text.trim().split(Regex("\\s+")).filter { it.isNotBlank() }
    if (parts.isEmpty()) return emptyList()
    val start = cue.startMs.toLong()
    val end = resolveLineEndMs(cue, nextStartMs)
    val span = max(400L, end - start)
    val totalWeight = parts.sumOf { max(2, it.length) }.toDouble()
    var cursor = start.toDouble()
    return parts.map { word ->
        val wSpan = span * (max(2, word.length) / totalWeight)
        val wStart = cursor.toInt()
        cursor += wSpan
        val wEnd = cursor.toInt().coerceAtLeast(wStart + 80)
        LyricWordCue(startMs = wStart, endMs = wEnd, text = word)
    }
}

private fun wordFillProgress(word: LyricWordCue, effectiveMs: Long): Float {
    val span = max(120, word.endMs - word.startMs)
    return ((effectiveMs - word.startMs).toFloat() / span.toFloat()).coerceIn(0f, 1f)
}

private fun opticalInkAnnotatedLine(
    cue: LyricCue,
    nextStartMs: Long?,
    effectiveMs: Long,
    art: DynamicArtColors
): AnnotatedString {
    val words = resolveTimedWords(cue, nextStartMs)
    val unlitInk = Color(0xFF6F7075)
    val litInk = lerpColor(Color(0xFFF9F8F5), art.primary, 0.16f)
    return buildAnnotatedString {
        words.forEachIndexed { idx, w ->
            val fill = wordFillProgress(w, effectiveMs)
            val color = lerpColor(unlitInk, litInk, fill)
            pushStyle(SpanStyle(color = color))
            append(w.text)
            pop()
            if (idx < words.lastIndex) append(" ")
        }
    }
}

@Composable
private fun MicroToolPill(label: String, active: Boolean, onClick: () -> Unit) {
    val art = LocalDynamicArtColors.current
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(999.dp))
            .background(if (active) art.primary.copy(alpha = 0.22f) else Color.White.copy(alpha = 0.06f))
            .border(
                0.8.dp,
                if (active) art.primary.copy(alpha = 0.55f) else Color.White.copy(alpha = 0.12f),
                RoundedCornerShape(999.dp)
            )
            .clickable(onClick = onClick)
            .padding(horizontal = 10.dp, vertical = 6.dp)
    ) {
        Text(
            text = label,
            color = if (active) art.primary else Color(0xFFD5D3CE),
            fontFamily = ARMono,
            fontSize = 9.5.sp,
            letterSpacing = 0.8.sp,
            fontWeight = if (active) FontWeight.SemiBold else FontWeight.Medium,
            maxLines = 1
        )
    }
}

private fun formatTimecode(ms: Long): String {
    val clamped = ms.coerceAtLeast(0L)
    val mins = (clamped / 60_000L).toInt()
    val secs = ((clamped % 60_000L) / 1000L).toInt()
    val tenths = ((clamped % 1000L) / 100L).toInt()
    return "%02d:%02d.%d".format(mins, secs, tenths)
}

private fun lerpColor(start: Color, end: Color, fraction: Float): Color {
    val t = fraction.coerceIn(0f, 1f)
    return Color(
        red = start.red + (end.red - start.red) * t,
        green = start.green + (end.green - start.green) * t,
        blue = start.blue + (end.blue - start.blue) * t,
        alpha = start.alpha + (end.alpha - start.alpha) * t
    )
}
