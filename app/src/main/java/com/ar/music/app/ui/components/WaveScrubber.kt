package com.ar.music.app.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
import com.ar.music.app.ui.theme.LocalARPalette
import com.ar.music.app.ui.theme.LocalDynamicArtColors
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.sin

@Composable
fun DynamicWaveScrubber(
    fraction: Float,
    isPlaying: Boolean,
    reducedMotion: Boolean,
    audioWaveform: FloatArray,
    onScrubChange: (Float) -> Unit,
    onScrubFinish: (Float) -> Unit,
    modifier: Modifier = Modifier
) {
    val p = LocalARPalette.current
    val art = LocalDynamicArtColors.current
    var phase by remember { mutableFloatStateOf(0f) }
    var dragFraction by remember { mutableFloatStateOf(-1f) }

    val waveWeight by animateFloatAsState(
        targetValue = if (isPlaying && !reducedMotion) 1f else 0f,
        animationSpec = tween(420),
        label = "wave_amp_morph"
    )

    val energy = remember(audioWaveform, isPlaying) {
        if (!isPlaying) 0f else {
            var sum = 0f
            val bins = audioWaveform.size.coerceAtMost(24)
            for (i in 0 until bins) sum += abs(audioWaveform[i])
            val rms = if (bins > 0) sum / bins else 0f
            (0.68f + rms * 1.45f).coerceIn(0.68f, 1.48f)
        }
    }

    LaunchedEffect(isPlaying, reducedMotion) {
        if (!isPlaying || reducedMotion) return@LaunchedEffect
        var last = 0L
        while (true) {
            withFrameNanos { now ->
                if (last != 0L) {
                    val dt = ((now - last) / 1_000_000_000f).coerceIn(0f, 0.05f)
                    phase = (phase + dt * 6.0f) % (2f * PI.toFloat())
                }
                last = now
            }
        }
    }

    val shown = (if (dragFraction >= 0f) dragFraction else fraction).coerceIn(0f, 1f)

    Canvas(
        modifier = modifier
            .fillMaxWidth()
            .height(36.dp)
            .pointerInput(Unit) {
                detectTapGestures { offset ->
                    val next = (offset.x / size.width.coerceAtLeast(1)).coerceIn(0f, 1f)
                    onScrubFinish(next)
                }
            }
            .pointerInput(Unit) {
                detectHorizontalDragGestures(
                    onDragStart = { offset ->
                        val next = (offset.x / size.width.coerceAtLeast(1)).coerceIn(0f, 1f)
                        dragFraction = next
                        onScrubChange(next)
                    },
                    onHorizontalDrag = { change, _ ->
                        change.consume()
                        val next = (change.position.x / size.width.coerceAtLeast(1)).coerceIn(0f, 1f)
                        dragFraction = next
                        onScrubChange(next)
                    },
                    onDragEnd = {
                        if (dragFraction >= 0f) {
                            onScrubFinish(dragFraction)
                            dragFraction = -1f
                        }
                    },
                    onDragCancel = { dragFraction = -1f }
                )
            }
    ) {
        val midY = size.height / 2f
        val thumbX = (size.width * shown).coerceIn(6.dp.toPx(), size.width - 6.dp.toPx())

        // Unplayed crisp straight track
        drawLine(
            color = p.line.copy(alpha = if (p.isDark) 0.20f else 0.25f),
            start = Offset(thumbX, midY),
            end = Offset(size.width, midY),
            strokeWidth = 2.6.dp.toPx(),
            cap = StrokeCap.Round
        )

        // Played segment: razor-straight when paused -> smooth dynamic artwork-colored sine wave when playing
        if (thumbX > 2f) {
            val path = Path()
            val maxAmp = 7.dp.toPx() * waveWeight * energy
            val steps = 72
            for (i in 0..steps) {
                val t = i.toFloat() / steps
                val x = thumbX * t
                val edgeTaper = sin(t * PI.toFloat()).coerceIn(0f, 1f)
                val y = midY + sin(x * 0.075f - phase) * maxAmp * (0.35f + 0.65f * edgeTaper)
                if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
            }
            drawPath(
                path = path,
                brush = Brush.horizontalGradient(
                    listOf(
                        art.glow.copy(alpha = 0.45f),
                        art.primary.copy(alpha = 0.55f),
                        art.secondary.copy(alpha = 0.45f)
                    )
                ),
                style = Stroke(width = 7.dp.toPx(), cap = StrokeCap.Round)
            )
            drawPath(
                path = path,
                brush = Brush.horizontalGradient(listOf(art.primary, art.secondary)),
                style = Stroke(width = 3.dp.toPx(), cap = StrokeCap.Round)
            )
        }

        // Sculptural vertical glass capsule thumb
        val capW = 5.dp.toPx()
        val capH = 18.dp.toPx()
        drawRoundRect(
            color = if (p.isDark) Color.White else p.ink,
            topLeft = Offset(thumbX - capW / 2f, midY - capH / 2f),
            size = Size(capW, capH),
            cornerRadius = CornerRadius(capW / 2f, capW / 2f)
        )
    }
}
