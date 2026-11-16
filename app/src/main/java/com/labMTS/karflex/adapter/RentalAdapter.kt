package com.labMTS.karflex.adapter


import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.labMTS.karflex.R
import com.labMTS.karflex.database.DatabaseHelper
import com.labMTS.karflex.database.Rentals
import java.text.NumberFormat
import java.util.Locale

class RentalAdapter (
    private val rentals: List<Rentals>,
    private val onUpdateClick: (Rentals) -> Unit,
    private val onCancelClick: (Rentals) -> Unit
):  RecyclerView.Adapter<RentalAdapter.RentalViewHolder>(){

    class RentalViewHolder(itemView: View): RecyclerView.ViewHolder(itemView) {
        val ivVehicle: ImageView = itemView.findViewById(R.id.ivVehicle)
        val tvBrand: TextView = itemView.findViewById(R.id.tvBrand)
        val tvModelName: TextView = itemView.findViewById(R.id.tvModelName)
        val tvTotalPrice: TextView = itemView.findViewById(R.id.tvTotalPrice)
        val tvStartDate: TextView = itemView.findViewById(R.id.tvStartDate)
        val tvDuration: TextView = itemView.findViewById(R.id.tvDuration)
        val btnUpdate: Button = itemView.findViewById(R.id.btnUpdate)
        val btnCancel: Button = itemView.findViewById(R.id.btnCancel)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RentalViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_rental, parent, false)
        return RentalViewHolder(view)
    }

    override fun onBindViewHolder(holder: RentalViewHolder, position: Int) {
        val rental = rentals[position]
        val context = holder.itemView.context
        val vehicle = DatabaseHelper(context).getVehicleById(rental.vehicleId)

        holder.tvStartDate.text = "Start date: ${rental.startDate}"
        holder.tvDuration.text = "Duration: ${rental.duration} day(s)"

        if(vehicle != null) {
            holder.tvBrand.text = vehicle.brand
            holder.tvModelName.text = vehicle.modelName

            val formatter  = NumberFormat.getNumberInstance(Locale.forLanguageTag("id-ID"))
            val total = vehicle.pricePerDay.toLong() * rental.duration
            holder.tvTotalPrice.text = context.getString(R.string.price_format, formatter.format(total))

            Glide.with(context).load(vehicle.image).placeholder(R.drawable.ic_logo).error(R.drawable.ic_logo).into(holder.ivVehicle)
        }

        holder.btnUpdate.setOnClickListener { onUpdateClick(rental) }
        holder.btnCancel.setOnClickListener { onCancelClick(rental) }
    }

    override fun getItemCount(): Int {
        return rentals.size
    }
}