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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.FavoriteBorder
import androidx.compose.material.icons.rounded.LightMode
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ar.music.app.data.Track
import com.ar.music.app.data.formatTimeSec
import com.ar.music.app.ui.EditorialCopy
import com.ar.music.app.ui.HomeFeedUi
import com.ar.music.app.ui.components.LastPlayedVinylCard
import com.ar.music.app.ui.glass.ARGlassPanel
import com.ar.music.app.ui.glass.CoverArtBox
import com.ar.music.app.ui.glass.GlassChip
import com.ar.music.app.ui.glass.SectionHeader
import com.ar.music.app.ui.glass.StudioIconPill
import com.ar.music.app.ui.glass.StudioTrackTable
import com.ar.music.app.ui.theme.ARMono
import com.ar.music.app.ui.theme.ARSerif
import com.ar.music.app.ui.theme.LocalARPalette
import com.ar.music.app.ui.theme.LocalDynamicArtColors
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
    currentTrack: Track?,
    isPlaying: Boolean,
    reducedMotion: Boolean,
    recentTracks: List<Track>,
    likedIds: Set<String>,
    onPlayTrack: (Track, List<Track>) -> Unit,
    onTogglePlayPause: () -> Unit,
    onOpenPlayer: () -> Unit,
    onToggleLike: (Track) -> Unit,
    onAddToQueue: (Track) -> Unit,
    onMoreTrack: (Track) -> Unit,
    onRefreshFeed: () -> Unit,
    onOpenSearchWithQuery: (String, String?) -> Unit,
    onMoodSelected: (String) -> Unit,
    onPlayMoodRadio: (String) -> Unit,
    onJumpToLibrary: () -> Unit,
    isLiquidGlass: Boolean,
    onToggleGlassMode: () -> Unit,
    onToggleTheme: () -> Unit,
    onOpenSettings: () -> Unit,
    modifier: Modifier = Modifier
) {
    val p = LocalARPalette.current
    val art = LocalDynamicArtColors.current
    val currentTrackId = currentTrack?.id
    val lastPlayed = currentTrack ?: recentTracks.firstOrNull() ?: feed.featured

    LazyColumn(
        modifier = modifier.fillMaxSize().padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp),
        contentPadding = PaddingValues(top = 12.dp, bottom = 190.dp)
    ) {
        // Clean editorial header (no bulky top utility bar)
        item(key = "home_header") {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column(modifier = Modifier.weight(1f)) {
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
                        Text("Sound, held ", color = p.ink, fontFamily = ARSerif, fontSize = 34.sp)
                        Text("in", color = art.primary, fontFamily = ARSerif, fontStyle = FontStyle.Italic, fontSize = 34.sp)
                        Text(" glass.", color = p.ink, fontFamily = ARSerif, fontSize = 34.sp)
                    }
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(todayLabel(), color = p.ink3, fontFamily = ARMono, fontSize = 10.sp, letterSpacing = 1.1.sp)
                }
                Row(
                    horizontalArrangement = Arrangement.spacedBy(7.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(top = 4.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(999.dp))
                            .background(if (isLiquidGlass) art.primary.copy(alpha = 0.16f) else p.glassBg)
                            .border(0.9.dp, if (isLiquidGlass) art.primary.copy(alpha = 0.45f) else p.glassBorder, RoundedCornerShape(999.dp))
                            .clickable(onClick = onToggleGlassMode)
                            .padding(horizontal = 10.dp, vertical = 8.dp)
                    ) {
                        Text(
                            text = if (isLiquidGlass) "LIQUID" else "SIMPLE",
                            color = if (isLiquidGlass) art.primary else p.ink2,
                            fontFamily = ARMono,
                            fontSize = 9.5.sp,
                            letterSpacing = 1.1.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                    StudioIconPill(onClick = onToggleTheme) {
                        Icon(
                            imageVector = if (p.isDark) Icons.Rounded.LightMode else Icons.Rounded.DarkMode,
                            contentDescription = "Toggle theme",
                            tint = p.ink,
                            modifier = Modifier.size(17.dp)
                        )
                    }
                    StudioIconPill(onClick = onOpenSettings) {
                        Icon(
                            imageVector = Icons.Rounded.Settings,
                            contentDescription = "Settings",
                            tint = p.ink,
                            modifier = Modifier.size(17.dp)
                        )
                    }
                }
            }
        }

        // Locked Feature: Last-Played Rectangular Vinyl Showcase Card
        // Tilted artwork (-5.5 deg) + half-peeking spinning vinyl disc + 60fps musical note particles
        if (lastPlayed != null) {
            item(key = "last_played_vinyl") {
                val isSameAsCurrent = currentTrackId == lastPlayed.id
                LastPlayedVinylCard(
                    track = lastPlayed,
                    isCurrentlyPlaying = isPlaying && isSameAsCurrent,
                    reducedMotion = reducedMotion,
                    onPlayToggle = {
                        if (isSameAsCurrent) {
                            onTogglePlayPause()
                        } else {
                            val list = recentTracks.ifEmpty {
                                feed.shelves.firstOrNull()?.tracks.orEmpty().ifEmpty { listOf(lastPlayed) }
                            }
                            onPlayTrack(lastPlayed, list)
                        }
                    },
                    onOpenPlayer = {
                        if (isSameAsCurrent) {
                            onOpenPlayer()
                        } else {
                            onPlayTrack(lastPlayed, recentTracks.ifEmpty { listOf(lastPlayed) })
                            onOpenPlayer()
                        }
                    }
                )
            }
        }

        // Editor's Pick / Studio Live Card (or loading/retry state)
        item(key = "hero_pick") {
            val hero = feed.featured
            ARGlassPanel(modifier = Modifier.fillMaxWidth(), cornerRadius = 28.dp) {
                when {
                    feed.isLoading && hero == null -> Row(
                        modifier = Modifier.padding(24.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        CircularProgressIndicator(color = art.primary, modifier = Modifier.size(20.dp), strokeWidth = 2.dp)
                        Text("Tuning AR Studio feed…", color = p.ink2, fontSize = 14.sp)
                    }

                    hero != null -> Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = "EDITOR'S PICK · STUDIO LIVE",
                            color = art.primary,
                            fontFamily = ARMono,
                            fontSize = 10.sp,
                            letterSpacing = 1.4.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            CoverArtBox(url = hero.artworkUrl, title = hero.title, size = 76.dp, cornerRadius = 18.dp)
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = hero.title,
                                    color = p.ink,
                                    fontFamily = ARSerif,
                                    fontSize = 26.sp,
                                    lineHeight = 29.sp,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Spacer(modifier = Modifier.height(3.dp))
                                val sub = buildString {
                                    append(hero.artistLineDisplay)
                                    if (hero.albumTitle.isNotBlank()) append(" · ${hero.albumTitle}")
                                }
                                Text(sub, color = p.ink2, fontSize = 12.5.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                            }
                        }
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Button(
                                onClick = {
                                    val personalMix = feed.shelves.firstOrNull { it.title == "Made for you" }?.tracks.orEmpty()
                                    onPlayTrack(hero, personalMix.ifEmpty { listOf(hero) })
                                },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = art.primary,
                                    contentColor = if (p.isDark) Color.Black else Color.White
                                ),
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
                                    .border(1.dp, art.primary.copy(alpha = 0.35f), CircleShape)
                                    .clickable { onToggleLike(hero) },
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = if (liked) Icons.Rounded.Favorite else Icons.Rounded.FavoriteBorder,
                                    contentDescription = "Like",
                                    tint = art.primary,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                        Text(
                            text = "${formatTimeSec(hero.durationSec)} · 320 KBPS · STUDIO AUDIO · LIQUID GLASS",
                            color = p.ink3,
                            fontFamily = ARMono,
                            fontSize = 9.5.sp,
                            letterSpacing = 0.8.sp
                        )
                    }

                    else -> Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text("Could not load recommendations right now.", color = p.ink, fontFamily = ARSerif, fontSize = 24.sp)
                        Text("Check your connection and try again.", color = p.ink2, fontSize = 13.sp)
                        Button(
                            onClick = onRefreshFeed,
                            colors = ButtonDefaults.buttonColors(containerColor = art.primary, contentColor = Color.Black),
                            shape = RoundedCornerShape(999.dp)
                        ) {
                            Text("Try again", fontWeight = FontWeight.SemiBold)
                        }
                    }
                }
            }
        }

        if (selectedMood != null) {
            item(key = "mood_radio_banner") {
                ARGlassPanel(modifier = Modifier.fillMaxWidth(), cornerRadius = 24.dp) {
                    Row(
                        modifier = Modifier.padding(16.dp).fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("MOOD RADIO", color = art.primary, fontFamily = ARMono, fontSize = 10.sp, letterSpacing = 1.3.sp, fontWeight = FontWeight.SemiBold)
                            Text(EditorialCopy.moods.firstOrNull { it.key == selectedMood }?.label ?: "Mood", color = p.ink, fontFamily = ARSerif, fontSize = 22.sp)
                        }
                        Button(
                            onClick = { onPlayMoodRadio(selectedMood) },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = art.primary,
                                contentColor = if (p.isDark) Color.Black else Color.White
                            ),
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

        item(key = "moods_row") {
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
            items(feed.shelves, key = { "shelf_${it.title}" }) { shelf ->
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    SectionHeader(eyebrow = shelf.subtitle.ifBlank { "CURATED FOR YOU" }, title = shelf.title)
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        items(shelf.tracks, key = { "${shelf.title}_${it.id}" }) { track ->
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
            item(key = "trending_section") {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    SectionHeader(
                        eyebrow = "From your recent listening",
                        title = "Trending now",
                        actionLabel = "Explore",
                        onAction = { onOpenSearchWithQuery("", "Trending") }
                    )
                    StudioTrackTable(
                        tracks = feed.trending,
                        currentTrackId = currentTrackId,
                        likedIds = likedIds,
                        emptyMessage = "Play a few more songs to tune this shelf.",
                        onTrackClick = { onPlayTrack(it, feed.trending) },
                        onToggleLike = onToggleLike,
                        onAddToQueue = onAddToQueue,
                        onMoreTrack = onMoreTrack
                    )
                }
            }
        }

        if (recentTracks.isNotEmpty()) {
            item(key = "recent_section") {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    SectionHeader(
                        eyebrow = "Pick up where you left off",
                        title = "Recently played",
                        actionLabel = "Archive",
                        onAction = onJumpToLibrary
                    )
                    StudioTrackTable(
                        tracks = recentTracks.take(5),
                        currentTrackId = currentTrackId,
                        likedIds = likedIds,
                        emptyMessage = "Nothing played yet. Start a song and it will appear here.",
                        onTrackClick = { onPlayTrack(it, recentTracks) },
                        onToggleLike = onToggleLike,
                        onAddToQueue = onAddToQueue,
                        onMoreTrack = onMoreTrack
                    )
                }
            }
        }

        item(key = "trending_searches_home") {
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
private fun ShelfTrackCard(
    track: Track,
    isPlaying: Boolean,
    onClick: () -> Unit
) {
    val p = LocalARPalette.current
    val art = LocalDynamicArtColors.current
    ARGlassPanel(
        modifier = Modifier
            .width(142.dp)
            .clickable { onClick() },
        cornerRadius = 22.dp,
        elevation = 8.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(if (isPlaying) art.primary.copy(alpha = 0.14f) else Color.Transparent)
                .padding(10.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            CoverArtBox(url = track.artworkUrl, title = track.title, size = 122.dp, cornerRadius = 15.dp)
            Text(
                text = track.title,
                color = if (isPlaying) art.primary else p.ink,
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
}
