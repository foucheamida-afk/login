package com.example.myapp

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.util.Patterns
import android.widget.Button
import android.widget.EditText
import android.widget.RadioGroup
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val signupButton = findViewById<Button>(R.id.button)
        val loginLink = findViewById<TextView>(R.id.loginLink)
        val emailEditText = findViewById<EditText>(R.id.editTextTextEmailAddress)
        val phoneEditText = findViewById<EditText>(R.id.editTextPhone)
        val passwordEditText = findViewById<EditText>(R.id.editTextTextPassword)
        val genderGroup = findViewById<RadioGroup>(R.id.radioGroupSignup)

        signupButton.isEnabled = false

        val checkInputs = {
            val email = emailEditText.text.toString().trim()
            val phone = phoneEditText.text.toString().trim()
            val password = passwordEditText.text.toString().trim()
            val isGenderSelected = genderGroup.checkedRadioButtonId != -1
            signupButton.isEnabled = email.isNotEmpty() && phone.isNotEmpty() && password.isNotEmpty() && isGenderSelected
        }

        val textWatcher = object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                checkInputs()
            }
        }

        emailEditText.addTextChangedListener(textWatcher)
        phoneEditText.addTextChangedListener(textWatcher)
        passwordEditText.addTextChangedListener(textWatcher)
        genderGroup.setOnCheckedChangeListener { _, _ -> checkInputs() }

        signupButton.setOnClickListener {
            val email = emailEditText.text.toString().trim()
            val phone = phoneEditText.text.toString().trim()
            val password = passwordEditText.text.toString().trim()

            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                emailEditText.error = "Invalid email format"
            } else if (password.length < 8) {
                passwordEditText.error = "Password must be at least 8 characters"
            } else if (!password.any { it.isDigit() }) {
                passwordEditText.error = "Password must contain at least one digit"
            } else {
                // Store in SharedPreferences
                val sharedPref = getSharedPreferences("UserPrefs", Context.MODE_PRIVATE)
                with(sharedPref.edit()) {
                    putString("email", email)
                    putString("phone", phone)
                    apply()
                }

                val intent = Intent(this, LandingpageActivity::class.java)
                startActivity(intent)
            }
        }

        loginLink.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
        }
    }
}
