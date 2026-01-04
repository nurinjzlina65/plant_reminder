package com.example.planr_watering_reminder

object PlantContract {
    const val DATABASE_NAME = "PlantCare.db"
    const val DATABASE_VERSION = 1

    object PlantEntry {
        const val TABLE_NAME = "plants"
        const val COLUMN_ID = "id"
        const val COLUMN_NAME = "name"
        const val COLUMN_FREQUENCY = "frequency"
        const val COLUMN_LAST_WATERED = "last_watered"
    }
}