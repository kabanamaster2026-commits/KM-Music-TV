package com.mochyy.mochymusic.ui.screens.setup

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun WelcomeStep(isHiding: Boolean, onNext: () -> Unit) {
    val alpha by animateFloatAsState(
        targetValue = if (isHiding) 0f else 1f,
        animationSpec = tween(380),
        label = "kmWelcome",
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF080B0A))
            .clickable(onClick = onNext)
            .graphicsLayer { this.alpha = alpha },
        contentAlignment = Alignment.Center,
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            Text(
                text = "KM MUSIC",
                color = Color(0xFF22D69A),
                fontSize = 58.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 2.sp,
            )
            Spacer(Modifier.height(24.dp))
            Text(
                text = "A tua música. À tua maneira.",
                color = Color.White,
                fontSize = 28.sp,
                fontWeight = FontWeight.SemiBold,
            )
            Spacer(Modifier.height(12.dp))
            Text(
                text = "KM Music by Neves",
                color = Color(0xFF9BA8A2),
                fontSize = 16.sp,
            )
            Spacer(Modifier.height(44.dp))
            Text(
                text = "Toca para continuar",
                color = Color(0xFF22D69A),
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
            )
        }
    }
}
