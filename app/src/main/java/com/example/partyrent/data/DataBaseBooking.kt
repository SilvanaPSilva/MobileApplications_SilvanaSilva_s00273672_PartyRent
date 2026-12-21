package com.example.partyrent.data
import androidx.room.Database
import androidx.room.RoomDatabase
import android.content.Context
import androidx.room.Room
import kotlin.jvm.java

//Week10
//[creating data] https://developer.android.com/codelabs/basic-android-kotlin-compose-persisting-data-room
//[saving data] https://developer.android.com/training/data-storage/room
//[access data] https://developer.android.com/training/data-storage/room/accessing-data


@Database(entities = [EntityBooking::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun daoBookingCustomer(): DaoBookingCustomer

    companion object{
        @Volatile
        private var Instance: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            // if the Instance is not null, return it, otherwise create a new database instance.
            return Instance ?: synchronized(this) {
                Room.databaseBuilder(context, AppDatabase::class.java, "makeParty_database")
                    .build()
                    .also { Instance = it }
            }
        }
    }
}