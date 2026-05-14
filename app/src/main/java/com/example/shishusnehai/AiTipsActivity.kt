package com.example.shishusnehai

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class AiTipsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ai_tips)

        val btnGenerateTips =
            findViewById<Button>(R.id.btnGenerateTips)

        val btnKannadaTips =
            findViewById<Button>(R.id.btnKannadaTips)

        val txtTips =
            findViewById<TextView>(R.id.txtTips)

        btnGenerateTips.setOnClickListener {

            val tips = """

👶 Feed baby healthy food regularly

💧 Keep baby hydrated

😴 Ensure proper sleep for healthy growth

🧼 Maintain hygiene and cleanliness

💉 Follow vaccination schedule properly

❤️ Visit doctor for regular checkups

            """.trimIndent()

            txtTips.text = tips
        }

        btnKannadaTips.setOnClickListener {

            val kannadaTips = """

👶 ಮಗುವಿಗೆ ಆರೋಗ್ಯಕರ ಆಹಾರ ನೀಡಿ

💧 ಮಗುವಿಗೆ ಸಾಕಷ್ಟು ನೀರು ನೀಡಿ

😴 ಮಗುವಿಗೆ ಸರಿಯಾದ ನಿದ್ರೆ ಅಗತ್ಯ

🧼 ಸ್ವಚ್ಛತೆ ಕಾಪಾಡಿ

💉 ಸಮಯಕ್ಕೆ ಸರಿಯಾಗಿ ಲಸಿಕೆ ನೀಡಿ

❤️ ನಿಯಮಿತವಾಗಿ ವೈದ್ಯರನ್ನು ಭೇಟಿ ಮಾಡಿ

            """.trimIndent()

            txtTips.text = kannadaTips
        }
    }
}