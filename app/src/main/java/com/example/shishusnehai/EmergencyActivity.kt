package com.example.shishusnehai

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class EmergencyActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_emergency)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val btnEmergency = findViewById<Button>(R.id.btnEmergency)

        btnEmergency.setOnClickListener {

            Toast.makeText(
                this,
                "Emergency Contact Activated 🚑",
                Toast.LENGTH_LONG
            ).show()

        }
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}