package com.example.planr_watering_reminder

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import com.example.planr_watering_reminder.PlantContract.PlantEntry

class DatabaseHelper(context: Context) : SQLiteOpenHelper(
    context, PlantContract.DATABASE_NAME, null, PlantContract.DATABASE_VERSION
) {

    override fun onCreate(db: SQLiteDatabase) {
        val createTable = """
            CREATE TABLE ${PlantEntry.TABLE_NAME} (
                ${PlantEntry.COLUMN_ID} INTEGER PRIMARY KEY AUTOINCREMENT,
                ${PlantEntry.COLUMN_NAME} TEXT,
                ${PlantEntry.COLUMN_FREQUENCY} INTEGER,
                ${PlantEntry.COLUMN_LAST_WATERED} LONG
            )
        """.trimIndent()
        db.execSQL(createTable)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS ${PlantEntry.TABLE_NAME}")
        onCreate(db)
    }

    // --- INSERT A PLANT ---
    fun addPlant(plant: Plant): Long {
        val db = this.writableDatabase
        val values = ContentValues().apply {
            put(PlantEntry.COLUMN_NAME, plant.name)
            put(PlantEntry.COLUMN_FREQUENCY, plant.frequencyDays)
            put(PlantEntry.COLUMN_LAST_WATERED, plant.lastWateredDate)
        }
        return db.insert(PlantEntry.TABLE_NAME, null, values)
    }

    // --- GET ALL PLANTS ---
    fun getAllPlants(): List<Plant> {
        val plantList = mutableListOf<Plant>()
        val db = this.readableDatabase
        val cursor = db.rawQuery("SELECT * FROM ${PlantEntry.TABLE_NAME}", null)

        if (cursor.moveToFirst()) {
            do {
                val plant = Plant(
                    cursor.getInt(cursor.getColumnIndexOrThrow(PlantEntry.COLUMN_ID)),
                    cursor.getString(cursor.getColumnIndexOrThrow(PlantEntry.COLUMN_NAME)),
                    cursor.getInt(cursor.getColumnIndexOrThrow(PlantEntry.COLUMN_FREQUENCY)),
                    cursor.getLong(cursor.getColumnIndexOrThrow(PlantEntry.COLUMN_LAST_WATERED))
                )
                plantList.add(plant)
            } while (cursor.moveToNext())
        }
        cursor.close()
        return plantList
    }

    // --- UPDATE WATERED DATE ---
    fun updateWateredDate(plantId: Int, newDate: Long) {
        val db = this.writableDatabase
        val values = ContentValues().apply {
            put(PlantEntry.COLUMN_LAST_WATERED, newDate)
        }
        db.update(PlantEntry.TABLE_NAME, values, "${PlantEntry.COLUMN_ID}=?", arrayOf(plantId.toString()))
    }

    // --- NEW: DELETE A PLANT ---
    fun deletePlant(plantId: Int): Int {
        val db = this.writableDatabase
        // Menghapus baris berdasarkan ID yang unik
        return db.delete(
            PlantEntry.TABLE_NAME,
            "${PlantEntry.COLUMN_ID}=?",
            arrayOf(plantId.toString())
        )
    }
}