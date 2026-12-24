package com.example.partyrent

import android.app.Activity
import com.example.partyrent.data.AppDatabase
import com.example.partyrent.data.CatalogueDataSource

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.ActivityCompat
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters

import kotlinx.coroutines.flow.first
import java.text.SimpleDateFormat
import java.util.Locale
import java.util.concurrent.TimeUnit
import android.Manifest


//Week11
//https://developer.android.com/develop/background-work/background-tasks/persistent/getting-started
//https://developer.android.com/develop/background-work/background-tasks/persistent/threading/coroutineworker
//https://developer.android.com/develop/background-work/background-tasks/persistent/getting-started/define-work
//https://developer.android.com/develop/ui/compose/notifications/create-notification

class RentalWorker(
    context: Context,
    params: WorkerParameters
) : CoroutineWorker(context, params) {
    override suspend fun doWork(): Result {
        val database = AppDatabase.getDatabase(applicationContext) // Get room DB
        val booking = database.daoBookingCustomer().getAll().first() // Read the saved notes.
        val catalogueList = CatalogueDataSource().loadCataloguePlaces()

        //NOTIFICATION CHANEL
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val importance = NotificationManager.IMPORTANCE_HIGH
            val nameEvent = "Upcoming Event Reminder"
            val mChannel = NotificationChannel("event_reminder_high", nameEvent, importance)
            //mChannel.description = descriptionText

            val notificationManager = applicationContext.getSystemService(
                NotificationManager::class.java
            )
            notificationManager?.createNotificationChannel(mChannel)
        }


        for (item in booking) {
            val event = catalogueList.find { it.id == item.placeId }

            val eventDate = event?.period?.take(10)
            val dateFormat = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
            val date = eventDate?.let { dateFormat.parse(it) }

            val upcomingDays = date?.let {
                TimeUnit.MILLISECONDS.toDays(it.time - System.currentTimeMillis())
            }

            if (upcomingDays != null && upcomingDays in 1L..7L) {
                // Register the channel with the system. You can't change the importance
                // or other notification behaviors after this.
                val builder = NotificationCompat.Builder(applicationContext, "event_reminder_high")
                    .setSmallIcon(android.R.drawable.ic_dialog_info)
                    .setContentTitle("Upcoming Event Reminder ")
                    .setContentText("${event?.name} in $upcomingDays days")
                    .setPriority(NotificationCompat.PRIORITY_HIGH)
                with(NotificationManagerCompat.from(applicationContext)) {
                    if (ActivityCompat.checkSelfPermission(
                            applicationContext,
                            Manifest.permission.POST_NOTIFICATIONS
                        ) != PackageManager.PERMISSION_GRANTED
                    ) {
                        // TODO: Consider calling ActivityCompat#requestPermissions here
                        // to request the missing permissions, and then overriding
                        // public fun onRequestPermissionsResult(requestCode: Int, permissions: Array<out String>,
                        //                                        grantResults: IntArray)
                        // to handle the case where the user grants the permission. See the documentation
                        // for ActivityCompat#requestPermissions for more details.

                        return@with
                    }
                    // notificationId is a unique int for each notification that you must define.
                    notify(item.id, builder.build())
                }
            }
        }
        return Result.success()  // Tell WorkManager the task succeeded.
    }
}


