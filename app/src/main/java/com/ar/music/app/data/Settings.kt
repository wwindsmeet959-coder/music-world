package com.ar.music.app.data

import kotlinx.serialization.Serializable

@Serializable
data class Settings(
    val theme: String = "dark", // "dark" (Obsidian), "titanium" (Titanium), "light" (Alabaster), "system"
    val quality: String = "auto",
    val glassIntensity: Float = 0.68f, // Liquid/simple mode switch; optical balance follows the active theme.
    val animationSpeed: Float = 1.0f,
    val physicsSensitivity: Float = 0.7f,
    val reducedMotion: Boolean = false,
    val artworkTransition: String = "liquid-morph",
    val lyricStyle: String = "folio",
    val holoLyricFont: String = "sans", // sans, serif or mono
    val visualizer: Boolean = true,
    val crossfade: Int = 0,
    val gapless: Boolean = true,
    val playbackSpeed: Float = 1.0f,
    val pitch: Float = 1.0f,
    val skipSilence: Boolean = false,
    val replayGain: Boolean = false,
    val equalizerEnabled: Boolean = false,
    val equalizer: List<Float> = EQ_FLAT,
    val bassBoostEnabled: Boolean = false,
    val bassBoostStrength: Float = 0.45f,
    val volume: Float = 1.0f,
    val muted: Boolean = false,
    val launchAnimation: Boolean = true,
    val launchSound: Boolean = true,
    val launchDuration: Float = 2.4f,
    val interfaceLanguage: String = "en",
    val preferredMusicLanguage: String = "hi",
    val onboardingCompleted: Boolean = false,
    val updateChannel: String = "stable",
    val v4ChecklistShownOnce: Boolean = false, // Legacy v4 first-run marker; used to migrate old installs.
    val lastSeenReleaseNotesVersionCode: Int = 0,
) {
    companion object {
        const val EQ_BANDS = 5

        val EQ_FLAT: List<Float> = listOf(0f, 0f, 0f, 0f, 0f)
        val EQ_WARM: List<Float> = listOf(0.35f, 0.15f, 0f, 0.1f, 0.25f)
        val EQ_BRIGHT: List<Float> = listOf(0.25f, 0.05f, 0f, 0.2f, 0.4f)
        val EQ_BASS: List<Float> = listOf(0.4f, 0.2f, -0.05f, 0.1f, 0.2f)
        val SPEEDS: List<Float> = listOf(0.75f, 1.0f, 1.25f, 1.5f, 2.0f)
    }
}
