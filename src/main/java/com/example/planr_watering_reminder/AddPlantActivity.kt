package com.example.planr_watering_reminder

import android.app.DatePickerDialog
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.util.*

class AddPlantActivity : AppCompatActivity() {

    private lateinit var dbHelper: DatabaseHelper
    private var lastWateredTimestamp: Long = System.currentTimeMillis()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_plant)

        dbHelper = DatabaseHelper(this)

        val etName = findViewById<EditText>(R.id.etPlantName)
        val etFreq = findViewById<EditText>(R.id.etFrequency)
        val btnPickDate = findViewById<Button>(R.id.btnPickDate)
        val tvDate = findViewById<TextView>(R.id.tvSelectedDate)
        val btnSave = findViewById<Button>(R.id.btnSavePlant)

        // 1. DATE PICKER LOGIC
        btnPickDate.setOnClickListener {
            val calendar = Calendar.getInstance()
            val datePicker = DatePickerDialog(this, { _, year, month, day ->
                val selectedCalendar = Calendar.getInstance()
                selectedCalendar.set(year, month, day)

                // Save the selection as a Long for the Database
                lastWateredTimestamp = selectedCalendar.timeInMillis
                tvDate.text = "Selected: $day/${month + 1}/$year"
            }, calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH))

            datePicker.show()
        }

        // 2. SAVE BUTTON LOGIC (Connecting Task 1 to Task 2)
        btnSave.setOnClickListener {
            val name = etName.text.toString().trim()
            val freqString = etFreq.text.toString().trim()

            if (name.isEmpty() || freqString.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val frequency = freqString.toInt()

            // Create the Plant object using the data from the screen
            val newPlant = Plant(
                name = name,
                frequencyDays = frequency,
                lastWateredDate = lastWateredTimestamp
            )

            // Use the DatabaseHelper from Phase 1 to save
            val result = dbHelper.addPlant(newPlant)

            if (result != -1L) {
                Toast.makeText(this, "$name added successfully!", Toast.LENGTH_SHORT).show()
                finish() // Close this screen and go back
            } else {
                Toast.makeText(this, "Error saving plant", Toast.LENGTH_SHORT).show()
            }
        }
    }
}