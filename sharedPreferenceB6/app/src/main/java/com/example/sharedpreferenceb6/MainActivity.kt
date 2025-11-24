package com.example.sharedpreferenceb6

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.edit
import com.example.sharedpreferenceb6.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    private val PREFS_NAME = "my_prefs"
    private val KEY_NAME = "key_name"
    private val KEY_EMAIL = "key_email"

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 🔹 Load saved data when the app opens
        val prefs = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val savedName = prefs.getString(KEY_NAME, null)
        val savedEmail = prefs.getString(KEY_EMAIL, null)

        if (!savedName.isNullOrEmpty() && !savedEmail.isNullOrEmpty()) {
            binding.nameET.setText(savedName)
            binding.nameEm.setText(savedEmail)
            binding.savedNameTV.text = "Saved: $savedName\nEmail: $savedEmail"
        } else {
            binding.savedNameTV.text = "No saved data found."
        }

        // 🔹 Save button click
        binding.saveBtn.setOnClickListener {
            val name1 = binding.nameET.text.toString().trim()
            val name2 = binding.nameEm.text.toString().trim()

            if (name1.isNotEmpty() && name2.isNotEmpty()) {
                // Save both name and email
                prefs.edit {
                    putString(KEY_NAME, name1)
                    putString(KEY_EMAIL, name2)
                }

                // Update UI
                binding.savedNameTV.text = "Saved: $name1\nEmail: $name2"

                // Go to next page
                val intent = Intent(this, nextPage::class.java)
                startActivity(intent)
            } else {
                binding.savedNameTV.text = "Please enter both name and email."
            }
        }
    }
}
