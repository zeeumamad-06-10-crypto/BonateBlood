package com.example.bmiproject

import android.content.Context
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.bmiproject.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var sharedPref: SharedPreferences
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Initialize SharedPreferences
        sharedPref = getSharedPreferences("MyBMIData", MODE_PRIVATE)
        loadSavedData() // Load saved height/weight

        binding.calculateBtn.setOnClickListener {
            val heightStr = binding.heightEt.text.toString()
            val weightStr = binding.weightEt.text.toString()

            // Validate input
            if (heightStr.isEmpty() || weightStr.isEmpty()) {
                Toast.makeText(this, "Please enter both height and weight", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val height = heightStr.toDoubleOrNull()
            val weight = weightStr.toDoubleOrNull()

            if (height == null || weight == null || height <= 0 || weight <= 0) {
                Toast.makeText(this, "Enter valid positive numbers", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val bmi = calculateBMI(height, weight)
            saveData(height, weight) // Save height and weight

            binding.resultTxt.text = "Your BMI is %.2f".format(bmi)
        }

        // Clear BMI result and saved data when result TextView is clicked
        binding.removedata.setOnClickListener {

            loadClearData()
            Toast.makeText(this, "Enter valid positive numbers", Toast.LENGTH_SHORT).show()
        }
    }

    private fun calculateBMI(heightCm: Double, weightKg: Double): Double {
        val heightM = heightCm / 100 // convert cm to meters
        return weightKg / (heightM * heightM)
    }

    // ==========================
    // SharedPreferences section
    // ==========================
    private fun saveData(height: Double, weight: Double) {
        val editor = sharedPref.edit()
        editor.putString("height", height.toString())
        editor.putString("weight", weight.toString())
        editor.apply()
        Toast.makeText(this, "Data Saved!", Toast.LENGTH_SHORT).show()
    }

    private fun loadSavedData() {
        val savedHeightStr = sharedPref.getString("height", "0") ?: "0"
        val savedWeightStr = sharedPref.getString("weight", "0") ?: "0"

        val savedHeight = savedHeightStr.toDoubleOrNull() ?: 0.0
        val savedWeight = savedWeightStr.toDoubleOrNull() ?: 0.0

        if (savedHeight != 0.0 && savedWeight != 0.0) {
            binding.heightEt.setText(savedHeight.toString())
            binding.weightEt.setText(savedWeight.toString())

            val bmi = calculateBMI(savedHeight, savedWeight)
            binding.resultTxt.text = "Your BMI: %.2f".format(bmi)
        }
    }

    private fun loadClearData() {
        // Clear BMI result
        binding.resultTxt.text = "0"

        // Clear saved data from SharedPreferences
        sharedPref.edit().clear().apply()

        // Optional: Clear EditTexts
        binding.heightEt.setText("")
        binding.weightEt.setText("")
    }
}
