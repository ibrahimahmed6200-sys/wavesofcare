package com.example.wavesofcare

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.content.Intent
import android.widget.ImageView
import android.widget.TextView

class DetailsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detail)
        val backButton = findViewById<ImageView>(R.id.backButton)

        backButton.setOnClickListener {

            startActivity(Intent(this, MainActivity::class.java))
            finish()

        }
        val name =
            findViewById<TextView>(R.id.medicineName)

        val price =
            findViewById<TextView>(R.id.medicinePrice)

        val description =
            findViewById<TextView>(R.id.descriptionTextView)

        val image =
            findViewById<ImageView>(R.id.medicineImage)

        name.text = intent.getStringExtra("name")
        price.text = intent.getStringExtra("price")
        description.text =
            intent.getStringExtra("description")

        image.setImageResource(
            intent.getIntExtra("image", 0)

        )


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}