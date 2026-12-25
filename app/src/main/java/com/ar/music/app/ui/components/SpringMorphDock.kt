package com.ar.music.app.ui.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.LibraryMusic
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.SkipNext
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection
import androidx.compose.ui.input.nestedscroll.NestedScrollSource
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.lerp
import androidx.compose.ui.unit.sp
import com.ar.music.app.data.Track
import com.ar.music.app.ui.glass.CoverArtBox
import com.ar.music.app.ui.theme.LocalARPalette
import com.ar.music.app.ui.theme.LocalDynamicArtColors
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
import kotlin.math.PI
import kotlin.math.roundToInt
import kotlin.math.sin

enum class DockTab(val label: String, val icon: ImageVector) {
    Home("Curate", Icons.Rounded.Home),
    Search("Explore", Icons.Rounded.Search),
    Library("Archive", Icons.Rounded.LibraryMusic),
    Profile("Aura", Icons.Rounded.Person)
}

@Stable
class SpringDockController(private val scope: CoroutineScope) {
    val progress = Animatable(0f) // 0f = full 4-tab dock, 1f = bottom-left active orb
    var isCollapsed by mutableStateOf(false)
        private set
    private var unlockScrollAtMs by mutableLongStateOf(0L)
    private var accumulatedDy = 0f

    private val dockSpring = spring<Float>(
        dampingRatio = 0.82f,
        stiffness = 260f
    )

    fun expand(lockScrollMs: Long = 650L) {
        isCollapsed = false
        accumulatedDy = 0f
        unlockScrollAtMs = System.currentTimeMillis() + lockScrollMs
        scope.launch { progress.animateTo(0f, dockSpring) }
    }

    fun collapse() {
        isCollapsed = true
        accumulatedDy = 0f
        scope.launch { progress.animateTo(1f, dockSpring) }
    }

    val nestedScrollConnection = object : NestedScrollConnection {
        override fun onPreScroll(available: Offset, source: NestedScrollSource): Offset {
            val now = System.currentTimeMillis()
            if (now < unlockScrollAtMs) return Offset.Zero
            val dy = available.y
            accumulatedDy = (accumulatedDy + dy).coerceIn(-120f, 120f)
            if (accumulatedDy < -36f && !isCollapsed) {
                collapse()
            } else if (accumulatedDy > 48f && isCollapsed) {
                expand(lockScrollMs = 240L)
            }
            return Offset.Zero
        }
    }
}

@Composable
fun rememberSpringDockController(): SpringDockController {
    val scope = rememberCoroutineScope()
    return remember(scope) { SpringDockController(scope) }
}

@Composable
fun PinnedSpringBottomChrome(
    controller: SpringDockController,
    currentTab: DockTab,
    onSelectTab: (DockTab) -> Unit,
    currentTrack: Track?,
    isPlaying: Boolean,
    reducedMotion: Boolean,
    progressFraction: Float,
    onOpenPlayer: () -> Unit,
    onTogglePlay: () -> Unit,
    onNext: () -> Unit,
    modifier: Modifier = Modifier
) {
    val p = LocalARPalette.current
    val art = LocalDynamicArtColors.current
    val density = LocalDensity.current
    val morph = controller.progress.value.coerceIn(0f, 1f)

    var wavePhase by remember { mutableFloatStateOf(0f) }
    LaunchedEffect(isPlaying, reducedMotion) {
        if (!isPlaying || reducedMotion) return@LaunchedEffect
        var last = 0L
        while (true) {
            withFrameNanos { now ->
                if (last != 0L) {
                    val dt = ((now - last) / 1_000_000_000f).coerceIn(0f, 0.05f)
                    wavePhase = (wavePhase + dt * 5.2f) % (2f * PI.toFloat())
                }
                last = now
            }
        }
    }

    val dockBg = if (p.isDark) {
        Brush.verticalGradient(listOf(Color(0xFF21232B).copy(alpha = 0.90f), Color(0xFF0E0F14).copy(alpha = 0.95f)))
    } else {
        Brush.verticalGradient(listOf(Color.White.copy(alpha = 0.94f), Color(0xFFECEAE4).copy(alpha = 0.92f)))
    }

    BoxWithConstraints(
        modifier = modifier
            .fillMaxWidth()
            .navigationBarsPadding()
            .padding(horizontal = 14.dp, vertical = 12.dp)
            .height(132.dp),
        contentAlignment = Alignment.BottomStart
    ) {
        val fullWidth = maxWidth
        val orbSize = 58.dp
        val dockHeight = lerp(62.dp, orbSize, morph)
        val dockWidth = lerp(fullWidth, orbSize, morph)
        val dockRadius = lerp(31.dp, 29.dp, morph)

        // Mini-player glides from row above down beside the circular orb with zero overlap
        if (currentTrack != null) {
            val miniLeft = lerp(0.dp, orbSize + 10.dp, morph)
            val miniWidth = lerp(fullWidth, (fullWidth - orbSize - 10.dp).coerceAtLeast(160.dp), morph)
            val miniOffsetY = lerp(-70.dp, 0.dp, morph)
            val miniHeight = lerp(60.dp, orbSize, morph)

            Box(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .offset {
                        IntOffset(
                            x = with(density) { miniLeft.toPx().roundToInt() },
                            y = with(density) { miniOffsetY.toPx().roundToInt() }
                        )
                    }
                    .width(miniWidth)
                    .height(miniHeight)
                    .shadow(16.dp, RoundedCornerShape(29.dp), ambientColor = Color.Black, spotColor = Color.Black)
                    .clip(RoundedCornerShape(29.dp))
                    .background(dockBg)
                    .border(
                        1.dp,
                        Brush.verticalGradient(listOf(p.glassSpecular, p.glassBorder, Color.Transparent)),
                        RoundedCornerShape(29.dp)
                    )
                    .clickable(onClick = onOpenPlayer)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(start = 10.dp, end = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    CoverArtBox(
                        url = currentTrack.artworkUrl,
                        title = currentTrack.title,
                        size = 40.dp,
                        cornerRadius = 12.dp
                    )
                    Spacer(Modifier.width(10.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = currentTrack.title,
                            color = p.ink,
                            fontSize = 13.5.sp,
                            fontWeight = FontWeight.SemiBold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = currentTrack.artistLineDisplay,
                            color = p.ink2,
                            fontSize = 11.5.sp,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(CircleShape)
                            .background(art.primary.copy(alpha = 0.18f))
                            .border(1.dp, art.primary.copy(alpha = 0.45f), CircleShape)
                            .clickable(onClick = onTogglePlay),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = if (isPlaying) Icons.Rounded.Pause else Icons.Rounded.PlayArrow,
                            contentDescription = "Play or pause",
                            tint = p.ink,
                            modifier = Modifier.size(19.dp)
                        )
                    }
                    if (morph < 0.7f) {
                        IconButton(
                            onClick = onNext,
                            modifier = Modifier
                                .size(34.dp)
                                .graphicsLayer { alpha = (1f - morph * 1.4f).coerceIn(0f, 1f) }
                        ) {
                            Icon(Icons.Rounded.SkipNext, contentDescription = "Next", tint = p.ink2, modifier = Modifier.size(20.dp))
                        }
                    }
                }

                // Dynamic artwork-colored micro-wave progress line along bottom rim
                Canvas(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .fillMaxWidth()
                        .padding(horizontal = 18.dp)
                        .height(5.dp)
                ) {
                    val midY = size.height / 2f
                    val progX = (size.width * progressFraction.coerceIn(0f, 1f))
                    drawLine(
                        color = p.line,
                        start = Offset(0f, midY),
                        end = Offset(size.width, midY),
                        strokeWidth = 1.6.dp.toPx(),
                        cap = StrokeCap.Round
                    )
                    if (progX > 2f) {
                        val path = Path()
                        val amp = if (isPlaying && !reducedMotion) 1.8.dp.toPx() else 0f
                        val steps = 28
                        for (i in 0..steps) {
                            val t = i.toFloat() / steps
                            val x = progX * t
                            val y = midY + sin(x * 0.16f - wavePhase) * amp
                            if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
                        }
                        drawPath(
                            path = path,
                            brush = Brush.horizontalGradient(listOf(art.primary, art.secondary)),
                            style = Stroke(width = 2.dp.toPx(), cap = StrokeCap.Round)
                        )
                    }
                }
            }
        }

        // Morphing 4-Tab Liquid Glass Dock <-> Bottom-Left Circular Active-Tab Orb
        Box(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .width(dockWidth)
                .height(dockHeight)
                .shadow(18.dp, RoundedCornerShape(dockRadius), ambientColor = Color.Black, spotColor = Color.Black)
                .clip(RoundedCornerShape(dockRadius))
                .background(dockBg)
                .border(
                    1.dp,
                    Brush.verticalGradient(listOf(p.glassSpecular, p.glassBorder, Color.White.copy(alpha = 0.06f))),
                    RoundedCornerShape(dockRadius)
                )
                .pointerInput(currentTab, controller.isCollapsed) {
                    var dragAccum = 0f
                    detectHorizontalDragGestures(
                        onDragStart = { dragAccum = 0f },
                        onHorizontalDrag = { change, dragAmount ->
                            dragAccum += dragAmount
                            if (controller.isCollapsed && dragAccum > 20f) {
                                controller.expand()
                            } else if (!controller.isCollapsed && size.width > 0) {
                                val fraction = (change.position.x / size.width.toFloat()).coerceIn(0f, 0.999f)
                                val idx = (fraction * DockTab.entries.size).toInt().coerceIn(0, DockTab.entries.lastIndex)
                                val target = DockTab.entries[idx]
                                if (target != currentTab) onSelectTab(target)
                            }
                        }
                    )
                }
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null,
                    enabled = morph > 0.55f
                ) {
                    controller.expand()
                },
            contentAlignment = Alignment.Center
        ) {
            if (morph > 0.72f) {
                // Collapsed orb: ONLY the currently active tab's icon dead-center
                val iconAlpha = ((morph - 0.72f) / 0.28f).coerceIn(0f, 1f)
                Icon(
                    imageVector = currentTab.icon,
                    contentDescription = "Expand navigation (${currentTab.label})",
                    tint = art.primary,
                    modifier = Modifier
                        .size(25.dp)
                        .graphicsLayer {
                            alpha = iconAlpha
                            val s = 0.95f + 0.14f * iconAlpha
                            scaleX = s
                            scaleY = s
                        }
                )
            } else {
                // Expanded 4-tab dock with active liquid droplet pill
                val tabsAlpha = (1f - morph * 1.45f).coerceIn(0f, 1f)
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 6.dp)
                        .graphicsLayer { alpha = tabsAlpha },
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    DockTab.entries.forEach { tab ->
                        val selected = tab == currentTab
                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .clip(RoundedCornerShape(24.dp))
                                .background(
                                    if (selected) Brush.verticalGradient(
                                        listOf(
                                            Color.White.copy(alpha = if (p.isDark) 0.14f else 0.75f),
                                            art.primary.copy(alpha = 0.14f)
                                        )
                                    ) else Brush.verticalGradient(listOf(Color.Transparent, Color.Transparent))
                                )
                                .border(
                                    width = if (selected) 0.8.dp else 0.dp,
                                    color = if (selected) p.glassSpecular.copy(alpha = 0.45f) else Color.Transparent,
                                    shape = RoundedCornerShape(24.dp)
                                )
                                .clickable { onSelectTab(tab) },
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = tab.icon,
                                contentDescription = tab.label,
                                tint = if (selected) art.primary else p.ink3,
                                modifier = Modifier.size(20.dp)
                            )
                            Text(
                                text = tab.label,
                                color = if (selected) p.ink else p.ink3,
                                fontSize = 10.sp,
                                fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal,
                                maxLines = 1
                            )
                        }
                    }
                }
            }
        }
    }
}
