package com.example.partyrent.data
import androidx.annotation.DrawableRes



data class Place(
    val id: Int,
    val name: String,
    val type: String,
    val price: Double,
    val address: String,
    val capacity: Int,
    val packageName: String,
    val description: String,
    val period: String,
    @DrawableRes val imageResourceId: Int
)