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
import androidx.compose.runtime.mutableIntStateOf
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
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ar.music.app.data.Track
import com.ar.music.app.ui.glass.ARGlassPanel
import com.ar.music.app.ui.glass.CoverArtBox
import com.ar.music.app.ui.theme.ARMono
import com.ar.music.app.ui.theme.ARSerif
import com.ar.music.app.ui.theme.LocalARPalette
import com.ar.music.app.ui.theme.LocalDynamicArtColors
import kotlin.math.PI
import kotlin.math.sin
import kotlin.random.Random

private class NoteParticle(
    var active: Boolean = false,
    var x: Float = 0f,
    var y: Float = 0f,
    var vx: Float = 0f,
    var vy: Float = 0f,
    var life: Float = 0f,
    var maxLife: Float = 1.6f,
    var sizePx: Float = 26f,
    var glyph: String = "♪",
    var tintIndex: Int = 0
)

private val NOTE_GLYPHS = arrayOf("♪", "♫", "♬", "✦")

@Composable
fun LastPlayedVinylCard(
    track: Track,
    isCurrentlyPlaying: Boolean,
    reducedMotion: Boolean,
    onPlayToggle: () -> Unit,
    onOpenPlayer: () -> Unit,
    modifier: Modifier = Modifier
) {
    val p = LocalARPalette.current
    val art = LocalDynamicArtColors.current

    var discAngle by remember { mutableFloatStateOf(0f) }
    var spinVelocity by remember { mutableFloatStateOf(0f) }
    var frameTick by remember { mutableIntStateOf(0) }
    val particles = remember { Array(18) { NoteParticle() } }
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
                            emitCooldown = 0.24f + Random.nextFloat() * 0.22f
                            particles.firstOrNull { !it.active }?.let { pt ->
                                pt.active = true
                                pt.x = 0.72f + (Random.nextFloat() - 0.5f) * 0.16f
                                pt.y = 0.50f + (Random.nextFloat() - 0.5f) * 0.24f
                                pt.vx = 0.08f + Random.nextFloat() * 0.14f
                                pt.vy = -(0.18f + Random.nextFloat() * 0.20f)
                                pt.life = 0f
                                pt.maxLife = 1.3f + Random.nextFloat() * 0.7f
                                pt.sizePx = 24f + Random.nextFloat() * 14f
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
            .height(142.dp)
            .clickable(onClick = onOpenPlayer),
        cornerRadius = 26.dp,
        elevation = 14.dp
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.horizontalGradient(
                        listOf(
                            art.glow.copy(alpha = if (p.isDark) 0.26f else 0.14f),
                            Color.Transparent,
                            art.primary.copy(alpha = 0.10f)
                        )
                    )
                )
        )

        // 60fps floating musical note particles emerging from the spinning vinyl
        Canvas(modifier = Modifier.fillMaxSize()) {
            val tick = frameTick
            if (tick >= 0) {
                for (pt in particles) {
                    if (!pt.active) continue
                    val progress = (pt.life / pt.maxLife).coerceIn(0f, 1f)
                    val alpha = sin(progress * PI.toFloat()).coerceIn(0f, 1f) * 0.92f
                    val color = if (pt.tintIndex == 0) art.primary else art.secondary
                    paint.color = android.graphics.Color.argb(
                        (alpha * 255).toInt(),
                        (color.red * 255).toInt(),
                        (color.green * 255).toInt(),
                        (color.blue * 255).toInt()
                    )
                    paint.textSize = pt.sizePx * (0.85f + 0.3f * progress)
                    drawContext.canvas.nativeCanvas.drawText(
                        pt.glyph,
                        pt.x * size.width * 0.56f,
                        pt.y * size.height,
                        paint
                    )
                }
            }
        }

        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Left: Vinyl disc half-peeking from behind slightly left-tilted artwork (-5.5°)
            Box(
                modifier = Modifier
                    .width(142.dp)
                    .height(106.dp),
                contentAlignment = Alignment.CenterStart
            ) {
                Box(
                    modifier = Modifier
                        .offset(x = 46.dp)
                        .size(92.dp)
                        .graphicsLayer { rotationZ = discAngle }
                        .clip(CircleShape)
                        .background(Color(0xFF0A0B0E))
                        .border(1.dp, Color.White.copy(alpha = 0.16f), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Canvas(Modifier.fillMaxSize()) {
                        val c = Offset(size.width / 2f, size.height / 2f)
                        val r = size.minDimension * 0.47f
                        for (i in 1..6) {
                            drawCircle(
                                color = Color.White.copy(alpha = if (i % 2 == 0) 0.13f else 0.05f),
                                radius = r * (0.38f + i * 0.095f),
                                center = c,
                                style = Stroke(width = 0.8.dp.toPx())
                            )
                        }
                        drawArc(
                            color = art.primary.copy(alpha = 0.28f),
                            startAngle = -35f,
                            sweepAngle = 55f,
                            useCenter = false,
                            style = Stroke(width = 4.dp.toPx())
                        )
                    }
                    Box(
                        modifier = Modifier
                            .size(28.dp)
                            .clip(CircleShape)
                            .background(Brush.radialGradient(listOf(art.primary, art.glow))),
                        contentAlignment = Alignment.Center
                    ) {
                        Box(
                            modifier = Modifier
                                .size(7.dp)
                                .clip(CircleShape)
                                .background(Color.Black)
                        )
                    }
                }

                // Foreground artwork tilted gently to the left (-5.5 deg)
                Box(
                    modifier = Modifier
                        .offset(x = 4.dp)
                        .size(94.dp)
                        .graphicsLayer {
                            rotationZ = -5.5f
                            shadowElevation = 18f
                        }
                        .shadow(14.dp, RoundedCornerShape(16.dp))
                        .clip(RoundedCornerShape(16.dp))
                        .border(1.dp, Color.White.copy(alpha = 0.25f), RoundedCornerShape(16.dp))
                ) {
                    CoverArtBox(
                        url = track.artworkUrl,
                        title = track.title,
                        size = 94.dp,
                        cornerRadius = 16.dp
                    )
                }
            }

            Spacer(Modifier.width(8.dp))

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = if (isCurrentlyPlaying) "SPINNING NOW" else "LAST PLAYED",
                    color = art.primary,
                    fontFamily = ARMono,
                    fontSize = 9.5.sp,
                    letterSpacing = 1.4.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = track.title,
                    color = p.ink,
                    fontFamily = ARSerif,
                    fontSize = 21.sp,
                    lineHeight = 23.sp,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = track.artistLineDisplay,
                    color = p.ink2,
                    fontSize = 12.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Spacer(Modifier.width(8.dp))

            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(CircleShape)
                    .background(art.primary)
                    .clickable(onClick = onPlayToggle),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = if (isCurrentlyPlaying) Icons.Rounded.Pause else Icons.Rounded.PlayArrow,
                    contentDescription = "Play last played track",
                    tint = Color.Black,
                    modifier = Modifier.size(22.dp)
                )
            }
        }
    }
}
