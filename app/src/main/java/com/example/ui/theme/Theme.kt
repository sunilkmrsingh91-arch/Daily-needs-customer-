package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val LightColorScheme =
  lightColorScheme(
    primary = GreenPrimary,
    onPrimary = White,
    primaryContainer = GreenLight,
    onPrimaryContainer = GreenDark,
    secondary = GreenDark,
    onSecondary = White,
    background = GrayBackground,
    surface = White,
    onSurface = DarkText,
    onBackground = DarkText,
  )

private val DarkColorScheme =
  darkColorScheme(
    primary = GreenPrimary,
    onPrimary = White,
    primaryContainer = GreenDark,
    onPrimaryContainer = GreenLight,
    secondary = GreenLight,
    onSecondary = GreenDark,
    background = Color(0xFF111827),
    surface = Color(0xFF1F2937),
    onSurface = White,
    onBackground = White,
  )

@Composable
fun DailyNeedsTheme(
  darkTheme: Boolean = isSystemInDarkTheme(),
  dynamicColor: Boolean = false,
  content: @Composable () -> Unit,
) {
  val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

  MaterialTheme(
    colorScheme = colorScheme,
    typography = Typography,
    content = content
  )
}

// Alias for compatibility
@Composable
fun MyApplicationTheme(
  darkTheme: Boolean = isSystemInDarkTheme(),
  dynamicColor: Boolean = false,
  content: @Composable () -> Unit,
) {
  DailyNeedsTheme(darkTheme = darkTheme, dynamicColor = dynamicColor, content = content)
}
