package com.example.superapp.fragments

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.superapp.databinding.FragmentHomeBinding

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        val view = binding.root

        // 🔹 Mirror typing: update all 4 EditTexts when typing in top search
        binding.editTextSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                val text = s.toString()
                binding.editGPT.setText(text)
                binding.editDeepAI.setText(text)
                binding.editDeepSeek.setText(text)
                binding.editGenimee.setText(text)
            }

            override fun afterTextChanged(s: Editable?) {}
        })

        // Optional: handle search button click for top search
        binding.btnMainSearch.setOnClickListener {
            val text = binding.editTextSearch.text.toString().trim()
            if (text.isNotEmpty()) {
                // Do search action here
            }
        }

        return view
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
