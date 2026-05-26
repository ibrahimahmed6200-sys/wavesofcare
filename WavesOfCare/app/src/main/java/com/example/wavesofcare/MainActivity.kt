package com.example.wavesofcare

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.Toast
import com.android.volley.Request
import com.android.volley.RequestQueue
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import com.google.android.material.bottomnavigation.BottomNavigationView
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController


class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val bottomNavigation =
            findViewById<BottomNavigationView>(R.id.bottomNavigation)

        val navHostFragment =
            supportFragmentManager.findFragmentById(R.id.fragmentContainerView4)
                    as NavHostFragment

        val navController = navHostFragment.navController

        bottomNavigation.setupWithNavController(navController)


        class MainActivity : AppCompatActivity() {

            override fun onCreate(savedInstanceState: Bundle?) {
                super.onCreate(savedInstanceState)


                testConnection()
            }

            private fun testConnection() {

                val url = "http://10.0.2.2/test.php"

                val request = StringRequest(
                    Request.Method.GET,
                    url,
                    { response ->
                        Toast.makeText(this, response, Toast.LENGTH_LONG).show()
                    },
                    { error ->
                        Toast.makeText(this, "Connection Failed", Toast.LENGTH_LONG).show()
                    }
                )



                val queue: RequestQueue = Volley.newRequestQueue(this)
                queue.add(request)
            }
        }
    }
}