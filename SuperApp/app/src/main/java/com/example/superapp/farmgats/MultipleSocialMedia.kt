package com.example.superapp.fragments

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.superapp.databinding.FragmentDeepSeekBinding

class MultipleSocialMedia : Fragment() {

    private var _binding: FragmentDeepSeekBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDeepSeekBinding.inflate(inflater, container, false)

        // Mirror typing
        binding.editTopSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                val text = s.toString()
                binding.editFacebook.setText(text)
                binding.editYouTube.setText(text)
                binding.editTelegram.setText(text)
                binding.editLinkedIn.setText(text)
            }
            override fun afterTextChanged(s: Editable?) {}
        })

        // Setup search buttons
        setupSearchButton(binding.btnFacebook, binding.editFacebook, "Facebook")
        setupSearchButton(binding.btnYouTube, binding.editYouTube, "YouTube")
        setupSearchButton(binding.btnTelegram, binding.editTelegram, "Telegram")
        setupSearchButton(binding.btnLinkedIn, binding.editLinkedIn, "LinkedIn")

        return binding.root
    }

    private fun setupSearchButton(button: View, editText: EditText, platform: String) {
        button.setOnClickListener {
            val text = editText.text.toString().trim()
            if (text.isEmpty()) {
                Toast.makeText(requireContext(), "Please enter text to search on $platform", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(requireContext(), "$platform search: $text", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
