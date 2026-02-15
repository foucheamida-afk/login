package com.example.myapp

import android.content.Context
import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.button.MaterialButton

class LandingpageActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_landingpage)

        val welcomeText = findViewById<TextView>(R.id.welcomeTextView)
        val messageText = findViewById<TextView>(R.id.messageTextView)
        val logoutButton = findViewById<MaterialButton>(R.id.logoutButton)
        val bottomNavigation = findViewById<BottomNavigationView>(R.id.bottomNavigation)

        // RETRIEVE the stored information
        val sharedPref = getSharedPreferences("UserPrefs", Context.MODE_PRIVATE)
        val storedEmail = sharedPref.getString("email", "User")

        // DISPLAY it on the screen
        welcomeText.text = "Welcome Back!"
        messageText.text = "Successfully logged in as $storedEmail. Explore your personalized dashboard."

        logoutButton.setOnClickListener {
            // Optional: Clear storage on logout
            sharedPref.edit().clear().apply()
            finish()
        }

        // Handle Bottom Navigation clicks
        bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.navigation_home -> {
                    Toast.makeText(this, "Home selected", Toast.LENGTH_SHORT).show()
                    true
                }
                R.id.navigation_services -> {
                    Toast.makeText(this, "Services selected", Toast.LENGTH_SHORT).show()
                    true
                }
                R.id.navigation_notifications -> {
                    Toast.makeText(this, "Notifications selected", Toast.LENGTH_SHORT).show()
                    true
                }
                R.id.navigation_profile -> {
                    Toast.makeText(this, "Profile selected", Toast.LENGTH_SHORT).show()
                    true
                }
                else -> false
            }
        }
    }
}
