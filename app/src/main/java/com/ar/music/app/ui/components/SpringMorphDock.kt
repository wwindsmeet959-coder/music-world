package com.ar.music.app.ui.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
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
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection
import androidx.compose.ui.input.nestedscroll.NestedScrollSource
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.lerp
import androidx.compose.ui.unit.sp
import com.ar.music.app.data.Track
import com.ar.music.app.ui.glass.CoverArtBox
import com.ar.music.app.ui.glass.DualInkTitle
import com.ar.music.app.ui.theme.ARMono
import com.ar.music.app.ui.theme.ARThemeMode
import com.ar.music.app.ui.theme.LocalARPalette
import com.ar.music.app.ui.theme.LocalDynamicArtColors
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.roundToInt
import kotlin.math.sin

enum class DockTab(val label: String, val icon: ImageVector) {
    Home("CURATE", Icons.Rounded.Home),
    Search("EXPLORE", Icons.Rounded.Search),
    Library("ARCHIVE", Icons.Rounded.LibraryMusic),
    Profile("AURA", Icons.Rounded.Person)
}

@Stable
class SpringDockController(private val scope: CoroutineScope) {
    val progress = Animatable(0f) // 0f = full 4-tab dock, 1f = bottom-left active orb
    var isCollapsed by mutableStateOf(false)
        private set
    private var unlockScrollAtMs by mutableLongStateOf(0L)
    private var accumulatedDy = 0f

    private val dockSpring = spring<Float>(
        dampingRatio = 0.80f,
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
    onPrev: () -> Unit,
    onNext: () -> Unit,
    modifier: Modifier = Modifier
) {
    val p = LocalARPalette.current
    val art = LocalDynamicArtColors.current
    val density = LocalDensity.current
    val haptics = LocalHapticFeedback.current
    val scope = rememberCoroutineScope()
    val morph = controller.progress.value.coerceIn(0f, 1f)
    val isLiquid = p.glassIntensity >= 0.45f

    // Continuous movable Liquid-Glass Droplet Pill state (0f..3f across the 4 tabs)
    val dropletSlot = remember { Animatable(currentTab.ordinal.toFloat()) }
    var isDraggingDroplet by remember { mutableStateOf(false) }
    var dropletVelocity by remember { mutableFloatStateOf(0f) }

    // Mini-Player swipe-to-skip spring displacement
    val miniSwipeX = remember { Animatable(0f) }

    val latestTab by rememberUpdatedState(currentTab)
    val latestOnSelectTab by rememberUpdatedState(onSelectTab)
    val latestCollapsed by rememberUpdatedState(controller.isCollapsed)

    val dropletSpring = remember {
        spring<Float>(dampingRatio = 0.72f, stiffness = 390f)
    }

    LaunchedEffect(currentTab) {
        if (!isDraggingDroplet) {
            dropletSlot.animateTo(currentTab.ordinal.toFloat(), dropletSpring)
        }
    }

    // Subtle haptic thump when dock snaps between collapsed and expanded
    LaunchedEffect(controller.isCollapsed) {
        haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
    }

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

    val glassFillBrush = when (p.mode) {
        ARThemeMode.OBSIDIAN -> if (isLiquid) {
            Brush.verticalGradient(
                listOf(
                    Color(0xFF252834).copy(alpha = 0.72f),
                    Color(0xFF12141B).copy(alpha = 0.80f),
                    Color(0xFF090A0E).copy(alpha = 0.86f)
                )
            )
        } else {
            Brush.verticalGradient(listOf(Color(0xFF18191E).copy(alpha = 0.92f), Color(0xFF101115).copy(alpha = 0.96f)))
        }

        ARThemeMode.TITANIUM -> Brush.verticalGradient(
            listOf(
                Color(0xFF565A66).copy(alpha = 0.84f),
                Color(0xFF393C46).copy(alpha = 0.92f)
            )
        )

        ARThemeMode.ALABASTER -> Brush.verticalGradient(
            listOf(Color.White.copy(alpha = 0.94f), Color(0xFFECE8E0).copy(alpha = 0.92f))
        )
    }

    val dockRimBrush = Brush.linearGradient(
        colors = listOf(
            p.glassSpecular.copy(alpha = if (isLiquid) 0.72f else 0.45f),
            art.primary.copy(alpha = if (isLiquid) 0.24f else 0.08f),
            p.glassBorder.copy(alpha = 0.55f),
            art.secondary.copy(alpha = if (isLiquid) 0.18f else 0.06f)
        ),
        start = Offset.Zero,
        end = Offset(900f, 320f)
    )

    BoxWithConstraints(
        modifier = modifier
            .fillMaxWidth()
            .navigationBarsPadding()
            .padding(horizontal = 14.dp, vertical = 12.dp)
            .height(134.dp),
        contentAlignment = Alignment.BottomStart
    ) {
        val fullWidth = maxWidth
        val fullWidthPx = with(density) { fullWidth.toPx() }
        val orbSize = 58.dp
        val dockHeight = lerp(64.dp, orbSize, morph)
        val dockWidth = lerp(fullWidth, orbSize, morph)
        val dockRadius = lerp(32.dp, 29.dp, morph)
        val dockInsetPx = with(density) { 6.dp.toPx() }

        // Mini-Player: Glides smoothly beside the bottom-left orb + swipe left/right to skip tracks!
        if (currentTrack != null) {
            val miniLeft = lerp(0.dp, orbSize + 10.dp, morph)
            val miniWidth = lerp(fullWidth, (fullWidth - orbSize - 10.dp).coerceAtLeast(160.dp), morph)
            val miniOffsetY = lerp(-72.dp, 0.dp, morph)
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
                    .graphicsLayer { translationX = miniSwipeX.value }
                    .width(miniWidth)
                    .height(miniHeight)
                    .shadow(16.dp, RoundedCornerShape(30.dp), ambientColor = Color.Black, spotColor = Color.Black)
                    .clip(RoundedCornerShape(30.dp))
                    .background(glassFillBrush)
                    .drawBehind {
                        if (isLiquid) {
                            drawRoundRect(
                                brush = Brush.verticalGradient(
                                    listOf(Color.White.copy(alpha = if (p.isDark) 0.10f else 0.42f), Color.Transparent),
                                    startY = 0f,
                                    endY = size.height * 0.42f
                                ),
                                cornerRadius = CornerRadius(30.dp.toPx())
                            )
                            drawLine(
                                brush = Brush.horizontalGradient(
                                    listOf(Color.Transparent, Color.White.copy(alpha = 0.36f), art.secondary.copy(alpha = 0.22f), Color.Transparent)
                                ),
                                start = Offset(size.width * 0.10f, 1.dp.toPx()),
                                end = Offset(size.width * 0.90f, 1.dp.toPx()),
                                strokeWidth = 1.dp.toPx()
                            )
                        }
                    }
                    .border(0.9.dp, dockRimBrush, RoundedCornerShape(30.dp))
                    .pointerInput(currentTrack.id) {
                        var accum = 0f
                        detectHorizontalDragGestures(
                            onDragStart = { accum = 0f },
                            onHorizontalDrag = { change, dragAmount ->
                                change.consume()
                                accum = (accum + dragAmount).coerceIn(-120f, 120f)
                                scope.launch { miniSwipeX.snapTo(accum * 0.42f) }
                            },
                            onDragEnd = {
                                if (accum < -52f) {
                                    haptics.performHapticFeedback(HapticFeedbackType.LongPress)
                                    onNext()
                                } else if (accum > 52f) {
                                    haptics.performHapticFeedback(HapticFeedbackType.LongPress)
                                    onPrev()
                                }
                                scope.launch { miniSwipeX.animateTo(0f, spring(dampingRatio = 0.72f, stiffness = 380f)) }
                            },
                            onDragCancel = {
                                scope.launch { miniSwipeX.animateTo(0f, spring(dampingRatio = 0.72f, stiffness = 380f)) }
                            }
                        )
                    }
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
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(1.dp)) {
                        DualInkTitle(
                            text = currentTrack.title,
                            fontSize = 13.sp,
                            lineHeight = 16.sp,
                            seed = currentTrack.id.hashCode(),
                            maxWords = 3
                        )
                        Text(
                            text = currentTrack.artistLineDisplay,
                            color = p.ink2.copy(alpha = 0.82f),
                            fontSize = 11.sp,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(CircleShape)
                            .background(Color.White.copy(alpha = if (p.isDark) 0.12f else 0.75f))
                            .border(0.8.dp, p.glassBorder, CircleShape)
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
                                .size(32.dp)
                                .graphicsLayer { alpha = (1f - morph * 1.4f).coerceIn(0f, 1f) }
                        ) {
                            Icon(Icons.Rounded.SkipNext, contentDescription = "Next", tint = p.ink2, modifier = Modifier.size(19.dp))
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

        // Morphing 4-Tab Liquid Glass Dock <-> Bottom-Left Circular Orb
        // With TRUE movable sliding Liquid-Glass Droplet Pill + Tactile Haptics!
        Box(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .width(dockWidth)
                .height(dockHeight)
                .shadow(18.dp, RoundedCornerShape(dockRadius), ambientColor = Color.Black, spotColor = Color.Black)
                .clip(RoundedCornerShape(dockRadius))
                .background(glassFillBrush)
                .drawBehind {
                    if (isLiquid) {
                        drawRoundRect(
                            brush = Brush.verticalGradient(
                                listOf(Color.White.copy(alpha = if (p.isDark) 0.11f else 0.42f), Color.Transparent),
                                startY = 0f,
                                endY = size.height * 0.46f
                            ),
                            cornerRadius = CornerRadius(dockRadius.toPx())
                        )
                        val gleamCenter = (0.15f + (dropletSlot.value / 3f) * 0.70f).coerceIn(0.1f, 0.9f)
                        drawLine(
                            brush = Brush.horizontalGradient(
                                colorStops = arrayOf(
                                    0f to Color.Transparent,
                                    (gleamCenter - 0.25f).coerceAtLeast(0f) to Color.White.copy(alpha = 0.12f),
                                    gleamCenter to Color.White.copy(alpha = 0.52f),
                                    (gleamCenter + 0.25f).coerceAtMost(1f) to art.secondary.copy(alpha = 0.22f),
                                    1f to Color.Transparent
                                )
                            ),
                            start = Offset(size.width * 0.06f, 1.dp.toPx()),
                            end = Offset(size.width * 0.94f, 1.dp.toPx()),
                            strokeWidth = 1.2.dp.toPx()
                        )
                    }
                }
                .border(0.95.dp, dockRimBrush, RoundedCornerShape(dockRadius))
                .pointerInput(fullWidthPx) {
                    val tabCount = DockTab.entries.size
                    val innerWidth = (fullWidthPx - dockInsetPx * 2f).coerceAtLeast(1f)
                    val slotWidth = innerWidth / tabCount

                    awaitEachGesture {
                        val down = awaitFirstDown(requireUnconsumed = false)
                        val startedCollapsed = latestCollapsed
                        val startX = down.position.x
                        var lastX = startX
                        var dragged = false
                        var expandedDuringDrag = false

                        if (!startedCollapsed) {
                            isDraggingDroplet = true
                        }

                        while (true) {
                            val event = awaitPointerEvent()
                            val change = event.changes.firstOrNull { it.id == down.id } ?: break
                            if (!change.pressed) {
                                isDraggingDroplet = false
                                dropletVelocity = 0f
                                if (startedCollapsed && !expandedDuringDrag) {
                                    controller.expand()
                                } else if (!startedCollapsed || expandedDuringDrag) {
                                    val x = change.position.x
                                    val targetIdx = ((x - dockInsetPx) / slotWidth)
                                        .toInt()
                                        .coerceIn(0, tabCount - 1)
                                    val targetTab = DockTab.entries[targetIdx]
                                    if (targetTab != latestTab) {
                                        haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                        latestOnSelectTab(targetTab)
                                    }
                                    scope.launch {
                                        dropletSlot.animateTo(targetIdx.toFloat(), dropletSpring)
                                    }
                                }
                                break
                            }

                            val curX = change.position.x
                            val dx = curX - lastX
                            val totalDx = curX - startX
                            lastX = curX

                            if (startedCollapsed) {
                                if (!expandedDuringDrag && totalDx > 20f) {
                                    expandedDuringDrag = true
                                    isDraggingDroplet = true
                                    controller.expand()
                                }
                                if (expandedDuringDrag) {
                                    change.consume()
                                    val rawSlot = ((curX - dockInsetPx - slotWidth / 2f) / slotWidth)
                                        .coerceIn(0f, (tabCount - 1).toFloat())
                                    dropletVelocity = dx
                                    scope.launch { dropletSlot.snapTo(rawSlot) }
                                    val liveIdx = rawSlot.roundToInt().coerceIn(0, tabCount - 1)
                                    val liveTab = DockTab.entries[liveIdx]
                                    if (liveTab != latestTab) {
                                        haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                        latestOnSelectTab(liveTab)
                                    }
                                }
                            } else {
                                if (!dragged && abs(totalDx) > 8f) {
                                    dragged = true
                                }
                                if (dragged) {
                                    change.consume()
                                    val rawSlot = ((curX - dockInsetPx - slotWidth / 2f) / slotWidth)
                                        .coerceIn(0f, (tabCount - 1).toFloat())
                                    dropletVelocity = dx
                                    scope.launch { dropletSlot.snapTo(rawSlot) }
                                    val liveIdx = rawSlot.roundToInt().coerceIn(0, tabCount - 1)
                                    val liveTab = DockTab.entries[liveIdx]
                                    if (liveTab != latestTab) {
                                        haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                        latestOnSelectTab(liveTab)
                                    }
                                }
                            }
                        }
                    }
                },
            contentAlignment = Alignment.Center
        ) {
            if (morph > 0.72f) {
                val iconAlpha = ((morph - 0.72f) / 0.28f).coerceIn(0f, 1f)
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .graphicsLayer { alpha = iconAlpha }
                        .clip(CircleShape)
                        .background(Brush.radialGradient(listOf(art.primary.copy(alpha = 0.20f), Color.Transparent))),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = currentTab.icon,
                        contentDescription = "Expand navigation (${currentTab.label})",
                        tint = p.ink,
                        modifier = Modifier
                            .size(24.dp)
                            .graphicsLayer {
                                val s = 0.94f + 0.14f * iconAlpha
                                scaleX = s
                                scaleY = s
                            }
                    )
                }
            } else {
                val tabsAlpha = (1f - morph * 1.45f).coerceIn(0f, 1f)
                val tabCount = DockTab.entries.size
                val innerWidthDp = (fullWidth - 12.dp).coerceAtLeast(1.dp)
                val slotWidthDp = innerWidthDp / tabCount
                val slotVal = dropletSlot.value.coerceIn(0f, (tabCount - 1).toFloat())
                val velStretch = (abs(dropletVelocity) * 0.008f + abs(dropletSlot.velocity) * 0.012f).coerceIn(0f, 0.18f)
                val liftScale = if (isDraggingDroplet) 1.05f else 1f

                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 6.dp, vertical = 6.dp)
                        .graphicsLayer { alpha = tabsAlpha }
                ) {
                    // MOVABLE LIQUID-GLASS DROPLET PILL
                    Box(
                        modifier = Modifier
                            .align(Alignment.CenterStart)
                            .offset {
                                val xPx = with(density) { (slotWidthDp * slotVal).toPx() }
                                IntOffset(xPx.roundToInt(), 0)
                            }
                            .width(slotWidthDp)
                            .height(50.dp)
                            .graphicsLayer {
                                scaleX = liftScale + velStretch
                                scaleY = liftScale - velStretch * 0.42f
                            }
                            .shadow(
                                elevation = if (isDraggingDroplet) 14.dp else 8.dp,
                                shape = RoundedCornerShape(25.dp),
                                ambientColor = art.primary.copy(alpha = 0.35f),
                                spotColor = Color.Black
                            )
                            .clip(RoundedCornerShape(25.dp))
                            .background(
                                if (p.isDark) {
                                    Brush.verticalGradient(
                                        listOf(
                                            Color.White.copy(alpha = if (isDraggingDroplet) 0.22f else 0.15f),
                                            art.glow.copy(alpha = if (isDraggingDroplet) 0.28f else 0.20f),
                                            Color.White.copy(alpha = 0.06f)
                                        )
                                    )
                                } else {
                                    Brush.verticalGradient(
                                        listOf(Color.White.copy(alpha = 0.94f), Color(0xFFE5E0D6).copy(alpha = 0.86f))
                                    )
                                }
                            )
                            .drawBehind {
                                drawRoundRect(
                                    brush = Brush.verticalGradient(
                                        listOf(Color.White.copy(alpha = if (p.isDark) 0.26f else 0.65f), Color.Transparent),
                                        startY = 0f,
                                        endY = size.height * 0.45f
                                    ),
                                    cornerRadius = CornerRadius(25.dp.toPx())
                                )
                                drawLine(
                                    brush = Brush.horizontalGradient(
                                        listOf(Color.Transparent, Color.White.copy(alpha = 0.68f), art.secondary.copy(alpha = 0.40f), Color.Transparent)
                                    ),
                                    start = Offset(size.width * 0.14f, 1.dp.toPx()),
                                    end = Offset(size.width * 0.86f, 1.dp.toPx()),
                                    strokeWidth = 1.2.dp.toPx()
                                )
                            }
                            .border(
                                width = 0.9.dp,
                                brush = Brush.verticalGradient(
                                    listOf(
                                        Color.White.copy(alpha = if (isDraggingDroplet) 0.65f else 0.42f),
                                        art.primary.copy(alpha = 0.28f),
                                        Color.White.copy(alpha = 0.12f)
                                    )
                                ),
                                shape = RoundedCornerShape(25.dp)
                            )
                    )

                    Row(
                        modifier = Modifier.fillMaxSize(),
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        DockTab.entries.forEachIndexed { idx, tab ->
                            val proximity = (1f - abs(slotVal - idx.toFloat())).coerceIn(0f, 1f)
                            val iconScale = 1f + 0.08f * proximity
                            Column(
                                modifier = Modifier
                                    .weight(1f)
                                    .height(50.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center
                            ) {
                                Icon(
                                    imageVector = tab.icon,
                                    contentDescription = tab.label,
                                    tint = lerpColor(p.ink3, p.ink, proximity),
                                    modifier = Modifier
                                        .size(20.dp)
                                        .graphicsLayer {
                                            scaleX = iconScale
                                            scaleY = iconScale
                                        }
                                )
                                Text(
                                    text = tab.label,
                                    color = lerpColor(p.ink3, p.ink, proximity),
                                    fontFamily = ARMono,
                                    fontSize = 8.5.sp,
                                    letterSpacing = 0.8.sp,
                                    fontWeight = if (proximity > 0.55f) FontWeight.SemiBold else FontWeight.Normal,
                                    maxLines = 1
                                )
                            }
                        }
                    }
                }
            }
        }
    }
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
