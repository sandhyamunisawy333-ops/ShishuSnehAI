package com.example.shishusnehai

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import androidx.core.app.NotificationCompat

class NotificationHelper(
    private val context: Context
) {

    private val channelId =
        "vaccination_channel"

    fun showNotification() {

        val manager =
            context.getSystemService(
                Context.NOTIFICATION_SERVICE
            ) as NotificationManager

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {

            val channel =
                NotificationChannel(
                    channelId,
                    "Vaccination Reminder",
                    NotificationManager.IMPORTANCE_HIGH
                )

            manager.createNotificationChannel(
                channel
            )
        }

        val notification =
            NotificationCompat.Builder(
                context,
                channelId
            )

                .setSmallIcon(
                    R.mipmap.ic_launcher
                )

                .setContentTitle(
                    "Vaccination Reminder 💉"
                )

                .setContentText(
                    "Baby vaccination is due today!"
                )

                .setPriority(
                    NotificationCompat.PRIORITY_HIGH
                )

                .build()

        manager.notify(
            1,
            notification
        )
    }
}