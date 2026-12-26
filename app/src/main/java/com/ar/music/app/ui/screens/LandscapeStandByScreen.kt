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
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Lyrics
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.SkipNext
import androidx.compose.material.icons.rounded.SkipPrevious
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.ar.music.app.data.LyricsDoc
import com.ar.music.app.data.Track
import com.ar.music.app.ui.glass.CoverArtBox
import com.ar.music.app.ui.glass.DualInkTitle
import com.ar.music.app.ui.theme.ARMono
import com.ar.music.app.ui.theme.ARSerif
import com.ar.music.app.ui.theme.LocalARPalette
import com.ar.music.app.ui.theme.LocalDynamicArtColors
import kotlinx.coroutines.delay
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin
import kotlin.random.Random

private class StandByOrbitNote(
    var active: Boolean = false,
    var angle: Float = 0f,
    var radiusFrac: Float = 0.42f,
    var speed: Float = 1.1f,
    var life: Float = 0f,
    var maxLife: Float = 2.2f,
    var sizePx: Float = 20f,
    var glyph: String = "♪"
)

private val STANDBY_GLYPHS = arrayOf("♪", "♫", "♬", "✦")

@Composable
fun LandscapeStandByScreen(
    track: Track?,
    isPlaying: Boolean,
    reducedMotion: Boolean,
    positionMs: Long,
    lyrics: LyricsDoc?,
    onTogglePlay: () -> Unit,
    onPrev: () -> Unit,
    onNext: () -> Unit,
    modifier: Modifier = Modifier
) {
    val p = LocalARPalette.current
    val art = LocalDynamicArtColors.current

    var clockText by remember { mutableStateOf("") }
    var dateText by remember { mutableStateOf("") }
    LaunchedEffect(Unit) {
        val timeFmt = SimpleDateFormat("HH:mm", Locale.getDefault())
        val dateFmt = SimpleDateFormat("EEE, dd MMM", Locale.getDefault())
        while (true) {
            val now = Date()
            clockText = timeFmt.format(now)
            dateText = dateFmt.format(now).uppercase()
            delay(15_000L)
        }
    }

    var discAngle by remember { mutableFloatStateOf(0f) }
    var orbitAngle by remember { mutableFloatStateOf(0f) }
    var frameTick by remember { mutableIntStateOf(0) }
    val notes = remember { Array(12) { StandByOrbitNote() } }
    val notePaint = remember {
        android.graphics.Paint(android.graphics.Paint.ANTI_ALIAS_FLAG).apply {
            textAlign = android.graphics.Paint.Align.CENTER
        }
    }

    LaunchedEffect(isPlaying, reducedMotion) {
        if (reducedMotion) return@LaunchedEffect
        var lastNanos = 0L
        var emitTimer = 0f
        while (true) {
            withFrameNanos { now ->
                if (lastNanos != 0L) {
                    val dt = ((now - lastNanos) / 1_000_000_000f).coerceIn(0f, 0.05f)
                    val spinRate = if (isPlaying) 54f else 14f
                    val orbitRate = if (isPlaying) 0.95f else 0.30f
                    discAngle = (discAngle + spinRate * dt) % 360f
                    orbitAngle = (orbitAngle + orbitRate * dt) % (2f * PI.toFloat())

                    if (isPlaying) {
                        emitTimer -= dt
                        if (emitTimer <= 0f) {
                            emitTimer = 0.42f + Random.nextFloat() * 0.35f
                            notes.firstOrNull { !it.active }?.let { n ->
                                n.active = true
                                n.angle = Random.nextFloat() * 2f * PI.toFloat()
                                n.radiusFrac = 0.38f + Random.nextFloat() * 0.10f
                                n.speed = 0.7f + Random.nextFloat() * 0.8f
                                n.life = 0f
                                n.maxLife = 1.8f + Random.nextFloat() * 0.9f
                                n.sizePx = 18f + Random.nextFloat() * 10f
                                n.glyph = STANDBY_GLYPHS[Random.nextInt(STANDBY_GLYPHS.size)]
                            }
                        }
                    }

                    var anyActive = false
                    for (n in notes) {
                        if (!n.active) continue
                        n.life += dt
                        if (n.life >= n.maxLife) {
                            n.active = false
                        } else {
                            n.angle += n.speed * dt
                            n.radiusFrac += 0.04f * dt
                            anyActive = true
                        }
                    }
                    if (isPlaying || anyActive) {
                        frameTick++
                    }
                }
                lastNanos = now
            }
        }
    }

    // Determine whether lyrics are available for the active track
    val syncedLines = lyrics?.lines?.filter { it.text.isNotBlank() }.orEmpty()
    val plainLines = lyrics?.plain?.filter { it.isNotBlank() }.orEmpty()
    val hasLyrics = syncedLines.isNotEmpty() || plainLines.isNotEmpty()

    val activeIdx = remember(syncedLines, positionMs) {
        if (syncedLines.isEmpty()) -1
        else {
            var idx = -1
            for (i in syncedLines.indices) {
                if (syncedLines[i].startMs <= positionMs + 180) idx = i else break
            }
            idx.coerceAtLeast(0)
        }
    }

    val activeLine = when {
        syncedLines.isNotEmpty() && activeIdx in syncedLines.indices -> syncedLines[activeIdx].text
        plainLines.isNotEmpty() -> plainLines.first()
        else -> null
    }
    val nextLine = if (syncedLines.isNotEmpty() && activeIdx + 1 in syncedLines.indices) {
        syncedLines[activeIdx + 1].text
    } else if (plainLines.size > 1) {
        plainLines[1]
    } else null

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFF000000))
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.safeDrawing)
                .padding(horizontal = 24.dp, vertical = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(22.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // LEFT SIDE: Orbiting Vinyl Disc + Track Info + Controls
            Column(
                modifier = Modifier
                    .weight(0.46f)
                    .fillMaxHeight(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                // Clock header in StandBy mode
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = clockText,
                        color = Color(0xFFF6F5F2),
                        fontFamily = ARSerif,
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Normal
                    )
                    Text(
                        text = "STANDBY · $dateText",
                        color = Color(0xFF9C9B96),
                        fontFamily = ARMono,
                        fontSize = 9.5.sp,
                        letterSpacing = 1.2.sp
                    )
                }

                // Vinyl disc with orbiting satellite badge & floating notes
                Box(
                    modifier = Modifier
                        .size(164.dp),
                    contentAlignment = Alignment.Center
                ) {
                    // Orbiting notes canvas
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        val _tick = frameTick
                        val cx = size.width / 2f
                        val cy = size.height / 2f
                        val baseR = size.minDimension * 0.45f
                        drawCircle(
                            color = Color.White.copy(alpha = 0.08f),
                            radius = baseR,
                            center = Offset(cx, cy),
                            style = Stroke(width = 0.8.dp.toPx())
                        )
                        if (_tick >= 0) {
                            for (n in notes) {
                                if (!n.active) continue
                                val prog = (n.life / n.maxLife).coerceIn(0f, 1f)
                                val alpha = sin(prog * PI.toFloat()).coerceIn(0f, 1f) * 0.85f
                                val r = size.minDimension * n.radiusFrac
                                val x = cx + cos(n.angle) * r
                                val y = cy + sin(n.angle) * r
                                notePaint.color = android.graphics.Color.argb(
                                    (alpha * 255).toInt(),
                                    246,
                                    245,
                                    242
                                )
                                notePaint.textSize = n.sizePx
                                drawContext.canvas.nativeCanvas.drawText(n.glyph, x, y, notePaint)
                            }
                        }
                    }

                    // Orbiting glass dot on outer ring
                    Box(
                        modifier = Modifier
                            .graphicsLayer {
                                val rPx = 74.dp.toPx()
                                translationX = cos(orbitAngle) * rPx
                                translationY = sin(orbitAngle) * rPx
                            }
                            .size(9.dp)
                            .clip(CircleShape)
                            .background(art.primary)
                    )

                    // Spinning Vinyl Disc
                    Box(
                        modifier = Modifier
                            .size(134.dp)
                            .graphicsLayer { rotationZ = discAngle }
                            .clip(CircleShape)
                            .background(Color(0xFF0A0B0E))
                            .border(1.dp, Color.White.copy(alpha = 0.16f), CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Canvas(Modifier.fillMaxSize()) {
                            val c = Offset(size.width / 2f, size.height / 2f)
                            val maxR = size.minDimension * 0.48f
                            for (g in 1..7) {
                                drawCircle(
                                    color = Color.White.copy(alpha = if (g % 2 == 0) 0.11f else 0.04f),
                                    radius = maxR * (0.34f + g * 0.09f),
                                    center = c,
                                    style = Stroke(width = 0.75.dp.toPx())
                                )
                            }
                        }
                        CoverArtBox(
                            url = track?.artworkUrl,
                            title = track?.title ?: "StandBy",
                            size = 56.dp,
                            cornerRadius = 999.dp
                        )
                    }
                }

                // Track title + artist + transport buttons
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    if (track != null) {
                        DualInkTitle(
                            text = track.title,
                            fontSize = 17.sp,
                            lineHeight = 21.sp,
                            seed = track.id.hashCode(),
                            maxWords = 4
                        )
                        Text(
                            text = track.artistLineDisplay,
                            color = Color(0xFFB5B3AE),
                            fontSize = 12.sp,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    } else {
                        Text(
                            text = "No Track Active",
                            color = Color(0xFFF6F5F2),
                            fontFamily = ARSerif,
                            fontStyle = FontStyle.Italic,
                            fontSize = 20.sp
                        )
                    }

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(18.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .clip(CircleShape)
                                .background(Color.White.copy(alpha = 0.08f))
                                .border(0.75.dp, Color.White.copy(alpha = 0.18f), CircleShape)
                                .clickable(onClick = onPrev),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Rounded.SkipPrevious, contentDescription = "Previous", tint = Color(0xFFF6F5F2), modifier = Modifier.size(20.dp))
                        }
                        Box(
                            modifier = Modifier
                                .size(46.dp)
                                .clip(CircleShape)
                                .background(Color(0xFFF6F5F2))
                                .clickable(onClick = onTogglePlay),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = if (isPlaying) Icons.Rounded.Pause else Icons.Rounded.PlayArrow,
                                contentDescription = "Play or pause",
                                tint = Color(0xFF07080A),
                                modifier = Modifier.size(24.dp)
                            )
                        }
                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .clip(CircleShape)
                                .background(Color.White.copy(alpha = 0.08f))
                                .border(0.75.dp, Color.White.copy(alpha = 0.18f), CircleShape)
                                .clickable(onClick = onNext),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Rounded.SkipNext, contentDescription = "Next", tint = Color(0xFFF6F5F2), modifier = Modifier.size(20.dp))
                        }
                    }
                }
            }

            // RIGHT SIDE:
            // If lyrics are available -> blurred artwork + lyrics display on it.
            // If lyrics are NOT available -> normal unblurred artwork.
            Box(
                modifier = Modifier
                    .weight(0.54f)
                    .fillMaxHeight()
                    .clip(RoundedCornerShape(24.dp))
                    .background(Color(0xFF0D0E12))
                    .border(0.85.dp, Color.White.copy(alpha = 0.16f), RoundedCornerShape(24.dp)),
                contentAlignment = Alignment.Center
            ) {
                val artUrl = track?.artworkUrl
                if (hasLyrics) {
                    // Blurred artwork layer
                    if (!artUrl.isNullOrBlank()) {
                        AsyncImage(
                            model = artUrl,
                            contentDescription = track?.title,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .fillMaxSize()
                                .blur(28.dp)
                                .graphicsLayer {
                                    scaleX = 1.12f
                                    scaleY = 1.12f
                                }
                        )
                    } else {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(Brush.radialGradient(listOf(art.glow.copy(alpha = 0.45f), Color(0xFF07080A))))
                        )
                    }
                    // Dark scrim over blurred art for crisp lyric legibility
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(Color.Black.copy(alpha = 0.56f))
                    )
                    // Lyrics overlay
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(Icons.Rounded.Lyrics, contentDescription = null, tint = Color(0xFFF6F5F2).copy(alpha = 0.72f), modifier = Modifier.size(14.dp))
                            Text(
                                text = "LYRICS",
                                color = Color(0xFFF6F5F2).copy(alpha = 0.72f),
                                fontFamily = ARMono,
                                fontSize = 9.5.sp,
                                letterSpacing = 1.5.sp
                            )
                        }
                        Spacer(Modifier.height(14.dp))
                        Text(
                            text = activeLine.orEmpty(),
                            color = Color(0xFFF6F5F2),
                            fontFamily = ARSerif,
                            fontStyle = FontStyle.Italic,
                            fontSize = 30.sp,
                            lineHeight = 36.sp,
                            textAlign = TextAlign.Center,
                            maxLines = 4,
                            overflow = TextOverflow.Ellipsis
                        )
                        if (!nextLine.isNullOrBlank()) {
                            Spacer(Modifier.height(12.dp))
                            Text(
                                text = nextLine,
                                color = Color(0xFFF6F5F2).copy(alpha = 0.55f),
                                fontSize = 14.sp,
                                lineHeight = 19.sp,
                                textAlign = TextAlign.Center,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                } else {
                    // No lyrics available -> show normal (unblurred) artwork
                    if (!artUrl.isNullOrBlank()) {
                        AsyncImage(
                            model = artUrl,
                            contentDescription = track?.title ?: "Artwork",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                    } else {
                        Icon(
                            imageVector = Icons.Rounded.MusicNote,
                            contentDescription = null,
                            tint = p.ink2,
                            modifier = Modifier.size(64.dp)
                        )
                    }
                }
            }
        }
    }
}
