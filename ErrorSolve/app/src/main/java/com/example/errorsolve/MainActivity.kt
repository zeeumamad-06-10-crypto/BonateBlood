package com.example.errorsolve
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge() // optional, for edge-to-edge layout

        setContent {
            UserScreen() // Compose UI must be inside setContent
        }
    }
}

