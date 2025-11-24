package com.example.errorsolve.room
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class User(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,    // ✅ Primary key
    val header: String,
    val description: String
)
