package com.ar.music.app.ui.screens

import android.content.Intent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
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
import androidx.compose.material3.HorizontalDivider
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
import com.ar.music.app.data.normalizeLyricStyle
import com.ar.music.app.ui.glass.ARGlassPanel
import com.ar.music.app.ui.glass.DualInkTitle
import com.ar.music.app.ui.glass.GlassChip
import com.ar.music.app.ui.glass.MonoEyebrow
import com.ar.music.app.ui.glass.SectionHeader
import com.ar.music.app.ui.glass.StudioIconPill
import com.ar.music.app.ui.theme.ARMono
import com.ar.music.app.ui.theme.LocalARPalette
import com.ar.music.app.ui.theme.LocalDynamicArtColors

private val SETTINGS_EQ_LABELS = listOf("60Hz", "240Hz", "1kHz", "3.5kHz", "9kHz")

@Composable
fun SettingsScreen(
    settings: Settings,
    visualizerGranted: Boolean,
    onRequestVisualizerPermission: () -> Unit,
    onOpenV4Checklist: () -> Unit,
    onUpdate: (Settings) -> Unit,
    onResetAll: () -> Unit,
    onClose: () -> Unit,
    accountSignedIn: Boolean = false,
    onAccountResult: () -> Unit = {},
    onSignOut: () -> Unit = {},
    onSyncLiked: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val signInLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.StartActivityForResult(),
    ) { onAccountResult() }
    val signInContext = androidx.compose.ui.platform.LocalContext.current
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
                Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                    MonoEyebrow(text = "PREFERENCES")
                    DualInkTitle(text = "Studio Settings", fontSize = 26.sp, lineHeight = 30.sp, isHeader = true, seed = 8)
                }
                StudioIconPill(onClick = onClose) {
                    Icon(Icons.Rounded.Close, contentDescription = "Close", tint = p.ink, modifier = Modifier.size(18.dp))
                }
            }
        }

        // White-Balance Themes
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionHeader(eyebrow = "White-Balance Appearance", title = "Glass Theme")
                ARGlassPanel(modifier = Modifier.fillMaxWidth(), cornerRadius = 24.dp) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text(
                            "Obsidian is pure black glass, Titanium is mid-tone neutral glass for pure white & black ink, Alabaster is light studio stone.",
                            color = p.ink2,
                            fontSize = 12.5.sp
                        )
                        Row(modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            listOf("dark" to "Obsidian", "titanium" to "Titanium", "light" to "Alabaster", "system" to "System").forEach { (key, label) ->
                                GlassChip(label, settings.theme == key, { onUpdate(settings.copy(theme = key)) })
                            }
                        }
                    }
                }
            }
        }

        // Language & Updates
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionHeader(eyebrow = "Your listening profile", title = "Language & Updates")
                ARGlassPanel(modifier = Modifier.fillMaxWidth(), cornerRadius = 24.dp) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text("App language preference", color = p.ink, fontSize = 13.5.sp, fontWeight = FontWeight.SemiBold)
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
                        Text("YouTube Music account", color = p.ink, fontSize = 13.5.sp, fontWeight = FontWeight.SemiBold)
                        if (accountSignedIn) {
                            Text(
                                "Signed in — likes sync both ways, and you can pull your account's liked songs in.",
                                color = p.ink3,
                                fontSize = 12.sp,
                            )
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                GlassChip("Sync liked songs", false, onSyncLiked)
                                GlassChip("Sign out", false, onSignOut)
                            }
                        } else {
                            Text(
                                "Sign in to sync your liked songs with your YouTube Music account.",
                                color = p.ink3,
                                fontSize = 12.sp,
                            )
                            GlassChip(
                                "Sign in",
                                false,
                                {
                                    signInLauncher.launch(
                                        Intent(signInContext, com.ar.music.app.ui.account.SignInActivity::class.java),
                                    )
                                },
                            )
                        }
                    }
                }
            }
        }

        // Optical Liquid Glass sliders
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionHeader(eyebrow = "Liquid Glass", title = "Optical Engine")
                ARGlassPanel(modifier = Modifier.fillMaxWidth(), cornerRadius = 24.dp) {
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

        // Playback & Crossfade
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionHeader(eyebrow = "AR Playback", title = "Music Playback")
                ARGlassPanel(modifier = Modifier.fillMaxWidth(), cornerRadius = 24.dp) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text("Stream quality", color = p.ink, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
                        Row(modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            listOf("auto" to "Auto", "high" to "High quality", "medium" to "Balanced", "low" to "Battery saver").forEach { (key, label) ->
                                GlassChip(label, settings.quality == key, { onUpdate(settings.copy(quality = key)) })
                            }
                        }
                        Text("Crossfade transition", color = p.ink, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            listOf(0 to "Off", 3 to "3s", 6 to "6s", 9 to "9s").forEach { (sec, label) ->
                                GlassChip(label, settings.crossfade == sec, { onUpdate(settings.copy(crossfade = sec)) })
                            }
                        }
                        Text("Playback speed", color = p.ink, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Settings.SPEEDS.forEach { speed ->
                                GlassChip("${speed}x", settings.playbackSpeed == speed, { onUpdate(settings.copy(playbackSpeed = speed)) })
                            }
                        }
                        Text("Pitch (independent of speed)", color = p.ink, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            listOf(0.85f to "0.85x", 1.0f to "1.0x", 1.15f to "1.15x", 1.3f to "1.3x").forEach { (value, label) ->
                                GlassChip(label, settings.pitch == value, { onUpdate(settings.copy(pitch = value)) })
                            }
                        }
                        ToggleLine("Gapless playback", settings.gapless) { onUpdate(settings.copy(gapless = it)) }
                        ToggleLine("Skip silences between songs", settings.skipSilence) { onUpdate(settings.copy(skipSilence = it)) }
                        ToggleLine("ReplayGain leveling", settings.replayGain) { onUpdate(settings.copy(replayGain = it)) }
                        ToggleLine("Live beat wave visualizer", settings.visualizer) { onUpdate(settings.copy(visualizer = it)) }
                        if (!visualizerGranted) {
                            GlassChip(text = "Grant Beat Wave Permission", selected = false, onClick = onRequestVisualizerPermission)
                        }
                    }
                }
            }
        }

        // 5-Band Equalizer & Hardware Bass Boost
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionHeader(eyebrow = "Audio effects", title = "EQ & Bass Boost")
                ARGlassPanel(modifier = Modifier.fillMaxWidth(), cornerRadius = 24.dp) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        ToggleLine("Enable 5-band equalizer", settings.equalizerEnabled) { onUpdate(settings.copy(equalizerEnabled = it)) }
                        Row(modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            listOf(
                                "Flat" to Settings.EQ_FLAT,
                                "Warm" to Settings.EQ_WARM,
                                "Bright" to Settings.EQ_BRIGHT,
                                "Bass boost" to Settings.EQ_BASS
                            ).forEach { (label, bands) ->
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
                        HorizontalDivider(color = p.line, thickness = 0.7.dp)
                        ToggleLine("Hardware Bass Boost", settings.bassBoostEnabled) { onUpdate(settings.copy(bassBoostEnabled = it)) }
                        SettingSlider("Bass strength", settings.bassBoostStrength, 0f, 1f, {
                            onUpdate(settings.copy(bassBoostEnabled = true, bassBoostStrength = it))
                        }, "Hardware Android BassBoost DSP depth.")
                    }
                }
            }
        }

        // Animation & Motion
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionHeader(eyebrow = "Animation", title = "Interface")
                ARGlassPanel(modifier = Modifier.fillMaxWidth(), cornerRadius = 24.dp) {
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

        // Editorial Lyrics Styles
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionHeader(eyebrow = "How should the words move?", title = "Lyric Styles")
                ARGlassPanel(modifier = Modifier.fillMaxWidth(), cornerRadius = 24.dp) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(listOf("folio" to "Folio", "monolith" to "Monolith", "meridian" to "Meridian", "booklet" to "Booklet")) { (key, label) ->
                                GlassChip(label, normalizeLyricStyle(settings.lyricStyle) == key, { onUpdate(settings.copy(lyricStyle = key)) })
                            }
                        }
                        Text("Lyrics via LRCLIB & AETHER · Matched by title, artist & duration", color = p.ink3, fontSize = 11.5.sp)
                    }
                }
            }
        }

        // v4 Checklist + Reset
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                TextButton(onClick = onOpenV4Checklist) {
                    Text("Inspect v4 Changes", color = p.ink, fontWeight = FontWeight.SemiBold)
                }
                TextButton(onClick = onResetAll) {
                    Text("Reset all", color = art.primary, fontWeight = FontWeight.SemiBold)
                }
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
