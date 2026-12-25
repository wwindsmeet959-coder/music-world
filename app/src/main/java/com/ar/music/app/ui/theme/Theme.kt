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

@Immutable
data class ARPalette(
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
    val glassIntensity: Float = 0.62f,
    val refractionIntensity: Float = 0.6f,
    val reflectionIntensity: Float = 0.62f,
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

fun buildARPalette(
    dark: Boolean,
    glassIntensity: Float = 0.62f,
    frostIntensity: Float = 0.38f,
    refractionIntensity: Float = 0.6f,
    reflectionIntensity: Float = 0.62f,
    thicknessIntensity: Float = 0.58f,
    dynamicAccent: Color? = null
): ARPalette {
    val alpha = (0.34f + glassIntensity.coerceIn(0.2f, 1f) * 0.46f).coerceIn(0.34f, 0.86f)
    return if (dark) {
        val accent = dynamicAccent ?: Color(0xFFE0A8FF)
        ARPalette(
            isDark = true,
            sky = Color(0xFF000000),
            bgTop = Color(0xFF050507),
            bgBottom = Color(0xFF000000),
            ambientA = accent.copy(alpha = 0.18f),
            ambientB = Color(0xFF2B3E5E).copy(alpha = 0.22f),
            ink = Color(0xFFF6F5F2),
            ink2 = Color(0xFFB5B3AE),
            ink3 = Color(0xFF72716E),
            line = Color(0x1EFFFFFF),
            accent = accent,
            accentSoft = accent.copy(alpha = 0.16f),
            good = Color(0xFF7FD3A3),
            glassBg = Color(0xFF14151B).copy(alpha = alpha),
            glassBorder = Color(0x2EFFFFFF),
            glassSpecular = Color(0x56FFFFFF),
            frostIntensity = frostIntensity,
            glassIntensity = glassIntensity,
            refractionIntensity = refractionIntensity,
            reflectionIntensity = reflectionIntensity,
            thicknessIntensity = thicknessIntensity
        )
    } else {
        ARPalette(
            isDark = false,
            sky = Color(0xFFF4F2ED),
            bgTop = Color(0xFFF8F7F4),
            bgBottom = Color(0xFFECEBE6),
            ambientA = Color(0x99F6C4A8),
            ambientB = Color(0x88C4D6E8),
            ink = Color(0xFF171613),
            ink2 = Color(0xFF504C45),
            ink3 = Color(0xFF858076),
            line = Color(0x19171613),
            accent = Color(0xFFC7532C),
            accentSoft = Color(0x1FC7532C),
            good = Color(0xFF2F7A54),
            glassBg = Color.White.copy(alpha = alpha),
            glassBorder = Color(0xD8FFFFFF),
            glassSpecular = Color.White.copy(alpha = 0.85f),
            frostIntensity = frostIntensity,
            glassIntensity = glassIntensity,
            refractionIntensity = refractionIntensity,
            reflectionIntensity = reflectionIntensity,
            thicknessIntensity = thicknessIntensity
        )
    }
}

val LocalARPalette = staticCompositionLocalOf { buildARPalette(true) }
val LocalDynamicArtColors = staticCompositionLocalOf { DynamicArtColors() }

@Composable
fun ARMusicTheme(
    darkTheme: Boolean = true,
    glassIntensity: Float = 0.62f,
    frostIntensity: Float = 0.38f,
    refractionIntensity: Float = 0.6f,
    reflectionIntensity: Float = 0.62f,
    thicknessIntensity: Float = 0.58f,
    dynamicArt: DynamicArtColors = DynamicArtColors(),
    content: @Composable () -> Unit
) {
    val p = buildARPalette(
        dark = darkTheme,
        glassIntensity = glassIntensity,
        frostIntensity = frostIntensity,
        refractionIntensity = refractionIntensity,
        reflectionIntensity = reflectionIntensity,
        thicknessIntensity = thicknessIntensity,
        dynamicAccent = if (darkTheme) dynamicArt.primary else null
    )
    val scheme = if (darkTheme) {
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
