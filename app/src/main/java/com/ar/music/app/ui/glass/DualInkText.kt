package com.ar.music.app.ui.glass

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ar.music.app.ui.theme.ARMono
import com.ar.music.app.ui.theme.ARSans
import com.ar.music.app.ui.theme.ARSerif
import com.ar.music.app.ui.theme.LocalARPalette
import kotlin.math.abs

/**
 * Exact native replica of the web version's Dual-Ink typography:
 * whole words paired with clean white/black contrast pills and
 * Space-style sans + Instrument Serif Italic alternation — zero mid-word cuts.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun DualInkTitle(
    text: String,
    fontSize: TextUnit = 16.sp,
    lineHeight: TextUnit = 20.sp,
    seed: Int = 0,
    maxWords: Int = 6,
    isHeader: Boolean = false,
    modifier: Modifier = Modifier
) {
    val p = LocalARPalette.current
    val words = remember(text) {
        text.trim().split(Regex("\\s+")).filter { it.isNotBlank() }.take(maxWords)
    }
    if (words.isEmpty()) return

    val h = remember(text, seed) {
        abs(text.hashCode() * 31 + seed * 17)
    }
    // Pick 1 word to wear the crisp contrast pill (like "Blinding" or "Lights" in the web screenshot)
    val pillIndex = if (words.size >= 2) h % words.size else 0
    val italicIndex = if (words.size >= 2) (pillIndex + 1) % words.size else -1

    FlowRow(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(if (isHeader) 6.dp else 4.dp),
        verticalArrangement = Arrangement.spacedBy(if (isHeader) 4.dp else 2.dp)
    ) {
        words.forEachIndexed { idx, word ->
            val isPill = idx == pillIndex && words.size >= 2
            val isItalic = idx == italicIndex || (words.size == 1 && isHeader)

            if (isPill) {
                val pillBg = if (p.isDark) Color(0xFFF6F5F2) else Color(0xFF0A0B0E)
                val pillInk = if (p.isDark) Color(0xFF07080A) else Color(0xFFF6F5F2)
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(if (isHeader) 8.dp else 5.dp))
                        .background(pillBg)
                        .padding(
                            horizontal = if (isHeader) 8.dp else 5.dp,
                            vertical = if (isHeader) 2.dp else 1.dp
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = word,
                        color = pillInk,
                        fontFamily = if (isItalic) ARSerif else ARSans,
                        fontStyle = if (isItalic) FontStyle.Italic else FontStyle.Normal,
                        fontSize = if (isItalic) (fontSize * 1.08f) else (fontSize * 0.96f),
                        lineHeight = lineHeight,
                        fontWeight = if (isItalic) FontWeight.Normal else FontWeight.Bold,
                        maxLines = 1
                    )
                }
            } else {
                Text(
                    text = word,
                    color = p.ink,
                    fontFamily = if (isItalic) ARSerif else ARSans,
                    fontStyle = if (isItalic) FontStyle.Italic else FontStyle.Normal,
                    fontSize = if (isItalic) (fontSize * 1.12f) else fontSize,
                    lineHeight = lineHeight,
                    fontWeight = when {
                        isItalic -> FontWeight.Normal
                        isHeader -> FontWeight.Bold
                        else -> FontWeight.SemiBold
                    },
                    maxLines = 1,
                    modifier = Modifier.padding(top = if (isHeader) 2.dp else 0.dp)
                )
            }
        }
    }
}

@Composable
fun DualInkSubtitle(
    text: String,
    fontSize: TextUnit = 12.sp,
    modifier: Modifier = Modifier
) {
    val p = LocalARPalette.current
    Text(
        text = text,
        color = p.ink2.copy(alpha = 0.85f),
        fontFamily = ARSans,
        fontSize = fontSize,
        maxLines = 1,
        modifier = modifier
    )
}

@Composable
fun MonoEyebrow(
    text: String,
    color: Color? = null,
    modifier: Modifier = Modifier
) {
    val p = LocalARPalette.current
    Text(
        text = text.uppercase(),
        color = color ?: p.ink3,
        fontFamily = ARMono,
        fontSize = 9.5.sp,
        letterSpacing = 1.4.sp,
        fontWeight = FontWeight.Medium,
        maxLines = 1,
        modifier = modifier
    )
}
