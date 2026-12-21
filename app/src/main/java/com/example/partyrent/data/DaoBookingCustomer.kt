package com.example.partyrent.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

//https://developer.android.com/training/data-storage/room/accessing-data

@Dao
interface DaoBookingCustomer {
    @Insert
    suspend fun insertBooking(vararg bookings: EntityBooking)

    @Update
    suspend fun updateBooking(vararg booking: EntityBooking)

    @Delete
    suspend fun deleteBooking(booking: EntityBooking)

    @Query("SELECT * FROM customer_form")
    fun getAll(): Flow<List<EntityBooking>>
}

