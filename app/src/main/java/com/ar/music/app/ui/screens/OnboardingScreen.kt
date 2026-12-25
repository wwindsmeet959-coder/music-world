package com.ar.music.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ar.music.app.ui.theme.ARMono
import com.ar.music.app.ui.theme.ARSerif

private data class Choice(val code: String, val label: String)

@Composable
fun OnboardingScreen(
    initialInterfaceLanguage: String,
    initialMusicLanguage: String,
    onComplete: (String, String) -> Unit,
) {
    val interfaceLanguages = listOf(Choice("en", "English"), Choice("hi", "हिन्दी"), Choice("pa", "ਪੰਜਾਬੀ"))
    val musicLanguages = listOf(
        Choice("hi", "Hindi"), Choice("pa", "Punjabi"), Choice("en", "English"),
        Choice("ta", "Tamil"), Choice("te", "Telugu"), Choice("bn", "Bengali"),
        Choice("mr", "Marathi"), Choice("ml", "Malayalam"), Choice("gu", "Gujarati"),
        Choice("ur", "Urdu"), Choice("ja", "Japanese"), Choice("ko", "Korean"),
        Choice("es", "Spanish"), Choice("all", "All languages")
    )
    var interfaceLanguage by remember { mutableStateOf(initialInterfaceLanguage) }
    var musicLanguage by remember { mutableStateOf(initialMusicLanguage) }

    Box(
        Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(Color(0xFF101115), Color(0xFF050608))))
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 28.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(18.dp)) {
            Text("AR MUSIC · YOUR FIRST MIX", color = Color(0xFFFF9A72), fontFamily = ARMono, fontSize = 10.sp, letterSpacing = 2.sp)
            Text("Make it\nyour sound.", color = Color(0xFFF4F1EB), fontFamily = ARSerif, fontSize = 42.sp, lineHeight = 45.sp)
            Text("Choose your preferred app language, then tell us what you love listening to. You can change both later in Settings. Full app translations are still being built.", color = Color(0xFFB8B7B4), fontSize = 14.sp, lineHeight = 21.sp)

            Text("APP LANGUAGE", color = Color(0xFFFF9A72), fontFamily = ARMono, fontSize = 10.sp, letterSpacing = 1.5.sp)
            ChoiceGrid(interfaceLanguages, interfaceLanguage) { interfaceLanguage = it }
            Spacer(Modifier.height(2.dp))
            Text("YOUR MUSIC LANGUAGE", color = Color(0xFFFF9A72), fontFamily = ARMono, fontSize = 10.sp, letterSpacing = 1.5.sp)
            Text("Your Home mix and radio queue will prioritize this language. Search can still find music in any language.", color = Color(0xFFB8B7B4), fontSize = 12.sp, lineHeight = 18.sp)
            ChoiceGrid(musicLanguages, musicLanguage) { musicLanguage = it }
            Spacer(Modifier.height(4.dp))
            Button(
                onClick = { onComplete(interfaceLanguage, musicLanguage) },
                modifier = Modifier.fillMaxWidth().height(54.dp),
                shape = RoundedCornerShape(18.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF936B), contentColor = Color(0xFF17100D))
            ) { Text("Start listening", fontWeight = FontWeight.Bold) }
            Text("A personal mix, never a language lock.", color = Color(0xFF777A80), fontSize = 11.sp)
        }
    }
}

@Composable
private fun ChoiceGrid(choices: List<Choice>, selected: String, onSelect: (String) -> Unit) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState())
    ) {
        choices.forEach { choice ->
            val active = selected == choice.code
            Box(
                Modifier.clip(RoundedCornerShape(999.dp))
                    .background(if (active) Color(0xFFFF936B).copy(alpha = 0.22f) else Color(0xFF24262B).copy(alpha = 0.8f))
                    .clickable { onSelect(choice.code) }
                    .padding(horizontal = 14.dp, vertical = 9.dp)
            ) {
                Text(choice.label, color = if (active) Color(0xFFFFB18F) else Color(0xFFD2D0CC), fontSize = 12.sp, fontWeight = if (active) FontWeight.Bold else FontWeight.Medium)
            }
        }
    }
}
