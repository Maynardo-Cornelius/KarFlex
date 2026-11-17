package com.labMTS.karflex.database

data class RentalHistoryItem(
    val rentalId: Int,
    val modelName: String,
    val brand: String,
    val image: String,
    val duration: Int,
    val startDate: String,
    val status: String
)
