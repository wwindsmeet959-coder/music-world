package com.ar.music.app.ui.glass

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.hypot
import kotlin.math.sin
import kotlin.random.Random

/**
 * Coordinates global full-screen "pebble in water" ripple waves and
 * realistic jagged glass-shatter shards originating from any card touch point.
 */
class GlassTouchController {
    class WaterRipple(
        val id: Long,
        val originX: Float,
        val originY: Float,
        val accent: Color,
        var progress: Float = 0f,
        val maxRadiusFrac: Float = 1.35f,
        val speed: Float = 0.78f,
        val rings: Int = 3
    )

    class GlassShard(
        var x: Float,
        var y: Float,
        var vx: Float,
        var vy: Float,
        var angle: Float,
        var vAngle: Float,
        var size: Float,
        var aspect: Float,
        var skew: Float,
        var alpha: Float
    )

    class ShatterCrack(
        val angle: Float,
        val segments: List<Pair<Float, Float>>, // (radiusPx, angleOffsetRad)
        val branches: List<Triple<Int, Float, Float>> // (segmentIdx, branchAngleOffset, branchLenPx)
    )

    val ripples = mutableStateListOf<WaterRipple>()
    var rippleSeed: Long = 0L

    // Crack & shatter state in full-screen window coordinates
    var crackActive = false
    var crackOriginX by mutableFloatStateOf(0f)
    var crackOriginY by mutableFloatStateOf(0f)
    var crackIntensity by mutableFloatStateOf(0f)
    var crackHealAlpha by mutableFloatStateOf(1f)
    var isShattering by mutableStateOf(false)
    val shards = mutableStateListOf<GlassShard>()
    var crackLines: List<ShatterCrack> = emptyList()
    var frameTick by mutableIntStateOf(0)

    fun triggerPebbleRipple(
        windowX: Float,
        windowY: Float,
        accent: Color = Color(0xFF7AD7F0),
        rings: Int = 3,
        speed: Float = 0.80f
    ) {
        rippleSeed++
        if (ripples.size > 5) ripples.removeAt(0)
        ripples.add(
            WaterRipple(
                id = rippleSeed,
                originX = windowX,
                originY = windowY,
                accent = accent,
                rings = rings,
                speed = speed
            )
        )
        frameTick++
    }

    fun startOrUpdateCrack(windowX: Float, windowY: Float, intensity: Float, accent: Color) {
        val newlyStarted = !crackActive || crackLines.isEmpty()
        crackOriginX = windowX
        crackOriginY = windowY
        crackIntensity = intensity.coerceIn(0f, 1f)
        crackHealAlpha = 1f
        crackActive = true

        if (newlyStarted) {
            crackLines = generateJaggedCracks(rayCount = 14)
            shards.clear()
        }

        if (intensity >= 0.88f && !isShattering) {
            isShattering = true
            spawnGlassShards(windowX, windowY, count = 28)
            triggerPebbleRipple(windowX, windowY, accent = accent, rings = 4, speed = 0.92f)
        }
        frameTick++
    }

    fun beginHeal() {
        crackActive = false
        frameTick++
    }

    fun clearCrackImmediately() {
        crackActive = false
        isShattering = false
        crackIntensity = 0f
        crackHealAlpha = 0f
        shards.clear()
        crackLines = emptyList()
        frameTick++
    }

    private fun generateJaggedCracks(rayCount: Int): List<ShatterCrack> {
        val list = ArrayList<ShatterCrack>(rayCount)
        val step = (2f * PI.toFloat()) / rayCount
        for (i in 0 until rayCount) {
            val baseAngle = i * step + (Random.nextFloat() - 0.5f) * step * 0.55f
            val segs = ArrayList<Pair<Float, Float>>()
            var r = 0f
            val segCount = 5 + Random.nextInt(3)
            for (s in 0 until segCount) {
                r += 24f + Random.nextFloat() * 44f
                val jitter = (Random.nextFloat() - 0.5f) * 0.28f
                segs.add(r to jitter)
            }
            val branches = ArrayList<Triple<Int, Float, Float>>()
            for (b in 1 until segs.size - 1) {
                if (Random.nextFloat() < 0.65f) {
                    val bAngle = (if (Random.nextBoolean()) 1f else -1f) * (0.35f + Random.nextFloat() * 0.45f)
                    val bLen = 18f + Random.nextFloat() * 38f
                    branches.add(Triple(b, bAngle, bLen))
                }
            }
            list.add(ShatterCrack(baseAngle, segs, branches))
        }
        return list
    }

    private fun spawnGlassShards(originX: Float, originY: Float, count: Int) {
        shards.clear()
        for (i in 0 until count) {
            val ang = (i.toFloat() / count) * 2f * PI.toFloat() + (Random.nextFloat() - 0.5f) * 0.35f
            val spd = 140f + Random.nextFloat() * 420f
            shards.add(
                GlassShard(
                    x = originX + cos(ang) * (8f + Random.nextFloat() * 24f),
                    y = originY + sin(ang) * (8f + Random.nextFloat() * 24f),
                    vx = cos(ang) * spd,
                    vy = sin(ang) * spd - 90f,
                    angle = Random.nextFloat() * 360f,
                    vAngle = (Random.nextFloat() - 0.5f) * 520f,
                    size = 10f + Random.nextFloat() * 24f,
                    aspect = 0.45f + Random.nextFloat() * 0.85f,
                    skew = (Random.nextFloat() - 0.5f) * 0.65f,
                    alpha = 0.92f
                )
            )
        }
    }
}

val LocalGlassTouchController = staticCompositionLocalOf<GlassTouchController?> { null }

/**
 * Full-screen overlay rendering:
 * 1) Concentric "pebble in water" ripple waves across the entire app screen.
 * 2) Realistic jagged refractive glass fractures & flying crystalline shards on long press/touch.
 */
@Composable
fun GlobalGlassTouchOverlay(
    controller: GlassTouchController,
    modifier: Modifier = Modifier
) {
    val active = controller.ripples.isNotEmpty() || controller.crackIntensity > 0.005f || controller.shards.isNotEmpty()

    LaunchedEffect(active, controller.crackActive) {
        if (!active) return@LaunchedEffect
        var lastNanos = 0L
        while (
            controller.ripples.isNotEmpty() ||
            controller.crackIntensity > 0.005f ||
            controller.shards.isNotEmpty()
        ) {
            withFrameNanos { now ->
                if (lastNanos != 0L) {
                    val dt = ((now - lastNanos) / 1_000_000_000f).coerceIn(0f, 0.05f)

                    // Advance water ripples across full screen
                    var rIdx = controller.ripples.lastIndex
                    while (rIdx >= 0) {
                        val rip = controller.ripples[rIdx]
                        rip.progress += dt * rip.speed
                        if (rip.progress >= 1.25f) {
                            controller.ripples.removeAt(rIdx)
                        }
                        rIdx--
                    }

                    // Advance flying crystalline glass shards with gravity
                    var sIdx = controller.shards.lastIndex
                    while (sIdx >= 0) {
                        val sh = controller.shards[sIdx]
                        sh.x += sh.vx * dt
                        sh.y += sh.vy * dt
                        sh.vy += 680f * dt // gravity
                        sh.vx *= 0.985f
                        sh.angle += sh.vAngle * dt
                        if (!controller.crackActive) {
                            sh.alpha = (sh.alpha - dt * 1.15f).coerceAtLeast(0f)
                        } else {
                            sh.alpha = (sh.alpha - dt * 0.25f).coerceAtLeast(0.18f)
                        }
                        if (sh.alpha <= 0.02f) {
                            controller.shards.removeAt(sIdx)
                        }
                        sIdx--
                    }

                    // Delayed self-healing fade after finger lifts
                    if (!controller.crackActive && controller.crackIntensity > 0f) {
                        controller.crackHealAlpha = (controller.crackHealAlpha - dt * 0.95f).coerceAtLeast(0f)
                        if (controller.crackHealAlpha <= 0.01f) {
                            controller.crackIntensity = 0f
                            controller.isShattering = false
                            controller.crackLines = emptyList()
                        }
                    }

                    controller.frameTick++
                }
                lastNanos = now
            }
        }
    }

    if (!active) return

    Canvas(modifier = modifier.fillMaxSize()) {
        val _tick = controller.frameTick
        val maxDist = hypot(size.width, size.height)

        // 1. Full-screen Pebble-in-Water Concentric Ripple Waves
        for (rip in controller.ripples) {
            val ox = rip.originX.coerceIn(0f, size.width)
            val oy = rip.originY.coerceIn(0f, size.height)
            for (k in 0 until rip.rings) {
                val localT = (rip.progress - k * 0.14f).coerceIn(0f, 1f)
                if (localT <= 0.001f || localT >= 1f) continue
                val eased = 1f - (1f - localT) * (1f - localT) * (1f - localT)
                val radius = eased * maxDist * 0.72f
                val fade = (1f - localT) * (1f - localT)
                val ringAlpha = (fade * (0.48f - k * 0.10f)).coerceIn(0f, 0.55f)
                val ringWidth = (3.4f - k * 0.6f).dp.toPx() * (0.65f + fade * 0.6f)

                // Bright water crest
                drawCircle(
                    color = Color.White.copy(alpha = ringAlpha),
                    radius = radius,
                    center = Offset(ox, oy),
                    style = Stroke(width = ringWidth)
                )
                // Subtle chromatic refraction band just behind crest
                if (radius > 10f) {
                    drawCircle(
                        color = rip.accent.copy(alpha = ringAlpha * 0.48f),
                        radius = radius - ringWidth * 1.4f,
                        center = Offset(ox, oy),
                        style = Stroke(width = ringWidth * 0.85f)
                    )
                }
            }
        }

        // 2. Realistic Jagged Glass Crack Network + Spiderweb Cross-Fractures
        val ci = controller.crackIntensity
        val ha = controller.crackHealAlpha
        if (ci > 0.05f && ha > 0.01f && controller.crackLines.isNotEmpty()) {
            val cx = controller.crackOriginX
            val cy = controller.crackOriginY
            val reach = 0.25f + ci * 0.95f

            // Bright central impact crater sheen
            drawCircle(
                brush = Brush.radialGradient(
                    listOf(
                        Color.White.copy(alpha = 0.55f * ci * ha),
                        Color.White.copy(alpha = 0.12f * ci * ha),
                        Color.Transparent
                    ),
                    center = Offset(cx, cy),
                    radius = (34f + ci * 46f).dp.toPx()
                ),
                radius = (34f + ci * 46f).dp.toPx(),
                center = Offset(cx, cy)
            )

            val prevPts = ArrayList<Offset>()
            val visibleRays = when {
                ci >= 0.85f -> controller.crackLines.size
                ci >= 0.50f -> (controller.crackLines.size * 0.68f).toInt().coerceAtLeast(6)
                else -> (controller.crackLines.size * 0.35f).toInt().coerceAtLeast(3)
            }

            for (i in 0 until visibleRays) {
                val crack = controller.crackLines[i]
                var lastPt = Offset(cx, cy)
                for ((sIdx, seg) in crack.segments.withIndex()) {
                    val (rBase, aOff) = seg
                    val r = rBase * reach * 1.45f
                    val a = crack.angle + aOff
                    val pt = Offset(cx + cos(a) * r, cy + sin(a) * r)

                    val thickness = (2.1f - sIdx * 0.24f).coerceAtLeast(0.7f).dp.toPx()
                    val alphaMain = (0.90f * ci * ha * (1f - sIdx * 0.11f)).coerceIn(0f, 0.95f)

                    // Dark edge shadow beneath glass fracture for realistic depth
                    drawLine(
                        color = Color.Black.copy(alpha = alphaMain * 0.55f),
                        start = Offset(lastPt.x + 1.2f, lastPt.y + 1.5f),
                        end = Offset(pt.x + 1.2f, pt.y + 1.5f),
                        strokeWidth = thickness + 1.dp.toPx(),
                        cap = StrokeCap.Round
                    )
                    // Specular white crystalline edge
                    drawLine(
                        color = Color.White.copy(alpha = alphaMain),
                        start = lastPt,
                        end = pt,
                        strokeWidth = thickness,
                        cap = StrokeCap.Round
                    )

                    if (sIdx == 1) prevPts.add(pt)
                    lastPt = pt
                }

                // Secondary jagged fork branches
                if (ci >= 0.50f) {
                    for ((sIdx, bOff, bLen) in crack.branches) {
                        if (sIdx >= crack.segments.size) continue
                        val (rBase, aOff) = crack.segments[sIdx]
                        val r0 = rBase * reach * 1.45f
                        val a0 = crack.angle + aOff
                        val start = Offset(cx + cos(a0) * r0, cy + sin(a0) * r0)
                        val bAngle = a0 + bOff
                        val end = Offset(start.x + cos(bAngle) * bLen * reach, start.y + sin(bAngle) * bLen * reach)
                        drawLine(
                            color = Color.White.copy(alpha = 0.65f * ci * ha),
                            start = start,
                            end = end,
                            strokeWidth = 0.85.dp.toPx(),
                            cap = StrokeCap.Round
                        )
                    }
                }
            }

            // Concentric spiderweb cross-fractures connecting adjacent rays
            if (ci >= 0.60f && prevPts.size >= 3) {
                for (i in prevPts.indices) {
                    val p1 = prevPts[i]
                    val p2 = prevPts[(i + 1) % prevPts.size]
                    drawLine(
                        color = Color.White.copy(alpha = 0.45f * ci * ha),
                        start = p1,
                        end = p2,
                        strokeWidth = 0.8.dp.toPx(),
                        cap = StrokeCap.Round
                    )
                }
            }
        }

        // 3. Scattered Refractive Glass Shards Flying Outward
        for (sh in controller.shards) {
            drawGlassShard(sh)
        }
    }
}

private fun DrawScope.drawGlassShard(sh: GlassTouchController.GlassShard) {
    val rad = sh.angle * (PI.toFloat() / 180f)
    val c = cos(rad)
    val s = sin(rad)
    val w = sh.size
    val h = sh.size * sh.aspect

    fun rot(dx: Float, dy: Float): Offset = Offset(
        sh.x + dx * c - dy * s,
        sh.y + dx * s + dy * c
    )

    val p1 = rot(-w * 0.5f, -h * 0.4f)
    val p2 = rot(w * (0.4f + sh.skew * 0.3f), -h * 0.5f)
    val p3 = rot(w * 0.5f, h * 0.45f)
    val p4 = rot(-w * (0.2f - sh.skew * 0.25f), h * 0.55f)

    val path = Path().apply {
        moveTo(p1.x, p1.y)
        lineTo(p2.x, p2.y)
        lineTo(p3.x, p3.y)
        lineTo(p4.x, p4.y)
        close()
    }

    // Translucent icy shard body
    drawPath(
        path = path,
        color = Color.White.copy(alpha = (sh.alpha * 0.32f).coerceIn(0f, 0.45f))
    )
    // Bright specular shard rim
    drawPath(
        path = path,
        color = Color.White.copy(alpha = (sh.alpha * 0.88f).coerceIn(0f, 0.92f)),
        style = Stroke(width = 1.dp.toPx(), join = StrokeJoin.Miter)
    )
}
