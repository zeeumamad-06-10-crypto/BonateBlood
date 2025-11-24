package com.example.myrecyclearview

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.myrecyclearview.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var flagAdapter: FlagAdapter
    private lateinit var flagList: List<FlagModel>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Load data
        loadFlags()

        // Setup adapter
        flagAdapter = FlagAdapter(flagList)

        binding.recyclerView.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = flagAdapter
        }
    }

    private fun loadFlags() {
        // Initialize the class-level flagList
        flagList = listOf(
            FlagModel("Bangladesh", "South Asia", "https://flagcdn.com/w320/eu.png"),
            FlagModel("Japan", "East Asia", "https://flagcdn.com/w320/jp.png"),
            FlagModel("USA", "North America", "https://flagcdn.com/w320/us.png")
        )
    }
}
