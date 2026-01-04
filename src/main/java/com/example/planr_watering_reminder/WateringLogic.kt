package com.example.planr_watering_reminder

import android.graphics.Color
import java.util.concurrent.TimeUnit

object WateringLogic {

    // 1. Calculate how many days are left
    fun getDaysLeft(lastWatered: Long, frequency: Int): Int {
        val nextWaterDate = lastWatered + TimeUnit.DAYS.toMillis(frequency.toLong())
        val diff = nextWaterDate - System.currentTimeMillis()
        return TimeUnit.MILLISECONDS.toDays(diff).toInt()
    }

    // 2. Visual Indicators: Choose the color
    fun getUrgencyColor(daysLeft: Int): Int {
        return when {
            daysLeft < 0 -> Color.RED          // Overdue
            daysLeft <= 1 -> Color.parseColor("#FFA500") // Orange (Due soon)
            else -> Color.parseColor("#4CAF50") // Green (Healthy)
        }
    }

    // 3. Simple Alert Text: Choose the message
    fun getStatusMessage(daysLeft: Int): String {
        return when {
            daysLeft < 0 -> "Overdue by ${Math.abs(daysLeft)} days!"
            daysLeft == 0 -> "Water Today!"
            else -> "Water in $daysLeft days"
        }
    }
}