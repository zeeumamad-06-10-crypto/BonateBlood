package com.example.sharedpreferenceb6

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.sharedpreferenceb6.databinding.ActivityNextPageBinding

class nextPage : AppCompatActivity() {
    private lateinit var binding: ActivityNextPageBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityNextPageBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 🔹 Retrieve data from Intent
        val nameFromIntent = intent.getStringExtra("key_name")
        val emailFromIntent = intent.getStringExtra("key_email")

        // 🔹 Fallback to SharedPreferences if Intent is null
        val prefs = getSharedPreferences("my_prefs", Context.MODE_PRIVATE)
        val savedName = nameFromIntent ?: prefs.getString("key_name", "No name saved")
        val savedEmail = emailFromIntent ?: prefs.getString("key_email", "No email saved")

        // Show on screen
        binding.savedNameTV.text = "Welcome, $savedName\nEmail: $savedEmail"

        // Go home button
        binding.goHome.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }
    }
}
