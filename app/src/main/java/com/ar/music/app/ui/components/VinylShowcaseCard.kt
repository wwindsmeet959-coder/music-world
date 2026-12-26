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
import com.ar.music.app.ui.glass.DualInkTitle
import com.ar.music.app.ui.theme.ARMono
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
    var sizePx: Float = 24f,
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
            .height(132.dp)
            .clickable(onClick = onOpenPlayer),
        cornerRadius = 22.dp,
        elevation = 10.dp
    ) {
        // Subtle atmospheric wash on left
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.horizontalGradient(
                        listOf(
                            art.glow.copy(alpha = 0.22f),
                            Color.Transparent
                        )
                    )
                )
        )

        // 60fps floating musical note particles
        Canvas(modifier = Modifier.fillMaxSize()) {
            val tick = frameTick
            if (tick >= 0) {
                for (pt in particles) {
                    if (!pt.active) continue
                    val progress = (pt.life / pt.maxLife).coerceIn(0f, 1f)
                    val alpha = sin(progress * PI.toFloat()).coerceIn(0f, 1f) * 0.85f
                    val color = if (pt.tintIndex == 0) Color(0xFFF6F5F2) else art.primary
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

        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 14.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Left: Vinyl disc half-peeking behind subtly left-tilted artwork (-5.5°)
            Box(
                modifier = Modifier
                    .width(128.dp)
                    .height(100.dp),
                contentAlignment = Alignment.CenterStart
            ) {
                Box(
                    modifier = Modifier
                        .offset(x = 40.dp)
                        .size(86.dp)
                        .graphicsLayer { rotationZ = discAngle }
                        .clip(CircleShape)
                        .background(Color(0xFF0A0B0E))
                        .border(0.9.dp, Color.White.copy(alpha = 0.14f), CircleShape),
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
                    }
                    Box(
                        modifier = Modifier
                            .size(26.dp)
                            .clip(CircleShape)
                            .background(Brush.radialGradient(listOf(art.primary, art.glow))),
                        contentAlignment = Alignment.Center
                    ) {
                        Box(
                            modifier = Modifier
                                .size(6.dp)
                                .clip(CircleShape)
                                .background(Color.Black)
                        )
                    }
                }

                Box(
                    modifier = Modifier
                        .offset(x = 2.dp)
                        .size(88.dp)
                        .graphicsLayer {
                            rotationZ = -5.5f
                            shadowElevation = 16f
                        }
                        .shadow(12.dp, RoundedCornerShape(14.dp))
                        .clip(RoundedCornerShape(14.dp))
                        .border(0.9.dp, Color.White.copy(alpha = 0.22f), RoundedCornerShape(14.dp))
                ) {
                    CoverArtBox(
                        url = track.artworkUrl,
                        title = track.title,
                        size = 88.dp,
                        cornerRadius = 14.dp
                    )
                }
            }

            Spacer(Modifier.width(6.dp))

            // Right: Exact web layout (LAST PLAYED + DualInkTitle + Artist + slim Play pill)
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(5.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(5.dp)
                            .clip(CircleShape)
                            .background(if (isCurrentlyPlaying) art.primary else p.ink3)
                    )
                    Text(
                        text = if (isCurrentlyPlaying) "SPINNING NOW" else "LAST PLAYED",
                        color = p.ink3,
                        fontFamily = ARMono,
                        fontSize = 9.sp,
                        letterSpacing = 1.2.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
                DualInkTitle(
                    text = track.title,
                    fontSize = 15.5.sp,
                    lineHeight = 19.sp,
                    seed = 11,
                    maxWords = 3
                )
                Text(
                    text = track.artistLineDisplay,
                    color = p.ink2.copy(alpha = 0.8f),
                    fontSize = 11.5.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(Modifier.height(2.dp))
                Row(
                    modifier = Modifier
                        .clip(RoundedCornerShape(999.dp))
                        .background(Color.White.copy(alpha = 0.10f))
                        .border(0.75.dp, Color.White.copy(alpha = 0.18f), RoundedCornerShape(999.dp))
                        .clickable(onClick = onPlayToggle)
                        .padding(horizontal = 14.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(5.dp)
                ) {
                    Icon(
                        imageVector = if (isCurrentlyPlaying) Icons.Rounded.Pause else Icons.Rounded.PlayArrow,
                        contentDescription = "Play",
                        tint = p.ink,
                        modifier = Modifier.size(14.dp)
                    )
                    Text(
                        text = if (isCurrentlyPlaying) "PAUSE" else "PLAY",
                        color = p.ink,
                        fontFamily = ARMono,
                        fontSize = 9.5.sp,
                        letterSpacing = 1.1.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }
    }
}
