package com.labMTS.karflex.fragment

import android.os.Bundle
import android.text.InputType
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.FrameLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.labMTS.karflex.R
import com.labMTS.karflex.adapter.RentalAdapter
import com.labMTS.karflex.database.DatabaseHelper
import com.labMTS.karflex.database.Rentals

class MyRentalFragment : Fragment() {

    private lateinit var rvRentals: RecyclerView
    private lateinit var tvEmpty: TextView
    private lateinit var db: DatabaseHelper

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_my_rental, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        db = DatabaseHelper(requireContext())
        rvRentals = view.findViewById(R.id.rvRentals)
        tvEmpty = view.findViewById(R.id.tvEmpty)
        rvRentals.layoutManager = LinearLayoutManager(requireContext())
    }

    override fun onResume() {
        super.onResume()
        loadRentals()
    }

    private fun loadRentals() {
        db.updateExpiredRentals()

        val userId = requireContext().getSharedPreferences("KarflexPrefs", android.content.Context.MODE_PRIVATE).getInt("userId", -1)
        val rentals = db.getActiveRentals(userId)

        tvEmpty.visibility = if (rentals.isEmpty()) View.VISIBLE else View.GONE

        rvRentals.adapter = RentalAdapter(
            rentals, onUpdateClick = {rental -> showUpdateDialog(rental)}, onCancelClick = {rental -> showCancelDialog(rental)}
        )
    }

    private fun showUpdateDialog(rental: Rentals) {
        val etDuration = EditText(requireContext())
        etDuration.inputType = InputType.TYPE_CLASS_NUMBER
        etDuration.hint = "New Duration (days)"
        etDuration.setText(rental.duration.toString())

        val container = FrameLayout(requireContext())
        val padding = (20 * resources.displayMetrics.density).toInt()
        container.setPadding(padding, padding / 2, padding, 0)
        container.addView(etDuration)

        AlertDialog.Builder(requireContext())
            .setTitle("Update Duration")
            .setView(container)
            .setPositiveButton("Update") { _,_ ->
                val durationText = etDuration.text.toString().trim()
                val newDuration = durationText.toIntOrNull()

                when {
                    durationText.isEmpty() ->
                        Toast.makeText(requireContext(), "Duration must be filled", Toast.LENGTH_SHORT).show()
                    newDuration == null ->
                        Toast.makeText(requireContext(), "Duration must be a number", Toast.LENGTH_SHORT).show()
                    newDuration <= 0 ->
                        Toast.makeText(requireContext(), "Duration must be more than 0", Toast.LENGTH_SHORT).show()
                    else -> {
                        if(db.updateRentalDuration(rental.rentalId, newDuration)) {
                            Toast.makeText(requireContext(), "Rental updated", Toast.LENGTH_SHORT).show()
                            loadRentals()
                        } else {
                            Toast.makeText(requireContext(), "Update Failed", Toast.LENGTH_SHORT).show()
                        }
                    }
                }
            }
            .setNegativeButton("Back", null)
            .show()
    }

    private fun showCancelDialog(rental: Rentals) {
        AlertDialog.Builder(requireContext())
            .setTitle("Cancel Rental")
            .setMessage("Are you sure you want to cancel this rental?")
            .setPositiveButton("Yes") { _,_ ->
                if(db.deleteRental(rental.rentalId)) {
                    Toast.makeText(requireContext(), "Rental cancelled", Toast.LENGTH_SHORT).show()
                    loadRentals()
                } else {
                    Toast.makeText(requireContext(), "Cancel Failed", Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("Back", null)
            .show()
    }
}