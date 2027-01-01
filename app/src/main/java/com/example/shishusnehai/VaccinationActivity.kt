package com.example.shishusnehai

import android.app.DatePickerDialog
import android.content.Intent
import android.content.Intent
import android.content.SharedPreferences
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseAuth
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.util.Calendar

class VaccinationActivity : AppCompatActivity() {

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
        setContentView(R.layout.activity_vaccination)

        val txtSelectedDate =
            findViewById<TextView>(R.id.txtSelectedDate)

        val btnPickDate =
            findViewById<Button>(R.id.btnPickDate)

        val btnReminder =
            findViewById<Button>(R.id.btnReminder)

        val sharedPreferences: SharedPreferences =
            AccountPreferences.current(this, "VaccinationData") ?: return

        txtSelectedDate.text =
            sharedPreferences.getString(
                "selectedDate",
                "No Date Selected"
            )

        btnPickDate.setOnClickListener {

            val calendar =
                Calendar.getInstance()

            val year =
                calendar.get(Calendar.YEAR)

            val month =
                calendar.get(Calendar.MONTH)

            val day =
                calendar.get(Calendar.DAY_OF_MONTH)

            val datePickerDialog =
                DatePickerDialog(
                    this,
                    { _, selectedYear, selectedMonth, selectedDay ->

                        val finalDate =
                            "$selectedDay/${selectedMonth + 1}/$selectedYear"

                        txtSelectedDate.text =
                            "Selected Date: $finalDate"

                        val editor =
                            sharedPreferences.edit()

                        editor.putString(
                            "selectedDate",
                            "Selected Date: $finalDate"
                        )

                        editor.apply()

                    },
                    year,
                    month,
                    day
                )

            datePickerDialog.show()
        }

        btnReminder.setOnClickListener {

            val profilePreferences =
                AccountPreferences.current(this, "MotherBabyData")

            val dob =
                profilePreferences?.getString(
                    "dob",
                    "Not Available"
                )

            Toast.makeText(
                this,
                "Next Vaccination Reminder Set for Baby DOB: $dob 💉",
                Toast.LENGTH_LONG
            ).show()

            NotificationHelper(this)
                .showNotification()
        }
    }
}