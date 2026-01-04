package com.example.planr_watering_reminder

data class Plant(
    val id: Int = -1,
    val name: String,
    val frequencyDays: Int,
    val lastWateredDate: Long // Stored as a Long (milliseconds) for easier math
)