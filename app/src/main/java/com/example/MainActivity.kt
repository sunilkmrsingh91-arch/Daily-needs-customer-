package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.example.data.LocalStorageManager
import com.example.ui.MainAppScreen
import com.example.ui.screens.SplashScreen
import com.example.ui.theme.DailyNeedsTheme

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    val localStorage = LocalStorageManager(applicationContext)

    setContent {
      DailyNeedsTheme {
        var showSplash by remember { mutableStateOf(true) }

        if (showSplash) {
          SplashScreen(onTimeout = { showSplash = false })
        } else {
          MainAppScreen(localStorage = localStorage)
        }
      }
    }
  }
}
