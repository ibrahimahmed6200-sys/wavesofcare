package com.example.wavesofcare

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.android.volley.Request
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley

class LoginActivity : AppCompatActivity() {

    lateinit var email: EditText
    lateinit var password: EditText
    lateinit var loginBtn: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)

        val tvSignup = findViewById<TextView>(R.id.textView10)

        email = findViewById(R.id.editTextTextEmailAddress)
        password = findViewById(R.id.editTextTextPassword)
        loginBtn = findViewById(R.id.button5)

        // Go to signup screen
        tvSignup.setOnClickListener {

            val intent = Intent(this, SignUpActivity::class.java)
            startActivity(intent)
        }

        // Login button
        loginBtn.setOnClickListener {

            val emailText = email.text.toString().trim()
            val passwordText = password.text.toString().trim()

            val isValid = validateInputs(emailText, passwordText)

            if (isValid) {

                loginUser()

            } else {

                Toast.makeText(this, "Invalid Input!", Toast.LENGTH_SHORT).show()
            }
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->

            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())

            v.setPadding(
                systemBars.left,
                systemBars.top,
                systemBars.right,
                systemBars.bottom
            )

            insets
        }
    }

    // Validation Function
    private fun validateInputs(
        email: String,
        password: String
    ): Boolean {

        // Email empty
        if (email.isEmpty()) {

            Toast.makeText(this, "Enter Email", Toast.LENGTH_SHORT).show()
            return false
        }

        // Valid email
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {

            Toast.makeText(this, "Enter Valid Email", Toast.LENGTH_SHORT).show()
            return false
        }

        // Password empty
        if (password.isEmpty()) {

            Toast.makeText(this, "Enter Password", Toast.LENGTH_SHORT).show()
            return false
        }

        // Password length
        if (password.length != 8) {

            Toast.makeText(this, "Password must be 8 characters", Toast.LENGTH_SHORT).show()
            return false
        }

        // Special characters not allowed
        if (!password.matches(Regex("^[A-Za-z0-9]+$"))) {

            Toast.makeText(
                this,
                "Password cannot contain special characters",
                Toast.LENGTH_SHORT
            ).show()

            return false
        }

        return true
    }

    private fun loginUser() {

        val url = "http://10.0.2.2/login.php"

        val request = object : StringRequest(
            Request.Method.POST,
            url,

            { response ->

                if (response.trim() == "success") {

                    Toast.makeText(
                        this,
                        "Login Successful",
                        Toast.LENGTH_SHORT
                    ).show()

                    val intent = Intent(this, StartActivity::class.java)
                    startActivity(intent)
                    finish()

                } else {

                    Toast.makeText(
                        this,
                        "Login Failed",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            },

            { error ->

                Toast.makeText(
                    this,
                    "Error: ${error.message}",
                    Toast.LENGTH_SHORT
                ).show()
            }

        ) {

            override fun getParams(): MutableMap<String, String> {

                val params = HashMap<String, String>()

                params["email"] = email.text.toString()
                params["password"] = password.text.toString()

                return params
            }
        }

        Volley.newRequestQueue(this).add(request)
    }
}