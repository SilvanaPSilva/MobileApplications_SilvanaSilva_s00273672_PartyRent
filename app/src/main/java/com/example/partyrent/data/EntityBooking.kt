package com.example.partyrent.data
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "customer_form")
data class EntityBooking(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val customerName: String,
    val contactNumber: String,
    val email: String,
    val placeId: Int,
    val bookingDate: String
)