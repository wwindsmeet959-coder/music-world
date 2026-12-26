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
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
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
import com.ar.music.app.ui.EditorialCopy
import com.ar.music.app.ui.HomeFeedUi
import com.ar.music.app.ui.components.LastPlayedVinylCard
import com.ar.music.app.ui.glass.ARGlassPanel
import com.ar.music.app.ui.glass.CoverArtBox
import com.ar.music.app.ui.glass.DualInkTitle
import com.ar.music.app.ui.glass.GlassChip
import com.ar.music.app.ui.glass.MonoEyebrow
import com.ar.music.app.ui.glass.SectionHeader
import com.ar.music.app.ui.glass.StudioIconPill
import com.ar.music.app.ui.glass.StudioTrackTable
import com.ar.music.app.ui.theme.ARMono
import com.ar.music.app.ui.theme.ARSerif
import com.ar.music.app.ui.theme.LocalARPalette
import com.ar.music.app.ui.theme.LocalDynamicArtColors
import java.util.Calendar

private fun greetingWord(): String {
    val h = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
    return when {
        h < 5 -> "GOOD NIGHT"
        h < 12 -> "GOOD MORNING"
        h < 18 -> "GOOD AFTERNOON"
        else -> "GOOD EVENING"
    }
}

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
    onOpenAboutCreator: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val p = LocalARPalette.current
    val art = LocalDynamicArtColors.current
    val currentTrackId = currentTrack?.id
    val lastPlayed = currentTrack ?: recentTracks.firstOrNull() ?: feed.featured

    LazyColumn(
        modifier = modifier.fillMaxSize().padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        contentPadding = PaddingValues(top = 12.dp, bottom = 190.dp)
    ) {
        // Exact Header Match to web screenshot 228436.jpg:
        // "GOOD MORNING" + DualInkTitle("Sound Held In Glass") on left
        // [N] [OBSIDIAN] [LIQ] [Gear] pills on right
        item(key = "home_header") {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    MonoEyebrow(text = greetingWord())
                    DualInkTitle(
                        text = "Sound Held In Glass",
                        fontSize = 24.sp,
                        lineHeight = 29.sp,
                        seed = 3,
                        isHeader = true,
                        maxWords = 4
                    )
                }
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(top = 6.dp)
                ) {
                    // N (Creator Monograph button)
                    StudioIconPill(onClick = onOpenAboutCreator) {
                        Text(
                            text = "N",
                            color = p.ink,
                            fontFamily = ARSerif,
                            fontStyle = FontStyle.Italic,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                    // OBSIDIAN / LIGHT theme pill
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(999.dp))
                            .background(Color(0xFF16171C).copy(alpha = 0.85f))
                            .border(0.75.dp, Color.White.copy(alpha = 0.16f), RoundedCornerShape(999.dp))
                            .clickable(onClick = onToggleTheme)
                            .padding(horizontal = 9.dp, vertical = 8.dp)
                    ) {
                        Text(
                            text = if (p.isDark) "OBSIDIAN" else "LIGHT",
                            color = p.ink2,
                            fontFamily = ARMono,
                            fontSize = 8.5.sp,
                            letterSpacing = 0.9.sp,
                            fontWeight = FontWeight.SemiBold,
                            maxLines = 1
                        )
                    }
                    // LIQ glass mode pill
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(999.dp))
                            .background(if (isLiquidGlass) Color.White.copy(alpha = 0.12f) else Color(0xFF16171C).copy(alpha = 0.85f))
                            .border(0.75.dp, Color.White.copy(alpha = if (isLiquidGlass) 0.28f else 0.14f), RoundedCornerShape(999.dp))
                            .clickable(onClick = onToggleGlassMode)
                            .padding(horizontal = 8.dp, vertical = 8.dp)
                    ) {
                        Text(
                            text = if (isLiquidGlass) "LIQ" else "SMP",
                            color = if (isLiquidGlass) p.ink else p.ink3,
                            fontFamily = ARMono,
                            fontSize = 8.5.sp,
                            letterSpacing = 0.9.sp,
                            fontWeight = FontWeight.SemiBold,
                            maxLines = 1
                        )
                    }
                    StudioIconPill(onClick = onOpenSettings) {
                        Icon(
                            imageVector = Icons.Rounded.Settings,
                            contentDescription = "Settings",
                            tint = p.ink,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            }
        }

        // Last-Played Rectangular Vinyl Showcase Card (exact web layout)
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

        // Slim Horizontal Editor's Pick Card (exact web match — artwork left, DualInk title + artist right)
        item(key = "hero_pick") {
            val hero = feed.featured
            ARGlassPanel(modifier = Modifier.fillMaxWidth(), cornerRadius = 22.dp) {
                when {
                    feed.isLoading && hero == null -> Row(
                        modifier = Modifier.padding(18.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        CircularProgressIndicator(color = p.ink, modifier = Modifier.size(18.dp), strokeWidth = 1.8.dp)
                        Text("Tuning feed…", color = p.ink2, fontSize = 13.sp)
                    }

                    hero != null -> Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                val personalMix = feed.shelves.firstOrNull { it.title == "Made for you" }?.tracks.orEmpty()
                                onPlayTrack(hero, personalMix.ifEmpty { listOf(hero) })
                            }
                            .padding(horizontal = 14.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        CoverArtBox(url = hero.artworkUrl, title = hero.title, size = 60.dp, cornerRadius = 13.dp)
                        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                            MonoEyebrow(text = "EDITOR'S PICK")
                            DualInkTitle(
                                text = hero.title,
                                fontSize = 17.sp,
                                lineHeight = 21.sp,
                                seed = 7,
                                maxWords = 4
                            )
                            Text(
                                text = hero.artistLineDisplay,
                                color = p.ink2.copy(alpha = 0.80f),
                                fontSize = 12.sp,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }

                    else -> Row(
                        modifier = Modifier.fillMaxWidth().padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("Could not load feed.", color = p.ink2, fontSize = 13.sp)
                        Button(
                            onClick = onRefreshFeed,
                            colors = ButtonDefaults.buttonColors(containerColor = p.ink, contentColor = p.sky),
                            shape = RoundedCornerShape(999.dp)
                        ) {
                            Icon(Icons.Rounded.Refresh, contentDescription = null, modifier = Modifier.size(15.dp))
                            Spacer(Modifier.width(4.dp))
                            Text("Retry", fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                        }
                    }
                }
            }
        }

        // Moods Chips Row (exact crisp uppercase pill row from web screenshot)
        item(key = "moods_row") {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(EditorialCopy.moods, key = { it.key }) { mood ->
                    GlassChip(
                        text = mood.label,
                        selected = selectedMood == mood.key || (selectedMood == null && mood == EditorialCopy.moods.first()),
                        onClick = { onMoodSelected(mood.key) }
                    )
                }
            }
        }

        // Slim Adaptive Station / Mood Radio Card (exact web match — "All Moods Radio" + "TUNE IN")
        item(key = "adaptive_station") {
            val moodLabel = EditorialCopy.moods.firstOrNull { it.key == selectedMood }?.label ?: "All Moods Radio"
            ARGlassPanel(modifier = Modifier.fillMaxWidth(), cornerRadius = 22.dp) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                        MonoEyebrow(text = "ADAPTIVE STATION")
                        DualInkTitle(
                            text = if (moodLabel.endsWith("Radio")) moodLabel else "$moodLabel Radio",
                            fontSize = 16.5.sp,
                            lineHeight = 20.sp,
                            seed = 5,
                            maxWords = 4
                        )
                    }
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(999.dp))
                            .background(Color.White.copy(alpha = 0.08f))
                            .border(0.75.dp, Color.White.copy(alpha = 0.20f), RoundedCornerShape(999.dp))
                            .clickable { onPlayMoodRadio(selectedMood ?: "lofi") }
                            .padding(horizontal = 14.dp, vertical = 8.dp)
                    ) {
                        Text(
                            text = "TUNE IN",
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

        // Curated Shelves ("Made For You" — exact web match)
        if (feed.shelves.isNotEmpty()) {
            items(feed.shelves, key = { "shelf_${it.title}" }) { shelf ->
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Bottom
                    ) {
                        DualInkTitle(
                            text = shelf.title,
                            fontSize = 20.sp,
                            lineHeight = 24.sp,
                            isHeader = true,
                            seed = shelf.title.hashCode()
                        )
                        MonoEyebrow(text = "YOUTUBE STREAM")
                    }
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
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
                        eyebrow = "From your listening",
                        title = "Trending Now",
                        actionLabel = "${feed.trending.size} tracks",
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
                        title = "Recently Played",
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
                SectionHeader(eyebrow = "Explore artists", title = "Trending Searches")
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
    ARGlassPanel(
        modifier = Modifier
            .width(134.dp)
            .clickable { onClick() },
        cornerRadius = 18.dp,
        elevation = 6.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(if (isPlaying) Color.White.copy(alpha = 0.06f) else Color.Transparent)
                .padding(8.dp),
            verticalArrangement = Arrangement.spacedBy(7.dp)
        ) {
            CoverArtBox(url = track.artworkUrl, title = track.title, size = 118.dp, cornerRadius = 12.dp)
            DualInkTitle(
                text = track.title,
                fontSize = 12.5.sp,
                lineHeight = 15.5.sp,
                seed = track.id.hashCode(),
                maxWords = 3
            )
            Text(
                text = track.artistLineDisplay,
                color = p.ink2.copy(alpha = 0.78f),
                fontSize = 11.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}
