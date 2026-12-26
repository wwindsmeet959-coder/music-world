package com.ar.music.app.ui.screens

import android.Manifest
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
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
import androidx.compose.foundation.layout.offset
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
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ar.music.app.data.DownloadRecord
import com.ar.music.app.data.Track
import com.ar.music.app.data.UserPlaylist
import com.ar.music.app.ui.glass.ARGlassPanel
import com.ar.music.app.ui.glass.CoverArtBox
import com.ar.music.app.ui.glass.DualInkTitle
import com.ar.music.app.ui.glass.GlassChip
import com.ar.music.app.ui.glass.MonoEyebrow
import com.ar.music.app.ui.glass.StudioTrackTable
import com.ar.music.app.ui.glass.TrackRow
import com.ar.music.app.ui.theme.ARMono
import com.ar.music.app.ui.theme.ARSerif
import com.ar.music.app.ui.theme.LocalARPalette
import com.ar.music.app.ui.theme.LocalDynamicArtColors

private val LIB_TABS = listOf("Liked Songs", "Playlists", "Albums", "Artists", "Downloads", "On This Phone")

@Composable
fun LibraryScreen(
    likedTracks: List<Track>,
    recentTracks: List<Track>,
    playlists: List<UserPlaylist>,
    playlistTracks: Map<String, List<Track>>,
    downloads: List<DownloadRecord>,
    downloadedIds: Set<String>,
    downloadProgress: Map<String, Float> = emptyMap(),
    currentTrackId: String?,
    likedIds: Set<String>,
    initialTab: String? = null,
    onPlayTrack: (Track, List<Track>) -> Unit,
    onPlayDownloaded: (DownloadRecord, List<DownloadRecord>) -> Unit,
    onToggleLike: (Track) -> Unit,
    onAddToQueue: (Track) -> Unit,
    onMoreTrack: (Track) -> Unit = {},
    onCreatePlaylist: (String) -> Unit,
    onDeletePlaylist: (UserPlaylist) -> Unit,
    onRemoveFromPlaylist: (UserPlaylist, Track) -> Unit,
    onDownload: (Track) -> Unit,
    onRemoveDownload: (Track) -> Unit,
    onOpenArtistSearch: (String) -> Unit,
    localTracks: List<Track> = emptyList(),
    localAudioGranted: Boolean = false,
    onLocalPermissionResult: (Boolean) -> Unit = {},
    modifier: Modifier = Modifier
) {
    val p = LocalARPalette.current
    val art = LocalDynamicArtColors.current
    var selectedTab by rememberSaveable(initialTab) { mutableStateOf(initialTab ?: "Liked Songs") }
    var showNewPlaylistDialog by remember { mutableStateOf(false) }
    var newPlaylistName by remember { mutableStateOf("") }
    var openedPlaylist by remember { mutableStateOf<UserPlaylist?>(null) }
    var showAllDownloads by remember { mutableStateOf(false) }
    val audioPermissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission(),
    ) { granted -> onLocalPermissionResult(granted) }
    LaunchedEffect(selectedTab) {
        if (selectedTab == "On This Phone" && localTracks.isEmpty() && !localAudioGranted) {
            val permission = if (Build.VERSION.SDK_INT >= 33) {
                Manifest.permission.READ_MEDIA_AUDIO
            } else {
                Manifest.permission.READ_EXTERNAL_STORAGE
            }
            audioPermissionLauncher.launch(permission)
        }
    }

    if (showNewPlaylistDialog) {
        AlertDialog(
            onDismissRequest = { showNewPlaylistDialog = false },
            title = { Text("New Vault Folder", fontFamily = ARSerif, fontSize = 24.sp, color = p.ink) },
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
                }) { Text("Create", color = art.primary, fontWeight = FontWeight.SemiBold) }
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
                        Text("No songs in this playlist yet. Tap ••• on any track to add it.", color = p.ink3, fontSize = 13.sp)
                    }
                    tracks.take(8).forEach { t ->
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
                }) { Text("Play", color = art.primary, fontWeight = FontWeight.SemiBold) }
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
        contentPadding = PaddingValues(top = 12.dp, bottom = 190.dp)
    ) {
        item(key = "lib_header") {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Bottom
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                    MonoEyebrow(text = "ARCHIVE · VAULT")
                    DualInkTitle(
                        text = "Your Archive",
                        fontSize = 26.sp,
                        lineHeight = 30.sp,
                        isHeader = true,
                        seed = 12
                    )
                }
                Button(
                    onClick = { showNewPlaylistDialog = true },
                    colors = ButtonDefaults.buttonColors(containerColor = p.ink, contentColor = p.sky),
                    shape = RoundedCornerShape(999.dp),
                    contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp)
                ) {
                    Icon(Icons.Rounded.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("New folder", fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                }
            }
        }

        item(key = "lib_tabs") {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(LIB_TABS) { tab ->
                    val active = tab == selectedTab
                    val label = when (tab) {
                        "Liked Songs" -> "$tab (${likedTracks.size})"
                        "Playlists" -> "$tab (${playlists.size})"
                        "Downloads" -> "$tab (${downloads.size})"
                        "On This Phone" -> if (localAudioGranted) "$tab (${localTracks.size})" else tab
                        else -> tab
                    }
                    GlassChip(text = label, selected = active, onClick = { selectedTab = tab })
                }
            }
        }

        item(key = "lib_hero") {
            val eyebrow = when (selectedTab) {
                "Liked Songs" -> "PLAYLIST · AUTO-UPDATED"
                "Playlists" -> "3D GLASS VAULT FOLDERS"
                "Albums" -> "ALBUMS YOU KEEP"
                "Artists" -> "ARTISTS YOU FOLLOW"
                "On This Phone" -> "ON THIS PHONE · DEVICE AUDIO"
                else -> "OFFLINE VAULT · TAP TO PLAY"
            }
            val subtitle = when (selectedTab) {
                "Liked Songs" -> "${likedTracks.size} hearted tracks saved locally on this device."
                "Playlists" -> "${playlists.size} personal glass vault folders stored offline."
                "Albums" -> "Albums in your catalogue and recently played records."
                "Artists" -> "Tap any artist to browse their full catalogue."
                "On This Phone" -> if (localAudioGranted) {
                    "${localTracks.size} songs from this device's music library."
                } else {
                    "Allow music access to see the songs already on this phone."
                }
                else -> "${downloads.size} offline files ready to play without internet."
            }
            val hasPlayable = when (selectedTab) {
                "Liked Songs" -> likedTracks.isNotEmpty()
                "Albums" -> recentTracks.isNotEmpty()
                "Downloads" -> downloads.isNotEmpty()
                "On This Phone" -> localTracks.isNotEmpty()
                else -> false
            }

            ARGlassPanel(modifier = Modifier.fillMaxWidth(), cornerRadius = 24.dp) {
                Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    MonoEyebrow(text = eyebrow, color = art.primary)
                    DualInkTitle(text = selectedTab, fontSize = 24.sp, lineHeight = 28.sp, isHeader = true, seed = selectedTab.length)
                    Text(subtitle, color = p.ink2, fontSize = 13.sp)
                    if (hasPlayable) {
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            Button(
                                onClick = {
                                    when (selectedTab) {
                                        "Downloads" -> downloads.firstOrNull()?.let { onPlayDownloaded(it, downloads) }
                                        "Liked Songs" -> onPlayTrack(likedTracks.first(), likedTracks)
                                        "On This Phone" -> localTracks.firstOrNull()?.let { onPlayTrack(it, localTracks) }
                                        else -> onPlayTrack(recentTracks.first(), recentTracks)
                                    }
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = p.ink, contentColor = p.sky),
                                shape = RoundedCornerShape(999.dp)
                            ) {
                                Icon(Icons.Rounded.PlayArrow, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Play", fontWeight = FontWeight.SemiBold)
                            }
                            OutlinedButton(
                                onClick = {
                                    when (selectedTab) {
                                        "Downloads" -> {
                                            val sh = downloads.shuffled()
                                            sh.firstOrNull()?.let { onPlayDownloaded(it, sh) }
                                        }
                                        "Liked Songs" -> {
                                            val sh = likedTracks.shuffled()
                                            onPlayTrack(sh.first(), sh)
                                        }
                                        "On This Phone" -> {
                                            val sh = localTracks.shuffled()
                                            sh.firstOrNull()?.let { onPlayTrack(it, sh) }
                                        }
                                        else -> {
                                            val sh = recentTracks.shuffled()
                                            onPlayTrack(sh.first(), sh)
                                        }
                                    }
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
            "Liked Songs" -> item(key = "lib_liked") {
                StudioTrackTable(
                    tracks = likedTracks,
                    currentTrackId = currentTrackId,
                    likedIds = likedIds,
                    emptyMessage = "Tap the heart on any song and it will appear in this list.",
                    onTrackClick = { onPlayTrack(it, likedTracks) },
                    onToggleLike = onToggleLike,
                    onAddToQueue = onAddToQueue,
                    onMoreTrack = onMoreTrack
                )
            }
            "Playlists" -> {
                if (playlists.isEmpty()) {
                    item(key = "lib_pl_empty") {
                        ARGlassPanel(modifier = Modifier.fillMaxWidth(), cornerRadius = 22.dp) {
                            Text(
                                "No glass vault folders yet. Tap \"New folder\" to create your first playlist.",
                                color = p.ink3,
                                fontSize = 13.5.sp,
                                modifier = Modifier.padding(18.dp)
                            )
                        }
                    }
                } else {
                    items(playlists, key = { it.id }) { pl ->
                        val tracks = playlistTracks[pl.id].orEmpty()
                        GlassVaultFolderCard(
                            playlist = pl,
                            tracks = tracks,
                            onClick = { openedPlaylist = pl }
                        )
                    }
                }
            }
            "Albums" -> item(key = "lib_albums") {
                StudioTrackTable(
                    tracks = recentTracks,
                    currentTrackId = currentTrackId,
                    likedIds = likedIds,
                    emptyMessage = "No saved albums yet. Play songs to see them here.",
                    onTrackClick = { onPlayTrack(it, recentTracks) },
                    onToggleLike = onToggleLike,
                    onAddToQueue = onAddToQueue,
                    onMoreTrack = onMoreTrack
                )
            }
            "Artists" -> item(key = "lib_artists") {
                val names = (likedTracks + recentTracks)
                    .flatMap { t -> if (t.artists.isNotEmpty()) t.artists else listOf(t.artistLine) }
                    .map { it.substringBefore(",").trim() }
                    .filter { it.isNotBlank() }
                    .distinct()
                ARGlassPanel(modifier = Modifier.fillMaxWidth(), cornerRadius = 22.dp) {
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
                                                .border(0.8.dp, p.glassBorder, RoundedCornerShape(16.dp))
                                                .clickable { onOpenArtistSearch(artistName) }
                                                .padding(horizontal = 12.dp, vertical = 12.dp)
                                        ) {
                                            Text(artistName, color = p.ink, fontSize = 13.sp, fontWeight = FontWeight.SemiBold, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                        }
                                    }
                                    if (pair.size == 1) Spacer(modifier = Modifier.weight(1f))
                                }
                            }
                        }
                    }
                }
            }
            "On This Phone" -> item(key = "lib_on_phone") {
                if (!localAudioGranted) {
                    ARGlassPanel(modifier = Modifier.fillMaxWidth(), cornerRadius = 22.dp) {
                        Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            Text(
                                "Allow music access and the songs already on this phone will appear here, with their own lyrics where they carry them.",
                                color = p.ink2,
                                fontSize = 13.5.sp,
                            )
                            Button(
                                onClick = {
                                    val permission = if (Build.VERSION.SDK_INT >= 33) {
                                        Manifest.permission.READ_MEDIA_AUDIO
                                    } else {
                                        Manifest.permission.READ_EXTERNAL_STORAGE
                                    }
                                    audioPermissionLauncher.launch(permission)
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = p.ink, contentColor = p.sky),
                                shape = RoundedCornerShape(999.dp),
                            ) {
                                Text("Allow music access", fontWeight = FontWeight.SemiBold)
                            }
                        }
                    }
                } else {
                    StudioTrackTable(
                        tracks = localTracks,
                        currentTrackId = currentTrackId,
                        likedIds = likedIds,
                        emptyMessage = "No music found on this device yet.",
                        onTrackClick = { onPlayTrack(it, localTracks) },
                        onToggleLike = onToggleLike,
                        onAddToQueue = onAddToQueue,
                        onMoreTrack = onMoreTrack
                    )
                }
            }
            "Downloads" -> {
                if (downloadProgress.isNotEmpty()) {
                    items(downloadProgress.entries.toList(), key = { "dl_prog_${it.key}" }) { (_, prog) ->
                        ARGlassPanel(modifier = Modifier.fillMaxWidth(), cornerRadius = 20.dp) {
                            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Text("Downloading track… ${(prog * 100).toInt()}%", color = art.primary, fontFamily = ARMono, fontSize = 11.sp)
                                LinearProgressIndicator(
                                    progress = { prog.coerceIn(0f, 1f) },
                                    color = art.primary,
                                    trackColor = p.line,
                                    modifier = Modifier.fillMaxWidth()
                                )
                            }
                        }
                    }
                }
                if (downloads.isEmpty()) {
                    item(key = "lib_dl_empty") {
                        ARGlassPanel(modifier = Modifier.fillMaxWidth(), cornerRadius = 22.dp) {
                            Text(
                                "No downloads yet. Tap ••• on any song or the download button in Now Playing to save tracks offline.",
                                color = p.ink3,
                                fontSize = 13.5.sp,
                                modifier = Modifier.padding(18.dp)
                            )
                        }
                    }
                } else {
                    items(if (showAllDownloads) downloads else downloads.take(15), key = { it.trackId }) { rec ->
                        val isPlayingRec = rec.trackId == currentTrackId
                        ARGlassPanel(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { onPlayDownloaded(rec, downloads) },
                            cornerRadius = 20.dp
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(if (isPlayingRec) p.accentSoft else Color.Transparent)
                                    .padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Icon(
                                    imageVector = if (isPlayingRec) Icons.Rounded.PlayArrow else Icons.Rounded.Download,
                                    contentDescription = "Play offline download",
                                    tint = if (isPlayingRec) art.primary else p.ink2,
                                    modifier = Modifier.size(20.dp)
                                )
                                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                    DualInkTitle(text = rec.title, fontSize = 14.sp, lineHeight = 17.sp, seed = rec.trackId.hashCode(), maxWords = 4)
                                    Text(
                                        listOfNotNull(
                                            rec.artist.takeIf { it.isNotBlank() },
                                            rec.quality?.takeIf { it.isNotBlank() }?.uppercase(),
                                            formatBytes(rec.sizeBytes).takeIf { it.isNotBlank() }
                                        ).joinToString(" · "),
                                        color = p.ink2,
                                        fontSize = 11.5.sp,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                                TextButton(onClick = {
                                    val t = recentTracks.firstOrNull { it.id == rec.trackId }
                                    if (t != null) onRemoveDownload(t) else onRemoveDownload(
                                        Track(id = rec.trackId, title = rec.title, artists = listOf(rec.artist), artistLine = rec.artist)
                                    )
                                }) { Text("Remove", color = p.ink3, fontSize = 11.5.sp) }
                            }
                        }
                    }
                }
            }
        }

        if (selectedTab == "Downloads" && downloads.size > 15 && !showAllDownloads) {
            item {
                TextButton(onClick = { showAllDownloads = true }) {
                    Text("Show all ${downloads.size} downloads", color = art.primary, fontWeight = FontWeight.SemiBold)
                }
            }
        }
    }
}

@Composable
private fun GlassVaultFolderCard(
    playlist: UserPlaylist,
    tracks: List<Track>,
    onClick: () -> Unit
) {
    val p = LocalARPalette.current
    val art = LocalDynamicArtColors.current
    val count = tracks.size.coerceAtLeast(playlist.trackIds.size)

    Column(modifier = Modifier.fillMaxWidth().clickable(onClick = onClick)) {
        Box(
            modifier = Modifier
                .padding(start = 18.dp)
                .width(100.dp)
                .height(13.dp)
                .clip(RoundedCornerShape(topStart = 11.dp, topEnd = 11.dp))
                .background(p.ink.copy(alpha = 0.14f))
                .border(0.75.dp, p.glassBorder, RoundedCornerShape(topStart = 11.dp, topEnd = 11.dp))
        )
        ARGlassPanel(
            modifier = Modifier.fillMaxWidth().offset(y = (-2).dp),
            cornerRadius = 22.dp,
            elevation = 10.dp
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Brush.horizontalGradient(listOf(art.glow.copy(alpha = 0.14f), Color.Transparent)))
                    .padding(14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Box(modifier = Modifier.size(54.dp)) {
                    tracks.getOrNull(1)?.let { second ->
                        Box(modifier = Modifier.offset(x = 6.dp, y = (-4).dp)) {
                            CoverArtBox(url = second.artworkUrl, title = second.title, size = 44.dp, cornerRadius = 11.dp)
                        }
                    }
                    CoverArtBox(
                        url = tracks.firstOrNull()?.artworkUrl,
                        title = playlist.name,
                        size = 48.dp,
                        cornerRadius = 12.dp,
                        modifier = Modifier.align(Alignment.BottomStart)
                    )
                }
                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    MonoEyebrow(text = "GLASS VAULT", color = art.primary)
                    DualInkTitle(text = playlist.name, fontSize = 18.sp, lineHeight = 22.sp, seed = playlist.id.hashCode(), maxWords = 4)
                    Text("$count tracks · stored on device", color = p.ink2, fontSize = 11.5.sp)
                }
                Icon(Icons.Rounded.PlayArrow, contentDescription = "Open playlist", tint = p.ink, modifier = Modifier.size(24.dp))
            }
        }
    }
}

private fun formatBytes(bytes: Long): String = when {
    bytes >= 1_048_576 -> "%.1f MB".format(bytes / 1_048_576.0)
    bytes >= 1024 -> "%.0f KB".format(bytes / 1024.0)
    else -> "$bytes B"
}
