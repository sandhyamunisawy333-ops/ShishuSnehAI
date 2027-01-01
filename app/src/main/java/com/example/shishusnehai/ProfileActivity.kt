package com.example.shishusnehai

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth

class ProfileActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val user = FirebaseAuth.getInstance().currentUser
        if (user == null) {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
            return
        }
        setContentView(R.layout.activity_profile)

        val etMotherName = findViewById<EditText>(R.id.etMotherName)
        val etBabyName = findViewById<EditText>(R.id.etBabyName)
        val etDob = findViewById<EditText>(R.id.etDob)
        findViewById<TextView>(R.id.etPhone).text = user.phoneNumber ?: "Verified phone number"
        val btnSave = findViewById<Button>(R.id.btnSave)
        val preferences = AccountPreferences.current(this, "MotherBabyData") ?: return

        etMotherName.setText(preferences.getString("motherName", ""))
        etBabyName.setText(preferences.getString("babyName", ""))
        etDob.setText(preferences.getString("dob", ""))

        btnSave.setOnClickListener {
            preferences.edit()
                .putString("motherName", etMotherName.text.toString().trim())
                .putString("babyName", etBabyName.text.toString().trim())
                .putString("dob", etDob.text.toString().trim())
                .apply()
            Toast.makeText(this, "Profile saved", Toast.LENGTH_LONG).show()
        }

        findViewById<Button>(R.id.btnSignOut).setOnClickListener {
            FirebaseAuth.getInstance().signOut()
            val intent = Intent(this, MainActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            }
            startActivity(intent)
            finish()
        }
    }
}