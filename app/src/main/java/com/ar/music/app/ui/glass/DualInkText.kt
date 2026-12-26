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
import com.ar.music.app.ui.theme.ARThemeMode
import com.ar.music.app.ui.theme.LocalARPalette
import kotlin.math.abs

/**
 * White-balance adaptive Dual-Ink typography matching the web prototype (228436.jpg):
 * - OBSIDIAN: pure white words paired with crisp alabaster cut-out pills holding black ink.
 * - TITANIUM: neutral smoked-titanium glass lets pure white and pure black ink sit side-by-side cleanly (plus subtle pill on headers).
 * - ALABASTER: deep black words paired with crisp obsidian cut-out pills holding white ink.
 * Never chops single words in half.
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
    val highlightIndex = if (words.size >= 2) h % words.size else -1
    val italicIndex = if (words.size >= 2) (highlightIndex + 1) % words.size else -1

    FlowRow(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(if (isHeader) 6.dp else 4.dp),
        verticalArrangement = Arrangement.spacedBy(if (isHeader) 4.dp else 2.dp)
    ) {
        words.forEachIndexed { idx, word ->
            val isAccentWord = idx == highlightIndex
            val isItalic = idx == italicIndex || (words.size == 1 && isHeader)

            if (isAccentWord && (p.mode != ARThemeMode.TITANIUM || isHeader)) {
                val pillBg = when (p.mode) {
                    ARThemeMode.OBSIDIAN -> Color(0xFFF6F5F2)
                    ARThemeMode.TITANIUM -> Color(0xFFF6F5F2).copy(alpha = 0.92f)
                    ARThemeMode.ALABASTER -> Color(0xFF0A0B0E)
                }
                val pillInk = when (p.mode) {
                    ARThemeMode.OBSIDIAN, ARThemeMode.TITANIUM -> Color(0xFF07080A)
                    ARThemeMode.ALABASTER -> Color(0xFFF6F5F2)
                }
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(if (isHeader) 7.dp else 5.dp))
                        .background(pillBg)
                        .padding(
                            horizontal = if (isHeader) 7.dp else 5.dp,
                            vertical = if (isHeader) 1.5.dp else 0.5.dp
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = word,
                        color = pillInk,
                        fontFamily = if (isItalic) ARSerif else ARSans,
                        fontStyle = if (isItalic) FontStyle.Italic else FontStyle.Normal,
                        fontSize = if (isItalic) (fontSize.value * 1.08f).sp else (fontSize.value * 0.96f).sp,
                        lineHeight = lineHeight,
                        fontWeight = if (isItalic) FontWeight.Normal else FontWeight.Bold,
                        maxLines = 1
                    )
                }
            } else {
                val wordColor = when {
                    p.mode == ARThemeMode.TITANIUM && isAccentWord -> Color(0xFF07080A)
                    else -> p.ink
                }
                Text(
                    text = word,
                    color = wordColor,
                    fontFamily = if (isItalic) ARSerif else ARSans,
                    fontStyle = if (isItalic) FontStyle.Italic else FontStyle.Normal,
                    fontSize = if (isItalic) (fontSize.value * 1.12f).sp else fontSize,
                    lineHeight = lineHeight,
                    fontWeight = when {
                        isItalic -> FontWeight.Normal
                        isHeader -> FontWeight.Bold
                        else -> FontWeight.SemiBold
                    },
                    maxLines = 1,
                    modifier = Modifier.padding(top = if (isHeader) 1.5.dp else 0.dp)
                )
            }
        }
    }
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
