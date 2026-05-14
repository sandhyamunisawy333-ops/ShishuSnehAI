package com.example.shishusnehai

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

class HomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        val btnEmergency =
            findViewById<Button>(R.id.btnEmergency)

        val btnVaccination =
            findViewById<Button>(R.id.btnVaccination)

        val btnGrowth =
            findViewById<Button>(R.id.btnGrowth)

        val btnAiTips =
            findViewById<Button>(R.id.btnAiTips)

        val btnMilestone =
            findViewById<Button>(R.id.btnMilestone)

        val btnProfile =
            findViewById<Button>(R.id.btnProfile)

        val bottomNavigation =
            findViewById<BottomNavigationView>(
                R.id.bottomNavigation
            )

        btnEmergency.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    EmergencyActivity::class.java
                )
            )
        }

        btnVaccination.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    VaccinationActivity::class.java
                )
            )
        }

        btnGrowth.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    GrowthActivity::class.java
                )
            )
        }

        btnAiTips.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    AiTipsActivity::class.java
                )
            )
        }

        btnMilestone.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    MilestoneActivity::class.java
                )
            )
        }

        btnProfile.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    ProfileActivity::class.java
                )
            )
        }

        bottomNavigation.setOnItemSelectedListener {

            when (it.itemId) {

                R.id.nav_home -> {

                    true
                }

                R.id.nav_growth -> {

                    startActivity(
                        Intent(
                            this,
                            GrowthActivity::class.java
                        )
                    )

                    true
                }

                R.id.nav_vaccine -> {

                    startActivity(
                        Intent(
                            this,
                            VaccinationActivity::class.java
                        )
                    )

                    true
                }

                R.id.nav_profile -> {

                    startActivity(
                        Intent(
                            this,
                            ProfileActivity::class.java
                        )
                    )

                    true
                }

                else -> false
            }
        }
    }
}