package com.example.partyrent

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.clickable
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarDefaults
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.partyrent.ui.screens.Catalogue
import com.example.partyrent.ui.screens.CustomerFeedback
import com.example.partyrent.ui.screens.Home
import com.example.partyrent.ui.screens.NewBooking
import com.example.partyrent.ui.screens.RentalManagement


//List of AppScreens
enum class PartyRentScreen(
    val icon: ImageVector,
    val label: String,
) {
    Home(Icons.Default.Home, "Home"),
    Catalogue(Icons.Default.Menu, "Catalogue"),
    NewBooking(Icons.Default.DateRange, "Booking"),
    RentalManagement(Icons.Default.Edit, "Manage"),
    CustomerFeedback(Icons.Default.Star, "Suggest"),// Changed the purpose of this screen from customer feedback to venue suggestions.
}

//Week 7 Navigator+BackStack
//https://developer.android.com/guide/navigation/backstack
@Composable
fun PartyRentApp(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController()
) {
    val backRoute = navController.currentBackStackEntryAsState()
    val currentRoute = backRoute.value?.destination?.route?.substringBefore("?")
    Scaffold(
        modifier = modifier,
        topBar = {
            if (currentRoute != PartyRentScreen.Home.name) {
                Image(
                    painter = painterResource(R.drawable.makeparty_banner),
                    contentDescription = "returnHome",
                    modifier = Modifier
                        .clickable {
                            navController
                                .popBackStack(
                                    PartyRentScreen.Home.name, inclusive = false
                                )
                        }
                        .fillMaxWidth()
                        .height(100.dp)
                        .statusBarsPadding(),
                    contentScale = ContentScale.Crop
                )
            }
        },
        bottomBar = {
            if (currentRoute != PartyRentScreen.Home.name) {
                //NavBar - https://developer.android.com/develop/ui/compose/components/navigation-bar
                NavigationBar(windowInsets = NavigationBarDefaults.windowInsets) {
                    PartyRentScreen.entries.forEach { destination ->
                        //Fore each app screen
                        NavigationBarItem(
                            selected = currentRoute == destination.name,
                            onClick = {
                                navController.navigate(route = destination.name)
                            },
                            icon = {
                                Icon(
                                    destination.icon,
                                    contentDescription = destination.name
                                )
                            },
                            label = { Text(destination.label) }
                        )
                    }
                }
            }
        }
    ) { contentPadding ->
        //Routes
        NavHost(
            navController = navController,
            startDestination = PartyRentScreen.Home.name,
            modifier = Modifier.padding(contentPadding)
        ) {
            composable(route = PartyRentScreen.Home.name) {
                Home(
                    name = "Party Supplies",

                    onCatalogueClick = {
                        navController.navigate(PartyRentScreen.Catalogue.name)
                    },

                    onNewBookingClick = {
                        navController.navigate(PartyRentScreen.NewBooking.name)
                    },

                    onBookingManagementClick = {
                        navController.navigate(PartyRentScreen.RentalManagement.name)
                    },

                    onCustomerFeedbackClick = {
                        navController.navigate(PartyRentScreen.CustomerFeedback.name)
                    }
                )
            }

            composable(route = PartyRentScreen.Catalogue.name) {
                Catalogue(
                    onNewBookingClick = { placeId ->
                        navController.navigate(
                            "${
                                PartyRentScreen.NewBooking.name
                            }?placeId=$placeId"
                        )
                    }
                )
            }

            composable(
                route = "${PartyRentScreen.NewBooking.name}?placeId={placeId}",
                arguments = listOf(navArgument("placeId") {
                    type = NavType.IntType
                    defaultValue = 0
                })
            ) { backStackEntry ->
                val placeId = backStackEntry.arguments?.getInt("placeId") ?: 0
                NewBooking(placeId = placeId)
            }

            composable(route = PartyRentScreen.RentalManagement.name) {
                RentalManagement()
            }

            composable(route = PartyRentScreen.CustomerFeedback.name) {
                CustomerFeedback()
            }
        }
    }
}