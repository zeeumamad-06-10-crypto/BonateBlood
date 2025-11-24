package com.example.superapp.activity

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.superapp.databinding.ActivitySignInBinding

class Sign : AppCompatActivity() {

    private lateinit var binding: ActivitySignInBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Inflate binding
        binding = ActivitySignInBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Optional: Edge-to-edge layout
        enableEdgeToEdge()

        // Example: handle a button click
        binding.btnSignIn.setOnClickListener {
            // TODO: Add sign-in action
        }
    }
}
