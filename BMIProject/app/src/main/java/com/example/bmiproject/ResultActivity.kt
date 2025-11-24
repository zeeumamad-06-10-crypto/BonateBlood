package com.example.bmiproject

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updateLayoutParams

class ResultActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_result)

        // ✅ Get BMI value from intent
        val bmi = intent.getDoubleExtra("bmi_value", 0.0)

        // ✅ Find your views
        val bmiText = findViewById<TextView>(R.id.BmiBtn) // text display
        val button = findViewById<Button>(R.id.BmiBtn)      // button whose margin changes

        // ✅ Show BMI value
        bmiText.text = "Your BMI: %.2f".format(bmi)

        // ✅ Choose margin based on BMI
        val marginValue = when {
            bmi < 18.5 -> 50   // Underweight
            bmi < 24.9 -> 250  // Normal
            bmi < 29.9 -> 300  // Overweight
            bmi < 34.9 -> 450  // Obese (Class 1)
            bmi < 39.9 -> 550  // Obese (Class 2)
            else -> 650         // Extremely obese
        }

        // ✅ Apply margin dynamically (in pixels)
        button.updateLayoutParams<android.widget.LinearLayout.LayoutParams> {
            setMargins(marginValue, marginValue, marginValue, marginValue)
        }

        // ✅ Handle window insets (default)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}