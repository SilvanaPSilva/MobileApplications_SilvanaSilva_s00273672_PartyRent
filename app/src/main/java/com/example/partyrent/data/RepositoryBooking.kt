package com.example.partyrent.data

import kotlinx.coroutines.flow.Flow

//https://developer.android.com/codelabs/basic-android-kotlin-compose-persisting-data-room

interface RepositoryBookingCustomer {
    /**Retrieve all the items from the the given data source. */
    fun getAllItemsStream(): Flow<List<EntityBooking>>

    /** Insert item in the data source */
    suspend fun insertItem(booking: EntityBooking)

    /** Update item in the data source */
    suspend fun updateItem(booking: EntityBooking)

    /** Delete item from the data source */
    suspend fun deleteItem(booking: EntityBooking)

}

class OfflineBookingCustomerRepository(private val bookingDao: DaoBookingCustomer) :
    RepositoryBookingCustomer {
    override fun getAllItemsStream(): Flow<List<EntityBooking>> = bookingDao.getAll()

    override suspend fun insertItem(booking: EntityBooking) = bookingDao.insertBooking(booking)

    override suspend fun updateItem(booking: EntityBooking) = bookingDao.updateBooking(booking)

    override suspend fun deleteItem(booking: EntityBooking) = bookingDao.deleteBooking(booking)
}

