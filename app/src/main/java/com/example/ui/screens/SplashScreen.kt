package com.example.ui.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.GreenDark
import com.example.ui.theme.GreenPrimary
import com.example.ui.theme.GreenLight
import com.example.ui.theme.White
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(onTimeout: () -> Unit) {
  var startAnimation by remember { mutableStateOf(false) }
  val scaleAnim by animateFloatAsState(
    targetValue = if (startAnimation) 1f else 0.5f,
    animationSpec = tween(durationMillis = 1000)
  )

  LaunchedEffect(true) {
    startAnimation = true
    delay(2000)
    onTimeout()
  }

  Box(
    modifier = Modifier
      .fillMaxSize()
      .background(
        Brush.verticalGradient(
          colors = listOf(GreenPrimary, GreenDark)
        )
      ),
    contentAlignment = Alignment.Center
  ) {
    Column(
      horizontalAlignment = Alignment.CenterHorizontally,
      modifier = Modifier
        .scale(scaleAnim)
        .padding(24.dp)
    ) {
      Box(
        modifier = Modifier
          .size(110.dp)
          .background(White, CircleShape),
        contentAlignment = Alignment.Center
      ) {
        Text(
          text = "🛒🌿",
          fontSize = 52.sp
        )
      }

      Spacer(modifier = Modifier.height(24.dp))

      Text(
        text = "Daily Needs",
        color = White,
        fontSize = 36.sp,
        fontWeight = FontWeight.Bold,
        letterSpacing = 1.sp
      )

      Spacer(modifier = Modifier.height(8.dp))

      Text(
        text = "हर दिन की जरूरत, अब आपके मोबाइल पर।",
        color = GreenLight,
        fontSize = 16.sp,
        fontWeight = FontWeight.Medium,
        textAlign = TextAlign.Center
      )
    }
  }
}
