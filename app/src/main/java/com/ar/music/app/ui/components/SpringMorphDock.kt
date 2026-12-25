package com.ar.music.app.ui.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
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
import androidx.compose.ui.geometry.Size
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
import kotlin.math.abs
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
    onNext: () -> Unit,
    modifier: Modifier = Modifier
) {
    val p = LocalARPalette.current
    val art = LocalDynamicArtColors.current
    val density = LocalDensity.current
    val scope = rememberCoroutineScope()
    val morph = controller.progress.value.coerceIn(0f, 1f)
    val isLiquid = p.glassIntensity >= 0.45f

    // Continuous movable Liquid-Glass Droplet Pill state (0f..3f across the 4 tabs)
    val dropletSlot = remember { Animatable(currentTab.ordinal.toFloat()) }
    var isDraggingDroplet by remember { mutableStateOf(false) }
    var dropletVelocity by remember { mutableFloatStateOf(0f) }

    val latestTab by rememberUpdatedState(currentTab)
    val latestOnSelectTab by rememberUpdatedState(onSelectTab)
    val latestCollapsed by rememberUpdatedState(controller.isCollapsed)

    val dropletSpring = remember {
        spring<Float>(dampingRatio = 0.72f, stiffness = 390f)
    }

    // Spring droplet smoothly whenever active tab changes programmatically (e.g. Back nav or shortcut)
    LaunchedEffect(currentTab) {
        if (!isDraggingDroplet) {
            dropletSlot.animateTo(currentTab.ordinal.toFloat(), dropletSpring)
        }
    }

    // Decay velocity highlight smoothly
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

    val glassFillBrush = if (p.isDark) {
        if (isLiquid) {
            Brush.verticalGradient(
                listOf(
                    Color(0xFF282B36).copy(alpha = 0.88f),
                    Color(0xFF13151C).copy(alpha = 0.92f),
                    Color(0xFF0A0B0F).copy(alpha = 0.96f)
                )
            )
        } else {
            Brush.verticalGradient(
                listOf(Color(0xFF1A1B20).copy(alpha = 0.90f), Color(0xFF111216).copy(alpha = 0.94f))
            )
        }
    } else {
        Brush.verticalGradient(listOf(Color.White.copy(alpha = 0.95f), Color(0xFFECEAE4).copy(alpha = 0.92f)))
    }

    val dockRimBrush = Brush.linearGradient(
        colors = listOf(
            p.glassSpecular.copy(alpha = if (isLiquid) 0.78f else 0.45f),
            art.primary.copy(alpha = if (isLiquid) 0.28f else 0.10f),
            p.glassBorder.copy(alpha = 0.55f),
            art.secondary.copy(alpha = if (isLiquid) 0.22f else 0.08f)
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

        // Mini-Player glides smoothly down beside the circular bottom-left orb with zero collision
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
                    .width(miniWidth)
                    .height(miniHeight)
                    .shadow(18.dp, RoundedCornerShape(30.dp), ambientColor = Color.Black, spotColor = Color.Black)
                    .clip(RoundedCornerShape(30.dp))
                    .background(glassFillBrush)
                    .drawBehind {
                        if (isLiquid) {
                            drawRoundRect(
                                brush = Brush.verticalGradient(
                                    listOf(Color.White.copy(alpha = if (p.isDark) 0.14f else 0.4f), Color.Transparent),
                                    startY = 0f,
                                    endY = size.height * 0.42f
                                ),
                                cornerRadius = CornerRadius(30.dp.toPx())
                            )
                            drawLine(
                                brush = Brush.horizontalGradient(
                                    listOf(Color.Transparent, Color.White.copy(alpha = 0.42f), art.secondary.copy(alpha = 0.25f), Color.Transparent)
                                ),
                                start = Offset(size.width * 0.10f, 1.dp.toPx()),
                                end = Offset(size.width * 0.90f, 1.dp.toPx()),
                                strokeWidth = 1.1.dp.toPx()
                            )
                        }
                    }
                    .border(1.dp, dockRimBrush, RoundedCornerShape(30.dp))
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

        // Morphing 4-Tab Liquid Glass Dock <-> Bottom-Left Circular Orb
        // With TRUE movable sliding Liquid-Glass Droplet Pill that tracks touch & springs on tap!
        Box(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .width(dockWidth)
                .height(dockHeight)
                .shadow(20.dp, RoundedCornerShape(dockRadius), ambientColor = Color.Black, spotColor = Color.Black)
                .clip(RoundedCornerShape(dockRadius))
                .background(glassFillBrush)
                .drawBehind {
                    if (isLiquid) {
                        // Top curved liquid glass sheen
                        drawRoundRect(
                            brush = Brush.verticalGradient(
                                listOf(Color.White.copy(alpha = if (p.isDark) 0.14f else 0.42f), Color.Transparent),
                                startY = 0f,
                                endY = size.height * 0.46f
                            ),
                            cornerRadius = CornerRadius(dockRadius.toPx())
                        )
                        // Velocity-coupled specular caustic sweep along top rim
                        val gleamCenter = (0.15f + (dropletSlot.value / 3f) * 0.70f).coerceIn(0.1f, 0.9f)
                        drawLine(
                            brush = Brush.horizontalGradient(
                                colorStops = arrayOf(
                                    0f to Color.Transparent,
                                    (gleamCenter - 0.25f).coerceAtLeast(0f) to Color.White.copy(alpha = 0.12f),
                                    gleamCenter to Color.White.copy(alpha = 0.58f),
                                    (gleamCenter + 0.25f).coerceAtMost(1f) to art.secondary.copy(alpha = 0.24f),
                                    1f to Color.Transparent
                                )
                            ),
                            start = Offset(size.width * 0.06f, 1.dp.toPx()),
                            end = Offset(size.width * 0.94f, 1.dp.toPx()),
                            strokeWidth = 1.25.dp.toPx()
                        )
                    }
                }
                .border(1.dp, dockRimBrush, RoundedCornerShape(dockRadius))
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
                                // Released!
                                isDraggingDroplet = false
                                dropletVelocity = 0f
                                if (startedCollapsed && !expandedDuringDrag) {
                                    // Simple tap on bottom-left orb -> spring open full dock
                                    controller.expand()
                                } else if (!startedCollapsed || expandedDuringDrag) {
                                    // Tap or drop on expanded dock -> snap droplet to target slot
                                    val x = change.position.x
                                    val targetIdx = ((x - dockInsetPx) / slotWidth)
                                        .toInt()
                                        .coerceIn(0, tabCount - 1)
                                    val targetTab = DockTab.entries[targetIdx]
                                    if (targetTab != latestTab) {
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
                                // Press-and-drag right from the collapsed circular orb expands & scrubs continuously!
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
                                        latestOnSelectTab(liveTab)
                                    }
                                }
                            } else {
                                // Expanded dock: direct real-time horizontal finger scrub of the Liquid-Glass Droplet Pill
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
                // Collapsed state: ONLY the currently active tab's icon dead-center inside the circular liquid-glass orb
                val iconAlpha = ((morph - 0.72f) / 0.28f).coerceIn(0f, 1f)
                // Inner liquid lens highlight inside the circle
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .graphicsLayer { alpha = iconAlpha }
                        .clip(CircleShape)
                        .background(
                            Brush.radialGradient(
                                listOf(art.primary.copy(alpha = 0.22f), Color.Transparent)
                            )
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = currentTab.icon,
                        contentDescription = "Expand navigation (${currentTab.label})",
                        tint = art.primary,
                        modifier = Modifier
                            .size(25.dp)
                            .graphicsLayer {
                                val s = 0.94f + 0.14f * iconAlpha
                                scaleX = s
                                scaleY = s
                            }
                    )
                }
            } else {
                // Expanded 4-tab dock with CONTINUOUS MOVABLE LIQUID-GLASS DROPLET PILL underneath the icons!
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
                    // THE MOVABLE LIQUID-GLASS DROPLET PILL (glides & stretches organically!)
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
                                ambientColor = art.primary.copy(alpha = 0.45f),
                                spotColor = Color.Black
                            )
                            .clip(RoundedCornerShape(25.dp))
                            .background(
                                if (p.isDark) {
                                    Brush.verticalGradient(
                                        listOf(
                                            Color.White.copy(alpha = if (isDraggingDroplet) 0.24f else 0.18f),
                                            art.primary.copy(alpha = if (isDraggingDroplet) 0.22f else 0.15f),
                                            Color.White.copy(alpha = 0.06f)
                                        )
                                    )
                                } else {
                                    Brush.verticalGradient(
                                        listOf(
                                            Color.White.copy(alpha = 0.92f),
                                            art.primary.copy(alpha = 0.16f)
                                        )
                                    )
                                }
                            )
                            .drawBehind {
                                // Wet liquid lens top crescent reflection + bottom caustic bounce
                                drawRoundRect(
                                    brush = Brush.verticalGradient(
                                        listOf(
                                            Color.White.copy(alpha = if (p.isDark) 0.28f else 0.65f),
                                            Color.Transparent
                                        ),
                                        startY = 0f,
                                        endY = size.height * 0.45f
                                    ),
                                    cornerRadius = CornerRadius(25.dp.toPx())
                                )
                                drawLine(
                                    brush = Brush.horizontalGradient(
                                        listOf(
                                            Color.Transparent,
                                            Color.White.copy(alpha = 0.72f),
                                            art.secondary.copy(alpha = 0.45f),
                                            Color.Transparent
                                        )
                                    ),
                                    start = Offset(size.width * 0.14f, 1.dp.toPx()),
                                    end = Offset(size.width * 0.86f, 1.dp.toPx()),
                                    strokeWidth = 1.2.dp.toPx()
                                )
                            }
                            .border(
                                width = 1.dp,
                                brush = Brush.verticalGradient(
                                    listOf(
                                        Color.White.copy(alpha = if (isDraggingDroplet) 0.68f else 0.46f),
                                        art.primary.copy(alpha = 0.35f),
                                        Color.White.copy(alpha = 0.14f)
                                    )
                                ),
                                shape = RoundedCornerShape(25.dp)
                            )
                    )

                    // 4 Tab Labels & Icons layered crisply above the gliding Liquid-Glass Droplet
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
                                    tint = lerpColor(p.ink3, art.primary, proximity),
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
                                    fontSize = 10.sp,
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
