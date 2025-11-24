package com.example.errorsolve
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.errorsolve.room.AppDatabase
import com.example.errorsolve.room.User
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch


@Composable
fun UserScreen() {
    val context = LocalContext.current
    val database = AppDatabase.getDatabase(context)
    val userDao = database.userDao()

    var users by remember { mutableStateOf(emptyList<User>()) }

    // Input for adding new user
    var header by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }

    // For Editing
    var isEditing by remember { mutableStateOf(false) }
    var editHeader by remember { mutableStateOf("") }
    var editDescription by remember { mutableStateOf("") }
    var editUserId by remember { mutableStateOf(0) }

    LaunchedEffect(Unit) {
        users = userDao.getAllUsers()
    }

    Column(modifier = Modifier.padding(16.dp)) {

        // ------------------ ADD USER INPUT --------------------
        if (!isEditing) {
            Text(text = "Add New Note")

            OutlinedTextField(
                value = header,
                onValueChange = { header = it },
                label = { Text("Enter Header") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = description,
                onValueChange = { description = it },
                label = { Text("Enter Description") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            Button(onClick = {
                if (header.isNotEmpty() && description.isNotEmpty()) {
                    CoroutineScope(Dispatchers.IO).launch {
                        userDao.insertUser(User(header = header, description = description))
                        users = userDao.getAllUsers()
                    }
                    header = ""
                    description = ""
                }
            }) {
                Text("Add User")
            }

            Spacer(modifier = Modifier.height(20.dp))
        }

        // ------------------ EDIT USER INPUT --------------------
        if (isEditing) {
            Text("Edit User Info")

            OutlinedTextField(
                value = editHeader,
                onValueChange = { editHeader = it },
                label = { Text("Edit Header") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = editDescription,
                onValueChange = { editDescription = it },
                label = { Text(" Edit Description") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row {
                Button(onClick = {
                    CoroutineScope(Dispatchers.IO).launch {
                        userDao.updateUser(
                            User(
                                id = editUserId,
                                header = editHeader,
                                description =  editDescription
                            )
                        )
                        users = userDao.getAllUsers()
                    }
                    isEditing = false
                }) {
                    Text("Update")
                }

                Spacer(modifier = Modifier.width(8.dp))

                Button(onClick = { isEditing = false }) {
                    Text("Cancel")
                }
            }

            Spacer(modifier = Modifier.height(20.dp))
        }

        // ------------------ USER LIST --------------------
        Text(text = "User List:")

        users.forEach { user ->
            Column(modifier = Modifier.padding(vertical = 8.dp)) {
                Text("Name: ${user.header}")
                Text("Email: ${user.description}")

                Row {
                    Button(onClick = {
                        // Fill edit fields
                        isEditing = true
                        editHeader = user.header
                        editDescription = user.description
                        editUserId = user.id
                    }) {
                        Text("Edit")
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    Button(onClick = {
                        CoroutineScope(Dispatchers.IO).launch {
                            userDao.deleteUser(user.id)
                            users = userDao.getAllUsers()
                        }
                    }) {
                        Text("Delete")
                    }
                }
            }
        }
    }
}

