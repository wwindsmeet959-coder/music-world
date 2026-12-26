package com.ar.music.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ar.music.app.ui.EditorialCopy
import com.ar.music.app.ui.glass.ARGlassPanel
import com.ar.music.app.ui.glass.DualInkTitle
import com.ar.music.app.ui.glass.MonoEyebrow
import com.ar.music.app.ui.glass.StudioIconPill
import com.ar.music.app.ui.theme.ARMono
import com.ar.music.app.ui.theme.ARSerif
import com.ar.music.app.ui.theme.LocalARPalette
import com.ar.music.app.ui.theme.LocalDynamicArtColors

@Composable
fun AboutCreatorScreen(
    onClose: () -> Unit,
    modifier: Modifier = Modifier
) {
    val p = LocalARPalette.current
    val art = LocalDynamicArtColors.current
    val haptics = LocalHapticFeedback.current
    var appreciationCount by rememberSaveable { mutableIntStateOf(1) }

    LazyColumn(
        modifier = modifier.fillMaxSize().padding(horizontal = 18.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        contentPadding = PaddingValues(top = 14.dp, bottom = 52.dp)
    ) {
        // Editorial Masthead
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    MonoEyebrow(text = "MONOGRAPH // DOSSIER 01")
                    DualInkTitle(
                        text = "Founder Of AR Music",
                        fontSize = 26.sp,
                        lineHeight = 31.sp,
                        isHeader = true,
                        seed = 19
                    )
                }
                StudioIconPill(onClick = onClose) {
                    Icon(Icons.Rounded.Close, contentDescription = "Close Creator Dossier", tint = p.ink, modifier = Modifier.size(18.dp))
                }
            }
        }

        // Executive Hero Identity Card
        item {
            ARGlassPanel(modifier = Modifier.fillMaxWidth(), cornerRadius = 26.dp) {
                Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                        Box(
                            modifier = Modifier
                                .size(62.dp)
                                .clip(CircleShape)
                                .background(p.ink.copy(alpha = 0.10f))
                                .border(1.dp, p.glassBorder, CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "N",
                                color = p.ink,
                                fontFamily = ARSerif,
                                fontStyle = FontStyle.Italic,
                                fontSize = 30.sp
                            )
                        }
                        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                            MonoEyebrow(text = EditorialCopy.CREATOR_ROLE, color = art.primary)
                            DualInkTitle(
                                text = EditorialCopy.CREATOR_NAME,
                                fontSize = 26.sp,
                                lineHeight = 30.sp,
                                isHeader = true,
                                seed = 2
                            )
                            Text(
                                text = "Independent Builder · Liquid Glass Architecture",
                                color = p.ink2,
                                fontSize = 12.sp
                            )
                        }
                    }
                    HorizontalDivider(color = p.line, thickness = 0.6.dp)
                    Text(
                        text = "AR MUSIC is a private, local-first listening sanctuary built around one principle: great sound deserves tactile, sculptural glass.",
                        color = p.ink2,
                        fontSize = 13.5.sp,
                        lineHeight = 20.sp
                    )
                }
            }
        }

        // 3 Executive Telemetry Monoliths
        item {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                MonolithMetric("17", "STARTED AGE", Modifier.weight(1f))
                MonolithMetric("60–120", "TARGET FPS", Modifier.weight(1f))
                MonolithMetric("100%", "LOCAL DATA", Modifier.weight(1f))
            }
        }

        // Chapter 01 // THE ORIGIN
        item {
            MonographChapter(
                chapter = "01 // THE ORIGIN",
                title = "How It Began"
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    EditorialCopy.story.forEach { paragraph ->
                        Text(paragraph, color = p.ink2, fontSize = 13.5.sp, lineHeight = 20.sp)
                    }
                }
            }
        }

        // Chapter 02 // ARCHITECTURE & VISION
        item {
            MonographChapter(
                chapter = "02 // THE VISION",
                title = "Design Philosophy"
            ) {
                Text(
                    text = EditorialCopy.vision,
                    color = p.ink,
                    fontFamily = ARSerif,
                    fontStyle = FontStyle.Italic,
                    fontSize = 21.sp,
                    lineHeight = 28.sp
                )
            }
        }

        // Chapter 03 // FOUNDER'S NOTE
        item {
            MonographChapter(
                chapter = "03 // FOUNDER'S NOTE",
                title = "Thank You"
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    Text(EditorialCopy.message, color = p.ink2, fontSize = 13.5.sp, lineHeight = 20.sp)
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .background(p.ink.copy(alpha = 0.08f))
                            .border(0.8.dp, p.glassBorder, RoundedCornerShape(16.dp))
                            .clickable {
                                haptics.performHapticFeedback(HapticFeedbackType.LongPress)
                                appreciationCount += 1
                            }
                            .padding(horizontal = 16.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(Icons.Rounded.Favorite, contentDescription = null, tint = art.primary, modifier = Modifier.size(18.dp))
                            Text("Send Appreciation", color = p.ink, fontSize = 13.5.sp, fontWeight = FontWeight.SemiBold)
                        }
                        Text(
                            text = "%02d ♥".format(appreciationCount),
                            color = art.primary,
                            fontFamily = ARMono,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }

        // Chapter 04 // COLOPHON
        item {
            ARGlassPanel(modifier = Modifier.fillMaxWidth(), cornerRadius = 22.dp) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    MonoEyebrow(text = "04 // COLOPHON")
                    Text("Created by ${EditorialCopy.CREATOR_NAME}", color = p.ink, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
                    Text("AR MUSIC · ${EditorialCopy.VERSION_LABEL} · Liquid Glass v4", color = p.ink3, fontFamily = ARMono, fontSize = 10.sp)
                    Text("© AR MUSIC. Private & local-first.", color = p.ink3, fontSize = 11.5.sp)
                }
            }
        }
    }
}

@Composable
private fun MonolithMetric(value: String, label: String, modifier: Modifier = Modifier) {
    val p = LocalARPalette.current
    ARGlassPanel(modifier = modifier, cornerRadius = 20.dp) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(vertical = 14.dp, horizontal = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(3.dp)
        ) {
            Text(value, color = p.ink, fontFamily = ARSerif, fontSize = 24.sp, maxLines = 1)
            Text(label, color = p.ink3, fontFamily = ARMono, fontSize = 8.5.sp, letterSpacing = 0.9.sp, textAlign = TextAlign.Center, maxLines = 1)
        }
    }
}

@Composable
private fun MonographChapter(
    chapter: String,
    title: String,
    content: @Composable () -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        MonoEyebrow(text = chapter)
        DualInkTitle(text = title, fontSize = 20.sp, lineHeight = 24.sp, isHeader = true, seed = title.length)
        ARGlassPanel(modifier = Modifier.fillMaxWidth(), cornerRadius = 22.dp) {
            Box(modifier = Modifier.padding(16.dp)) {
                content()
            }
        }
    }
}
