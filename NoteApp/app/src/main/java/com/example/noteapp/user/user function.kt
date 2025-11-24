package com.example.noteapp.user

import android.content.Context
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.room.*
import coil.compose.rememberAsyncImagePainter
import kotlinx.coroutines.launch

// -----------------------------
// Room Entities & DAO
// -----------------------------

@Entity(tableName = "user_table")
data class User(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val email: String,
    val imageUri: String
)

@Dao
interface UserDao {
    @Query("SELECT * FROM user_table")
    suspend fun getAllUsers(): List<User>

    @Insert
    suspend fun insertUser(user: User)

    @Update
    suspend fun updateUser(user: User)

    @Query("DELETE FROM user_table WHERE id = :userId")
    suspend fun deleteUser(userId: Int)
}

@Database(entities = [User::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "user_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}

// -----------------------------
// Composable Screen
// -----------------------------
@Composable
fun UserScreen() {
    val context = LocalContext.current
    val database = AppDatabase.getDatabase(context)
    val userDao = database.userDao()
    val coroutineScope = rememberCoroutineScope()

    var users by remember { mutableStateOf(emptyList<User>()) }

    // Input states
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var imageUri by remember { mutableStateOf("") }

    // Editing states
    var isEditing by remember { mutableStateOf(false) }
    var editUserId by remember { mutableStateOf(0) }
    var editName by remember { mutableStateOf("") }
    var editEmail by remember { mutableStateOf("") }
    var editImageUri by remember { mutableStateOf("") }

    // Launch gallery picker
    val imagePicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri ->
        uri?.let {
            if (!isEditing) imageUri = it.toString()
            else editImageUri = it.toString()
        }
    }

    // Load users initially
    LaunchedEffect(Unit) {
        users = userDao.getAllUsers()
    }

    Column(modifier = Modifier.padding(16.dp)) {

        // ---------------------------
        // ADD USER
        // ---------------------------
        if (!isEditing) {
            Text("Add New User")

            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Name") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Email") },
                modifier = Modifier.fillMaxWidth()
            )

            Button(onClick = { imagePicker.launch("image/*") }) {
                Text("Pick Image")
            }

            if (imageUri.isNotEmpty()) {
                Image(
                    painter = rememberAsyncImagePainter(imageUri),
                    contentDescription = null,
                    modifier = Modifier.size(100.dp)
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            Button(onClick = {
                if (name.isNotEmpty() && email.isNotEmpty()) {
                    coroutineScope.launch {
                        userDao.insertUser(
                            User(name = name, email = email, imageUri = imageUri)
                        )
                        users = userDao.getAllUsers()
                    }
                    name = ""
                    email = ""
                    imageUri = ""
                }
            }) {
                Text("Add User")
            }

            Spacer(modifier = Modifier.height(20.dp))
        }

        // ---------------------------
        // EDIT USER
        // ---------------------------
        if (isEditing) {
            Text("Edit User")

            OutlinedTextField(
                value = editName,
                onValueChange = { editName = it },
                label = { Text("Edit Name") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = editEmail,
                onValueChange = { editEmail = it },
                label = { Text("Edit Email") },
                modifier = Modifier.fillMaxWidth()
            )

            Button(onClick = { imagePicker.launch("image/*") }) {
                Text("Change Image")
            }

            if (editImageUri.isNotEmpty()) {
                Image(
                    painter = rememberAsyncImagePainter(editImageUri),
                    contentDescription = null,
                    modifier = Modifier.size(100.dp)
                )
            }

            Row {
                Button(onClick = {
                    coroutineScope.launch {
                        userDao.updateUser(
                            User(
                                id = editUserId,
                                name = editName,
                                email = editEmail,
                                imageUri = editImageUri
                            )
                        )
                        users = userDao.getAllUsers()
                    }
                    isEditing = false
                }) {
                    Text("Update")
                }

                Spacer(modifier = Modifier.width(10.dp))

                Button(onClick = { isEditing = false }) {
                    Text("Cancel")
                }
            }

            Spacer(modifier = Modifier.height(20.dp))
        }

        // ---------------------------
        // USER LIST
        // ---------------------------
        Text("User List")
        Spacer(modifier = Modifier.height(10.dp))

        LazyColumn {
            items(users) { user ->
                Column(modifier = Modifier.padding(vertical = 10.dp)) {
                    if (user.imageUri.isNotEmpty()) {
                        Image(
                            painter = rememberAsyncImagePainter(user.imageUri),
                            contentDescription = null,
                            modifier = Modifier.size(80.dp)
                        )
                    }

                    Text("Name: ${user.name}")
                    Text("Email: ${user.email}")

                    Row {
                        Button(onClick = {
                            isEditing = true
                            editUserId = user.id
                            editName = user.name
                            editEmail = user.email
                            editImageUri = user.imageUri
                        }) {
                            Text("Edit")
                        }

                        Spacer(modifier = Modifier.width(8.dp))

                        Button(onClick = {
                            coroutineScope.launch {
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
}
