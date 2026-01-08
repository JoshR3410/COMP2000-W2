package com.restaurant.app.ui.staff

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.restaurant.app.databinding.ActivityStaffLoginBinding

class StaffLoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityStaffLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityStaffLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupClickListeners()
    }

    private fun setupClickListeners() {
        binding.loginButton.setOnClickListener {
            val staffId = binding.staffIdEditText.text.toString()
            val password = binding.passwordEditText.text.toString()

            if (validateInput(staffId, password)) {
                // Show loading
                binding.loginButton.text = "Verifying..."

                // Simulate authentication
                android.os.Handler().postDelayed({
                    Toast.makeText(this, "Staff access granted", Toast.LENGTH_SHORT).show()
                    // Navigate to staff dashboard
                    binding.loginButton.text = "STAFF LOGIN"
                }, 1500)
            }
        }

        binding.forgotPasswordText.setOnClickListener {
            Toast.makeText(this, "Contact administrator", Toast.LENGTH_SHORT).show()
        }

        binding.helpText.setOnClickListener {
            Toast.makeText(this, "Staff support", Toast.LENGTH_SHORT).show()
        }
    }

    private fun validateInput(staffId: String, password: String): Boolean {
        if (staffId.isEmpty()) {
            binding.staffIdEditText.error = "Staff ID required"
            return false
        }

        if (!staffId.matches(Regex("EMP-\\d{4}"))) {
            binding.staffIdEditText.error = "Format: EMP-1234"
            return false
        }

        if (password.length < 6) {
            binding.passwordEditText.error = "Minimum 6 characters"
            return false
        }

        return true
    }
}