package com.example.wavesofcare

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class SignUpActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_sign_up)

        val nameInput = findViewById<EditText>(R.id.editTextText)
        val emailInput = findViewById<EditText>(R.id.editTextTextEmailAddress2)
        val passwordInput = findViewById<EditText>(R.id.editTextTextPassword2)

        val button7 = findViewById<Button>(R.id.button7)

        button7.setOnClickListener {

            val name = nameInput.text.toString().trim()
            val email = emailInput.text.toString().trim()
            val password = passwordInput.text.toString().trim()

            val isValid = validateInputs(name, email, password)

            if (isValid) {

                Toast.makeText(this, "Signup Successful", Toast.LENGTH_SHORT).show()

                val intent = Intent(this, StartActivity::class.java)
                startActivity(intent)
                finish()

            } else {

                Toast.makeText(this, "Invalid Input!", Toast.LENGTH_SHORT).show()
            }
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun validateInputs(
        name: String,
        email: String,
        password: String
    ): Boolean {

        // Name validation
        if (name.isEmpty()) {
            Toast.makeText(this, "Enter Name", Toast.LENGTH_SHORT).show()
            return false
        }

        // Only letters allowed in name
        if (!name.matches(Regex("^[A-Za-z ]+$"))) {
            Toast.makeText(this, "Name should contain only letters", Toast.LENGTH_SHORT).show()
            return false
        }

        // Email validation
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            Toast.makeText(this, "Enter valid email", Toast.LENGTH_SHORT).show()
            return false
        }

        // Password must be exactly 8 characters
        if (password.length != 8) {
            Toast.makeText(this, "Password must be exactly 8 characters", Toast.LENGTH_SHORT).show()
            return false
        }

        // Special characters not allowed
        if (!password.matches(Regex("^[A-Za-z0-9]+$"))) {
            Toast.makeText(this, "Password cannot contain special characters", Toast.LENGTH_SHORT).show()
            return false
        }

        return true
    }
}