package com.example.travelapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            var isSplash by remember { mutableStateOf(true) }

            LaunchedEffect(Unit) {
                delay(2000) // 2 sec splash
                isSplash = false
            }

            if (isSplash) {
                SplashScreen()
            } else {
                ListScreen()
            }
        }
    }
}
