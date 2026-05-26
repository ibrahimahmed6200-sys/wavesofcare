package com.example.wavesofcare

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import android.widget.ArrayAdapter
import android.widget.AutoCompleteTextView
import android.widget.Toast
import android.content.Intent
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ChooseLocationActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_choose_location)

        // Connect AutoCompleteTextView with XML id
        val locationList = findViewById<AutoCompleteTextView>(R.id.ListOf_location)

        // List of locations
        val locations = arrayOf(
            "Islamabad",
            "Rawalpindi",
            "Lahore",
            "Karachi",
            "Peshawar",
            "Multan",
            "Jhelum",
            "Faisalabad",
            "Sialkot"
        )
        // Adapter for dropdown
        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_dropdown_item_1line,
            locations
        )
        // Set adapter
        locationList.setAdapter(adapter)

        // Show dropdown when clicked
        locationList.setOnClickListener {
            locationList.showDropDown()
        }
        // Get selected item
        locationList.setOnItemClickListener { parent, view, position, id ->

            val selectedLocation = parent.getItemAtPosition(position).toString()

            Toast.makeText(
                this,
                "Selected: $selectedLocation",
                Toast.LENGTH_SHORT
            ).show()
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}}