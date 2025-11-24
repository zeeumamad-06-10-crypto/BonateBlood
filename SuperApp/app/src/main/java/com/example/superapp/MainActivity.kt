package com.example.superapp
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.example.superapp.databinding.ActivityMainBinding
import com.example.superapp.farmgats.Login

import com.example.superapp.fragments.DeepAiFragment
import com.example.superapp.fragments.MultipleSocialMedia
import com.example.superapp.fragments.GPTFragment
import com.example.superapp.fragments.HomeFragment

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Set default fragment
        replaceFragment(HomeFragment())

        binding.bottomNavigationView.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> replaceFragment(HomeFragment())
                R.id.nav_deepseek -> replaceFragment(MultipleSocialMedia())
                R.id.nav_gpt -> replaceFragment(GPTFragment())
                R.id.nav_deep -> replaceFragment(DeepAiFragment())
                R.id.nav_login -> replaceFragment(Login())
                else -> false
            }
            true
        }
    }

    private fun replaceFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.frame_layout, fragment)
            .commit()
    }
}
