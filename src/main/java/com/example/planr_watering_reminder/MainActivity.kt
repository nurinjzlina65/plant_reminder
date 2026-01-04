package com.example.planr_watering_reminder

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.planr_watering_reminder.AddPlantActivity
import com.example.planr_watering_reminder.DatabaseHelper
import com.example.planr_watering_reminder.PlantAdapter
import com.example.planr_watering_reminder.R
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {

    private lateinit var dbHelper: DatabaseHelper
    private lateinit var adapter: PlantAdapter
    private lateinit var rvPlants: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 1. Initialize Database (Task 2 Foundation)
        dbHelper = DatabaseHelper(this)

        // 2. Initialize UI Components (Task 1)
        rvPlants = findViewById(R.id.rvPlants)
        val fab = findViewById<FloatingActionButton>(R.id.fabAddPlant)

        // 3. Set up RecyclerView Layout Manager
        rvPlants.layoutManager = LinearLayoutManager(this)

        // 4. Initial load of data
        refreshPlantList()

        // 5. FAB Click: Navigate to AddPlantActivity (Task 1)
        fab.setOnClickListener {
            val intent = Intent(this, AddPlantActivity::class.java)
            startActivity(intent)
        }
    }

    /**
     * This function is triggered:
     * - When the app first starts
     * - When returning from AddPlantActivity (via onResume)
     * - When a user clicks the "Watered" button (via Task 3 logic in the Adapter)
     */
    private fun refreshPlantList() {
        // Fetch fresh data from SQLite (Task 2)
        val plants = dbHelper.getAllPlants()

        // Create/Update the Adapter (Task 1 + Task 3)
        // We pass 'refreshPlantList' as a lambda so the Adapter can refresh the UI
        adapter = PlantAdapter(plants, dbHelper) {
            refreshPlantList()
        }

        rvPlants.adapter = adapter
    }

    // This ensures the list updates immediately after you add a new plant
    override fun onResume() {
        super.onResume()
        refreshPlantList()
    }
}