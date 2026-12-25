package com.ar.music.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.FavoriteBorder
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ar.music.app.data.Track
import com.ar.music.app.data.formatTimeSec
import com.ar.music.app.ui.EditorialCopy
import com.ar.music.app.ui.HomeFeedUi
import com.ar.music.app.ui.glass.ARGlassPanel
import com.ar.music.app.ui.glass.CoverArtBox
import com.ar.music.app.ui.glass.GlassChip
import com.ar.music.app.ui.glass.SectionHeader
import com.ar.music.app.ui.glass.StudioTrackTable
import com.ar.music.app.ui.theme.ARMono
import com.ar.music.app.ui.theme.ARSerif
import com.ar.music.app.ui.theme.LocalARPalette
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

private fun greetingWord(): String {
    val h = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
    return when {
        h < 5 -> "GOOD NIGHT"
        h < 12 -> "GOOD MORNING"
        h < 18 -> "GOOD AFTERNOON"
        else -> "GOOD EVENING"
    }
}

private fun todayLabel(): String =
    SimpleDateFormat("EEEE, d MMM", Locale.ENGLISH).format(Date()).uppercase(Locale.ENGLISH)

@Composable
fun HomeScreen(
    listenerFirstName: String,
    feed: HomeFeedUi,
    selectedMood: String?,
    currentTrackId: String?,
    isPlaying: Boolean,
    recentTracks: List<Track>,
    likedIds: Set<String>,
    onPlayTrack: (Track, List<Track>) -> Unit,
    onToggleLike: (Track) -> Unit,
    onAddToQueue: (Track) -> Unit,
    onRefreshFeed: () -> Unit,
    onOpenSearchWithQuery: (String, String?) -> Unit,
    onMoodSelected: (String) -> Unit,
    onPlayMoodRadio: (String) -> Unit,
    onJumpToLibrary: () -> Unit,
    modifier: Modifier = Modifier
) {
    val p = LocalARPalette.current
    LazyColumn(
        modifier = modifier.fillMaxSize().padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(22.dp),
        contentPadding = PaddingValues(top = 8.dp, bottom = 185.dp)
    ) {
        item {
            Column {
                Text(
                    text = "${greetingWord()}, ${listenerFirstName.uppercase()}",
                    color = p.ink3,
                    fontFamily = ARMono,
                    fontSize = 10.sp,
                    letterSpacing = 1.5.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(modifier = Modifier.height(3.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("Sound, held ", color = p.ink, fontFamily = ARSerif, fontSize = 36.sp)
                    Text("in", color = p.accent, fontFamily = ARSerif, fontStyle = FontStyle.Italic, fontSize = 36.sp)
                    Text(" glass.", color = p.ink, fontFamily = ARSerif, fontSize = 36.sp)
                }
                Spacer(modifier = Modifier.height(2.dp))
                Text(todayLabel(), color = p.ink3, fontFamily = ARMono, fontSize = 10.sp, letterSpacing = 1.1.sp)
            }
        }

        item {
            val hero = feed.featured
            ARGlassPanel(modifier = Modifier.fillMaxWidth(), cornerRadius = 30.dp) {
                when {
                    feed.isLoading && hero == null -> Row(
                        modifier = Modifier.padding(24.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        CircularProgressIndicator(color = p.accent, modifier = Modifier.size(20.dp), strokeWidth = 2.dp)
                        Text("Tuning AR Studio feed…", color = p.ink2, fontSize = 14.sp)
                    }

                    hero != null -> Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = "EDITOR'S PICK · STUDIO LIVE",
                            color = p.accent,
                            fontFamily = ARMono,
                            fontSize = 10.sp,
                            letterSpacing = 1.4.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = hero.title,
                                    color = p.ink,
                                    fontFamily = ARSerif,
                                    fontSize = 30.sp,
                                    lineHeight = 33.sp,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                val sub = buildString {
                                    append(hero.artistLineDisplay)
                                    if (hero.albumTitle.isNotBlank()) append(" · ${hero.albumTitle}")
                                }
                                Text(sub, color = p.ink2, fontSize = 13.sp, maxLines = 2, overflow = TextOverflow.Ellipsis)
                            }
                            val activeArtwork = if (currentTrackId == hero.id) hero else
                                (feed.trending + feed.latest + feed.shelves.flatMap { it.tracks }).firstOrNull { it.id == currentTrackId } ?: hero
                            HomeRecordArtwork(
                                track = activeArtwork,
                                spinning = isPlaying && currentTrackId != null,
                                onClick = {
                                    val personalMix = feed.shelves.firstOrNull { it.title == "Made for you" }?.tracks.orEmpty()
                                    onPlayTrack(activeArtwork, personalMix.ifEmpty { listOf(activeArtwork) })
                                }
                            )
                        }
                        Text(
                            text = "Warm editorial glass playback with high-bitrate studio audio and synced lyrics.",
                            color = p.ink2,
                            fontSize = 13.sp,
                            lineHeight = 19.sp
                        )
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Button(
                                onClick = {
                                    val personalMix = feed.shelves.firstOrNull { it.title == "Made for you" }?.tracks.orEmpty()
                                    onPlayTrack(hero, personalMix.ifEmpty { listOf(hero) })
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = p.accent, contentColor = p.sky),
                                shape = RoundedCornerShape(999.dp),
                                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)
                            ) {
                                Icon(Icons.Rounded.PlayArrow, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Play now", fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                            }
                            OutlinedButton(
                                onClick = { onAddToQueue(hero) },
                                shape = RoundedCornerShape(999.dp),
                                contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp)
                            ) {
                                Icon(Icons.Rounded.Add, contentDescription = null, tint = p.ink, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Queue", color = p.ink, fontSize = 13.sp)
                            }
                            val liked = likedIds.contains(hero.id)
                            Box(
                                modifier = Modifier
                                    .size(38.dp)
                                    .clip(CircleShape)
                                    .background(p.accentSoft)
                                    .clickable { onToggleLike(hero) },
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = if (liked) Icons.Rounded.Favorite else Icons.Rounded.FavoriteBorder,
                                    contentDescription = "Like",
                                    tint = p.accent,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                        Text(
                            text = "${formatTimeSec(hero.durationSec)} · 320 KBPS · STUDIO AUDIO · WARM / FOCUS",
                            color = p.ink3,
                            fontFamily = ARMono,
                            fontSize = 10.sp,
                            letterSpacing = 0.8.sp
                        )
                    }

                    else -> Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text("Could not load recommendations right now.", color = p.ink, fontFamily = ARSerif, fontSize = 24.sp)
                        Text("Check your connection and try again.", color = p.ink2, fontSize = 13.sp)
                        Button(
                            onClick = onRefreshFeed,
                            colors = ButtonDefaults.buttonColors(containerColor = p.accent, contentColor = p.sky),
                            shape = RoundedCornerShape(999.dp)
                        ) {
                            Text("Try again")
                        }
                    }
                }
            }
        }

        if (selectedMood != null) {
            item {
                ARGlassPanel(modifier = Modifier.fillMaxWidth(), cornerRadius = 24.dp) {
                    Row(
                        modifier = Modifier.padding(16.dp).fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("MOOD RADIO", color = p.accent, fontFamily = ARMono, fontSize = 10.sp, letterSpacing = 1.3.sp, fontWeight = FontWeight.SemiBold)
                            Text(EditorialCopy.moods.firstOrNull { it.key == selectedMood }?.label ?: "Mood", color = p.ink, fontFamily = ARSerif, fontSize = 22.sp)
                        }
                        Button(
                            onClick = { onPlayMoodRadio(selectedMood) },
                            colors = ButtonDefaults.buttonColors(containerColor = p.accent, contentColor = p.sky),
                            shape = RoundedCornerShape(999.dp)
                        ) {
                            Icon(Icons.Rounded.PlayArrow, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Radio", fontWeight = FontWeight.SemiBold)
                        }
                    }
                }
            }
        }

        item {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                SectionHeader(eyebrow = "Browse by mood and genre", title = "Moods in rotation")
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(EditorialCopy.moods, key = { it.key }) { mood ->
                        GlassChip(
                            text = mood.label,
                            selected = selectedMood == mood.key,
                            onClick = { onMoodSelected(mood.key) }
                        )
                    }
                }
            }
        }

        if (feed.shelves.isNotEmpty()) {
            items(feed.shelves, key = { it.title }) { shelf ->
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    SectionHeader(eyebrow = shelf.subtitle.ifBlank { "CURATED FOR YOU" }, title = shelf.title)
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        items(shelf.tracks, key = { it.id }) { track ->
                            ShelfTrackCard(
                                track = track,
                                isPlaying = track.id == currentTrackId,
                                onClick = { onPlayTrack(track, shelf.tracks) }
                            )
                        }
                    }
                }
            }
        }

        if (feed.trending.isNotEmpty()) {
            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    SectionHeader(
                        eyebrow = "From your recent listening",
                        title = "Trending now",
                        actionLabel = "Search",
                        onAction = { onOpenSearchWithQuery("", "Trending") }
                    )
                    StudioTrackTable(
                        tracks = feed.trending,
                        currentTrackId = currentTrackId,
                        likedIds = likedIds,
                        emptyMessage = "Play a few more songs to tune this shelf.",
                        onTrackClick = { onPlayTrack(it, feed.trending) },
                        onToggleLike = onToggleLike,
                        onAddToQueue = onAddToQueue
                    )
                }
            }
        }

        if (recentTracks.isNotEmpty()) {
            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    SectionHeader(
                        eyebrow = "Pick up where you left off",
                        title = "Recently played",
                        actionLabel = "Library",
                        onAction = onJumpToLibrary
                    )
                    StudioTrackTable(
                        tracks = recentTracks.take(5),
                        currentTrackId = currentTrackId,
                        likedIds = likedIds,
                        emptyMessage = "Nothing played yet. Start a song and it will appear here.",
                        onTrackClick = { onPlayTrack(it, recentTracks) },
                        onToggleLike = onToggleLike,
                        onAddToQueue = onAddToQueue
                    )
                }
            }
        }

        item {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                SectionHeader(eyebrow = "What people are looking for", title = "Trending searches")
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(EditorialCopy.trendingQueries, key = { "home_tr_$it" }) { term ->
                        GlassChip(text = term, selected = false, onClick = { onOpenSearchWithQuery(term, "Trending searches") })
                    }
                }
            }
        }
    }
}

@Composable
private fun HomeRecordArtwork(track: Track, spinning: Boolean, onClick: () -> Unit) {
    val transition = rememberInfiniteTransition(label = "home-record-spin")
    val angle = transition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 12_000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "record-angle"
    )
    Box(
        modifier = Modifier.size(98.dp).clip(CircleShape)
            .background(Color(0xFF111216))
            .border(1.dp, Color.White.copy(alpha = 0.18f), CircleShape)
            .clickable(onClick = onClick)
            .graphicsLayer { rotationZ = if (spinning) angle.value else 0f },
        contentAlignment = Alignment.Center
    ) {
        Canvas(Modifier.fillMaxSize()) {
            val center = Offset(size.width / 2f, size.height / 2f)
            val maxRadius = size.minDimension * 0.47f
            for (i in 1..7) {
                drawCircle(
                    color = Color.White.copy(alpha = if (i % 2 == 0) 0.11f else 0.055f),
                    radius = maxRadius * (0.35f + i * 0.085f),
                    center = center,
                    style = androidx.compose.ui.graphics.drawscope.Stroke(width = 0.8.dp.toPx())
                )
            }
        }
        CoverArtBox(url = track.artworkUrl, title = track.title, size = 42.dp, cornerRadius = 21.dp)
    }
}

@Composable
private fun ShelfTrackCard(
    track: Track,
    isPlaying: Boolean,
    onClick: () -> Unit
) {
    val p = LocalARPalette.current
    Column(
        modifier = Modifier
            .width(136.dp)
            .clip(RoundedCornerShape(20.dp))
            .background(if (isPlaying) p.accentSoft else p.glassBg)
            .clickable { onClick() }
            .padding(10.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        CoverArtBox(url = track.artworkUrl, title = track.title, size = 116.dp, cornerRadius = 14.dp)
        Text(
            text = track.title,
            color = if (isPlaying) p.accent else p.ink,
            fontSize = 13.sp,
            fontWeight = FontWeight.SemiBold,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis
        )
        Text(
            text = track.artistLineDisplay,
            color = p.ink2,
            fontSize = 11.5.sp,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}
