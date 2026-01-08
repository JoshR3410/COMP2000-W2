package com.restaurant.app.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.restaurant.app.databinding.ActivityRoleSelectionBinding

class RoleSelectionActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRoleSelectionBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRoleSelectionBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupClickListeners()
    }

    private fun setupClickListeners() {
        binding.guestCard.setOnClickListener {
            // Navigate to Guest Login
            val intent = Intent(this, GuestLoginActivity::class.java)
            startActivity(intent)
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
        }

        binding.staffCard.setOnClickListener {
            // Navigate to Staff Login
            val intent = Intent(this, StaffLoginActivity::class.java)
            startActivity(intent)
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
        }

        binding.skipText.setOnClickListener {
            // Skip to menu browsing
            Toast.makeText(this, "Browsing menu as guest", Toast.LENGTH_SHORT).show()
            // Would navigate to guest menu browsing
        }
    }
}