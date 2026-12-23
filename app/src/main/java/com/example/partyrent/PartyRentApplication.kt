package com.example.partyrent
import com.example.partyrent.data.AppContainer
import com.example.partyrent.data.AppDataContainer
import android.app.Application
import androidx.work.Constraints
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.NetworkType
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.R
import androidx.work.WorkManager
import androidx.work.WorkRequest
import java.util.concurrent.TimeUnit
import java.util.jar.Pack200.Packer.KEEP

//Week11
//https://developer.android.com/develop/background-work/background-tasks/persistent/getting-started/define-work
//https://developer.android.com/develop/background-work/background-tasks/persistent/how-to/manage-work
class PartyRentApplication : Application() {
    /*** AppContainer instance used by the rest of classes to obtain dependencies */
    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        container = AppDataContainer(this)

        // Create a request to run the Worker once.

        val constraints = Constraints.Builder()
            .setRequiresBatteryNotLow(true)
            .build()

        val request = PeriodicWorkRequestBuilder<RentalWorker>(1, TimeUnit.DAYS)
            .setConstraints(constraints)
            .build()

        // Send the request to WorkManager.
        WorkManager.getInstance(applicationContext).enqueueUniquePeriodicWork("event_reminder",
            ExistingPeriodicWorkPolicy. KEEP, request)

    }
}