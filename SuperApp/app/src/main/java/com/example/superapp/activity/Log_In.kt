package com.example.superapp.activity

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.superapp.databinding.ActivityLogInBinding

class Log : AppCompatActivity() {

    private lateinit var binding: ActivityLogInBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLogInBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Example button inside activity (optional)
        binding.etEmail.setOnClickListener {
            // TODO: do login logic
        }
    }
}
