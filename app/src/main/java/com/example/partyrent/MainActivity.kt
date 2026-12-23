package com.example.partyrent

import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import com.example.partyrent.ui.theme.PartyRentTheme
import android.Manifest
import android.R.attr.name
import android.app.NotificationChannel
import android.app.NotificationManager
import androidx.compose.runtime.LaunchedEffect

//https://developer.android.com/develop/ui/compose/notifications/notification-permission
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val permissionLauncher = rememberLauncherForActivityResult(
                ActivityResultContracts.RequestPermission()
            ) { isGranted ->
                if (isGranted) {
                    // Permission granted, you can now send notifications.
                } else {
                    // Permission denied, handle accordingly.
                }
            }

            LaunchedEffect(Unit) {



            }

            PartyRentTheme {
                PartyRentApp()
            }
        }
    }
}
