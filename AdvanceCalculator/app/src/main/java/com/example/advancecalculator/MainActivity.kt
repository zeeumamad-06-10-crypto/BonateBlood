package com.example.advancecalculator

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.advancecalculator.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.tvmButton.setOnClickListener {
            val intent = Intent(this, TVM::class.java)
            startActivity(intent)
        }
        binding.currencygotohome.setOnClickListener {
            val intent = Intent(this, Currency::class.java)
            startActivity(intent)
        }

        binding.loanButton.setOnClickListener {
            val intent = Intent(this, Loan::class.java)
            startActivity(intent)

        }
        binding.creditCardButton.setOnClickListener {
            val intent = Intent(this, CreditCard::class.java)
            startActivity(intent)
        }
    }
}