package com.example.stressmanagementsystem

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.stressmanagementsystem.databinding.ActivityRegisterBinding

class RegisterActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRegisterBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.registerButton.setOnClickListener {
            // Logic for registration would go here
            finish() // Return to Login
        }

        binding.loginTextView.setOnClickListener {
            finish() // Return to Login
        }
    }
}