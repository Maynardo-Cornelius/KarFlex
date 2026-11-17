package com.labMTS.karflex.activity

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.EditText
import android.widget.ImageButton
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.labMTS.karflex.R
import com.labMTS.karflex.adapter.RentalHistoryAdapter
import com.labMTS.karflex.database.DatabaseHelper
import com.labMTS.karflex.util.SessionManager

class RentalHistoryActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_rental_history)

        val db = DatabaseHelper(this)
        val userId = SessionManager.getUserId(this)
        val etSearch = findViewById<EditText>(R.id.etSearch)
        val rvHistory = findViewById<RecyclerView>(R.id.rvHistory)
        val tvEmpty = findViewById<TextView>(R.id.tvEmpty)
        val btnBack = findViewById<ImageButton>(R.id.btnBack)

        rvHistory.layoutManager = LinearLayoutManager(this)
        db.updateExpiredRentals()

        fun loadHistory(query: String) {
            val items = db.getRentalHistory(userId, query)
            rvHistory.adapter = RentalHistoryAdapter(items)
            tvEmpty.visibility = if (items.isEmpty()) View.VISIBLE else View.GONE
        }

        loadHistory("")

        etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                loadHistory(s.toString().trim())
            }

            override fun afterTextChanged(s: Editable?) {}
        })

        btnBack.setOnClickListener { finish() }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}
