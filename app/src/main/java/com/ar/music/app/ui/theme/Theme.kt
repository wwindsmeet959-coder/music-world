package com.ar.music.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import com.ar.music.app.R

enum class ARThemeMode(val key: String, val badge: String) {
    OBSIDIAN("dark", "OBSIDIAN"),
    TITANIUM("titanium", "TITANIUM"),
    ALABASTER("light", "ALABASTER")
}

@Immutable
data class ARPalette(
    val mode: ARThemeMode,
    val isDark: Boolean,
    val sky: Color,
    val bgTop: Color,
    val bgBottom: Color,
    val ambientA: Color,
    val ambientB: Color,
    val ink: Color,
    val ink2: Color,
    val ink3: Color,
    val line: Color,
    val accent: Color,
    val accentSoft: Color,
    val good: Color,
    val glassBg: Color,
    val glassBorder: Color,
    val glassSpecular: Color,
    val frostIntensity: Float = 0.38f,
    val glassIntensity: Float = 0.68f,
    val refractionIntensity: Float = 0.62f,
    val reflectionIntensity: Float = 0.68f,
    val thicknessIntensity: Float = 0.58f
)

@Immutable
data class DynamicArtColors(
    val primary: Color = Color(0xFFE0A8FF),
    val secondary: Color = Color(0xFF66D9FF),
    val glow: Color = Color(0xFFFF9569)
)

val ARSerif = FontFamily(
    Font(R.font.instrument_serif_regular, FontWeight.Normal),
    Font(R.font.instrument_serif_regular, FontWeight.Medium),
    Font(R.font.instrument_serif_regular, FontWeight.SemiBold),
    Font(R.font.instrument_serif_regular, FontWeight.Bold),
    Font(R.font.instrument_serif_italic, FontWeight.Normal, FontStyle.Italic)
)

val ARSans = FontFamily(
    Font(R.font.inter, FontWeight.Normal),
    Font(R.font.inter, FontWeight.Medium),
    Font(R.font.inter, FontWeight.SemiBold),
    Font(R.font.inter, FontWeight.Bold)
)

val ARMono = FontFamily(
    Font(R.font.jetbrains_mono, FontWeight.Normal),
    Font(R.font.jetbrains_mono, FontWeight.Medium),
    Font(R.font.jetbrains_mono, FontWeight.SemiBold)
)

private data class GlassOptics(
    val intensity: Float,
    val frost: Float,
    val refraction: Float,
    val reflection: Float,
    val thickness: Float,
)

/** Optical balance follows the active appearance, with the existing simple-glass switch as a floor. */
private fun glassOptics(mode: ARThemeMode, liquidEnabled: Boolean): GlassOptics {
    if (!liquidEnabled) return GlassOptics(0.30f, 0.28f, 0.30f, 0.20f, 0.32f)
    return when (mode) {
        ARThemeMode.OBSIDIAN -> GlassOptics(0.68f, 0.38f, 0.62f, 0.68f, 0.58f)
        ARThemeMode.TITANIUM -> GlassOptics(0.68f, 0.48f, 0.54f, 0.58f, 0.64f)
        ARThemeMode.ALABASTER -> GlassOptics(0.62f, 0.56f, 0.42f, 0.46f, 0.44f)
    }
}

fun buildARPalette(
    mode: ARThemeMode,
    liquidEnabled: Boolean = true,
    dynamicAccent: Color? = null
): ARPalette {
    val optics = glassOptics(mode, liquidEnabled)
    val alpha = (0.34f + optics.intensity.coerceIn(0.2f, 1f) * 0.46f).coerceIn(0.34f, 0.86f)
    return when (mode) {
        ARThemeMode.OBSIDIAN -> {
            val accent = dynamicAccent ?: Color(0xFFE0A8FF)
            ARPalette(
                mode = mode,
                isDark = true,
                sky = Color(0xFF000000),
                bgTop = Color(0xFF050507),
                bgBottom = Color(0xFF000000),
                ambientA = accent.copy(alpha = 0.18f),
                ambientB = Color(0xFF2B3E5E).copy(alpha = 0.22f),
                ink = Color(0xFFF6F5F2),
                ink2 = Color(0xFFB5B3AE),
                ink3 = Color(0xFF7A7976),
                line = Color(0x1EFFFFFF),
                accent = accent,
                accentSoft = accent.copy(alpha = 0.16f),
                good = Color(0xFF7FD3A3),
                glassBg = Color(0xFF14151B).copy(alpha = alpha),
                glassBorder = Color(0x2EFFFFFF),
                glassSpecular = Color(0x56FFFFFF),
                frostIntensity = optics.frost,
                glassIntensity = optics.intensity,
                refractionIntensity = optics.refraction,
                reflectionIntensity = optics.reflection,
                thicknessIntensity = optics.thickness
            )
        }

        ARThemeMode.TITANIUM -> {
            // Calibrated mid-tone smoked titanium so BOTH pure white and pure black ink remain effortlessly readable
            val accent = dynamicAccent ?: Color(0xFFF2ECE2)
            ARPalette(
                mode = mode,
                isDark = true,
                sky = Color(0xFF23252C),
                bgTop = Color(0xFF2D3038),
                bgBottom = Color(0xFF1B1D23),
                ambientA = accent.copy(alpha = 0.16f),
                ambientB = Color(0xFF6B7894).copy(alpha = 0.22f),
                ink = Color(0xFFFAF9F6),
                ink2 = Color(0xFFD2D0CA),
                ink3 = Color(0xFF9C9B96),
                line = Color(0x26FFFFFF),
                accent = accent,
                accentSoft = accent.copy(alpha = 0.18f),
                good = Color(0xFF8BE0AE),
                glassBg = Color(0xFF474A54).copy(alpha = (alpha * 0.86f).coerceIn(0.40f, 0.80f)),
                glassBorder = Color(0x42FFFFFF),
                glassSpecular = Color(0x78FFFFFF),
                frostIntensity = optics.frost,
                glassIntensity = optics.intensity,
                refractionIntensity = optics.refraction,
                reflectionIntensity = optics.reflection,
                thicknessIntensity = optics.thickness
            )
        }

        ARThemeMode.ALABASTER -> {
            ARPalette(
                mode = mode,
                isDark = false,
                sky = Color(0xFFF2EFEA),
                bgTop = Color(0xFFF7F5F0),
                bgBottom = Color(0xFFE7E3DC),
                ambientA = Color(0x88E8C2AC),
                ambientB = Color(0x77BDD0E4),
                ink = Color(0xFF121210),
                ink2 = Color(0xFF4A4741),
                ink3 = Color(0xFF7A766D),
                line = Color(0x1C171613),
                accent = Color(0xFF141519),
                accentSoft = Color(0x16141519),
                good = Color(0xFF26704A),
                glassBg = Color.White.copy(alpha = (alpha + 0.10f).coerceAtMost(0.90f)),
                glassBorder = Color(0xDDFFFFFF),
                glassSpecular = Color.White.copy(alpha = 0.92f),
                frostIntensity = optics.frost,
                glassIntensity = optics.intensity,
                refractionIntensity = optics.refraction,
                reflectionIntensity = optics.reflection,
                thicknessIntensity = optics.thickness
            )
        }
    }
}

val LocalARPalette = staticCompositionLocalOf { buildARPalette(ARThemeMode.OBSIDIAN) }
val LocalDynamicArtColors = staticCompositionLocalOf { DynamicArtColors() }

@Composable
fun ARMusicTheme(
    themeMode: ARThemeMode = ARThemeMode.OBSIDIAN,
    liquidGlassEnabled: Boolean = true,
    dynamicArt: DynamicArtColors = DynamicArtColors(),
    content: @Composable () -> Unit
) {
    val p = buildARPalette(
        mode = themeMode,
        liquidEnabled = liquidGlassEnabled,
        dynamicAccent = if (themeMode != ARThemeMode.ALABASTER) dynamicArt.primary else null
    )
    val scheme = if (p.isDark) {
        darkColorScheme(
            primary = p.accent,
            background = p.sky,
            surface = p.glassBg,
            onPrimary = Color.Black,
            onBackground = p.ink,
            onSurface = p.ink
        )
    } else {
        lightColorScheme(
            primary = p.accent,
            background = p.sky,
            surface = p.glassBg,
            onPrimary = Color.White,
            onBackground = p.ink,
            onSurface = p.ink
        )
    }
    CompositionLocalProvider(
        LocalARPalette provides p,
        LocalDynamicArtColors provides dynamicArt
    ) {
        MaterialTheme(colorScheme = scheme, content = content)
    }
}
