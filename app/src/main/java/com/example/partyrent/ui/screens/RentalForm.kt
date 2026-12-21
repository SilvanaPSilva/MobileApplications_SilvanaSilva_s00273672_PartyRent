package com.example.partyrent.ui.screens
import com.example.partyrent.data.CatalogueDataSource

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items

import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.platform.LocalUriHandler

//week5
//https://m3.material.io/components/text-fields
//https://developer.android.com/reference/kotlin/androidx/compose/material3/TextField.composable

@Composable
fun NewBooking(
    modifier: Modifier = Modifier,
    placeId: Int = 0
) {
    var placesSelectedIds by remember(placeId) {
        mutableStateOf(
            if (placeId != 0) listOf(placeId)
            else listOf<Int>()
        )
    }
    val catalogueList =
        CatalogueDataSource().loadCataloguePlaces().sortedByDescending { it.id == placeId }
    val whatsApp = LocalUriHandler.current
    val total = catalogueList.filter { it.id in placesSelectedIds }.sumOf { it.price }
    var customerName by remember { mutableStateOf("") }
    var contactNumber by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }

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
                        if (customerName.isBlank()) {
                            Text(
                                text = "*Required",
                                color = MaterialTheme.colorScheme.error
                            )
                        }
                    },
                    value = customerName,
                    onValueChange = { customerName = it },
                    modifier = Modifier.fillMaxWidth()
                )
                Row {
                    TextField(
                        label = { Text("Contact Number: ") },
                        supportingText = {
                            if (contactNumber.isBlank()) {
                                Text(
                                    text = "*Required",
                                    color = MaterialTheme.colorScheme.error
                                )
                            }
                        },
                        value = contactNumber,
                        onValueChange = { contactNumber = it },
                        modifier = Modifier.weight(1f)
                    )
                    TextField(
                        label = { Text("Email: ") },
                        supportingText = {
                            if (email.isBlank()) {
                                Text(
                                    text = "*Required",
                                    color = MaterialTheme.colorScheme.error
                                )
                            }
                        },
                        value = email,
                        onValueChange = { email = it },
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
                        onClick = { },
                        enabled = customerName.isNotBlank() &&
                                contactNumber.isNotBlank() &&
                                email.isNotBlank() &&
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
                            placesSelectedIds = placesSelectedIds + place.id
                        } else {
                            placesSelectedIds = placesSelectedIds - place.id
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