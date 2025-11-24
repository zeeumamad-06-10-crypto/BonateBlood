package com.example.scocialmidiaapp.ui.screen

import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.scocialmidiaapp.ui.screen.User
import com.google.firebase.firestore.FirebaseFirestore

@Composable
fun UserSelectionScreen(navController: NavController) {

    val users = remember { mutableStateListOf<User>() }
    val context = LocalContext.current
    val db = FirebaseFirestore.getInstance()

    // Fetch users from Firebase
    LaunchedEffect(Unit) {
        db.collection("users")
            .get()
            .addOnSuccessListener { result ->
                for (document in result) {
                    val user = document.toObject(User::class.java)
                    users.add(user)
                }
            }
            .addOnFailureListener {
                Toast.makeText(context, "Error fetching users", Toast.LENGTH_SHORT).show()
            }
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        items(users) { user ->
            Text(
                text = user.name,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp)
                    .clickable {
                        // TODO: Navigate to ChatDetailsScreen with user.id
                        // navController.navigate("chatDetails/${user.id}")
                    }
            )
        }
    }
}
