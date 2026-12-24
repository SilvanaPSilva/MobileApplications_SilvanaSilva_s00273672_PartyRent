package com.example.partyrent.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.partyrent.data.CatalogueDataSource
import com.example.partyrent.data.Place
import com.example.partyrent.ui.RentalViewModel
import kotlinx.coroutines.launch


//week5
//https://m3.material.io/components/text-fields
//https://developer.android.com/codelabs/basic-android-kotlin-compose-viewmodel-and-state
//https://developer.android.com/reference/kotlin/androidx/compose/material3/TextField.composable
//ChatGPT
//https://developer.android.com/develop/ui/compose/side-effects
//https://developer.android.com/develop/ui/compose/components/dialog

//Alert Confirmation Booking
@Composable
fun AlertDialog(
    onConfirmation: () -> Unit,
    onDismissRequest: () -> Unit,
    dialogText: String,
    icon: ImageVector,
) {
    AlertDialog(
        onDismissRequest = {
            onDismissRequest()
        },
        icon = {
            Icon(painter = rememberVectorPainter(icon), contentDescription = "Confirmation Icon")
        },
        text = {
            Text(text = dialogText)
        },
        confirmButton = {
            TextButton(
                onClick = {
                    onConfirmation()
                }
            ) {
                Text("OK!")
            }
        }
    )
}

@Composable
fun NewBooking(
    modifier: Modifier = Modifier,
    placeId: Int = 0,
    rentalViewModel: RentalViewModel = viewModel(factory = RentalViewModel.Factory)
) {
    var showDialog by remember { mutableStateOf(false) }
    val rentalUiState by rentalViewModel.uiState.collectAsState()
    val coroutineScope = rememberCoroutineScope()
    val placesSelectedIds = rentalUiState.placesSelectedIds
    val catalogueList = CatalogueDataSource().loadCataloguePlaces()
        .sortedByDescending { it.id == placeId }
    val whatsApp = LocalUriHandler.current
    val total = calculateTotal(catalogueList,placesSelectedIds)

    LaunchedEffect(placeId) {
        if (placeId != 0 && placeId !in rentalUiState.placesSelectedIds) {
            rentalViewModel.updateSelectedPackage(
                rentalUiState.placesSelectedIds + placeId
            )
        }
    }

    //Card Confirmation booking
    if (showDialog) {
        AlertDialog(
            onConfirmation = { showDialog = false },
            onDismissRequest = { showDialog = false },
            dialogText = "Your booking has been successfully registered",
            icon = Icons.Default.Check
        )
    }

    LazyColumn(modifier = modifier) {
        //Form Header
        stickyHeader {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.surface)
            ) {
                TextField(
                    label = { Text("Customer Name: ") },
                    supportingText = {
                        if (rentalUiState.customerName.isBlank()) {
                            Text(
                                text = "*Required",
                                color = MaterialTheme.colorScheme.error
                            )
                        }
                    },
                    value = rentalUiState.customerName,
                    onValueChange = { rentalViewModel.updateCustomerName(it) },
                    modifier = Modifier.fillMaxWidth()
                )
                Row {
                    TextField(
                        label = { Text("Contact Number: ") },
                        supportingText = {
                            if (rentalUiState.contactNumber.isBlank()) {
                                Text(
                                    text = "*Required",
                                    color = MaterialTheme.colorScheme.error
                                )
                            }
                        },
                        value = rentalUiState.contactNumber,
                        onValueChange = { rentalViewModel.updateContactNumber(it) },
                        modifier = Modifier.weight(1f)
                    )
                    TextField(
                        label = { Text("Email: ") },
                        supportingText = {
                            if (rentalUiState.email.isBlank()) {
                                Text(
                                    text = "*Required",
                                    color = MaterialTheme.colorScheme.error
                                )
                            }
                        },
                        value = rentalUiState.email,
                        onValueChange = { rentalViewModel.updateEmail(it) },
                        modifier = Modifier.weight(1f)
                    )
                }//End Name+Contact Field

                //Total Price
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = "Total: ${"%.2f".format(total)}")

                    Spacer(modifier = Modifier.weight(1f))

                    Button(
                        onClick = {
                            coroutineScope.launch {
                                rentalViewModel.saveBooking()
                                rentalViewModel.resetRental()
                                showDialog = true
                            }
                        },
                        enabled = rentalUiState.customerName.isNotBlank() &&
                                rentalUiState.contactNumber.isNotBlank() &&
                                rentalUiState.email.isNotBlank() &&
                                placesSelectedIds.isNotEmpty(),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 0.dp),
                        modifier = Modifier.height(30.dp)
                    ) {
                        Text(
                            text = "Confirm",
                            textAlign = TextAlign.Center,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Button(
                        onClick = {
                            whatsApp.openUri("https://wa.me/353831208701")
                        },
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 0.dp),
                        modifier = Modifier.height(30.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF25D366),
                            contentColor = Color.Black
                        )
                    ) {
                        Text(
                            text = "Our WhatsApp",
                            textAlign = TextAlign.Center,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }//End Form
        }//End Header

        items(catalogueList) { place ->
            //Checkbox set
            Row {
                Checkbox(
                    checked = place.id in placesSelectedIds,
                    onCheckedChange = { isChecked ->
                        if (isChecked) {
                            rentalViewModel.updateSelectedPackage(placesSelectedIds + place.id)
                        } else {
                            rentalViewModel.updateSelectedPackage(placesSelectedIds - place.id)
                        }
                    }
                )
                //Checkbox list
                Column {
                    Text(text = place.packageName)
                    Text(text = place.name)
                    Text(text = "Address: ${place.address}")
                    Text(text = "Capacity: ${place.capacity}")
                    Text(text = "Period: ${place.period}")
                    Text(text = "€ ${place.price}")
                }
            }
        }
    }

}

//Test
fun calculateTotal(catalogueList: List<Place>, placesSelectedIds: List<Int>): Double {
    return catalogueList.filter { it.id in placesSelectedIds }.sumOf { it.price }
}