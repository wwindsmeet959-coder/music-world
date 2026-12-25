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
import androidx.compose.foundation.layout.height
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
import com.ar.music.app.ui.theme.ARSerif
import com.ar.music.app.ui.theme.LocalARPalette
import com.ar.music.app.ui.theme.LocalDynamicArtColors

@Composable
fun ARStudioBackdrop(
    ambientGlow: Float = 0.85f,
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
                    val topTint = if (p.isDark) art.glow.copy(alpha = 0.20f * glow) else p.ambientA.copy(alpha = (p.ambientA.alpha * glow).coerceIn(0f, 1f))
                    val botTint = if (p.isDark) art.secondary.copy(alpha = 0.10f * glow) else p.ambientB.copy(alpha = (p.ambientB.alpha * glow).coerceIn(0f, 1f))
                    drawCircle(
                        brush = Brush.radialGradient(
                            listOf(topTint, Color.Transparent),
                            Offset(size.width * 0.85f, size.height * 0.10f),
                            size.maxDimension * 0.56f
                        ),
                        radius = size.maxDimension * 0.56f,
                        center = Offset(size.width * 0.85f, size.height * 0.10f)
                    )
                    drawCircle(
                        brush = Brush.radialGradient(
                            listOf(botTint, Color.Transparent),
                            Offset(size.width * 0.16f, size.height * 0.88f),
                            size.maxDimension * 0.52f
                        ),
                        radius = size.maxDimension * 0.52f,
                        center = Offset(size.width * 0.16f, size.height * 0.88f)
                    )
                }
            },
        content = content
    )
}

@Composable
fun ARGlassPanel(
    modifier: Modifier = Modifier,
    cornerRadius: Dp = 26.dp,
    elevation: Dp = 10.dp,
    content: @Composable BoxScope.() -> Unit
) {
    val p = LocalARPalette.current
    val shape = RoundedCornerShape(cornerRadius)
    val baseAlpha = (p.glassBg.alpha * (0.68f + p.frostIntensity.coerceIn(0f, 1f) * 0.20f + p.refractionIntensity.coerceIn(0f, 1f) * 0.12f)).coerceIn(0.14f, 0.94f)
    val surfaceBrush = if (p.isDark) {
        Brush.verticalGradient(
            listOf(
                Color(0xFF20222A).copy(alpha = (baseAlpha + 0.08f).coerceAtMost(0.95f)),
                Color(0xFF101116).copy(alpha = baseAlpha)
            )
        )
    } else {
        Brush.verticalGradient(
            listOf(
                Color.White.copy(alpha = (baseAlpha + 0.06f).coerceAtMost(0.96f)),
                p.glassBg.copy(alpha = baseAlpha)
            )
        )
    }
    val rimBrush = Brush.verticalGradient(
        listOf(
            p.glassSpecular.copy(alpha = (0.35f + p.reflectionIntensity * 0.65f).coerceIn(0f, 1f)),
            p.glassBorder.copy(alpha = (0.35f + p.reflectionIntensity * 0.55f).coerceIn(0f, 1f)),
            p.glassBorder.copy(alpha = 0.12f)
        )
    )

    Box(
        modifier = modifier
            .shadow(
                elevation * (0.72f + p.thicknessIntensity.coerceIn(0f, 1f) * 0.65f),
                shape,
                ambientColor = if (p.isDark) Color.Black else Color(0x241E1912),
                spotColor = if (p.isDark) Color.Black else Color(0x241E1912)
            )
            .clip(shape)
            .background(surfaceBrush)
            .drawBehind {
                val shine = p.reflectionIntensity.coerceIn(0f, 1f)
                if (shine > 0.01f) {
                    drawLine(
                        brush = Brush.horizontalGradient(
                            listOf(Color.Transparent, Color.White.copy(alpha = shine * 0.22f), Color.Transparent)
                        ),
                        start = Offset(size.width * 0.08f, 1.5.dp.toPx()),
                        end = Offset(size.width * 0.92f, 1.5.dp.toPx()),
                        strokeWidth = (1f + p.thicknessIntensity * 1.4f).dp.toPx()
                    )
                }
            }
            .border((0.75f + p.thicknessIntensity.coerceIn(0f, 1f) * 0.65f).dp, rimBrush, shape),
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
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = eyebrow.uppercase(),
                color = p.ink3,
                fontFamily = ARMono,
                fontSize = 10.sp,
                letterSpacing = 1.4.sp,
                fontWeight = FontWeight.SemiBold
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(text = title, color = p.ink, fontFamily = ARSerif, fontSize = 25.sp)
        }
        if (actionLabel != null && onAction != null) {
            Text(
                text = actionLabel,
                color = p.accent,
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier
                    .clip(RoundedCornerShape(12.dp))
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
            .background(p.accentSoft),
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
    Box(
        modifier = modifier
            .clip(shape)
            .background(if (selected) p.accent else p.glassBg)
            .border(1.dp, if (selected) p.accent else p.glassBorder, shape)
            .clickable { onClick() }
            .padding(horizontal = 14.dp, vertical = 8.dp)
    ) {
        Text(
            text = text,
            color = if (selected) (if (p.isDark) Color.Black else Color.White) else p.ink2,
            fontSize = 12.5.sp,
            fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Medium,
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
            .size(38.dp)
            .clip(CircleShape)
            .background(p.glassBg)
            .border(1.dp, p.glassBorder, CircleShape)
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
            .padding(horizontal = 12.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (index != null) {
            Text(
                text = "%02d".format(index + 1),
                color = if (isPlaying) p.accent else p.ink3,
                fontFamily = ARMono,
                fontSize = 11.sp,
                modifier = Modifier.width(24.dp)
            )
        }
        CoverArtBox(url = track.artworkUrl, title = track.title, size = 42.dp, cornerRadius = 11.dp)
        Spacer(modifier = Modifier.width(10.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = track.title,
                color = if (isPlaying) p.accent else p.ink,
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                maxLines = 1,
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
        if (track.durationSec > 0) {
            Text(
                text = formatTimeSec(track.durationSec),
                color = p.ink3,
                fontFamily = ARMono,
                fontSize = 11.sp,
                modifier = Modifier.padding(end = 4.dp)
            )
        }
        IconButton(onClick = onToggleLike, modifier = Modifier.size(32.dp)) {
            Icon(
                imageVector = if (isLiked) Icons.Rounded.Favorite else Icons.Rounded.FavoriteBorder,
                contentDescription = "Like",
                tint = if (isLiked) p.accent else p.ink3,
                modifier = Modifier.size(18.dp)
            )
        }
        if (onAddToQueue != null) {
            IconButton(onClick = onAddToQueue, modifier = Modifier.size(32.dp)) {
                Icon(Icons.Rounded.Add, contentDescription = "Add to queue", tint = p.ink3, modifier = Modifier.size(18.dp))
            }
        }
        if (onMore != null) {
            IconButton(onClick = onMore, modifier = Modifier.size(32.dp)) {
                Icon(Icons.Rounded.MoreHoriz, contentDescription = "More options", tint = p.ink3, modifier = Modifier.size(18.dp))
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
    ARGlassPanel(modifier = Modifier.fillMaxWidth(), cornerRadius = 26.dp) {
        if (tracks.isEmpty()) {
            Text(
                text = emptyMessage,
                color = p.ink3,
                fontSize = 13.5.sp,
                modifier = Modifier.padding(18.dp)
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
                    if (idx < tracks.lastIndex) HorizontalDivider(color = p.line, thickness = 0.8.dp)
                }
            }
        }
    }
}
