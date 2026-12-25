package com.ar.music.app.ui.glass

import android.graphics.Bitmap
import android.graphics.drawable.BitmapDrawable
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.palette.graphics.Palette
import coil.imageLoader
import coil.request.ImageRequest
import coil.request.SuccessResult
import com.ar.music.app.data.Track
import com.ar.music.app.ui.theme.DynamicArtColors
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

@Composable
fun rememberDynamicArtColors(track: Track?): DynamicArtColors {
    val context = LocalContext.current
    val fallback = remember(track?.id, track?.paletteKey) {
        if (track == null) {
            DynamicArtColors()
        } else {
            val pal = track.palette
            DynamicArtColors(
                primary = ensureReadableLuminance(parseHexColor(pal.accent, Color(0xFFFF9569))),
                secondary = ensureReadableLuminance(parseHexColor(pal.glow, Color(0xFF7AD7F0))),
                glow = parseHexColor(pal.deep, Color(0xFF5A3E7A))
            )
        }
    }
    var target by remember(track?.id) { mutableStateOf(fallback) }

    LaunchedEffect(track?.id, track?.artworkUrl) {
        val url = track?.artworkUrl
        if (url.isNullOrBlank()) {
            target = fallback
            return@LaunchedEffect
        }
        val extracted = withContext(Dispatchers.IO) {
            runCatching {
                val request = ImageRequest.Builder(context)
                    .data(url)
                    .allowHardware(false)
                    .size(128)
                    .build()
                val result = context.imageLoader.execute(request) as? SuccessResult ?: return@runCatching null
                val bitmap: Bitmap = (result.drawable as? BitmapDrawable)?.bitmap ?: return@runCatching null
                val p = Palette.from(bitmap).maximumColorCount(12).generate()
                val vibrant = p.vibrantSwatch?.rgb ?: p.lightVibrantSwatch?.rgb ?: p.dominantSwatch?.rgb
                val light = p.lightVibrantSwatch?.rgb ?: p.mutedSwatch?.rgb ?: vibrant
                val dark = p.darkVibrantSwatch?.rgb ?: p.darkMutedSwatch?.rgb ?: vibrant
                if (vibrant != null && light != null && dark != null) {
                    DynamicArtColors(
                        primary = ensureReadableLuminance(Color(vibrant)),
                        secondary = ensureReadableLuminance(Color(light)),
                        glow = Color(dark)
                    )
                } else null
            }.getOrNull()
        }
        target = extracted ?: fallback
    }

    val pColor by animateColorAsState(target.primary, tween(520), label = "art_primary")
    val sColor by animateColorAsState(target.secondary, tween(520), label = "art_secondary")
    val gColor by animateColorAsState(target.glow, tween(520), label = "art_glow")
    return DynamicArtColors(primary = pColor, secondary = sColor, glow = gColor)
}

private fun ensureReadableLuminance(c: Color): Color {
    val luma = 0.299f * c.red + 0.587f * c.green + 0.114f * c.blue
    return if (luma < 0.38f) {
        Color(
            red = (c.red + 0.34f).coerceAtMost(1f),
            green = (c.green + 0.34f).coerceAtMost(1f),
            blue = (c.blue + 0.34f).coerceAtMost(1f),
            alpha = 1f
        )
    } else c
}

fun parseHexColor(hex: String, default: Color = Color(0xFFFF9569)): Color =
    runCatching { Color(android.graphics.Color.parseColor(hex)) }.getOrDefault(default)
