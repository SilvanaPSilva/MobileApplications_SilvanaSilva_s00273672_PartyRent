package com.example.partyrent.data
import android.content.Context
//https://github.com/google-developer-training/basic-android-kotlin-compose-training-inventory-app/blob/main/app/src/main/java/com/example/inventory/data/AppContainer.kt

/*** App container for Dependency injection.*/
interface AppContainer {
    //Interface RepositoryBookingCustomer
    val bookingRepository: RepositoryBookingCustomer
}

/** [AppContainer] implementation that provides instance of [OfflineBookingCustomerRepository]*/
class AppDataContainer(private val context: Context) : AppContainer {
    /** * Implementation for [RepositoryBookingCustomer]  */
    override val bookingRepository: RepositoryBookingCustomer by lazy {
        OfflineBookingCustomerRepository(AppDatabase.getDatabase(context).daoBookingCustomer())
    }
}