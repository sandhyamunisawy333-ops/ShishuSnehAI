package com.example.shishusnehai

import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ProfileActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        val etMotherName =
            findViewById<EditText>(R.id.etMotherName)

        val etBabyName =
            findViewById<EditText>(R.id.etBabyName)

        val etDob =
            findViewById<EditText>(R.id.etDob)

        val etPhone =
            findViewById<EditText>(R.id.etPhone)

        val btnSave =
            findViewById<Button>(R.id.btnSave)

        val sharedPreferences: SharedPreferences =
            getSharedPreferences(
                "MotherBabyData",
                MODE_PRIVATE
            )

        etMotherName.setText(
            sharedPreferences.getString(
                "motherName",
                ""
            )
        )

        etBabyName.setText(
            sharedPreferences.getString(
                "babyName",
                ""
            )
        )

        etDob.setText(
            sharedPreferences.getString(
                "dob",
                ""
            )
        )

        etPhone.setText(
            sharedPreferences.getString(
                "phone",
                ""
            )
        )

        btnSave.setOnClickListener {

            val editor =
                sharedPreferences.edit()

            editor.putString(
                "motherName",
                etMotherName.text.toString()
            )

            editor.putString(
                "babyName",
                etBabyName.text.toString()
            )

            editor.putString(
                "dob",
                etDob.text.toString()
            )

            editor.putString(
                "phone",
                etPhone.text.toString()
            )

            editor.apply()

            Toast.makeText(
                this,
                "Profile Saved Successfully ❤️",
                Toast.LENGTH_LONG
            ).show()
        }
    }
}