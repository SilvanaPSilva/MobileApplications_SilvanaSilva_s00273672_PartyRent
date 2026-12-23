package com.example.partyrent.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.partyrent.data.CatalogueDataSource
import com.example.partyrent.data.EntityBooking
import com.example.partyrent.ui.RentalViewModel
import kotlinx.coroutines.launch

// https://github.com/google-developer-training/basic-android-kotlin-compose-training-inventory-app/blob/main/app/src/main/java/com/example/inventory/ui/home/HomeScreen.kt
//https://kotlinlang.org/docs/collection-elements.html
//https://kotlinlang.org/docs/collection-parts.html
//https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/find.html
//https://developer.android.com/develop/ui/compose/components/dialog

@Composable
fun RentalManagement(
    modifier: Modifier = Modifier,
    rentalViewModel: RentalViewModel = viewModel(factory = RentalViewModel.Factory)
) {
    //WorkerManagement
    val bookingList by rentalViewModel.bookingList.collectAsState()
    val context = LocalContext.current
    Column {
        Text("Total Bookings: ${bookingList.size}")

    InventoryBookingList(
        rentalViewModel = rentalViewModel,
        bookingList = bookingList,
        modifier = modifier
    )
    }
}


@Composable
private fun InventoryBookingList(
    rentalViewModel: RentalViewModel,
    bookingList: List<EntityBooking>,
    modifier: Modifier = Modifier
) {
    LazyColumn(modifier = modifier) {
        items(items = bookingList, key = { it.id }) { booking ->
            InventoryBookingCard(booking = booking, rentalViewModel = rentalViewModel)
        }
    }
}

@Composable
private fun InventoryBookingCard(
    rentalViewModel: RentalViewModel,
    booking: EntityBooking,
    modifier: Modifier = Modifier,
) {
    val catalogueList = CatalogueDataSource().loadCataloguePlaces()
    val `package` = catalogueList.find { it.id == booking.placeId }
    val coroutineScope = rememberCoroutineScope()
    var isEditing by remember { mutableStateOf(false) }
    var showEditCustomerName by remember { mutableStateOf(booking.customerName) }
    var showEditContactNumber by remember { mutableStateOf(booking.contactNumber) }
    var showEditEmail by remember { mutableStateOf(booking.email) }

    //var showEditDialog by remember {mutableStateOf(false)}
    Card(
        modifier = modifier, elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxWidth()
            ) {
                if (isEditing) {
                    TextField(
                        value = showEditCustomerName,
                        onValueChange = { showEditCustomerName = it },
                        label = { Text("Customer Name") }
                    )
                    TextField(
                        value = showEditContactNumber,
                        onValueChange = { showEditContactNumber = it },
                        label = { Text("Contact number") }
                    )
                    TextField(
                        value = showEditEmail,
                        onValueChange = { showEditEmail = it },
                        label = { Text("Email") }
                    )

                } else {
                    Text(
                        text = booking.customerName,
                        style = MaterialTheme.typography.titleLarge,
                    )
                    Text(
                        text = "${booking.contactNumber}\n${booking.email}",
                        style = MaterialTheme.typography.titleMedium
                    )
                }
            }
            Text(
                text = `package`?.packageName ?: "",
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                text = `package`?.name ?: "",
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                text = "${`package`?.price}",
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                text = `package`?.period ?: "",
                style = MaterialTheme.typography.titleMedium
            )

            Row {
                if (isEditing) {
                    TextButton(onClick = {
                        coroutineScope.launch {
                            val updateBooking = booking.copy(
                                customerName = showEditCustomerName,
                                contactNumber = showEditContactNumber,
                                email = showEditEmail
                            )
                            rentalViewModel.updateInventoryBooking(updateBooking)
                            isEditing = false
                        }
                    }) { Text("Save") }
                    TextButton(onClick = { isEditing = false }) { Text("Cancel") }

                } else {
                    TextButton(onClick = {
                        showEditCustomerName = booking.customerName
                        showEditContactNumber = booking.contactNumber
                        showEditEmail = booking.email
                        isEditing = true
                    }
                    ) { Text("Edit") }
                    TextButton(onClick = {
                        coroutineScope.launch {
                            rentalViewModel.deleteBooking(booking)
                        }
                    }) { Text("Delete") }
                }

            }
        }
    }
}




