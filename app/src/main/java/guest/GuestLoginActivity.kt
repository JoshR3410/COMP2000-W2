package com.restaurant.app.ui.guest

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.snackbar.Snackbar
import com.restaurant.app.databinding.ActivityGuestLoginBinding

class GuestLoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityGuestLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityGuestLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupClickListeners()
    }

    private fun setupClickListeners() {
        binding.loginButton.setOnClickListener {
            val email = binding.emailEditText.text.toString()
            val password = binding.passwordEditText.text.toString()

            if (validateInput(email, password)) {
                // Show loading
                binding.loginButton.text = "Authenticating..."

                // Simulate authentication
                android.os.Handler().postDelayed({
                    Toast.makeText(this, "Login successful!", Toast.LENGTH_SHORT).show()
                    // Navigate to guest home
                    binding.loginButton.text = "LOGIN"
                }, 1500)
            }
        }

        binding.signupButton.setOnClickListener {
            Toast.makeText(this, "Navigate to signup", Toast.LENGTH_SHORT).show()
        }

        binding.forgotPasswordText.setOnClickListener {
            Snackbar.make(binding.root, "Password reset email sent", Snackbar.LENGTH_SHORT).show()
        }
    }

    private fun validateInput(email: String, password: String): Boolean {
        if (email.isEmpty()) {
            binding.emailEditText.error = "Email is required"
            return false
        }

        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            binding.emailEditText.error = "Valid email required"
            return false
        }

        if (password.length < 8) {
            binding.passwordEditText.error = "Minimum 8 characters"
            return false
        }

        return true
    }
}