package com.ar.music.app.ui.screens

import android.net.Uri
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
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.CameraAlt
import androidx.compose.material.icons.rounded.Checklist
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.Upload
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.ar.music.app.data.ProfileDraft
import com.ar.music.app.data.Settings
import com.ar.music.app.data.Track
import com.ar.music.app.data.UserPlaylist
import com.ar.music.app.data.UserProfile
import com.ar.music.app.ui.EditorialCopy
import com.ar.music.app.ui.glass.ARGlassPanel
import com.ar.music.app.ui.glass.CoverArtBox
import com.ar.music.app.ui.glass.DualInkTitle
import com.ar.music.app.ui.glass.MonoEyebrow
import com.ar.music.app.ui.glass.SectionHeader
import com.ar.music.app.ui.theme.ARMono
import com.ar.music.app.ui.theme.ARSerif
import com.ar.music.app.ui.theme.LocalARPalette
import com.ar.music.app.ui.theme.LocalDynamicArtColors
import kotlinx.coroutines.launch
import java.io.File
import kotlin.math.roundToInt

@Composable
fun ProfileScreen(
    profile: UserProfile?,
    profiles: List<UserProfile>,
    settings: Settings,
    likedTracks: List<Track>,
    recentTracks: List<Track>,
    playlists: List<UserPlaylist>,
    downloadsCount: Int,
    avatarFileProvider: (String?) -> File?,
    onStageAvatar: suspend (Uri) -> String?,
    onSelectProfile: (String) -> Unit,
    onSaveProfile: (ProfileDraft) -> Unit,
    onCreateProfile: (ProfileDraft) -> Unit,
    onDeleteProfile: (String) -> Unit,
    onUpdateSettings: (Settings) -> Unit,
    onPlayTrack: (Track, List<Track>) -> Unit,
    onExportBackup: (Uri) -> Unit,
    onImportBackup: (Uri) -> Unit,
    onOpenV4Checklist: () -> Unit,
    onOpenSettings: () -> Unit,
    onOpenAboutCreator: () -> Unit,
    modifier: Modifier = Modifier
) {
    val p = LocalARPalette.current
    val art = LocalDynamicArtColors.current
    val scope = rememberCoroutineScope()
    var editorProfile by remember { mutableStateOf<UserProfile?>(null) }
    var creatingNew by remember { mutableStateOf(false) }

    val exportLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.CreateDocument("application/json")
    ) { uri -> if (uri != null) onExportBackup(uri) }

    val importLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.OpenDocument()
    ) { uri -> if (uri != null) onImportBackup(uri) }

    if (editorProfile != null || creatingNew) {
        val editing = editorProfile
        var username by remember(editing, creatingNew) { mutableStateOf(editing?.username ?: "") }
        var displayName by remember(editing, creatingNew) { mutableStateOf(editing?.displayName ?: "") }
        var bio by remember(editing, creatingNew) { mutableStateOf(editing?.bio ?: "") }
        var location by remember(editing, creatingNew) { mutableStateOf(editing?.location ?: "") }
        var pendingAvatar by remember(editing, creatingNew) { mutableStateOf<String?>(null) }
        var isPrivate by remember(editing, creatingNew) { mutableStateOf(editing?.isPrivate ?: true) }
        var showHistory by remember(editing, creatingNew) { mutableStateOf(editing?.showListeningHistory ?: true) }
        var showRecent by remember(editing, creatingNew) { mutableStateOf(editing?.showRecentlyPlayed ?: true) }
        var showPicture by remember(editing, creatingNew) { mutableStateOf(editing?.showProfilePicture ?: true) }

        val pickAvatar = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri ->
            if (uri != null) {
                scope.launch {
                    pendingAvatar = onStageAvatar(uri)
                }
            }
        }

        AlertDialog(
            onDismissRequest = { editorProfile = null; creatingNew = false },
            containerColor = p.bgTop,
            title = {
                Text(
                    if (creatingNew) "Create Aura profile" else "Edit Aura profile",
                    fontFamily = ARSerif,
                    fontSize = 24.sp,
                    color = p.ink
                )
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        val previewFile = avatarFileProvider(pendingAvatar ?: editing?.avatarFile)
                        Box(
                            modifier = Modifier
                                .size(54.dp)
                                .clip(CircleShape)
                                .background(p.accentSoft)
                                .clickable { pickAvatar.launch("image/*") },
                            contentAlignment = Alignment.Center
                        ) {
                            if (previewFile != null) {
                                AsyncImage(model = previewFile, contentDescription = "Avatar", contentScale = ContentScale.Crop, modifier = Modifier.fillMaxSize())
                            } else {
                                Icon(Icons.Rounded.CameraAlt, contentDescription = "Pick avatar", tint = art.primary, modifier = Modifier.size(22.dp))
                            }
                        }
                        TextButton(onClick = { pickAvatar.launch("image/*") }) {
                            Text("Choose avatar photo", color = art.primary, fontWeight = FontWeight.SemiBold)
                        }
                    }
                    OutlinedTextField(value = displayName, onValueChange = { displayName = it }, label = { Text("Display name") }, singleLine = true)
                    OutlinedTextField(value = username, onValueChange = { username = it }, label = { Text("Username") }, singleLine = true)
                    OutlinedTextField(value = bio, onValueChange = { if (it.length <= 160) bio = it }, label = { Text("Bio") })
                    OutlinedTextField(value = location, onValueChange = { location = it }, label = { Text("Location") }, singleLine = true)
                    ToggleRow("Private profile", isPrivate) { isPrivate = it }
                    ToggleRow("Show listening history", showHistory) { showHistory = it }
                    ToggleRow("Show recently played", showRecent) { showRecent = it }
                    ToggleRow("Show profile picture", showPicture) { showPicture = it }
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    val draft = ProfileDraft(
                        id = editing?.id,
                        username = username.trim(),
                        displayName = displayName.trim().ifBlank { "Listener" },
                        bio = bio.trim(),
                        location = location.trim(),
                        existingAvatarFile = editing?.avatarFile,
                        pendingAvatarFile = pendingAvatar,
                        removeAvatar = false,
                        themeKey = editing?.themeKey ?: "ember",
                        genres = editing?.genres ?: emptyList(),
                        favoriteArtists = editing?.favoriteArtists ?: emptyList(),
                        isPrivate = isPrivate,
                        showListeningHistory = showHistory,
                        showRecentlyPlayed = showRecent,
                        showProfilePicture = showPicture
                    )
                    if (creatingNew) onCreateProfile(draft) else onSaveProfile(draft)
                    editorProfile = null
                    creatingNew = false
                }) { Text("Save changes", color = art.primary, fontWeight = FontWeight.SemiBold) }
            },
            dismissButton = {
                TextButton(onClick = { editorProfile = null; creatingNew = false }) { Text("Cancel") }
            }
        )
    }

    val displayProfile = profile
    val totalTracks = likedTracks + recentTracks
    val minutes = (totalTracks.sumOf { it.durationSec.coerceAtLeast(180) } / 60.0).roundToInt().coerceAtLeast(1)
    val topArtists = remember(likedTracks, recentTracks) {
        val counts = LinkedHashMap<String, Int>()
        totalTracks.forEach { t ->
            val artist = t.artistLineDisplay.substringBefore(",").trim().ifBlank { "Unknown artist" }
            counts[artist] = (counts[artist] ?: 0) + t.durationSec.coerceAtLeast(180)
        }
        counts.entries.sortedByDescending { it.value }.take(5)
    }

    val audioDna = remember(totalTracks) {
        val moodCounts = LinkedHashMap<String, Int>()
        totalTracks.forEach { t ->
            val label = t.moodLabel
            moodCounts[label] = (moodCounts[label] ?: 0) + 1
        }
        if (moodCounts.isEmpty()) {
            listOf("Chill & Lo-Fi" to 0.78f, "Late Night" to 0.62f, "Warm Acoustic" to 0.49f, "Studio Focus" to 0.36f)
        } else {
            val maxVal = moodCounts.values.maxOrNull()?.coerceAtLeast(1) ?: 1
            moodCounts.entries
                .sortedByDescending { it.value }
                .take(4)
                .map { it.key to (it.value.toFloat() / maxVal).coerceIn(0.18f, 1f) }
        }
    }

    LazyColumn(
        modifier = modifier.fillMaxSize().padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp),
        contentPadding = PaddingValues(top = 12.dp, bottom = 190.dp)
    ) {
        item(key = "aura_header") {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Bottom
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                    MonoEyebrow(text = "AURA · PROFILE")
                    DualInkTitle(
                        text = "Your Listening Aura",
                        fontSize = 25.sp,
                        lineHeight = 29.sp,
                        isHeader = true,
                        seed = 21
                    )
                }
                ARGlassPanel(modifier = Modifier.clickable { onOpenSettings() }, cornerRadius = 999.dp, elevation = 6.dp) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(Icons.Rounded.Settings, contentDescription = null, tint = p.ink, modifier = Modifier.size(16.dp))
                        Text("Settings", color = p.ink, fontSize = 12.sp, fontWeight = FontWeight.Medium)
                    }
                }
            }
        }

        item(key = "aura_identity") {
            val avatarFile = if (displayProfile?.showProfilePicture != false) avatarFileProvider(displayProfile?.avatarFile) else null
            ARGlassPanel(modifier = Modifier.fillMaxWidth(), cornerRadius = 26.dp) {
                Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                        Box(
                            modifier = Modifier
                                .size(64.dp)
                                .clip(CircleShape)
                                .background(Brush.linearGradient(listOf(art.primary.copy(alpha = 0.25f), art.glow.copy(alpha = 0.32f))))
                                .border(1.dp, p.glassBorder, CircleShape)
                                .clickable {
                                    if (displayProfile != null) editorProfile = displayProfile else creatingNew = true
                                },
                            contentAlignment = Alignment.Center
                        ) {
                            if (avatarFile != null) {
                                AsyncImage(model = avatarFile, contentDescription = "Profile photo", contentScale = ContentScale.Crop, modifier = Modifier.fillMaxSize())
                            } else {
                                Text(
                                    text = initialsOf(displayProfile?.displayName ?: "Listener"),
                                    color = p.ink,
                                    fontFamily = ARSerif,
                                    fontSize = 26.sp
                                )
                            }
                        }
                        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                            MonoEyebrow(text = "HI-RES STUDIO · LOCAL AURA", color = art.primary)
                            DualInkTitle(
                                text = displayProfile?.displayName ?: "Create Your Profile",
                                fontSize = 21.sp,
                                lineHeight = 25.sp,
                                isHeader = true,
                                seed = 4
                            )
                            if (!displayProfile?.username.isNullOrBlank()) {
                                Text("@${displayProfile?.username}", color = p.ink2, fontSize = 12.5.sp)
                            }
                        }
                        if (displayProfile != null) {
                            TextButton(onClick = { editorProfile = displayProfile }) {
                                Icon(Icons.Rounded.Edit, contentDescription = null, tint = p.ink, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Edit", color = p.ink, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                            }
                        }
                    }

                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        BadgePill(if (settings.equalizerEnabled || settings.bassBoostEnabled) "DSP ACTIVE" else "FLAT DSP")
                        BadgePill(p.mode.badge)
                        if (displayProfile?.location?.isNotBlank() == true) {
                            BadgePill(displayProfile.location.uppercase())
                        }
                    }

                    if (displayProfile == null) {
                        Text(
                            "Create a local Aura profile with custom avatar, bio, and privacy controls. Profiles live strictly on this device.",
                            color = p.ink2,
                            fontSize = 13.sp,
                            lineHeight = 19.sp
                        )
                        TextButton(onClick = { creatingNew = true }) {
                            Icon(Icons.Rounded.Add, contentDescription = null, tint = art.primary, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Create profile", color = art.primary, fontWeight = FontWeight.SemiBold)
                        }
                    } else if (displayProfile.bio.isNotBlank()) {
                        Text(displayProfile.bio, color = p.ink2, fontSize = 13.5.sp, lineHeight = 19.sp)
                    }
                }
            }
        }

        // 2x2 Listening Telemetry
        item(key = "aura_telemetry") {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                    StatTile("${likedTracks.size}", "Saved Tracks", Modifier.weight(1f))
                    StatTile("$minutes", "Minutes Played", Modifier.weight(1f))
                }
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                    StatTile("${playlists.size}", "Glass Vaults", Modifier.weight(1f))
                    StatTile("$downloadsCount", "Offline Tracks", Modifier.weight(1f))
                }
            }
        }

        // Audio DNA Affinity Bars
        item(key = "aura_dna") {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionHeader(eyebrow = "Sonic signature", title = "Audio DNA")
                ARGlassPanel(modifier = Modifier.fillMaxWidth(), cornerRadius = 22.dp) {
                    Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        audioDna.forEach { (label, frac) ->
                            Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
                                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                    Text(label, color = p.ink, fontSize = 13.sp, fontWeight = FontWeight.Medium)
                                    Text("${(frac * 100).toInt()}%", color = art.primary, fontFamily = ARMono, fontSize = 11.sp)
                                }
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(6.dp)
                                        .clip(RoundedCornerShape(999.dp))
                                        .background(p.line)
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth(frac)
                                            .fillMaxHeight()
                                            .clip(RoundedCornerShape(999.dp))
                                            .background(Brush.horizontalGradient(listOf(art.primary, art.secondary)))
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // Recently Played Quick Strip
        if (recentTracks.isNotEmpty() && displayProfile?.showRecentlyPlayed != false) {
            item(key = "aura_recent") {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    SectionHeader(eyebrow = "Session history", title = "Recently Played")
                    ARGlassPanel(modifier = Modifier.fillMaxWidth(), cornerRadius = 22.dp) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            recentTracks.take(4).forEach { track ->
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(14.dp))
                                        .clickable { onPlayTrack(track, recentTracks) }
                                        .padding(4.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    CoverArtBox(url = track.artworkUrl, title = track.title, size = 40.dp, cornerRadius = 10.dp)
                                    Column(modifier = Modifier.weight(1f)) {
                                        DualInkTitle(text = track.title, fontSize = 13.5.sp, lineHeight = 16.sp, seed = track.id.hashCode(), maxWords = 3)
                                        Text(track.artistLineDisplay, color = p.ink3, fontSize = 11.5.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        // Most Played Artists
        item(key = "aura_top_artists") {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionHeader(eyebrow = "Your listening at a glance", title = "Top Artists")
                ARGlassPanel(modifier = Modifier.fillMaxWidth(), cornerRadius = 22.dp) {
                    if (topArtists.isEmpty()) {
                        Text(
                            "Play and like a few songs to see your top artists here.",
                            color = p.ink3,
                            fontSize = 13.5.sp,
                            modifier = Modifier.padding(18.dp)
                        )
                    } else {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            topArtists.forEachIndexed { i, entry ->
                                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                    Text("%02d".format(i + 1), color = art.primary, fontFamily = ARMono, fontSize = 11.sp)
                                    Text(entry.key, color = p.ink, fontSize = 14.sp, fontWeight = FontWeight.SemiBold, modifier = Modifier.weight(1f))
                                    Text("${entry.value / 60} min", color = p.ink3, fontFamily = ARMono, fontSize = 11.sp)
                                }
                            }
                        }
                    }
                }
            }
        }

        // Studio & Performance Controls
        item(key = "aura_studio_controls") {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionHeader(eyebrow = "Engine & visuals", title = "Studio Controls")
                ARGlassPanel(modifier = Modifier.fillMaxWidth(), cornerRadius = 22.dp) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        ToggleRow("Liquid Glass Engine", settings.glassIntensity >= 0.45f) { enabled ->
                            onUpdateSettings(
                                settings.copy(
                                    glassIntensity = if (enabled) 0.68f else 0.30f,
                                    reflectionIntensity = if (enabled) 0.68f else 0.20f
                                )
                            )
                        }
                        ToggleRow("5-Band Equalizer DSP", settings.equalizerEnabled) {
                            onUpdateSettings(settings.copy(equalizerEnabled = it))
                        }
                        ToggleRow("Hardware Bass Boost", settings.bassBoostEnabled) {
                            onUpdateSettings(settings.copy(bassBoostEnabled = it))
                        }
                        ToggleRow("Live Beat Wave Visualizer", settings.visualizer) {
                            onUpdateSettings(settings.copy(visualizer = it))
                        }
                        ToggleRow("Reduce Motion (Battery Mode)", settings.reducedMotion) {
                            onUpdateSettings(settings.copy(reducedMotion = it))
                        }
                    }
                }
            }
        }

        // Local Backup & Restore (unlocked from ExportModels.kt!)
        item(key = "aura_backup") {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionHeader(eyebrow = "Device portability", title = "Local Backup")
                ARGlassPanel(modifier = Modifier.fillMaxWidth(), cornerRadius = 22.dp) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Text(
                            "Export your likes, Glass Vault folders, queue, and settings as a private JSON file — or restore anytime.",
                            color = p.ink2,
                            fontSize = 12.5.sp,
                            lineHeight = 18.sp
                        )
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            ActionGlassPill(
                                icon = Icons.Rounded.Upload,
                                label = "Export JSON",
                                onClick = { exportLauncher.launch("ar-music-backup.json") },
                                modifier = Modifier.weight(1f)
                            )
                            ActionGlassPill(
                                icon = Icons.Rounded.Download,
                                label = "Restore JSON",
                                onClick = { importLauncher.launch(arrayOf("application/json", "*/*")) },
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }
            }
        }

        // Profiles Switcher
        item(key = "aura_profiles") {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionHeader(eyebrow = "Profiles on this device", title = "Profiles")
                ARGlassPanel(modifier = Modifier.fillMaxWidth(), cornerRadius = 22.dp) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        if (profiles.isEmpty()) {
                            Text("No profiles yet. Create your profile.", color = p.ink3, fontSize = 13.sp)
                        }
                        profiles.forEach { item ->
                            val active = item.id == displayProfile?.id
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(16.dp))
                                    .background(if (active) p.accentSoft else p.glassBg.copy(alpha = 0.25f))
                                    .clickable { onSelectProfile(item.id) }
                                    .padding(horizontal = 12.dp, vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Box(
                                    modifier = Modifier.size(34.dp).clip(CircleShape).background(p.accentSoft),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(initialsOf(item.displayName), color = p.ink, fontFamily = ARSerif, fontSize = 15.sp)
                                }
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(item.displayName, color = p.ink, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
                                    Text("@${item.username}", color = p.ink3, fontSize = 12.sp)
                                }
                                if (active) {
                                    Text("ACTIVE", color = art.primary, fontFamily = ARMono, fontSize = 9.5.sp)
                                } else {
                                    TextButton(onClick = { onDeleteProfile(item.id) }) {
                                        Text("Delete", color = p.ink3, fontSize = 11.sp)
                                    }
                                }
                            }
                        }
                        TextButton(onClick = { creatingNew = true }) {
                            Icon(Icons.Rounded.Add, contentDescription = null, tint = art.primary, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("New profile", color = art.primary, fontWeight = FontWeight.SemiBold)
                        }
                    }
                }
            }
        }

        // About the Creator (Nishant Monograph)
        item(key = "aura_creator") {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionHeader(eyebrow = "The person behind AR MUSIC", title = "About Nishant")
                ARGlassPanel(
                    modifier = Modifier.fillMaxWidth().clickable { onOpenAboutCreator() },
                    cornerRadius = 22.dp
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            MonoEyebrow(text = "${EditorialCopy.CREATOR_NAME} · ${EditorialCopy.CREATOR_ROLE}", color = art.primary)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text("Open the Monograph Dossier — story, vision & appreciation.", color = p.ink2, fontSize = 13.sp)
                        }
                        Text("OPEN", color = p.ink, fontFamily = ARMono, fontSize = 10.sp, fontWeight = FontWeight.SemiBold)
                    }
                }
            }
        }

        // v4 Release Inspection Checklist Shortcut
        item(key = "aura_v4_check") {
            ARGlassPanel(
                modifier = Modifier.fillMaxWidth().clickable { onOpenV4Checklist() },
                cornerRadius = 22.dp
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        Icon(Icons.Rounded.Checklist, contentDescription = null, tint = art.primary, modifier = Modifier.size(20.dp))
                        Column {
                            Text("Inspect v4 Work Done", color = p.ink, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
                            Text("Re-open the launch checklist to test every upgrade", color = p.ink3, fontSize = 11.5.sp)
                        }
                    }
                    Text("VIEW", color = art.primary, fontFamily = ARMono, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
private fun ActionGlassPill(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val p = LocalARPalette.current
    Row(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .background(p.ink.copy(alpha = 0.08f))
            .border(0.75.dp, p.glassBorder, RoundedCornerShape(16.dp))
            .clickable(onClick = onClick)
            .padding(horizontal = 12.dp, vertical = 11.dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, contentDescription = null, tint = p.ink, modifier = Modifier.size(16.dp))
        Spacer(Modifier.width(6.dp))
        Text(label, color = p.ink, fontSize = 12.sp, fontWeight = FontWeight.SemiBold, maxLines = 1)
    }
}

@Composable
private fun BadgePill(text: String) {
    val p = LocalARPalette.current
    val art = LocalDynamicArtColors.current
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(999.dp))
            .background(art.primary.copy(alpha = 0.14f))
            .border(0.7.dp, p.glassBorder, RoundedCornerShape(999.dp))
            .padding(horizontal = 9.dp, vertical = 4.dp)
    ) {
        Text(text, color = p.ink, fontFamily = ARMono, fontSize = 8.5.sp, letterSpacing = 0.8.sp, fontWeight = FontWeight.SemiBold, maxLines = 1)
    }
}

@Composable
private fun ToggleRow(label: String, checked: Boolean, onChange: (Boolean) -> Unit) {
    val p = LocalARPalette.current
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(label, color = p.ink2, fontSize = 13.sp, modifier = Modifier.weight(1f))
        Switch(checked = checked, onCheckedChange = onChange)
    }
}

@Composable
private fun StatTile(value: String, label: String, modifier: Modifier = Modifier) {
    val p = LocalARPalette.current
    ARGlassPanel(modifier = modifier, cornerRadius = 20.dp) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(vertical = 14.dp, horizontal = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(value, color = p.ink, fontFamily = ARSerif, fontSize = 27.sp)
            Text(label, color = p.ink3, fontSize = 11.sp, textAlign = TextAlign.Center, maxLines = 1)
        }
    }
}

private fun initialsOf(name: String): String =
    name.split(" ").filter { it.isNotBlank() }.map { it.first().uppercaseChar() }.joinToString("").take(2).ifBlank { "AR" }
