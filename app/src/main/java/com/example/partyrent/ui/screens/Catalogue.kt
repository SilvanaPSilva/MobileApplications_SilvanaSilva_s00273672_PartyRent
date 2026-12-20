package com.example.partyrent.ui.screens
import com.example.partyrent.data.CatalogueDataSource
import com.example.partyrent.data.Place
import com.example.partyrent.ui.theme.PartyRentTheme

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button

import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text

import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun Catalogue(modifier: Modifier = Modifier,
              onNewBookingClick: () -> Unit = {}
) {
    //List from CatalogueSource
    val catalogueList = CatalogueDataSource().loadCataloguePlaces()
    LazyColumn(modifier = modifier) {
        items(catalogueList) { place ->
            CatalogueCard(
                place = place,
                modifier = Modifier.padding(8.dp),
                onNewBookingClick = onNewBookingClick
            )
        }
    }
}

//https://developer.android.com/develop/ui/compose/components/card#elevated
@Composable
fun CatalogueCard(
    place: Place,
    modifier: Modifier = Modifier,
    onNewBookingClick: () -> Unit = {}
) {
    ElevatedCard(
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
        modifier = modifier.fillMaxWidth()
    ) {
        Column {
            Image(
                painter = painterResource(place.imageResourceId),
                contentDescription = place.name,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp),
                contentScale = ContentScale.Crop
            )
            Row (modifier = Modifier.height(IntrinsicSize.Min))
           {
                Column(modifier = Modifier.weight(1f)
                    .fillMaxHeight()
                    .background(Color(0xFFE3F2FD))
                )  {
                    Text(
                        text = place.name,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(
                            start = 12.dp,
                            end = 12.dp,
                            top = 8.dp,
                            bottom = 2.dp
                        ),
                        textAlign = TextAlign.Center,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color.Black,
                        style = MaterialTheme.typography.headlineSmall
                    )
                    Button(
                        onClick = onNewBookingClick,
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 0.dp),
                        modifier = Modifier
                            .align(Alignment.CenterHorizontally)
                            .height(30.dp)
                            .shadow(
                                elevation = 12.dp,
                                shape = RoundedCornerShape(50)
                            )
                    ) {
                        Text(
                            text = "Booking Now",
                            textAlign = TextAlign.Center,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "${place.type}\n" +
                                "Capacity: ${place.capacity}\n" +
                                "Price: ${place.price}\n" +
                                "Local: ${place.address}",
                        modifier = Modifier.padding(start = 12.dp, end = 12.dp, bottom = 2.dp),
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CatalogueCardPreview() {
    PartyRentTheme {
        CatalogueCard(
            place = CatalogueDataSource().loadCataloguePlaces()[0]
        )
    }
}