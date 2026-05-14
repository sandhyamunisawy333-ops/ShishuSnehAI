package com.example.shishusnehai

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class OtpActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_otp)

        val etOtp =
            findViewById<EditText>(R.id.etOtp)

        val btnVerifyOtp =
            findViewById<Button>(R.id.btnVerifyOtp)

        btnVerifyOtp.setOnClickListener {

            val otpCode =
                etOtp.text.toString().trim()

            if (otpCode == "123456") {

                Toast.makeText(
                    this,
                    "Login Successful 💙",
                    Toast.LENGTH_SHORT
                ).show()

                val intent =
                    Intent(
                        this,
                        HomeActivity::class.java
                    )

                intent.flags =
                    Intent.FLAG_ACTIVITY_NEW_TASK or
                            Intent.FLAG_ACTIVITY_CLEAR_TASK

                startActivity(intent)

                finish()

            } else {

                Toast.makeText(
                    this,
                    "Invalid OTP",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }
}