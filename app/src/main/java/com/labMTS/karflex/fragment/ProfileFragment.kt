package com.labMTS.karflex.fragment

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.labMTS.karflex.R
import com.labMTS.karflex.activity.LocationActivity
import com.labMTS.karflex.activity.LoginActivity
import com.labMTS.karflex.activity.RentalHistoryActivity
import com.labMTS.karflex.database.DatabaseHelper
import com.labMTS.karflex.util.SessionManager

class ProfileFragment : Fragment() {

    private lateinit var db: DatabaseHelper

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_profile, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        db = DatabaseHelper(requireContext())

        val tvUsername = view.findViewById<TextView>(R.id.tvUsername)
        val tvPhone = view.findViewById<TextView>(R.id.tvPhone)
        val btnRentalHistory = view.findViewById<Button>(R.id.btnRentalHistory)
        val btnStoreLocation = view.findViewById<Button>(R.id.btnStoreLocation)
        val btnLogout = view.findViewById<Button>(R.id.btnLogout)

        val user = db.getUserById(SessionManager.getUserId(requireContext()))
        if (user == null) {
            logout()
            return
        }

        tvUsername.text = user.username
        tvPhone.text = user.phoneNumber

        btnRentalHistory.setOnClickListener {
            startActivity(Intent(requireContext(), RentalHistoryActivity::class.java))
        }

        btnStoreLocation.setOnClickListener {
            startActivity(Intent(requireContext(), LocationActivity::class.java))
        }

        btnLogout.setOnClickListener { logout() }
    }

    private fun logout() {
        SessionManager.clear(requireContext())
        val intent = Intent(requireContext(), LoginActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
    }
}
