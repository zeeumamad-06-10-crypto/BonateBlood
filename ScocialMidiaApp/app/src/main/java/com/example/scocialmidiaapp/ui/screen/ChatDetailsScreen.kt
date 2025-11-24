
package com.example.scocialmidiaapp.ui.screen
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun ChatDetailsScreen(navController: NavController) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Chat Details Screen")
        Spacer(modifier = Modifier.height(10.dp))
        Text("Here you will display chat messages")
    }
}

