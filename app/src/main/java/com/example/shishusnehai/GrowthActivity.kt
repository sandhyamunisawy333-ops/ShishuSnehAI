package com.example.shishusnehai

import android.content.Intent
import android.content.Intent
import android.content.SharedPreferences
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseAuth
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.github.mikephil.charting.charts.BarChart
import com.github.mikephil.charting.data.BarData
import com.github.mikephil.charting.data.BarDataSet
import com.github.mikephil.charting.data.BarEntry

class GrowthActivity : AppCompatActivity() {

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
        setContentView(R.layout.activity_growth)

        val etMonth =
            findViewById<EditText>(R.id.etMonth)

        val etWeight =
            findViewById<EditText>(R.id.etWeight)

        val etHeight =
            findViewById<EditText>(R.id.etHeight)

        val btnTrack =
            findViewById<Button>(R.id.btnTrack)

        val barChart =
            findViewById<BarChart>(R.id.barChart)

        val sharedPreferences: SharedPreferences =
            AccountPreferences.current(this, "GrowthData") ?: return

        btnTrack.setOnClickListener {

            val month =
                etMonth.text.toString().toIntOrNull()

            val weight =
                etWeight.text.toString().toFloatOrNull()

            val height =
                etHeight.text.toString().toFloatOrNull()

            if (
                month != null &&
                month in 1..6 &&
                weight != null &&
                weight.isFinite() &&
                weight > 0f &&
                height != null &&
                height.isFinite() &&
                height > 0f
            ) {

                val editor =
                    sharedPreferences.edit()

                editor.putFloat(
                    "month$month",
                    weight
                )

                editor.putFloat(
                    "height$month",
                    height
                )

                editor.apply()

                Toast.makeText(
                    this,
                    "Growth Data Saved ✅",
                    Toast.LENGTH_SHORT
                ).show()

                showGraph(
                    sharedPreferences,
                    barChart
                )

            } else {

                Toast.makeText(
                    this,
                    "Month must be 1-6; weight and height must be positive numbers.",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        showGraph(
            sharedPreferences,
            barChart
        )
    }

    private fun showGraph(
        sharedPreferences: SharedPreferences,
        barChart: BarChart
    ) {

        val entries =
            ArrayList<BarEntry>()

        for (i in 1..6) {

            val weight =
                sharedPreferences.getFloat(
                    "month$i",
                    0f
                )

            entries.add(
                BarEntry(
                    i.toFloat(),
                    weight
                )
            )
        }

        val dataSet =
            BarDataSet(
                entries,
                "6 Month Baby Growth"
            )

        dataSet.valueTextSize = 14f

        val data =
            BarData(dataSet)

        barChart.data = data

        barChart.description.text =
            "Baby Weight Progress"

        barChart.animateY(1000)

        barChart.invalidate()
    }
}
