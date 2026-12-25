package com.ar.music.app.ui.screens

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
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
import com.ar.music.app.ui.theme.LocalDynamicArtColors

private val SETTINGS_EQ_LABELS = listOf("60Hz", "240Hz", "1kHz", "3.5kHz", "9kHz")

@Composable
fun SettingsScreen(
    settings: Settings,
    onUpdate: (Settings) -> Unit,
    onResetAll: () -> Unit,
    onClose: () -> Unit,
    modifier: Modifier = Modifier
) {
    val p = LocalARPalette.current
    val art = LocalDynamicArtColors.current
    val eqBands = if (settings.equalizer.size == Settings.EQ_BANDS) settings.equalizer else Settings.EQ_FLAT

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
                        Text("App update channel", color = p.ink, fontSize = 13.5.sp, fontWeight = FontWeight.SemiBold)
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            listOf("stable" to "Stable", "beta" to "Beta", "dev" to "Developer").forEach { (code, label) ->
                                GlassChip(label, settings.updateChannel == code, { onUpdate(settings.copy(updateChannel = code)) })
                            }
                        }
                    }
                }
            }
        }

        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionHeader(eyebrow = "Appearance", title = "Theme")
                ARGlassPanel(modifier = Modifier.fillMaxWidth(), cornerRadius = 26.dp) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text("Dark is pure obsidian Liquid Glass; Light is frosted alabaster studio.", color = p.ink2, fontSize = 13.sp)
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            listOf("dark" to "Obsidian", "light" to "Light", "system" to "System").forEach { (key, label) ->
                                GlassChip(label, settings.theme == key, { onUpdate(settings.copy(theme = key)) })
                            }
                        }
                    }
                }
            }
        }

        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionHeader(eyebrow = "Liquid Glass", title = "Optical Engine")
                ARGlassPanel(modifier = Modifier.fillMaxWidth(), cornerRadius = 26.dp) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        SettingSlider("Glass intensity", settings.glassIntensity, 0.2f, 1f, { onUpdate(settings.copy(glassIntensity = it)) }, "Master strength of the optical layer across every surface.")
                        SettingSlider("Frosting", settings.frostIntensity, 0f, 1f, { onUpdate(settings.copy(frostIntensity = it)) }, "Diffusion of the backdrop sampled through each pane.")
                        SettingSlider("Refraction", settings.refractionIntensity, 0f, 1f, { onUpdate(settings.copy(refractionIntensity = it)) }, "How strongly glass responds to interaction.")
                        SettingSlider("Reflection", settings.reflectionIntensity, 0f, 1f, { onUpdate(settings.copy(reflectionIntensity = it)) }, "Specular highlights, rim light and moving sheen.")
                        SettingSlider("Thickness", settings.thicknessIntensity, 0f, 1f, { onUpdate(settings.copy(thicknessIntensity = it)) }, "Edge depth and weight of each glass pane.")
                    }
                }
            }
        }

        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionHeader(eyebrow = "Animation", title = "Interface")
                ARGlassPanel(modifier = Modifier.fillMaxWidth(), cornerRadius = 26.dp) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        SettingSlider("Animation speed", settings.animationSpeed, 0.5f, 2f, { onUpdate(settings.copy(animationSpeed = it)) }, "Tempo of springs, transitions and vinyl particles.")
                        SettingSlider("Physics sensitivity", settings.physicsSensitivity, 0.1f, 1f, { onUpdate(settings.copy(physicsSensitivity = it)) }, null)
                        ToggleLine("Reduce motion", settings.reducedMotion) { onUpdate(settings.copy(reducedMotion = it)) }
                        ToggleLine("Enable launch animation", settings.launchAnimation) { onUpdate(settings.copy(launchAnimation = it)) }
                        ToggleLine("Enable launch sound", settings.launchSound) { onUpdate(settings.copy(launchSound = it)) }
                    }
                }
            }
        }

        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionHeader(eyebrow = "AR Playback", title = "Music Playback")
                ARGlassPanel(modifier = Modifier.fillMaxWidth(), cornerRadius = 26.dp) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text("Stream quality", color = p.ink, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
                        Row(modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            listOf("auto" to "Auto", "high" to "High quality", "medium" to "Balanced", "low" to "Battery saver").forEach { (key, label) ->
                                GlassChip(label, settings.quality == key, { onUpdate(settings.copy(quality = key)) })
                            }
                        }
                        Text("Playback speed", color = p.ink, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Settings.SPEEDS.forEach { speed ->
                                GlassChip("${speed}x", settings.playbackSpeed == speed, { onUpdate(settings.copy(playbackSpeed = speed)) })
                            }
                        }
                        SettingSlider("Volume", settings.volume, 0f, 1f, { onUpdate(settings.copy(volume = it)) }, "Master output level of the audio engine.")
                        ToggleLine("Gapless playback", settings.gapless) { onUpdate(settings.copy(gapless = it)) }
                        ToggleLine("Live wave visualizer", settings.visualizer) { onUpdate(settings.copy(visualizer = it)) }
                        ToggleLine("Mute", settings.muted) { onUpdate(settings.copy(muted = it)) }
                    }
                }
            }
        }

        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionHeader(eyebrow = "Audio effects", title = "5-Band Equalizer")
                ARGlassPanel(modifier = Modifier.fillMaxWidth(), cornerRadius = 26.dp) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        ToggleLine("Enable equalizer", settings.equalizerEnabled) { onUpdate(settings.copy(equalizerEnabled = it)) }
                        Row(modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            val presets = listOf(
                                "Flat" to Settings.EQ_FLAT,
                                "Warm" to Settings.EQ_WARM,
                                "Bright" to Settings.EQ_BRIGHT,
                                "Bass boost" to Settings.EQ_BASS
                            )
                            presets.forEach { (label, bands) ->
                                GlassChip(label, settings.equalizer == bands && settings.equalizerEnabled, {
                                    onUpdate(settings.copy(equalizerEnabled = true, equalizer = bands))
                                })
                            }
                        }
                        eqBands.forEachIndexed { idx, gain ->
                            val db = (gain * 12f).toInt()
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text(SETTINGS_EQ_LABELS.getOrElse(idx) { "B$idx" }, color = p.ink2, fontFamily = ARMono, fontSize = 10.5.sp, modifier = Modifier.width(44.dp))
                                Slider(
                                    value = gain.coerceIn(-1f, 1f),
                                    onValueChange = { next ->
                                        val updated = eqBands.toMutableList()
                                        updated[idx] = next.coerceIn(-1f, 1f)
                                        onUpdate(settings.copy(equalizerEnabled = true, equalizer = updated))
                                    },
                                    valueRange = -1f..1f,
                                    modifier = Modifier.weight(1f),
                                    colors = SliderDefaults.colors(thumbColor = art.primary, activeTrackColor = art.primary, inactiveTrackColor = p.line)
                                )
                                Text("${if (db >= 0) "+" else ""}${db}dB", color = art.primary, fontFamily = ARMono, fontSize = 10.5.sp, textAlign = TextAlign.End, modifier = Modifier.width(38.dp))
                            }
                        }
                    }
                }
            }
        }

        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionHeader(eyebrow = "How should the words move?", title = "Lyric styles")
                ARGlassPanel(modifier = Modifier.fillMaxWidth(), cornerRadius = 26.dp) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(listOf("constellations" to "Constellations", "karaoke" to "Karaoke", "apple" to "Apple", "holo" to "Holo", "classic" to "Classic", "minimal" to "Minimal", "verse" to "Verse", "line" to "Line")) { (key, label) ->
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
                    Text("Reset all", color = art.primary, fontWeight = FontWeight.SemiBold)
                }
                Text("Restores default obsidian glass settings", color = p.ink3, fontSize = 11.sp)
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
    val art = LocalDynamicArtColors.current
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
                thumbColor = art.primary,
                activeTrackColor = art.primary,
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
