package com.example.shishusnehai

import android.content.Intent
import android.content.Intent
import android.content.SharedPreferences
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseAuth
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MilestoneActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (FirebaseAuth.getInstance().currentUser == null) {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
            return
        }
        if (FirebaseAuth.getInstance().currentUser == null) {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
            return
        }
        setContentView(R.layout.activity_milestone)

        val cbSmile =
            findViewById<CheckBox>(R.id.cbSmile)

        val cbHead =
            findViewById<CheckBox>(R.id.cbHead)

        val cbCrawl =
            findViewById<CheckBox>(R.id.cbCrawl)

        val btnSaveMilestone =
            findViewById<Button>(R.id.btnSaveMilestone)

        val sharedPreferences: SharedPreferences =
            AccountPreferences.current(this, "MilestoneData") ?: return

        cbSmile.isChecked =
            sharedPreferences.getBoolean(
                "smile",
                false
            )

        cbHead.isChecked =
            sharedPreferences.getBoolean(
                "head",
                false
            )

        cbCrawl.isChecked =
            sharedPreferences.getBoolean(
                "crawl",
                false
            )

        btnSaveMilestone.setOnClickListener {

            val editor =
                sharedPreferences.edit()

            editor.putBoolean(
                "smile",
                cbSmile.isChecked
            )

            editor.putBoolean(
                "head",
                cbHead.isChecked
            )

            editor.putBoolean(
                "crawl",
                cbCrawl.isChecked
            )

            editor.apply()

            Toast.makeText(
                this,
                "Milestones Saved 👶",
                Toast.LENGTH_LONG
            ).show()
        }
    }
}