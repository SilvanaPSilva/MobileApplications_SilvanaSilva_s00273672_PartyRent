package com.example.partyrent.ui.screens

import com.example.partyrent.ui.theme.PartyRentTheme
import com.example.partyrent.R

import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.sp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll

import androidx.compose.material3.Text
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

//https://developer.android.com/reference/kotlin/androidx/compose/material3/Card.composable
//https://developer.android.com/reference/kotlin/androidx/compose/material3/Button.composable
@Composable
fun Home(
    name: String,
    modifier: Modifier = Modifier,
    onCatalogueClick: () -> Unit = { },
    onNewBookingClick: () -> Unit = { },
    onBookingManagementClick: () -> Unit = { },
    onCustomerFeedbackClick: () -> Unit = { },
) {
    BoxWithConstraints(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 5.dp),
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .heightIn(min = maxHeight)
                .fillMaxHeight()
        ) {
            Box {
                Image(
                    painter = painterResource(R.drawable.makeparty_banner),
                    contentDescription = "logo",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(65.dp),
                    contentScale = ContentScale.Crop
                )
            }
            //Catalogue
            Box {
                Image(
                    painter = painterResource(R.drawable.catalogue_products),
                    contentDescription = "Catalogue",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(194.dp)
                        .clip(RoundedCornerShape(16.dp)),
                    contentScale = ContentScale.Crop
                )
                //Navigation Buttons
                Button(
                    onClick = onCatalogueClick,
                    modifier = Modifier
                        .align(Alignment.Center)
                        .shadow(
                            elevation = 12.dp,
                            shape = RoundedCornerShape(50)
                        ),
                    elevation = ButtonDefaults.buttonElevation(
                        defaultElevation = 16.dp,
                        pressedElevation = 10.dp
                    )
                ) {
                    Text(
                        text = "Catalogue",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                //
                Column(
                    verticalArrangement = Arrangement.Top,
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.weight(1f)
                ) {
                    Box {
                        Image(
                            painter = painterResource(R.drawable.calendar),
                            contentDescription = "New Booking",
                            modifier = Modifier
                                .fillMaxWidth()
                                .aspectRatio(0.53f)
                                .clip(RoundedCornerShape(16.dp)),
                            contentScale = ContentScale.Crop
                        )
                        //Navigation Buttons
                        Button(
                            onClick = onNewBookingClick,
                            modifier = Modifier
                                .align(Alignment.Center)
                                .shadow(
                                    elevation = 12.dp,
                                    shape = RoundedCornerShape(50)
                                ),
                            elevation = ButtonDefaults.buttonElevation(
                                defaultElevation = 16.dp,
                                pressedElevation = 10.dp
                            )
                        ) {
                            Text(
                                text = "New Booking",
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                }

                Column(
                    verticalArrangement = Arrangement.Top,
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.weight(1f)
                ) {
                    Box {
                        Image(
                            painter = painterResource(R.drawable.goldencalendar),
                            contentDescription = "Management Booking",
                            modifier = Modifier
                                .fillMaxWidth()
                                .aspectRatio(0.53f)
                                .clip(RoundedCornerShape(16.dp)),
                            contentScale = ContentScale.Crop
                        )
                        //Navigation Buttons
                        Button(
                            onClick = onBookingManagementClick,
                            modifier = Modifier
                                .align(Alignment.Center)
                                .shadow(
                                    elevation = 12.dp,
                                    shape = RoundedCornerShape(50)
                                ),
                            elevation = ButtonDefaults.buttonElevation(
                                defaultElevation = 16.dp,
                                pressedElevation = 10.dp
                            )
                        ) {
                            Text(
                                text = "Management Booking",
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }

            }

            Box {
                Image(
                    painter = painterResource(R.drawable.feedbackpurple),
                    contentDescription = "Customer Feedback",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(194.dp)
                        .clip(RoundedCornerShape(16.dp)),
                    contentScale = ContentScale.Crop
                )
                //Navigation Buttons
                Button(
                    onClick = onCustomerFeedbackClick,
                    modifier = Modifier
                        .align(Alignment.Center)
                        .shadow(
                            elevation = 12.dp,
                            shape = RoundedCornerShape(50)
                        ),
                    elevation = ButtonDefaults.buttonElevation(
                        defaultElevation = 16.dp,
                        pressedElevation = 10.dp
                    )
                ) {
                    Text(
                        text = "Can't find your perfect venue?\n Suggest one!",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun HomePreview() {
    PartyRentTheme {
        Home("Party Supplies")
    }
}