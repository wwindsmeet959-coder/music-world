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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.Settings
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
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ar.music.app.data.ProfileDraft
import com.ar.music.app.data.Track
import com.ar.music.app.data.UserPlaylist
import com.ar.music.app.data.UserProfile
import com.ar.music.app.ui.EditorialCopy
import com.ar.music.app.ui.glass.ARGlassPanel
import com.ar.music.app.ui.glass.SectionHeader
import com.ar.music.app.ui.theme.ARMono
import com.ar.music.app.ui.theme.ARSerif
import com.ar.music.app.ui.theme.LocalARPalette
import kotlin.math.roundToInt

@Composable
fun ProfileScreen(
    profile: UserProfile?,
    profiles: List<UserProfile>,
    likedTracks: List<Track>,
    recentTracks: List<Track>,
    playlists: List<UserPlaylist>,
    onSelectProfile: (String) -> Unit,
    onSaveProfile: (ProfileDraft) -> Unit,
    onCreateProfile: (ProfileDraft) -> Unit,
    onDeleteProfile: (String) -> Unit,
    onOpenSettings: () -> Unit,
    onOpenAboutCreator: () -> Unit,
    modifier: Modifier = Modifier
) {
    val p = LocalARPalette.current
    var editorProfile by remember { mutableStateOf<UserProfile?>(null) }
    var creatingNew by remember { mutableStateOf(false) }

    if (editorProfile != null || creatingNew) {
        val editing = editorProfile
        var username by remember(editing, creatingNew) { mutableStateOf(editing?.username ?: "") }
        var displayName by remember(editing, creatingNew) { mutableStateOf(editing?.displayName ?: "") }
        var bio by remember(editing, creatingNew) { mutableStateOf(editing?.bio ?: "") }
        var location by remember(editing, creatingNew) { mutableStateOf(editing?.location ?: "") }
        var isPrivate by remember(editing, creatingNew) { mutableStateOf(editing?.isPrivate ?: true) }
        var showHistory by remember(editing, creatingNew) { mutableStateOf(editing?.showListeningHistory ?: true) }
        var showRecent by remember(editing, creatingNew) { mutableStateOf(editing?.showRecentlyPlayed ?: true) }
        var showPicture by remember(editing, creatingNew) { mutableStateOf(editing?.showProfilePicture ?: true) }

        AlertDialog(
            onDismissRequest = { editorProfile = null; creatingNew = false },
            containerColor = p.bgTop,
            title = {
                Text(
                    if (creatingNew) "Create profile" else "Edit profile",
                    fontFamily = ARSerif,
                    fontSize = 24.sp,
                    color = p.ink
                )
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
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
                        id = editing?.id ?: "",
                        username = username.trim(),
                        displayName = displayName.trim().ifBlank { "Listener" },
                        bio = bio.trim(),
                        location = location.trim(),
                        existingAvatarFile = editing?.avatarFile,
                        pendingAvatarFile = null,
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
                }) { Text("Save changes", color = p.accent, fontWeight = FontWeight.SemiBold) }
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

    LazyColumn(
        modifier = modifier.fillMaxSize().padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp),
        contentPadding = PaddingValues(top = 8.dp, bottom = 185.dp)
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Bottom
            ) {
                Column {
                    Text("PROFILE", color = p.ink3, fontFamily = ARMono, fontSize = 10.sp, letterSpacing = 1.4.sp, fontWeight = FontWeight.SemiBold)
                    Spacer(modifier = Modifier.height(3.dp))
                    Row {
                        Text("Your listening ", color = p.ink, fontFamily = ARSerif, fontSize = 34.sp)
                        Text("glass.", color = p.accent, fontFamily = ARSerif, fontStyle = FontStyle.Italic, fontSize = 34.sp)
                    }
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

        item {
            ARGlassPanel(modifier = Modifier.fillMaxWidth(), cornerRadius = 30.dp) {
                Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                        Box(
                            modifier = Modifier.size(64.dp).clip(CircleShape).background(p.accentSoft),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = initialsOf(displayProfile?.displayName ?: "Listener"),
                                color = p.accent,
                                fontFamily = ARSerif,
                                fontSize = 26.sp
                            )
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                "AR MUSIC LISTENER · LOCAL PROFILE",
                                color = p.accent,
                                fontFamily = ARMono,
                                fontSize = 9.5.sp,
                                letterSpacing = 1.2.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                            Text(
                                displayProfile?.displayName ?: "Create your profile",
                                color = p.ink,
                                fontFamily = ARSerif,
                                fontSize = 27.sp,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            if (!displayProfile?.username.isNullOrBlank()) {
                                Text("@${displayProfile?.username}", color = p.ink2, fontSize = 13.sp)
                            }
                        }
                        if (displayProfile != null) {
                            TextButton(onClick = { editorProfile = displayProfile }) {
                                Icon(Icons.Rounded.Edit, contentDescription = null, tint = p.accent, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Edit", color = p.accent, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                            }
                        }
                    }
                    if (displayProfile == null) {
                        Text(
                            "Create a local profile to personalise how AR MUSIC greets you. Profiles live only on this device.",
                            color = p.ink2,
                            fontSize = 13.sp,
                            lineHeight = 19.sp
                        )
                        TextButton(onClick = { creatingNew = true }) {
                            Icon(Icons.Rounded.Add, contentDescription = null, tint = p.accent, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Create profile", color = p.accent, fontWeight = FontWeight.SemiBold)
                        }
                    } else {
                        if (displayProfile.bio.isNotBlank()) {
                            Text(displayProfile.bio, color = p.ink2, fontSize = 13.5.sp, lineHeight = 19.sp)
                        }
                        if (displayProfile.location.isNotBlank()) {
                            Text(displayProfile.location, color = p.ink3, fontFamily = ARMono, fontSize = 10.sp, letterSpacing = 0.8.sp)
                        }
                        if (displayProfile.favoriteArtists.isNotEmpty()) {
                            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                displayProfile.favoriteArtists.take(4).forEach { artist ->
                                    Box(
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(999.dp))
                                            .background(p.accentSoft)
                                            .padding(horizontal = 10.dp, vertical = 5.dp)
                                    ) {
                                        Text(artist, color = p.accent, fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        item {
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                StatTile("${likedTracks.size}", "Liked songs", Modifier.weight(1f))
                StatTile("${playlists.size}", "Total playlists", Modifier.weight(1f))
                StatTile("$minutes", "Minutes", Modifier.weight(1f))
            }
        }

        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionHeader(eyebrow = "Your listening at a glance", title = "Most played artists")
                ARGlassPanel(modifier = Modifier.fillMaxWidth(), cornerRadius = 24.dp) {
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
                                    Text("%02d".format(i + 1), color = p.accent, fontFamily = ARMono, fontSize = 11.sp)
                                    Text(entry.key, color = p.ink, fontSize = 14.sp, fontWeight = FontWeight.SemiBold, modifier = Modifier.weight(1f))
                                    Text("${entry.value / 60} min", color = p.ink3, fontFamily = ARMono, fontSize = 11.sp)
                                }
                            }
                        }
                    }
                }
            }
        }

        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionHeader(eyebrow = "Profiles on this device", title = "Profiles")
                ARGlassPanel(modifier = Modifier.fillMaxWidth(), cornerRadius = 24.dp) {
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
                                    Text(initialsOf(item.displayName), color = p.accent, fontFamily = ARSerif, fontSize = 15.sp)
                                }
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(item.displayName, color = if (active) p.accent else p.ink, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
                                    Text("@${item.username}", color = p.ink3, fontSize = 12.sp)
                                }
                                if (active) {
                                    Text("Active", color = p.accent, fontFamily = ARMono, fontSize = 10.sp)
                                } else {
                                    TextButton(onClick = { onDeleteProfile(item.id) }) {
                                        Text("Delete", color = p.ink3, fontSize = 11.sp)
                                    }
                                }
                            }
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            TextButton(onClick = { creatingNew = true }) {
                                Icon(Icons.Rounded.Add, contentDescription = null, tint = p.accent, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("New profile", color = p.accent, fontWeight = FontWeight.SemiBold)
                            }
                        }
                    }
                }
            }
        }

        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionHeader(eyebrow = "The person behind AR MUSIC", title = "About the Creator")
                ARGlassPanel(
                    modifier = Modifier.fillMaxWidth().clickable { onOpenAboutCreator() },
                    cornerRadius = 24.dp
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(18.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("${EditorialCopy.CREATOR_NAME} · ${EditorialCopy.CREATOR_ROLE}", color = p.accent, fontFamily = ARMono, fontSize = 10.sp, letterSpacing = 1.sp, fontWeight = FontWeight.SemiBold)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text("The story, vision and message from the founder of AR MUSIC.", color = p.ink2, fontSize = 13.sp)
                        }
                        Text("Open", color = p.accent, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                    }
                }
            }
        }

        item {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                SectionHeader(eyebrow = "Your data", title = "Your library")
                ARGlassPanel(modifier = Modifier.fillMaxWidth(), cornerRadius = 24.dp) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        InfoRow("Version", EditorialCopy.VERSION_LABEL)
                        InfoRow("Privacy", if (displayProfile?.isPrivate != false) "Private local presentation is on" else "Local profile")
                        InfoRow("Storage", "Library storage — this device only")
                    }
                }
            }
        }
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
            modifier = Modifier.fillMaxWidth().padding(vertical = 14.dp, horizontal = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(value, color = p.ink, fontFamily = ARSerif, fontSize = 26.sp)
            Text(label, color = p.ink3, fontSize = 10.5.sp, textAlign = TextAlign.Center, maxLines = 2)
        }
    }
}

@Composable
private fun InfoRow(label: String, value: String) {
    val p = LocalARPalette.current
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(label, color = p.ink3, fontSize = 12.5.sp)
        Text(value, color = p.ink2, fontSize = 12.5.sp, fontWeight = FontWeight.Medium)
    }
}

private fun initialsOf(name: String): String =
    name.split(" ").filter { it.isNotBlank() }.map { it.first().uppercaseChar() }.joinToString("").take(2).ifBlank { "AR" }
