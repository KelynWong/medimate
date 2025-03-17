package com.example.medimate.ui.home

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import java.time.LocalDate
import java.util.Calendar
import com.example.medimate.model.TimeOfDay

object NotificationHelper {
    private const val CHANNEL_ID = "my_channel_id"

    fun createNotificationChannel(context: Context) {
        val channel = NotificationChannel(
            CHANNEL_ID,
            "My Channel",
            NotificationManager.IMPORTANCE_DEFAULT
        ).apply { description = "Channel for test notifications" }

        val notificationManager =
            context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        notificationManager.createNotificationChannel(channel)
    }

    fun sendNotification(context: Context, homeViewModel: HomeViewModel) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(
                    context, Manifest.permission.POST_NOTIFICATIONS
                ) != PackageManager.PERMISSION_GRANTED
            ) {
                // Permission not granted, return
                return
            }
        }

        val timePeriod = getCurrentTimePeriod()
        val currentDate = LocalDate.now()
        val tasks = when (timePeriod) {
            "morning" -> homeViewModel.getTasksForDateAndTimePeriod(currentDate, TimeOfDay.Morning)
            "afternoon" -> homeViewModel.getTasksForDateAndTimePeriod(currentDate, TimeOfDay.Afternoon)
            "night" -> homeViewModel.getTasksForDateAndTimePeriod(currentDate, TimeOfDay.Night)
            else -> emptyList()
        }

        val taskList = tasks.joinToString(", ") { it.title }
        val contentTitle = "Your $timePeriod reminder for $currentDate!"
        val contentText = taskList

        val notification = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle(contentTitle)
            .setContentText(contentText)
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .build()

        NotificationManagerCompat.from(context).notify(1, notification)
    }

    private fun getCurrentTimePeriod(): String {
        val calendar = Calendar.getInstance()
        val hour = calendar.get(Calendar.HOUR_OF_DAY)
        return when {
            hour in 4 until 12 -> "morning"
            hour in 12 until 19 -> "afternoon"
            else -> "night"
        }
    }
}
