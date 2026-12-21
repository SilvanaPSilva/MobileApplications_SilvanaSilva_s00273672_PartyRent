package com.example.partyrent
import com.example.partyrent.data.AppContainer
import com.example.partyrent.data.AppDataContainer
import android.app.Application

class PartyRentApplication : Application() {
    /*** AppContainer instance used by the rest of classes to obtain dependencies */
    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        container = AppDataContainer(this)
    }
}