package com.example.partyrent.data

import androidx.annotation.DrawableRes

data class Place(
    val id: Int,
    val name: String,
    val type: String,
    val price: Double,
    val address: String,
    val capacity: Int,
    @DrawableRes val imageResourceId: Int
)