package com.example.partyrent.data

import com.example.partyrent.R

class CatalogueDataSource {
    fun loadCataloguePlaces(): List< Place > = listOf(
        Place(1, "Royal Castle", "Castle", 18000.00, "Malahide", 150, "Diamond Wedding", "Friday: Reception and Dinner. Saturday: Breakfast.", "28/12/2026 - 29/12/2026", R.drawable.place_castle),
        Place(2, "Grand Hotel", "Hotel", 15000.00, "Swords", 120, "Golden Wedding", "Friday: Reception and Dinner. Saturday: Breakfast.", "22/01/2027 - 23/01/2027", R.drawable.place_hotel),
        Place(3, "City Sports Hall", "Gym", 5000.00, "Tallaght", 200, "Birthday Party", "Decoration, Buffet and Entertainment.", "30/01/2027", R.drawable.place_sportshall),
        Place(4, "Rose Garden", "Garden", 9500.00, "Lucan", 80, "Romantic Wedding", "Friday: Garden Ceremony and Dinner. Saturday: Breakfast.", "05/02/2027 - 06/02/2027", R.drawable.place_garden),
        Place(5, "Royal Cathedral", "Cathedral", 10000.00, "Clondalkin", 200, "Royal Wedding", "Wedding Ceremony, Flowers and Choir.", "13/02/2027", R.drawable.place_catedral),
        Place(6, "Holy Mary Chapel", "Chapel", 8500.00, "Sligo", 80, "Holy Communion", "Communion Ceremony and Decoration.", "20/02/2027", R.drawable.place_capela),
        Place(7, "The Golden Harp Pub", "Pub", 5000.00, "Dublin", 80, "Private Reception", "Reception only.", "27/02/2027", R.drawable.place_pub),
    )

    // I changed the booking form, added more fields, and used ChatGPT to suggest sample values for those fields.
}