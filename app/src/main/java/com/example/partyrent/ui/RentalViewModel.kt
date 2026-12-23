package com.example.partyrent.ui

import com.example.partyrent.data.EntityBooking
import com.example.partyrent.data.RepositoryBookingCustomer
import com.example.partyrent.PartyRentApplication

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory
import androidx.lifecycle.viewModelScope

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlin.collections.emptyList
import kotlinx.coroutines.flow.stateIn


//Week6, pag 24, 25
//https://kotlinlang.org/docs/data-classes.html
//https://raw.githubusercontent.com/google-developer-training/basic-android-kotlin-compose-training-inventory-app/main/app/src/main/java/com/example/inventory/ui/AppViewModelProvider.kt
//ChatGPT

// Rental UI state
data class RentalUiState(
    val customerName: String = "",
    val contactNumber: String = "",
    val email: String = "",
    val placesSelectedIds: List<Int> = emptyList()
)

class RentalViewModel(
    private val bookingRepository: RepositoryBookingCustomer
) : ViewModel() {
    private val _uiState = MutableStateFlow(RentalUiState())
    val uiState: StateFlow<RentalUiState> = _uiState.asStateFlow()

    //Clean
    fun resetRental() {
        _uiState.value = RentalUiState()
    }

    //Update Customer Name
    fun updateCustomerName(customerName: String) {
        _uiState.value = _uiState.value.copy(customerName = customerName)
    }

    //Update Contact Number
    fun updateContactNumber(contactNumber: String) {
        _uiState.value = _uiState.value.copy(contactNumber = contactNumber)
    }

    //Update Email
    fun updateEmail(email: String) {
        _uiState.value = _uiState.value.copy(email = email)
    }

    //Update Selected Package
    fun updateSelectedPackage(placesSelectedIds: List<Int>) {
        _uiState.value = _uiState.value.copy(placesSelectedIds = placesSelectedIds)
    }

    //chatGPT
    companion object {
        val Factory = viewModelFactory {
            initializer {
                val application =
                    this[AndroidViewModelFactory.APPLICATION_KEY] as PartyRentApplication
                RentalViewModel(application.container.bookingRepository)
            }
        }
    }

    suspend fun saveBooking() {
        val booking = _uiState.value
        val currentDate = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(Date())
        for (placeId in booking.placesSelectedIds) {
            val entity = EntityBooking(
                customerName = booking.customerName,
                contactNumber = booking.contactNumber,
                email = booking.email,
                placeId = placeId,
                bookingDate = currentDate
            )
            bookingRepository.insertItem(entity)
        }
    }

    /** * Reduces the item quantity by one and update the [ItemsRepository]'s data source. */
    suspend fun updateInventoryBooking(booking: EntityBooking) {
            bookingRepository.updateItem(booking)
    }

    suspend fun deleteBooking(booking: EntityBooking) {
        bookingRepository.deleteItem(booking)
    }

    //ChatGPT
    // Read Bookings
    val bookingList: StateFlow<List<EntityBooking>> =
        bookingRepository.getAllItemsStream().stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000L),
            initialValue = emptyList()
        )
}



