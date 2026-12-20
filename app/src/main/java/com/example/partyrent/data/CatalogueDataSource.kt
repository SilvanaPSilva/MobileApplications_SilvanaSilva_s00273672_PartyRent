package com.example.partyrent.data

import com.example.partyrent.R

class CatalogueDataSource {
    fun loadCataloguePlaces(): List< Place > = listOf(
        Place (1, "Royal Castle", "Castle", 800.00, "Malahide", 150, R.drawable.place_castle),
        Place(2, "Grand Hotel", "Hotel", 500.00, "Swords", 120, R.drawable.place_hotel),
        Place(3, "City Sports Hall", "Gym", 250.00, "Tallaght", 200, R.drawable.place_sportshall),
        Place(4, "Rose Garden", "Garden", 850.00, "Lucan", 80, R.drawable.place_garden),
        Place (5, "Royal Cathedral", "Cathedral", 1000.00, "Clondalkin", 200, R.drawable.place_catedral),
        Place (6, "Holy Mary Chapel", "Chapel", 250.00, "Sligo", 80, R.drawable.place_catedral),
        Place (7, "The Golden Harp Pub", "Pub", 500.00, "Dublin", 80, R.drawable.place_pub),
    )
}