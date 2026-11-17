package com.labMTS.karflex.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.labMTS.karflex.R
import com.labMTS.karflex.database.RentalHistoryItem

class RentalHistoryAdapter(
    private val items: List<RentalHistoryItem>
) : RecyclerView.Adapter<RentalHistoryAdapter.HistoryViewHolder>() {

    class HistoryViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val ivVehicle: ImageView = itemView.findViewById(R.id.ivVehicle)
        val tvModelName: TextView = itemView.findViewById(R.id.tvModelName)
        val tvBrand: TextView = itemView.findViewById(R.id.tvBrand)
        val tvDuration: TextView = itemView.findViewById(R.id.tvDuration)
        val tvStartDate: TextView = itemView.findViewById(R.id.tvStartDate)
        val tvStatus: TextView = itemView.findViewById(R.id.tvStatus)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HistoryViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_rental_history, parent, false)
        return HistoryViewHolder(view)
    }

    override fun getItemCount(): Int = items.size

    override fun onBindViewHolder(holder: HistoryViewHolder, position: Int) {
        val item = items[position]
        val context = holder.itemView.context

        holder.tvModelName.text = item.modelName
        holder.tvBrand.text = item.brand
        holder.tvDuration.text = "Duration: ${item.duration} day(s)"
        holder.tvStartDate.text = "Start date: ${item.startDate}"
        holder.tvStatus.text = item.status

        val statusColor = if (item.status == "Active") R.color.status_active else R.color.text_gray
        holder.tvStatus.setTextColor(ContextCompat.getColor(context, statusColor))

        Glide.with(context)
            .load(item.image)
            .placeholder(R.drawable.ic_logo)
            .error(R.drawable.ic_logo)
            .into(holder.ivVehicle)
    }
}
