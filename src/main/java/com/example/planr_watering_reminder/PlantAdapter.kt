package com.example.planr_watering_reminder

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView

class PlantAdapter(
    private var plants: List<Plant>,
    private val dbHelper: DatabaseHelper,
    private val onUpdate: () -> Unit
) : RecyclerView.Adapter<PlantAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val name: TextView = view.findViewById(R.id.tvPlantName)
        val status: TextView = view.findViewById(R.id.tvWateringStatus)
        val waterBtn: Button = view.findViewById(R.id.btnWatered)
        // Tambah butang delete di sini
        val deleteBtn: ImageButton = view.findViewById(R.id.btnDelete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_plant, parent, false)
        return ViewHolder(view)
    }

    // ... (kod bahagian atas sama) ...

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val plant = plants[position]

        // --- DISPLAY LOGIC ---
        val daysLeft = WateringLogic.getDaysLeft(plant.lastWateredDate, plant.frequencyDays)
        holder.status.text = WateringLogic.getStatusMessage(daysLeft)
        holder.status.setTextColor(WateringLogic.getUrgencyColor(daysLeft))
        holder.name.text = plant.name

        // --- BUTTON WATERED ---
        holder.waterBtn.setOnClickListener {
            dbHelper.updateWateredDate(plant.id, System.currentTimeMillis())
            Toast.makeText(holder.itemView.context, "Watered ${plant.name}!", Toast.LENGTH_SHORT).show()
            onUpdate()
        }

        // --- BUTTON DELETE (DENGAN CONFIRMATION) ---
        holder.deleteBtn.setOnClickListener {
            // 1. Tunjukkan dialog pengesahan
            android.app.AlertDialog.Builder(holder.itemView.context)
                .setTitle("Delete Plant")
                .setMessage("Are you sure you want to delete ${plant.name}?")
                .setPositiveButton("Yes") { _, _ ->
                    // 2. Padam dari Database kalau user tekan "Yes"
                    dbHelper.deletePlant(plant.id)

                    // 3. Refresh list
                    onUpdate()

                    Toast.makeText(holder.itemView.context, "${plant.name} deleted", Toast.LENGTH_SHORT).show()
                }
                .setNegativeButton("No", null) // Tutup dialog kalau tekan "No"
                .show()
        }
    }

    override fun getItemCount() = plants.size
}