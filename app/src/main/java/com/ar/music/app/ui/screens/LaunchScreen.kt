package com.ar.music.app.ui.screens

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ar.music.app.ui.theme.ARMono
import com.ar.music.app.ui.theme.ARSerif
import kotlinx.coroutines.delay

@Composable
fun LaunchScreen(
    durationSec: Float,
    onFinish: () -> Unit
) {
    val alpha = remember { Animatable(0f) }
    val scale = remember { Animatable(0.92f) }
    val subAlpha = remember { Animatable(0f) }
    var finished by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        val total = (durationSec.coerceIn(0.8f, 5f) * 1000f).toInt()
        launch@ run {
            alpha.animateTo(1f, tween(total / 3, easing = FastOutSlowInEasing))
            subAlpha.animateTo(1f, tween(total / 3))
            delay((total / 3).toLong())
            if (!finished) {
                finished = true
                onFinish()
            }
        }
    }
    LaunchedEffect(Unit) {
        scale.animateTo(1f, tween(900, easing = FastOutSlowInEasing))
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(Color(0xFF121317), Color(0xFF07080A))))
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null
            ) {
                if (!finished) {
                    finished = true
                    onFinish()
                }
            },
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier.padding(28.dp)
        ) {
            Text(
                "AR MUSIC",
                color = Color(0xFFF3F1EC),
                fontFamily = ARSerif,
                fontSize = 46.sp,
                letterSpacing = 6.sp,
                fontWeight = FontWeight.Normal,
                modifier = Modifier
                    .alpha(alpha.value)
                    .scale(scale.value)
            )
            Text(
                "SOUND, HELD IN GLASS",
                color = Color(0xFFFF9569),
                fontFamily = ARMono,
                fontSize = 10.sp,
                letterSpacing = 2.2.sp,
                modifier = Modifier.alpha(subAlpha.value)
            )
            Box(modifier = Modifier.graphicsLayer { translationY = 8f }) {
                Text(
                    "Private · Local-first · Editorial listening",
                    color = Color(0xFFC2BEB5),
                    fontSize = 12.5.sp,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.alpha(subAlpha.value)
                )
            }
        }
    }
}
