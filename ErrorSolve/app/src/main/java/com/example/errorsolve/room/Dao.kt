package com.example.errorsolve.room
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update

@Dao
interface UserDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUser(user: User)

    @Update
    suspend fun updateUser(user: User)

    @Query("DELETE FROM users WHERE id = :userId") // Fix table name
    suspend fun deleteUser(userId: Int)

    @Query("SELECT * FROM users")
    suspend fun getAllUsers(): List<User>
}



