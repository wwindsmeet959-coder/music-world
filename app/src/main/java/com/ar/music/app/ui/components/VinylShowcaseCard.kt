package com.ar.music.app.ui.components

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
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ar.music.app.data.LyricsDoc
import com.ar.music.app.data.Track
import com.ar.music.app.ui.glass.ARGlassPanel
import com.ar.music.app.ui.glass.CoverArtBox
import com.ar.music.app.ui.glass.DualInkTitle
import com.ar.music.app.ui.theme.ARMono
import com.ar.music.app.ui.theme.ARSans
import com.ar.music.app.ui.theme.ARSerif
import com.ar.music.app.ui.theme.LocalARPalette
import com.ar.music.app.ui.theme.LocalDynamicArtColors
import kotlin.math.PI
import kotlin.math.sin
import kotlin.math.cos
import androidx.compose.runtime.rememberCoroutineScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.delay
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.foundation.gestures.waitForUpOrCancellation
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.gestures.awaitEachGesture
import kotlin.random.Random

private class NoteParticle(
    var active: Boolean = false,
    var x: Float = 0f,
    var y: Float = 0f,
    var vx: Float = 0f,
    var vy: Float = 0f,
    var life: Float = 0f,
    var maxLife: Float = 1.6f,
    var sizePx: Float = 24f,
    var glyph: String = "♪",
    var tintIndex: Int = 0
)

private val NOTE_GLYPHS = arrayOf("♪", "♫", "♬", "✦")

@Composable
fun LastPlayedVinylCard(
    track: Track,
    isCurrentlyPlaying: Boolean,
    liveLyrics: LyricsDoc?,
    lyricsLoading: Boolean,
    onRetryLyrics: () -> Unit,
    positionMs: Long,
    lyricFont: String,
    reducedMotion: Boolean,
    onPlayToggle: () -> Unit,
    onOpenPlayer: () -> Unit,
    modifier: Modifier = Modifier
) {
    val p = LocalARPalette.current
    val art = LocalDynamicArtColors.current
    val haptics = LocalHapticFeedback.current
    val scope = rememberCoroutineScope()

    // 3-phase glass crack state (0f = intact, 0.25f = light tap react, 0.6f = starting crack, 1f = full shatter)
    var crackIntensity by remember { mutableFloatStateOf(0f) }
    var touchCenterX by remember { mutableFloatStateOf(0.5f) }
    var touchCenterY by remember { mutableFloatStateOf(0.5f) }
    var isHolding by remember { mutableStateOf(false) }

    var discAngle by remember { mutableFloatStateOf(0f) }
    var spinVelocity by remember { mutableFloatStateOf(0f) }
    var frameTick by remember { mutableIntStateOf(0) }
    val particles = remember { Array(16) { NoteParticle() } }
    val paint = remember {
        android.graphics.Paint(android.graphics.Paint.ANTI_ALIAS_FLAG).apply {
            textAlign = android.graphics.Paint.Align.CENTER
        }
    }

    LaunchedEffect(isCurrentlyPlaying, reducedMotion) {
        if (reducedMotion) return@LaunchedEffect
        var lastNanos = 0L
        var emitCooldown = 0f
        while (true) {
            withFrameNanos { now ->
                if (lastNanos != 0L) {
                    val dt = ((now - lastNanos) / 1_000_000_000f).coerceIn(0f, 0.05f)
                    val targetVel = if (isCurrentlyPlaying) 74f else 0f
                    spinVelocity += (targetVel - spinVelocity) * (dt * 4.5f).coerceIn(0f, 1f)
                    discAngle = (discAngle + spinVelocity * dt) % 360f

                    if (isCurrentlyPlaying) {
                        emitCooldown -= dt
                        if (emitCooldown <= 0f) {
                            emitCooldown = 0.28f + Random.nextFloat() * 0.24f
                            particles.firstOrNull { !it.active }?.let { pt ->
                                pt.active = true
                                pt.x = 0.68f + (Random.nextFloat() - 0.5f) * 0.14f
                                pt.y = 0.50f + (Random.nextFloat() - 0.5f) * 0.22f
                                pt.vx = 0.06f + Random.nextFloat() * 0.12f
                                pt.vy = -(0.16f + Random.nextFloat() * 0.18f)
                                pt.life = 0f
                                pt.maxLife = 1.3f + Random.nextFloat() * 0.6f
                                pt.sizePx = 22f + Random.nextFloat() * 12f
                                pt.glyph = NOTE_GLYPHS[Random.nextInt(NOTE_GLYPHS.size)]
                                pt.tintIndex = Random.nextInt(2)
                            }
                        }
                    }

                    var anyActive = false
                    for (pt in particles) {
                        if (!pt.active) continue
                        pt.life += dt
                        if (pt.life >= pt.maxLife) {
                            pt.active = false
                        } else {
                            pt.x += pt.vx * dt + sin(pt.life * 4f) * 0.02f * dt
                            pt.y += pt.vy * dt
                            anyActive = true
                        }
                    }
                    if (spinVelocity > 0.2f || anyActive) {
                        frameTick++
                    }
                }
                lastNanos = now
            }
        }
    }

    ARGlassPanel(
        modifier = modifier
            .fillMaxWidth()
            .height(176.dp)
            .pointerInput(Unit) {
                awaitEachGesture {
                    val down = awaitFirstDown(requireUnconsumed = false)
                    val w = size.width.coerceAtLeast(1)
                    val h = size.height.coerceAtLeast(1)
                    touchCenterX = (down.position.x / w).coerceIn(0.08f, 0.92f)
                    touchCenterY = (down.position.y / h).coerceIn(0.08f, 0.92f)
                    isHolding = true

                    // Phase 1: Normal tap — subtle glass react + light haptic
                    crackIntensity = 0.22f
                    haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)

                    val phaseJob = scope.launch {
                        // Phase 2: Long press — glass starts cracking
                        delay(260L)
                        if (isHolding) {
                            crackIntensity = 0.62f
                            haptics.performHapticFeedback(HapticFeedbackType.LongPress)
                        }
                        // Phase 3: Long touch — glass fully cracks
                        delay(420L)
                        if (isHolding) {
                            crackIntensity = 1.0f
                            haptics.performHapticFeedback(HapticFeedbackType.LongPress)
                        }
                    }

                    val up = waitForUpOrCancellation()
                    isHolding = false
                    phaseJob.cancel()

                    // On quick tap, open player while keeping the subtle glass react
                    if (up != null && crackIntensity < 0.55f) {
                        onOpenPlayer()
                    }

                    // Delayed self-healing: hold crack briefly after finger lifts, then repair smoothly
                    scope.launch {
                        delay(480L)
                        var current = crackIntensity
                        while (current > 0.01f && !isHolding) {
                            current = (current - 0.06f).coerceAtLeast(0f)
                            crackIntensity = current
                            delay(24L)
                        }
                        if (!isHolding) crackIntensity = 0f
                    }
                }
            },
        cornerRadius = 22.dp,
        elevation = 10.dp
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.horizontalGradient(
                        listOf(art.glow.copy(alpha = if (p.isDark) 0.22f else 0.12f), Color.Transparent)
                    )
                )
        )

        Canvas(modifier = Modifier.fillMaxSize()) {
            val tick = frameTick
            if (tick >= 0) {
                for (pt in particles) {
                    if (!pt.active) continue
                    val progress = (pt.life / pt.maxLife).coerceIn(0f, 1f)
                    val alpha = sin(progress * PI.toFloat()).coerceIn(0f, 1f) * 0.85f
                    val color = if (pt.tintIndex == 0) p.ink else art.primary
                    paint.color = android.graphics.Color.argb(
                        (alpha * 255).toInt(),
                        (color.red * 255).toInt(),
                        (color.green * 255).toInt(),
                        (color.blue * 255).toInt()
                    )
                    paint.textSize = pt.sizePx * (0.85f + 0.25f * progress)
                    drawContext.canvas.nativeCanvas.drawText(
                        pt.glyph,
                        pt.x * size.width * 0.50f,
                        pt.y * size.height,
                        paint
                    )
                }
            }
        }


        // 3-phase Glass Crack / Shatter & Self-Healing Overlay (Home Screen Player Card only)
        if (crackIntensity > 0.01f) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val cx = size.width * touchCenterX
                val cy = size.height * touchCenterY
                val maxR = size.maxDimension * (0.28f + crackIntensity * 0.82f)
                val mainAlpha = (crackIntensity * 0.85f).coerceIn(0f, 0.90f)
                val glowAlpha = (crackIntensity * 0.35f).coerceIn(0f, 0.40f)

                // Soft impact ripple ring on normal tap
                drawCircle(
                    color = Color.White.copy(alpha = glowAlpha),
                    radius = size.minDimension * (0.18f + crackIntensity * 0.25f),
                    center = Offset(cx, cy),
                    style = Stroke(width = 1.4.dp.toPx())
                )

                // Radial primary crack veins (appear starting Phase 2, expand full in Phase 3)
                val rayCount = when {
                    crackIntensity >= 0.85f -> 12
                    crackIntensity >= 0.50f -> 7
                    else -> 0
                }
                if (rayCount > 0) {
                    val strokeMain = (1.1f + crackIntensity * 0.9f).dp.toPx()
                    for (i in 0 until rayCount) {
                        val baseAngle = (i.toFloat() / rayCount) * (2f * kotlin.math.PI.toFloat()) + 0.23f * (i % 3)
                        val r1 = maxR * (0.32f + (i % 2) * 0.10f)
                        val midAngle = baseAngle + if (i % 2 == 0) 0.14f else -0.12f
                        val r2 = maxR * (0.68f + (i % 3) * 0.12f)
                        val p1 = Offset(cx + cos(baseAngle) * r1, cy + sin(baseAngle) * r1)
                        val p2 = Offset(cx + cos(midAngle) * r2, cy + sin(midAngle) * r2)
                        drawLine(
                            color = Color.White.copy(alpha = mainAlpha),
                            start = Offset(cx, cy),
                            end = p1,
                            strokeWidth = strokeMain,
                            cap = StrokeCap.Round
                        )
                        drawLine(
                            color = Color.White.copy(alpha = mainAlpha * 0.78f),
                            start = p1,
                            end = p2,
                            strokeWidth = strokeMain * 0.72f,
                            cap = StrokeCap.Round
                        )
                        // Branching cross-fractures on full shatter (Phase 3)
                        if (crackIntensity >= 0.85f) {
                            val nextAngle = ((i + 1).toFloat() / rayCount) * (2f * kotlin.math.PI.toFloat()) + 0.23f * ((i + 1) % 3)
                            val pr = maxR * 0.36f
                            val q1 = Offset(cx + cos(baseAngle) * pr, cy + sin(baseAngle) * pr)
                            val q2 = Offset(cx + cos(nextAngle) * pr, cy + sin(nextAngle) * pr)
                            drawLine(
                                color = Color.White.copy(alpha = mainAlpha * 0.50f),
                                start = q1,
                                end = q2,
                                strokeWidth = 0.85.dp.toPx(),
                                cap = StrokeCap.Round
                            )
                        }
                    }
                }
            }
        }

        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 12.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier.width(94.dp).height(112.dp),
                contentAlignment = Alignment.CenterStart
            ) {
                Box(
                    modifier = Modifier
                        .offset(x = 16.dp)
                        .size(78.dp)
                        .graphicsLayer { rotationZ = discAngle }
                        .clip(CircleShape)
                        .background(Color(0xFF0A0B0E))
                        .border(0.9.dp, Color.White.copy(alpha = 0.18f), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Canvas(Modifier.fillMaxSize()) {
                        val c = Offset(size.width / 2f, size.height / 2f)
                        val r = size.minDimension * 0.47f
                        for (i in 1..6) {
                            drawCircle(
                                color = Color.White.copy(alpha = if (i % 2 == 0) 0.12f else 0.045f),
                                radius = r * (0.38f + i * 0.095f),
                                center = c,
                                style = Stroke(width = 0.75.dp.toPx())
                            )
                        }
                        // A moving highlight makes the rotation visible against the circular grooves.
                        drawArc(
                            color = art.primary.copy(alpha = 0.78f),
                            startAngle = discAngle + 18f,
                            sweepAngle = 24f,
                            useCenter = false,
                            topLeft = Offset(c.x - r * 0.90f, c.y - r * 0.90f),
                            size = Size(r * 1.80f, r * 1.80f),
                            style = Stroke(width = 2.dp.toPx(), cap = StrokeCap.Round),
                        )
                    }
                    Box(
                        modifier = Modifier
                            .size(22.dp)
                            .clip(CircleShape)
                            .background(Brush.radialGradient(listOf(art.primary, art.glow))),
                        contentAlignment = Alignment.Center
                    ) {
                        Box(modifier = Modifier.size(6.dp).clip(CircleShape).background(Color.Black))
                    }
                }
                Box(
                    modifier = Modifier
                        .offset(x = 0.dp)
                        .size(84.dp)
                        .graphicsLayer { rotationZ = -5.5f; shadowElevation = 14f }
                        .shadow(10.dp, RoundedCornerShape(13.dp))
                        .clip(RoundedCornerShape(13.dp))
                        .border(0.9.dp, Color.White.copy(alpha = 0.28f), RoundedCornerShape(13.dp))
                ) {
                    CoverArtBox(url = track.artworkUrl, title = track.title, size = 84.dp, cornerRadius = 13.dp)
                }
            }

            Spacer(Modifier.width(5.dp))
            Column(
                modifier = Modifier.weight(0.76f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                    Box(
                        modifier = Modifier.size(5.dp).clip(CircleShape)
                            .background(if (isCurrentlyPlaying) art.primary else p.ink3)
                    )
                    Text(
                        text = if (isCurrentlyPlaying) "NOW PLAYING" else "LAST PLAYED",
                        color = p.ink3,
                        fontFamily = ARMono,
                        fontSize = 8.sp,
                        letterSpacing = 0.75.sp,
                        fontWeight = FontWeight.Medium,
                        maxLines = 1
                    )
                }
                DualInkTitle(text = track.title, fontSize = 13.sp, lineHeight = 16.sp, seed = 11, maxWords = 3)
                Text(
                    text = track.artistLineDisplay,
                    color = p.ink2.copy(alpha = 0.88f),
                    fontSize = 10.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Box(
                        modifier = Modifier
                            .size(38.dp)
                            .clip(CircleShape)
                            .background(p.accent)
                            .border(1.dp, if (p.isDark) Color.White.copy(alpha = 0.75f) else Color.Black.copy(alpha = 0.72f), CircleShape)
                            .clickable(onClick = onPlayToggle),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = if (isCurrentlyPlaying) Icons.Rounded.Pause else Icons.Rounded.PlayArrow,
                            contentDescription = if (isCurrentlyPlaying) "Pause" else "Play",
                            tint = p.sky,
                            modifier = Modifier.size(21.dp)
                        )
                    }
            }

            Spacer(Modifier.width(5.dp))
            HoloLiveLyrics(
                lyrics = liveLyrics,
                loading = lyricsLoading,
                onRetry = onRetryLyrics,
                positionMs = positionMs,
                font = lyricFont,
                modifier = Modifier.weight(1.04f).fillMaxHeight()
            )
        }
    }
}


@Composable
private fun HoloLiveLyrics(
    lyrics: LyricsDoc?,
    loading: Boolean,
    onRetry: () -> Unit,
    positionMs: Long,
    font: String,
    modifier: Modifier = Modifier,
) {
    val p = LocalARPalette.current
    val art = LocalDynamicArtColors.current
    val lines = lyrics?.lines.orEmpty()
    val activeIndex = lines.indexOfLast { it.startMs.toLong() <= positionMs }.coerceAtLeast(0)
    val active = lines.getOrNull(activeIndex)?.text.orEmpty()
    val lyricFamily = when (font) {
        "serif" -> ARSerif
        "mono" -> ARMono
        else -> ARSans
    }
    val lyricColor = if (p.isDark) Color.White else Color.Black
    val activeSize = when {
        active.length > 76 -> 9.sp
        active.length > 52 -> 10.sp
        active.length > 34 -> 11.sp
        else -> 12.5.sp
    }

    Column(
        modifier = modifier
            .drawBehind {
                val centre = Offset(size.width * 0.5f, size.height * 0.5f)
                val glowRadius = size.maxDimension * 0.78f
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(art.primary.copy(alpha = if (p.isDark) 0.12f else 0.08f), Color.Transparent),
                        center = centre,
                        radius = glowRadius,
                    ),
                    radius = glowRadius,
                    center = centre,
                )
            }
            .padding(horizontal = 5.dp, vertical = 7.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "HOLO  ·  LIVE",
            color = art.primary,
            fontFamily = ARMono,
            fontSize = 7.sp,
            letterSpacing = 0.7.sp,
            fontWeight = FontWeight.Bold,
            maxLines = 1
        )
        Spacer(Modifier.height(3.dp))
        if (active.isBlank()) {
            val plain = lyrics?.plain?.firstOrNull().orEmpty()
            if (plain.isNotBlank()) {
                Text("TEXT · UNSYNCED", color = art.primary.copy(alpha = 0.78f), fontFamily = ARMono, fontSize = 6.5.sp, letterSpacing = 0.3.sp, maxLines = 1)
                Text(
                    text = plain,
                    color = lyricColor.copy(alpha = 0.84f),
                    fontFamily = lyricFamily,
                    fontSize = 10.sp,
                    lineHeight = 12.sp,
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                    maxLines = 4,
                    overflow = TextOverflow.Clip,
                )
            } else {
                Text(
                    text = when {
                        loading -> "Finding\ntimed lyrics…"
                        lyrics?.instrumental == true -> "Instrumental"
                        lyrics != null -> "Timed lyrics\nunavailable"
                        else -> "Live lyrics\nwill appear here"
                    },
                    color = lyricColor.copy(alpha = 0.72f),
                    fontFamily = lyricFamily,
                    fontSize = 10.sp,
                    lineHeight = 13.sp,
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                    maxLines = 3
                )
                if (!loading && lyrics?.instrumental != true) {
                    Text(
                        text = "RETRY",
                        color = art.primary,
                        fontFamily = ARMono,
                        fontSize = 7.sp,
                        letterSpacing = 0.7.sp,
                        modifier = Modifier.clickable(onClick = onRetry).padding(top = 2.dp),
                    )
                }
            }
        } else {
            lines.getOrNull(activeIndex - 1)?.text?.takeIf { it.isNotBlank() }?.let { previous ->
                Text(
                    text = previous,
                    color = lyricColor.copy(alpha = 0.42f),
                    fontFamily = lyricFamily,
                    fontSize = 8.5.sp,
                    lineHeight = 10.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Clip,
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                    modifier = Modifier.blur(6.dp).graphicsLayer { alpha = 0.62f }
                )
            }
            Text(
                text = active,
                color = lyricColor,
                fontFamily = lyricFamily,
                fontSize = activeSize,
                lineHeight = (activeSize.value * 1.18f).sp,
                fontWeight = FontWeight.SemiBold,
                textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                style = TextStyle(shadow = Shadow(color = art.primary.copy(alpha = 0.72f), offset = Offset.Zero, blurRadius = 16f)),
                maxLines = 8,
                overflow = TextOverflow.Clip
            )
            lines.getOrNull(activeIndex + 1)?.text?.takeIf { it.isNotBlank() }?.let { next ->
                Text(
                    text = next,
                    color = lyricColor.copy(alpha = 0.42f),
                    fontFamily = lyricFamily,
                    fontSize = 8.5.sp,
                    lineHeight = 10.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Clip,
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                    modifier = Modifier.blur(6.dp).graphicsLayer { alpha = 0.62f }
                )
            }
        }
    }
}
