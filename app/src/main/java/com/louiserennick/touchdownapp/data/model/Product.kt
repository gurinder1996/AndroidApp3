package com.louiserennick.touchdownapp.data.model

import androidx.compose.ui.graphics.Color

data class Product(
    val id: Int,
    val name: String,
    val image: String,
    val price: Int,
    val description: String,
    val color: List<Double>
){
    val red: Double get() = color.getOrNull(0) ?: 0.0
    val green: Double get() = color.getOrNull(1) ?: 0.0
    val blue: Double get() = color.getOrNull(2) ?: 0.0

    val formattedPrice: String get() = "$$price"

    val colorAsColor: Color
        get() = Color(red.toFloat(), green.toFloat(), blue.toFloat())

    //if}
}

