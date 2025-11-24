package com.example.viewmodel.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.viewmodel.viewmodel.AIViewModel
import com.example.viewmodel.ui.components.ChatInputField

@Composable
fun AIChatScreen(viewModel: AIViewModel) {
    var userInput by remember { mutableStateOf("") }
    val aiResponse by viewModel.response

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(start = 16.dp, end = 16.dp, top = 30.dp, bottom = 16.dp) // top changed to 30.dp
    ) {
        ChatInputField(
            value = userInput,
            onValueChange = { userInput = it },
            onSend = { viewModel.sendMessage(userInput) }
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text("AI Response:", style = MaterialTheme.typography.titleMedium)
        Text(aiResponse)
    }

}
