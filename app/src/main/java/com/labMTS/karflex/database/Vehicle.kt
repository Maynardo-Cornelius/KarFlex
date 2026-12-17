package com.labMTS.karflex.database

import com.labMTS.karflex.R

data class Vehicle(
    val vehicleId: Int,
    val modelName: String,
    val type: String,
    val brand: String,
    val pricePerDay: Int,
    val transmission: String,
    val image: String,
    val description: String
)

fun vehicleImageRes(image: String): Int = when (image.substringBefore('.').lowercase()) {
    "honda" -> R.drawable.vehicle_honda
    "yamaha" -> R.drawable.vehicle_yamaha
    "avanza" -> R.drawable.vehicle_avanza
    "brio" -> R.drawable.vehicle_brio
    else -> R.drawable.ic_logo
}
