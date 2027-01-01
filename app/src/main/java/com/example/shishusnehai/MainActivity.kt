package com.example.shishusnehai

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.FirebaseException
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.PhoneAuthCredential
import com.google.firebase.auth.PhoneAuthOptions
import com.google.firebase.auth.PhoneAuthProvider
import java.util.concurrent.TimeUnit

class MainActivity : AppCompatActivity() {
    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)
        auth = FirebaseAuth.getInstance()

        if (auth.currentUser != null) {
            openHome()
            return
        }

        val etPhone = findViewById<EditText>(R.id.etPhone)
        findViewById<Button>(R.id.btnSendOtp).setOnClickListener {
            val entered = etPhone.text.toString().trim().replace(" ", "").replace("-", "")
            val phoneNumber = when {
                entered.startsWith("+") -> entered
                entered.matches(Regex("\\d{10}")) -> "+91$entered"
                else -> ""
            }
            if (phoneNumber.isEmpty()) {
                Toast.makeText(this, "Enter a valid phone number with country code, or a 10-digit Indian number.", Toast.LENGTH_LONG).show()
            } else {
                startPhoneNumberVerification(phoneNumber)
            }
        }
    }

    private fun startPhoneNumberVerification(phoneNumber: String) {
        val options = PhoneAuthOptions.newBuilder(auth)
            .setPhoneNumber(phoneNumber)
            .setTimeout(60L, TimeUnit.SECONDS)
            .setActivity(this)
            .setCallbacks(callbacks)
            .build()
        PhoneAuthProvider.verifyPhoneNumber(options)
        Toast.makeText(this, "Sending verification code…", Toast.LENGTH_SHORT).show()
    }

    private val callbacks = object : PhoneAuthProvider.OnVerificationStateChangedCallbacks() {
        override fun onVerificationCompleted(credential: PhoneAuthCredential) {
            signInWithPhoneAuthCredential(credential)
        }

        override fun onVerificationFailed(e: FirebaseException) {
            Log.e("MainActivity", "Verification failed", e)
            Toast.makeText(this@MainActivity, "Verification failed: ${e.localizedMessage}", Toast.LENGTH_LONG).show()
        }

        override fun onCodeSent(verificationId: String, token: PhoneAuthProvider.ForceResendingToken) {
            val intent = Intent(this@MainActivity, OtpActivity::class.java)
            intent.putExtra("verificationId", verificationId)
            startActivity(intent)
        }
    }

    private fun signInWithPhoneAuthCredential(credential: PhoneAuthCredential) {
        auth.signInWithCredential(credential).addOnCompleteListener(this) { task ->
            if (task.isSuccessful) openHome()
            else Toast.makeText(this, "Sign-in failed: ${task.exception?.localizedMessage}", Toast.LENGTH_LONG).show()
        }
    }

    private fun openHome() {
        val intent = Intent(this, HomeActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        }
        startActivity(intent)
        finish()
    }
}