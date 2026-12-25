package com.ar.music.app.ui.screens

import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Shuffle
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ar.music.app.data.DownloadRecord
import com.ar.music.app.data.Track
import com.ar.music.app.data.UserPlaylist
import com.ar.music.app.ui.glass.ARGlassPanel
import com.ar.music.app.ui.glass.CoverArtBox
import com.ar.music.app.ui.glass.TrackRow
import com.ar.music.app.ui.glass.StudioTrackTable
import com.ar.music.app.ui.theme.ARMono
import com.ar.music.app.ui.theme.ARSerif
import com.ar.music.app.ui.theme.LocalARPalette

private val LIB_TABS = listOf("Liked Songs", "Playlists", "Albums", "Artists", "Downloads")

@Composable
fun LibraryScreen(
    likedTracks: List<Track>,
    recentTracks: List<Track>,
    playlists: List<UserPlaylist>,
    playlistTracks: Map<String, List<Track>>,
    downloads: List<DownloadRecord>,
    downloadedIds: Set<String>,
    currentTrackId: String?,
    likedIds: Set<String>,
    onPlayTrack: (Track, List<Track>) -> Unit,
    onToggleLike: (Track) -> Unit,
    onAddToQueue: (Track) -> Unit,
    onCreatePlaylist: (String) -> Unit,
    onDeletePlaylist: (UserPlaylist) -> Unit,
    onRemoveFromPlaylist: (UserPlaylist, Track) -> Unit,
    onDownload: (Track) -> Unit,
    onRemoveDownload: (Track) -> Unit,
    onOpenArtistSearch: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val p = LocalARPalette.current
    var selectedTab by rememberSaveable { mutableStateOf("Liked Songs") }
    var showNewPlaylistDialog by remember { mutableStateOf(false) }
    var newPlaylistName by remember { mutableStateOf("") }
    var openedPlaylist by remember { mutableStateOf<UserPlaylist?>(null) }
    var showAllDownloads by remember { mutableStateOf(false) }

    if (showNewPlaylistDialog) {
        AlertDialog(
            onDismissRequest = { showNewPlaylistDialog = false },
            title = { Text("New playlist", fontFamily = ARSerif, fontSize = 24.sp, color = p.ink) },
            text = {
                OutlinedTextField(
                    value = newPlaylistName,
                    onValueChange = { newPlaylistName = it },
                    placeholder = { Text("Playlist name") },
                    singleLine = true
                )
            },
            confirmButton = {
                TextButton(onClick = {
                    if (newPlaylistName.isNotBlank()) {
                        onCreatePlaylist(newPlaylistName.trim())
                        newPlaylistName = ""
                        showNewPlaylistDialog = false
                    }
                }) { Text("Create", color = p.accent, fontWeight = FontWeight.SemiBold) }
            },
            dismissButton = {
                TextButton(onClick = { showNewPlaylistDialog = false }) { Text("Cancel") }
            },
            containerColor = p.bgTop
        )
    }

    openedPlaylist?.let { pl ->
        val tracks = playlistTracks[pl.id].orEmpty()
        AlertDialog(
            onDismissRequest = { openedPlaylist = null },
            title = { Text(pl.name, fontFamily = ARSerif, fontSize = 24.sp, color = p.ink) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text("${tracks.size} tracks", color = p.ink2, fontSize = 12.sp)
                    if (tracks.isEmpty()) {
                        Text("No songs in this playlist yet. Add songs from any track table.", color = p.ink3, fontSize = 13.sp)
                    }
                    tracks.forEach { t ->
                        TrackRow(
                            track = t,
                            isPlaying = t.id == currentTrackId,
                            isLiked = likedIds.contains(t.id),
                            onClick = {
                                openedPlaylist = null
                                onPlayTrack(t, tracks)
                            },
                            onToggleLike = { onToggleLike(t) },
                            onAddToQueue = { onAddToQueue(t) },
                            onMore = {
                                onRemoveFromPlaylist(pl, t)
                                openedPlaylist = null
                            }
                        )
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    if (tracks.isNotEmpty()) {
                        onPlayTrack(tracks.first(), tracks)
                        openedPlaylist = null
                    }
                }) { Text("Play", color = p.accent, fontWeight = FontWeight.SemiBold) }
            },
            dismissButton = {
                Row {
                    TextButton(onClick = {
                        onDeletePlaylist(pl)
                        openedPlaylist = null
                    }) { Text("Delete", color = p.ink2) }
                    TextButton(onClick = { openedPlaylist = null }) { Text("Close") }
                }
            },
            containerColor = p.bgTop
        )
    }

    LazyColumn(
        modifier = modifier.fillMaxSize().padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        contentPadding = PaddingValues(top = 8.dp, bottom = 185.dp)
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Bottom
            ) {
                Column {
                    Text("YOUR COLLECTION", color = p.ink3, fontFamily = ARMono, fontSize = 10.sp, letterSpacing = 1.4.sp, fontWeight = FontWeight.SemiBold)
                    Spacer(modifier = Modifier.height(3.dp))
                    Row {
                        Text("Your ", color = p.ink, fontFamily = ARSerif, fontSize = 36.sp)
                        Text("Library.", color = p.accent, fontFamily = ARSerif, fontStyle = FontStyle.Italic, fontSize = 36.sp)
                    }
                }
                Button(
                    onClick = { showNewPlaylistDialog = true },
                    colors = ButtonDefaults.buttonColors(containerColor = p.ink, contentColor = p.sky),
                    shape = RoundedCornerShape(999.dp),
                    contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp)
                ) {
                    Icon(Icons.Rounded.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("New playlist", fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                }
            }
        }

        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(LIB_TABS) { tab ->
                    val active = tab == selectedTab
                    val label = when (tab) {
                        "Liked Songs" -> "$tab (${likedTracks.size})"
                        "Downloads" -> "$tab (${downloads.size})"
                        else -> tab
                    }
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(999.dp))
                            .background(if (active) p.ink else p.glassBg)
                            .clickable { selectedTab = tab }
                            .padding(horizontal = 14.dp, vertical = 8.dp)
                    ) {
                        Text(label, color = if (active) p.sky else p.ink2, fontSize = 13.sp, fontWeight = FontWeight.Medium)
                    }
                }
            }
        }

        item {
            val activeList = when (selectedTab) {
                "Liked Songs" -> likedTracks
                "Downloads" -> recentTracks
                else -> recentTracks
            }
            val eyebrow = when (selectedTab) {
                "Liked Songs" -> "PLAYLIST · AUTO-UPDATED"
                "Playlists" -> "PERSONAL COLLECTIONS"
                "Albums" -> "ALBUMS YOU KEEP"
                "Artists" -> "ARTISTS YOU FOLLOW"
                else -> "COLLECTION · ON THIS DEVICE"
            }
            val subtitle = when (selectedTab) {
                "Liked Songs" -> "${likedTracks.size} hearted tracks saved on this device."
                "Playlists" -> "${playlists.size} personal playlists live only on this device."
                "Albums" -> "Albums in your catalogue and recently played records."
                "Artists" -> "Tap any artist to browse their full catalogue."
                else -> "${downloads.size} tracks available offline."
            }
            ARGlassPanel(modifier = Modifier.fillMaxWidth(), cornerRadius = 28.dp) {
                Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(eyebrow, color = p.accent, fontFamily = ARMono, fontSize = 10.sp, letterSpacing = 1.3.sp, fontWeight = FontWeight.SemiBold)
                    Text(selectedTab, color = p.ink, fontFamily = ARSerif, fontSize = 30.sp)
                    Text(subtitle, color = p.ink2, fontSize = 13.sp)
                    if (activeList.isNotEmpty() && selectedTab in listOf("Liked Songs", "Albums", "Downloads")) {
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            Button(
                                onClick = { onPlayTrack(activeList.first(), activeList) },
                                colors = ButtonDefaults.buttonColors(containerColor = p.accent, contentColor = p.sky),
                                shape = RoundedCornerShape(999.dp)
                            ) {
                                Icon(Icons.Rounded.PlayArrow, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Play", fontWeight = FontWeight.SemiBold)
                            }
                            OutlinedButton(
                                onClick = {
                                    val shuffled = activeList.shuffled()
                                    onPlayTrack(shuffled.first(), shuffled)
                                },
                                shape = RoundedCornerShape(999.dp)
                            ) {
                                Icon(Icons.Rounded.Shuffle, contentDescription = null, tint = p.ink, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Shuffle", color = p.ink)
                            }
                        }
                    }
                }
            }
        }

        when (selectedTab) {
            "Liked Songs" -> item {
                StudioTrackTable(
                    tracks = likedTracks,
                    currentTrackId = currentTrackId,
                    likedIds = likedIds,
                    emptyMessage = "Tap the heart on any song and it will appear in this list.",
                    onTrackClick = { onPlayTrack(it, likedTracks) },
                    onToggleLike = onToggleLike,
                    onAddToQueue = onAddToQueue
                )
            }
            "Playlists" -> {
                if (playlists.isEmpty()) {
                    item {
                        ARGlassPanel(modifier = Modifier.fillMaxWidth(), cornerRadius = 24.dp) {
                            Text(
                                "No personal playlists yet. Create one in Your Library.",
                                color = p.ink3,
                                fontSize = 13.5.sp,
                                modifier = Modifier.padding(18.dp)
                            )
                        }
                    }
                } else {
                    items(playlists, key = { it.id }) { pl ->
                        ARGlassPanel(
                            modifier = Modifier.fillMaxWidth().clickable { openedPlaylist = pl },
                            cornerRadius = 22.dp
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth().padding(16.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column {
                                    Text("PLAYLIST", color = p.accent, fontFamily = ARMono, fontSize = 9.5.sp, letterSpacing = 1.2.sp)
                                    Text(pl.name, color = p.ink, fontFamily = ARSerif, fontSize = 23.sp)
                                    Text("${playlistTracks[pl.id]?.size ?: pl.trackIds.size} tracks", color = p.ink2, fontSize = 12.5.sp)
                                }
                                Icon(
                                    Icons.Rounded.PlayArrow,
                                    contentDescription = "Open playlist",
                                    tint = p.accent,
                                    modifier = Modifier.size(24.dp)
                                )
                            }
                        }
                    }
                }
            }
            "Albums" -> item {
                StudioTrackTable(
                    tracks = recentTracks,
                    currentTrackId = currentTrackId,
                    likedIds = likedIds,
                    emptyMessage = "No saved albums yet. Play songs to see them here.",
                    onTrackClick = { onPlayTrack(it, recentTracks) },
                    onToggleLike = onToggleLike,
                    onAddToQueue = onAddToQueue
                )
            }
            "Artists" -> item {
                val names = (likedTracks + recentTracks)
                    .flatMap { t -> if (t.artists.isNotEmpty()) t.artists else listOf(t.artistLine) }
                    .map { it.substringBefore(",").trim() }
                    .filter { it.isNotBlank() }
                    .distinct()
                ARGlassPanel(modifier = Modifier.fillMaxWidth(), cornerRadius = 24.dp) {
                    if (names.isEmpty()) {
                        Text("No followed artists yet. Play songs to build your artist list.", color = p.ink3, fontSize = 13.5.sp, modifier = Modifier.padding(18.dp))
                    } else {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            names.chunked(2).forEach { pair ->
                                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    pair.forEach { artistName ->
                                        Box(
                                            modifier = Modifier
                                                .weight(1f)
                                                .clip(RoundedCornerShape(16.dp))
                                                .background(p.accentSoft)
                                                .clickable { onOpenArtistSearch(artistName) }
                                                .padding(horizontal = 12.dp, vertical = 10.dp)
                                        ) {
                                            Text(artistName, color = p.accent, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                                        }
                                    }
                                    if (pair.size == 1) Spacer(modifier = Modifier.weight(1f))
                                }
                            }
                        }
                    }
                }
            }
            "Downloads" -> {
                if (downloads.isEmpty()) {
                    item {
                        ARGlassPanel(modifier = Modifier.fillMaxWidth(), cornerRadius = 24.dp) {
                            Text(
                                "No downloads yet. Find music to download from any track menu.",
                                color = p.ink3,
                                fontSize = 13.5.sp,
                                modifier = Modifier.padding(18.dp)
                            )
                        }
                    }
                } else {
                    items(if (showAllDownloads) downloads else downloads.take(10), key = { it.trackId }) { rec ->
                        ARGlassPanel(modifier = Modifier.fillMaxWidth(), cornerRadius = 20.dp) {
                            Row(
                                modifier = Modifier.fillMaxWidth().padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Icon(Icons.Rounded.Download, contentDescription = null, tint = p.accent, modifier = Modifier.size(20.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(rec.title, color = p.ink, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
                                    Text(
                                        listOfNotNull(rec.artist.takeIf { it.isNotBlank() }, rec.quality?.takeIf { it.isNotBlank() }?.uppercase(), formatBytes(rec.sizeBytes).takeIf { it.isNotBlank() }).joinToString(" · "),
                                        color = p.ink2,
                                        fontSize = 12.sp
                                    )
                                }
                                TextButton(onClick = {
                                    val t = recentTracks.firstOrNull { it.id == rec.trackId }
                                    if (t != null) onRemoveDownload(t) else onRemoveDownload(
                                        Track(id = rec.trackId, title = rec.title, artists = listOf(rec.artist), artistLine = rec.artist)
                                    )
                                }) { Text("Remove", color = p.ink3, fontSize = 12.sp) }
                            }
                        }
                    }
                }
            }
        }

        if (selectedTab == "Downloads" && downloads.size > 10 && !showAllDownloads) {
            item {
                TextButton(onClick = { showAllDownloads = true }) {
                    Text("Show all ${downloads.size} downloads", color = p.accent, fontWeight = FontWeight.SemiBold)
                }
            }
        }
    }
}

private fun formatBytes(bytes: Long): String = when {
    bytes >= 1_048_576 -> "%.1f MB".format(bytes / 1_048_576.0)
    bytes >= 1024 -> "%.0f KB".format(bytes / 1024.0)
    else -> "$bytes B"
}
