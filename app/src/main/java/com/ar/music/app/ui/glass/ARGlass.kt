package com.ar.music.app.ui.glass

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.FavoriteBorder
import androidx.compose.material.icons.rounded.MoreHoriz
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.ar.music.app.data.Track
import com.ar.music.app.data.formatTimeSec
import com.ar.music.app.ui.theme.ARMono
import com.ar.music.app.ui.theme.ARThemeMode
import com.ar.music.app.ui.theme.LocalARPalette
import com.ar.music.app.ui.theme.LocalDynamicArtColors

@Composable
fun ARStudioBackdrop(
    ambientGlow: Float = 0.92f,
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit
) {
    val p = LocalARPalette.current
    val art = LocalDynamicArtColors.current
    val glow = ambientGlow.coerceIn(0f, 1f)
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(p.bgTop, p.bgBottom)))
            .drawBehind {
                if (glow > 0.02f) {
                    // Rich top artwork-colored obsidian glow (like the warm crimson wash in 228436_2.jpg)
                    val topTint = when (p.mode) {
                        ARThemeMode.OBSIDIAN -> art.glow.copy(alpha = 0.34f * glow)
                        ARThemeMode.TITANIUM -> art.glow.copy(alpha = 0.24f * glow)
                        ARThemeMode.ALABASTER -> p.ambientA.copy(alpha = (p.ambientA.alpha * glow).coerceIn(0f, 1f))
                    }
                    val midTint = when (p.mode) {
                        ARThemeMode.OBSIDIAN -> art.primary.copy(alpha = 0.10f * glow)
                        ARThemeMode.TITANIUM -> art.primary.copy(alpha = 0.09f * glow)
                        ARThemeMode.ALABASTER -> Color.Transparent
                    }
                    val botTint = when (p.mode) {
                        ARThemeMode.OBSIDIAN -> art.secondary.copy(alpha = 0.12f * glow)
                        ARThemeMode.TITANIUM -> art.secondary.copy(alpha = 0.14f * glow)
                        ARThemeMode.ALABASTER -> p.ambientB.copy(alpha = (p.ambientB.alpha * glow).coerceIn(0f, 1f))
                    }
                    drawCircle(
                        brush = Brush.radialGradient(
                            listOf(topTint, Color.Transparent),
                            Offset(size.width * 0.48f, size.height * 0.08f),
                            size.maxDimension * 0.62f
                        ),
                        radius = size.maxDimension * 0.62f,
                        center = Offset(size.width * 0.48f, size.height * 0.08f)
                    )
                    if (midTint.alpha > 0.005f) {
                        drawCircle(
                            brush = Brush.radialGradient(
                                listOf(midTint, Color.Transparent),
                                Offset(size.width * 0.85f, size.height * 0.38f),
                                size.maxDimension * 0.44f
                            ),
                            radius = size.maxDimension * 0.44f,
                            center = Offset(size.width * 0.85f, size.height * 0.38f)
                        )
                    }
                    drawCircle(
                        brush = Brush.radialGradient(
                            listOf(botTint, Color.Transparent),
                            Offset(size.width * 0.18f, size.height * 0.90f),
                            size.maxDimension * 0.48f
                        ),
                        radius = size.maxDimension * 0.48f,
                        center = Offset(size.width * 0.18f, size.height * 0.90f)
                    )
                }
            },
        content = content
    )
}

@Composable
fun ARGlassPanel(
    modifier: Modifier = Modifier,
    cornerRadius: Dp = 22.dp,
    elevation: Dp = 8.dp,
    content: @Composable BoxScope.() -> Unit
) {
    val p = LocalARPalette.current
    val art = LocalDynamicArtColors.current
    val shape = RoundedCornerShape(cornerRadius)
    val isLiquid = p.glassIntensity >= 0.45f

    // Translucent smoked liquid glass (0.48..0.64 alpha) so the ambient glow & colors shine through
    val surfaceBrush = when (p.mode) {
        ARThemeMode.OBSIDIAN -> if (isLiquid) {
            Brush.verticalGradient(
                listOf(
                    Color(0xFF23252F).copy(alpha = 0.50f),
                    Color(0xFF14151C).copy(alpha = 0.58f),
                    Color(0xFF0C0D12).copy(alpha = 0.66f)
                )
            )
        } else {
            Brush.verticalGradient(listOf(Color(0xFF141518).copy(alpha = 0.90f), Color(0xFF0D0E10).copy(alpha = 0.94f)))
        }

        ARThemeMode.TITANIUM -> Brush.verticalGradient(
            listOf(
                Color(0xFF5A5E6B).copy(alpha = if (isLiquid) 0.52f else 0.76f),
                Color(0xFF40444F).copy(alpha = if (isLiquid) 0.60f else 0.84f),
                Color(0xFF32353E).copy(alpha = if (isLiquid) 0.68f else 0.88f)
            )
        )

        ARThemeMode.ALABASTER -> Brush.verticalGradient(
            listOf(Color.White.copy(alpha = 0.78f), Color(0xFFF3F0EA).copy(alpha = 0.68f))
        )
    }

    val rimBrush = if (isLiquid) {
        Brush.verticalGradient(
            listOf(
                Color.White.copy(alpha = when (p.mode) {
                    ARThemeMode.OBSIDIAN -> 0.24f
                    ARThemeMode.TITANIUM -> 0.40f
                    ARThemeMode.ALABASTER -> 0.88f
                }),
                art.primary.copy(alpha = if (p.isDark) 0.11f else 0.06f),
                Color.White.copy(alpha = when (p.mode) {
                    ARThemeMode.OBSIDIAN -> 0.07f
                    ARThemeMode.TITANIUM -> 0.16f
                    ARThemeMode.ALABASTER -> 0.42f
                })
            )
        )
    } else {
        Brush.verticalGradient(listOf(p.glassBorder, p.glassBorder.copy(alpha = 0.35f)))
    }

    Box(
        modifier = modifier
            .shadow(
                elevation = if (p.isDark) elevation else (elevation * 0.55f),
                shape = shape,
                ambientColor = if (p.isDark) Color.Black else Color(0x201E1912),
                spotColor = if (p.isDark) Color.Black else Color(0x201E1912)
            )
            .clip(shape)
            .background(surfaceBrush)
            .drawBehind {
                if (isLiquid) {
                    val radPx = cornerRadius.toPx()
                    // Wet top glass refraction gloss
                    drawRoundRect(
                        brush = Brush.verticalGradient(
                            colors = listOf(
                                Color.White.copy(alpha = when (p.mode) {
                                    ARThemeMode.OBSIDIAN -> 0.08f
                                    ARThemeMode.TITANIUM -> 0.16f
                                    ARThemeMode.ALABASTER -> 0.40f
                                }),
                                Color.Transparent
                            ),
                            startY = 0f,
                            endY = size.height * 0.36f
                        ),
                        cornerRadius = CornerRadius(radPx, radPx)
                    )
                    // Razor-thin top specular highlight filament
                    drawLine(
                        brush = Brush.horizontalGradient(
                            listOf(
                                Color.Transparent,
                                Color.White.copy(alpha = if (p.mode == ARThemeMode.OBSIDIAN) 0.34f else 0.62f),
                                Color.Transparent
                            )
                        ),
                        start = Offset(size.width * 0.10f, 0.8.dp.toPx()),
                        end = Offset(size.width * 0.90f, 0.8.dp.toPx()),
                        strokeWidth = 0.9.dp.toPx()
                    )
                }
            }
            .border(0.8.dp, rimBrush, shape),
        content = content
    )
}

@Composable
fun SectionHeader(
    eyebrow: String,
    title: String,
    actionLabel: String? = null,
    onAction: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val p = LocalARPalette.current
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Bottom
    ) {
        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
            MonoEyebrow(text = eyebrow)
            DualInkTitle(
                text = title,
                fontSize = 21.sp,
                lineHeight = 25.sp,
                isHeader = true,
                seed = title.length
            )
        }
        if (actionLabel != null && onAction != null) {
            Text(
                text = actionLabel.uppercase(),
                color = p.ink3,
                fontFamily = ARMono,
                fontSize = 9.5.sp,
                letterSpacing = 1.1.sp,
                fontWeight = FontWeight.Medium,
                modifier = Modifier
                    .clip(RoundedCornerShape(10.dp))
                    .clickable { onAction() }
                    .padding(horizontal = 6.dp, vertical = 4.dp)
            )
        }
    }
}

@Composable
fun CoverArtBox(
    url: String?,
    title: String,
    size: Dp,
    cornerRadius: Dp = 14.dp,
    modifier: Modifier = Modifier
) {
    val p = LocalARPalette.current
    Box(
        modifier = modifier
            .size(size)
            .clip(RoundedCornerShape(cornerRadius))
            .background(p.accentSoft)
            .border(0.6.dp, Color.White.copy(alpha = 0.18f), RoundedCornerShape(cornerRadius)),
        contentAlignment = Alignment.Center
    ) {
        if (!url.isNullOrBlank()) {
            AsyncImage(
                model = url,
                contentDescription = title,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
        } else {
            Icon(
                imageVector = Icons.Rounded.MusicNote,
                contentDescription = null,
                tint = p.accent,
                modifier = Modifier.size(size * 0.44f)
            )
        }
    }
}

@Composable
fun GlassChip(
    text: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val p = LocalARPalette.current
    val shape = RoundedCornerShape(999.dp)
    val bg = when {
        selected && p.isDark -> Color(0xFFF6F5F2)
        selected && !p.isDark -> Color(0xFF0A0B0E)
        p.mode == ARThemeMode.TITANIUM -> Color(0xFF3A3D46).copy(alpha = 0.62f)
        p.isDark -> Color(0xFF181920).copy(alpha = 0.58f)
        else -> Color.White.copy(alpha = 0.72f)
    }
    Box(
        modifier = modifier
            .clip(shape)
            .background(bg)
            .border(
                width = 0.75.dp,
                color = if (selected) Color.Transparent else Color.White.copy(alpha = if (p.isDark) 0.16f else 0.35f),
                shape = shape
            )
            .clickable { onClick() }
            .padding(horizontal = 13.dp, vertical = 7.dp)
    ) {
        Text(
            text = text.uppercase(),
            color = if (selected) (if (p.isDark) Color(0xFF07080A) else Color(0xFFF6F5F2)) else p.ink2,
            fontFamily = ARMono,
            fontSize = 10.sp,
            letterSpacing = 1.sp,
            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
            maxLines = 1
        )
    }
}

@Composable
fun StudioIconPill(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit
) {
    val p = LocalARPalette.current
    Box(
        modifier = modifier
            .size(34.dp)
            .clip(CircleShape)
            .background(
                when (p.mode) {
                    ARThemeMode.OBSIDIAN -> Color(0xFF191B22).copy(alpha = 0.64f)
                    ARThemeMode.TITANIUM -> Color(0xFF3E414B).copy(alpha = 0.68f)
                    ARThemeMode.ALABASTER -> Color.White.copy(alpha = 0.84f)
                }
            )
            .border(0.75.dp, Color.White.copy(alpha = if (p.isDark) 0.20f else 0.65f), CircleShape)
            .clickable { onClick() },
        contentAlignment = Alignment.Center,
        content = content
    )
}

@Composable
fun TrackRow(
    track: Track,
    index: Int? = null,
    isPlaying: Boolean = false,
    isLiked: Boolean = false,
    onClick: () -> Unit,
    onToggleLike: () -> Unit,
    onAddToQueue: (() -> Unit)? = null,
    onMore: (() -> Unit)? = null
) {
    val p = LocalARPalette.current
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(if (isPlaying) p.accentSoft else Color.Transparent)
            .clickable { onClick() }
            .padding(horizontal = 12.dp, vertical = 9.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (index != null) {
            Text(
                text = "%02d".format(index + 1),
                color = if (isPlaying) p.ink else p.ink3,
                fontFamily = ARMono,
                fontSize = 10.5.sp,
                modifier = Modifier.width(22.dp)
            )
        }
        CoverArtBox(url = track.artworkUrl, title = track.title, size = 44.dp, cornerRadius = 11.dp)
        Spacer(modifier = Modifier.width(10.dp))
        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
            DualInkTitle(
                text = track.title,
                fontSize = 14.sp,
                lineHeight = 17.sp,
                seed = index ?: track.id.hashCode(),
                maxWords = 4
            )
            Text(
                text = track.artistLineDisplay,
                color = p.ink2.copy(alpha = 0.82f),
                fontSize = 11.5.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
        if (track.durationSec > 0) {
            Text(
                text = formatTimeSec(track.durationSec),
                color = p.ink3,
                fontFamily = ARMono,
                fontSize = 10.5.sp,
                modifier = Modifier.padding(end = 4.dp)
            )
        }
        IconButton(onClick = onToggleLike, modifier = Modifier.size(30.dp)) {
            Icon(
                imageVector = if (isLiked) Icons.Rounded.Favorite else Icons.Rounded.FavoriteBorder,
                contentDescription = "Like",
                tint = if (isLiked) p.ink else p.ink3,
                modifier = Modifier.size(17.dp)
            )
        }
        if (onAddToQueue != null) {
            IconButton(onClick = onAddToQueue, modifier = Modifier.size(30.dp)) {
                Icon(Icons.Rounded.Add, contentDescription = "Add to queue", tint = p.ink3, modifier = Modifier.size(17.dp))
            }
        }
        if (onMore != null) {
            IconButton(onClick = onMore, modifier = Modifier.size(30.dp)) {
                Icon(Icons.Rounded.MoreHoriz, contentDescription = "More options", tint = p.ink3, modifier = Modifier.size(17.dp))
            }
        }
    }
}

@Composable
fun StudioTrackTable(
    tracks: List<Track>,
    currentTrackId: String?,
    likedIds: Set<String>,
    emptyMessage: String,
    onTrackClick: (Track) -> Unit,
    onToggleLike: (Track) -> Unit,
    onAddToQueue: (Track) -> Unit,
    onMoreTrack: ((Track) -> Unit)? = null,
    contentPadding: PaddingValues = PaddingValues(0.dp)
) {
    val p = LocalARPalette.current
    ARGlassPanel(modifier = Modifier.fillMaxWidth(), cornerRadius = 22.dp) {
        if (tracks.isEmpty()) {
            Text(
                text = emptyMessage,
                color = p.ink3,
                fontSize = 13.sp,
                modifier = Modifier.padding(16.dp)
            )
        } else {
            Column(modifier = Modifier.fillMaxWidth()) {
                tracks.forEachIndexed { idx, track ->
                    TrackRow(
                        track = track,
                        index = idx,
                        isPlaying = track.id == currentTrackId,
                        isLiked = likedIds.contains(track.id),
                        onClick = { onTrackClick(track) },
                        onToggleLike = { onToggleLike(track) },
                        onAddToQueue = { onAddToQueue(track) },
                        onMore = onMoreTrack?.let { cb -> { cb(track) } }
                    )
                    if (idx < tracks.lastIndex) HorizontalDivider(color = p.line, thickness = 0.6.dp)
                }
            }
        }
    }
}
