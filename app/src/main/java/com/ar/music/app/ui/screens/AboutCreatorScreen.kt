package com.ar.music.app.ui.screens

import androidx.compose.foundation.background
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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ar.music.app.ui.EditorialCopy
import com.ar.music.app.ui.glass.ARGlassPanel
import com.ar.music.app.ui.glass.SectionHeader
import com.ar.music.app.ui.glass.StudioIconPill
import com.ar.music.app.ui.theme.ARMono
import com.ar.music.app.ui.theme.ARSerif
import com.ar.music.app.ui.theme.LocalARPalette

@Composable
fun AboutCreatorScreen(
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
                    Text("ABOUT", color = p.ink3, fontFamily = ARMono, fontSize = 10.sp, letterSpacing = 1.4.sp)
                    Row {
                        Text("About the ", color = p.ink, fontFamily = ARSerif, fontSize = 34.sp)
                        Text("Creator", color = p.accent, fontFamily = ARSerif, fontStyle = FontStyle.Italic, fontSize = 34.sp)
                    }
                }
                StudioIconPill(onClick = onClose) {
                    Icon(Icons.Rounded.Close, contentDescription = "Close About the Creator", tint = p.ink, modifier = Modifier.size(18.dp))
                }
            }
        }

        item {
            ARGlassPanel(modifier = Modifier.fillMaxWidth(), cornerRadius = 30.dp) {
                Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                        Box(
                            modifier = Modifier.size(64.dp).clip(CircleShape).background(p.accentSoft),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("N", color = p.accent, fontFamily = ARSerif, fontSize = 28.sp)
                        }
                        Column {
                            Text(EditorialCopy.CREATOR_NAME.uppercase(), color = p.accent, fontFamily = ARMono, fontSize = 10.sp, letterSpacing = 1.3.sp, fontWeight = FontWeight.SemiBold)
                            Text(EditorialCopy.CREATOR_NAME, color = p.ink, fontFamily = ARSerif, fontSize = 28.sp)
                            Text(EditorialCopy.CREATOR_ROLE, color = p.ink2, fontSize = 13.sp)
                        }
                    }
                    Text(
                        "AR MUSIC is a private, local-first music experience built around a single idea: music should feel personal, beautiful and effortless.",
                        color = p.ink2,
                        fontSize = 13.5.sp,
                        lineHeight = 20.sp
                    )
                }
            }
        }

        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionHeader(eyebrow = "Developer story", title = "The story")
                ARGlassPanel(modifier = Modifier.fillMaxWidth(), cornerRadius = 24.dp) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        EditorialCopy.story.forEach { paragraph ->
                            Text(paragraph, color = p.ink2, fontSize = 13.5.sp, lineHeight = 20.sp)
                        }
                    }
                }
            }
        }

        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionHeader(eyebrow = "Vision", title = "The idea")
                ARGlassPanel(modifier = Modifier.fillMaxWidth(), cornerRadius = 24.dp) {
                    Text(EditorialCopy.vision, color = p.ink, fontSize = 15.sp, lineHeight = 22.sp, modifier = Modifier.padding(16.dp))
                }
            }
        }

        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionHeader(eyebrow = "A message from the developer", title = "Message")
                ARGlassPanel(modifier = Modifier.fillMaxWidth(), cornerRadius = 24.dp) {
                    Text(EditorialCopy.message, color = p.ink2, fontSize = 13.5.sp, lineHeight = 20.sp, modifier = Modifier.padding(16.dp))
                }
            }
        }

        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionHeader(eyebrow = "App & credits", title = "Design & development")
                ARGlassPanel(modifier = Modifier.fillMaxWidth(), cornerRadius = 24.dp) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text("Created by ${EditorialCopy.CREATOR_NAME}", color = p.ink, fontSize = 13.5.sp, fontWeight = FontWeight.SemiBold)
                        Text("AR MUSIC · ${EditorialCopy.VERSION_LABEL}", color = p.ink3, fontFamily = ARMono, fontSize = 10.sp, letterSpacing = 0.8.sp)
                        Text("© AR MUSIC. All rights reserved.", color = p.ink3, fontSize = 11.5.sp)
                    }
                }
            }
        }
    }
}
