package com.example.viewmodel
import androidx.lifecycle.viewmodel.compose.viewModel

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.viewmodel.ui.screens.AIChatScreen
import com.example.viewmodel.viewmodel.AIViewModel
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import com.example.viewmodel.ui.theme.ViewModelTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ViewModelTheme {
                Surface(color = MaterialTheme.colorScheme.background) {
                    val viewModel: AIViewModel = viewModel()
                    AIChatScreen(viewModel)
                }
            }
        }
    }
}
