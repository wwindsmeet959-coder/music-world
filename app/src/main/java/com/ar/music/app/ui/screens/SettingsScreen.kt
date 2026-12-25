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
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ar.music.app.data.Settings
import com.ar.music.app.ui.glass.ARGlassPanel
import com.ar.music.app.ui.glass.GlassChip
import com.ar.music.app.ui.glass.SectionHeader
import com.ar.music.app.ui.glass.StudioIconPill
import com.ar.music.app.ui.theme.ARMono
import com.ar.music.app.ui.theme.ARSerif
import com.ar.music.app.ui.theme.LocalARPalette

@Composable
fun SettingsScreen(
    settings: Settings,
    onUpdate: (Settings) -> Unit,
    onResetAll: () -> Unit,
    onClose: () -> Unit,
    modifier: Modifier = Modifier
) {
    val p = LocalARPalette.current

    LazyColumn(
        modifier = modifier.fillMaxSize().padding(horizontal = 18.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp),
        contentPadding = PaddingValues(top = 14.dp, bottom = 48.dp)
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("PREFERENCES", color = p.ink3, fontFamily = ARMono, fontSize = 10.sp, letterSpacing = 1.4.sp)
                    Text("Settings", color = p.ink, fontFamily = ARSerif, fontSize = 34.sp)
                }
                StudioIconPill(onClick = onClose) {
                    Icon(Icons.Rounded.Close, contentDescription = "Close", tint = p.ink, modifier = Modifier.size(18.dp))
                }
            }
        }

        // Personalization and update channel
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionHeader(eyebrow = "Your listening profile", title = "Language & Updates")
                ARGlassPanel(modifier = Modifier.fillMaxWidth(), cornerRadius = 26.dp) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text("App language preference", color = p.ink, fontSize = 13.5.sp, fontWeight = FontWeight.SemiBold)
                        Text("Saved for your profile; full interface translations are still being built.", color = p.ink3, fontSize = 11.5.sp)
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            listOf("en" to "English", "hi" to "हिन्दी", "pa" to "ਪੰਜਾਬੀ").forEach { (code, label) ->
                                GlassChip(label, settings.interfaceLanguage == code, { onUpdate(settings.copy(interfaceLanguage = code)) })
                            }
                        }
                        Text("Preferred music language", color = p.ink, fontSize = 13.5.sp, fontWeight = FontWeight.SemiBold)
                        Row(modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(7.dp)) {
                            listOf("hi" to "Hindi", "pa" to "Punjabi", "en" to "English", "ta" to "Tamil", "te" to "Telugu", "bn" to "Bengali", "mr" to "Marathi", "ml" to "Malayalam", "gu" to "Gujarati", "ur" to "Urdu", "ja" to "Japanese", "ko" to "Korean", "all" to "All").forEach { (code, label) ->
                                GlassChip(label, settings.preferredMusicLanguage == code, { onUpdate(settings.copy(preferredMusicLanguage = code)) })
                            }
                        }
                        Text("Music language affects discovery and your default mix. Search remains open to other languages.", color = p.ink3, fontSize = 11.5.sp)
                        Text("App update channel", color = p.ink, fontSize = 13.5.sp, fontWeight = FontWeight.SemiBold)
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            listOf("stable" to "Stable", "beta" to "Beta", "dev" to "Developer").forEach { (code, label) ->
                                GlassChip(label, settings.updateChannel == code, { onUpdate(settings.copy(updateChannel = code)) })
                            }
                        }
                        Text("Channel preference is saved locally. Update delivery needs a release endpoint and signing setup.", color = p.ink3, fontSize = 11.5.sp)
                    }
                }
            }
        }

        // Appearance
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionHeader(eyebrow = "Appearance", title = "Theme")
                ARGlassPanel(modifier = Modifier.fillMaxWidth(), cornerRadius = 26.dp) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text("Light is the native white studio; dark is smoked graphite.", color = p.ink2, fontSize = 13.sp)
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            listOf("light" to "Light", "dark" to "Dark", "system" to "System").forEach { (key, label) ->
                                GlassChip(label, settings.theme == key, { onUpdate(settings.copy(theme = key)) })
                            }
                        }
                        Text("Changes apply instantly and are saved on this device.", color = p.ink3, fontSize = 11.5.sp)
                    }
                }
            }
        }

        // Liquid glass
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionHeader(eyebrow = "Liquid Glass", title = "Player Customization")
                ARGlassPanel(modifier = Modifier.fillMaxWidth(), cornerRadius = 26.dp) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text("Master strength of the optical layer across every surface.", color = p.ink2, fontSize = 12.5.sp)
                        SettingSlider("Glass intensity", settings.glassIntensity, 0.2f, 1f, { onUpdate(settings.copy(glassIntensity = it)) }, "Full glass styling with a moderate render cost.")
                        SettingSlider("Frosting", settings.frostIntensity, 0f, 1f, { onUpdate(settings.copy(frostIntensity = it)) }, "Diffusion of the backdrop sampled through each pane.")
                        SettingSlider("Refraction", settings.refractionIntensity, 0f, 1f, { onUpdate(settings.copy(refractionIntensity = it)) }, "How strongly glass stretches toward your touch.")
                        SettingSlider("Reflection", settings.reflectionIntensity, 0f, 1f, { onUpdate(settings.copy(reflectionIntensity = it)) }, "Specular highlights, rim light and moving sheen.")
                        SettingSlider("Thickness", settings.thicknessIntensity, 0f, 1f, { onUpdate(settings.copy(thicknessIntensity = it)) }, "Edge depth and weight of each glass pane.")
                    }
                }
            }
        }

        // Animation
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionHeader(eyebrow = "Animation", title = "Interface")
                ARGlassPanel(modifier = Modifier.fillMaxWidth(), cornerRadius = 26.dp) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        SettingSlider("Animation speed", settings.animationSpeed, 0.5f, 2f, { onUpdate(settings.copy(animationSpeed = it)) }, "Tempo of springs, transitions and artwork effects.")
                        SettingSlider("Physics sensitivity", settings.physicsSensitivity, 0.1f, 1f, { onUpdate(settings.copy(physicsSensitivity = it)) }, null)
                        ToggleLine("Reduce motion", settings.reducedMotion) { onUpdate(settings.copy(reducedMotion = it)) }
                        ToggleLine("Enable launch animation", settings.launchAnimation) { onUpdate(settings.copy(launchAnimation = it)) }
                        ToggleLine("Enable launch sound", settings.launchSound) { onUpdate(settings.copy(launchSound = it)) }
                    }
                }
            }
        }

        // Playback
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionHeader(eyebrow = "AR Playback", title = "Music Playback")
                ARGlassPanel(modifier = Modifier.fillMaxWidth(), cornerRadius = 26.dp) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text("Stream quality", color = p.ink, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            listOf("auto" to "Auto", "high" to "High quality", "medium" to "Balanced", "low" to "Battery saver").forEach { (key, label) ->
                                GlassChip(label, settings.quality == key, { onUpdate(settings.copy(quality = key)) })
                            }
                        }
                        Text("Playback speed", color = p.ink, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Settings.Companion.SPEEDS.forEach { speed ->
                                GlassChip("${speed}x", settings.playbackSpeed == speed, { onUpdate(settings.copy(playbackSpeed = speed)) })
                            }
                        }
                        SettingSlider("Volume", settings.volume, 0f, 1f, { onUpdate(settings.copy(volume = it)) }, "Master output level of the audio engine.")
                        ToggleLine("Gapless playback", settings.gapless) { onUpdate(settings.copy(gapless = it)) }
                        ToggleLine("Visualizer", settings.visualizer) { onUpdate(settings.copy(visualizer = it)) }
                        ToggleLine("Mute", settings.muted) { onUpdate(settings.copy(muted = it)) }
                    }
                }
            }
        }

        // Equalizer
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionHeader(eyebrow = "Audio effects", title = "Equalizer")
                ARGlassPanel(modifier = Modifier.fillMaxWidth(), cornerRadius = 26.dp) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        ToggleLine("Enable equalizer", settings.equalizerEnabled) { onUpdate(settings.copy(equalizerEnabled = it)) }
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            val presets = listOf(
                                "Flat" to Settings.Companion.EQ_FLAT,
                                "Warm" to Settings.Companion.EQ_WARM,
                                "Bright" to Settings.Companion.EQ_BRIGHT,
                                "Bass boost" to Settings.Companion.EQ_BASS
                            )
                            presets.forEach { (label, bands) ->
                                GlassChip(label, settings.equalizer == bands, { onUpdate(settings.copy(equalizer = bands)) })
                            }
                        }
                        Text("Equalizer preset applied", color = p.ink3, fontSize = 11.5.sp)
                    }
                }
            }
        }

        // Lyrics
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionHeader(eyebrow = "How should the words move?", title = "Lyric styles")
                ARGlassPanel(modifier = Modifier.fillMaxWidth(), cornerRadius = 26.dp) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(listOf("karaoke" to "Karaoke", "apple" to "Apple", "holo" to "Holo", "classic" to "Classic", "minimal" to "Minimal", "verse" to "Verse", "constellations" to "Constellations", "line" to "Line")) { (key, label) ->
                                GlassChip(label, settings.lyricStyle == key, { onUpdate(settings.copy(lyricStyle = key)) })
                            }
                        }
                        Text("Lyrics via LRCLIB · Matched by title, artist & duration", color = p.ink3, fontSize = 11.5.sp)
                    }
                }
            }
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                TextButton(onClick = onResetAll) {
                    Text("Reset all", color = p.accent, fontWeight = FontWeight.SemiBold)
                }
                Text("All settings restored to defaults", color = p.ink3, fontSize = 11.sp)
            }
        }
    }
}

@Composable
private fun SettingSlider(
    label: String,
    value: Float,
    min: Float,
    max: Float,
    onChange: (Float) -> Unit,
    hint: String?
) {
    val p = LocalARPalette.current
    Column {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(label, color = p.ink, fontSize = 13.5.sp, fontWeight = FontWeight.Medium)
            Text("%.2f".format(value), color = p.ink3, fontFamily = ARMono, fontSize = 11.sp)
        }
        Slider(
            value = value.coerceIn(min, max),
            onValueChange = { next -> onChange(next.coerceIn(min, max)) },
            valueRange = min..max,
            enabled = true,
            colors = SliderDefaults.colors(
                thumbColor = p.accent,
                activeTrackColor = p.accent,
                inactiveTrackColor = p.line
            )
        )
        if (hint != null) {
            Text(hint, color = p.ink3, fontSize = 11.5.sp)
        }
    }
}

@Composable
private fun ToggleLine(label: String, checked: Boolean, onChange: (Boolean) -> Unit) {
    val p = LocalARPalette.current
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(label, color = p.ink, fontSize = 13.5.sp, fontWeight = FontWeight.Medium)
        Switch(checked = checked, onCheckedChange = onChange)
    }
}
