package com.example.partyrent.ui.screens

import android.Manifest
import android.content.Context.SENSOR_SERVICE
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.camera.core.CameraSelector
import androidx.camera.core.ImageCapture
import androidx.camera.core.ImageCaptureException
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.lifecycle.awaitInstance
import androidx.camera.view.PreviewView
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.LifecycleResumeEffect
import java.io.File
import androidx.camera.core.Preview as CameraPreview

//https://developer.android.com/topic/libraries/architecture/lifecycle
//https://developer.android.com/media/camera/camerax/architecture
//https://developer.android.com/codelabs/camerax-getting-started
//https://developer.android.com/media/camera/camerax/preview
//https://developer.android.com/media/camera/camerax/take-photo
//Week11 - https://vlesligo.atu.ie/pluginfile.php/2132922/mod_resource/content/0/list_sensors.kt
// Week11 - https://vlesligo.atu.ie/pluginfile.php/2132923/mod_resource/content/0/two_sensors.kt

@Composable
fun CustomerFeedback(modifier: Modifier = Modifier) {
    val baseContext = LocalContext.current
    // STEP 1: Get Android's SensorManager.
    val manager = baseContext.getSystemService(SENSOR_SERVICE) as SensorManager

    val lifecycleOwner = LocalLifecycleOwner.current

    //FIX SIZE PICTURE
    val previewView = remember {
        PreviewView(baseContext).apply {
            implementationMode = PreviewView.ImplementationMode.COMPATIBLE
        }
    }
    val preview = remember { CameraPreview.Builder().build() }
    val imageCapture = remember { ImageCapture.Builder().build() }
    var cameraPermissionGranted by remember { mutableStateOf(false) }

    var customerName by remember { mutableStateOf(("")) }
    var venueName by remember { mutableStateOf(("")) }
    var additionalInfo by remember { mutableStateOf(("")) }

    val activityResultLauncher =
        rememberLauncherForActivityResult(
            ActivityResultContracts.RequestPermission()
        )
        { permissionGranted ->
            // Handle Permission granted/rejected
            cameraPermissionGranted = permissionGranted

            if (!permissionGranted) {
                Toast.makeText(
                    baseContext,
                    "Permission request denied",
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                //startCamera()
            }
        }

    LaunchedEffect(Unit) {
        activityResultLauncher.launch(Manifest.permission.CAMERA)
    }

    LaunchedEffect(cameraPermissionGranted) {
        if (cameraPermissionGranted) {
            val cameraProvider = ProcessCameraProvider.awaitInstance(baseContext)
            preview.setSurfaceProvider(previewView.surfaceProvider)
            cameraProvider.bindToLifecycle(
                lifecycleOwner,
                CameraSelector.DEFAULT_BACK_CAMERA,
                preview,
                imageCapture
            )
        }
    }

    DisposableEffect(Unit) {

        onDispose {
            ProcessCameraProvider.getInstance(baseContext).get().unbind(preview, imageCapture)
        }
    }

    // STEP 2:
    // Store the latest sensor readings.
    // Compose updates when these values change.
    var movement by remember {
        mutableStateOf("Waiting...")
    }

    var light by remember {
        mutableStateOf("Waiting...")
    }

    // STEP 3:
    // Set up our sensor listeners.
    LifecycleResumeEffect (Unit) {

        // Create one listener for both sensors.
        val listener = object : SensorEventListener {

            // STEP 4:
            // Called when a sensor reports new data.
            override fun onSensorChanged(event: SensorEvent) {

                // Check which sensor sent the reading.
                when (event.sensor.type) {

                    // Accelerometer X-axis reading.
                    Sensor.TYPE_ACCELEROMETER -> {
                        movement = if (kotlin.math.abs(event.values[0]) > 2f) {
                            "Hold phone straight"
                        } else {
                            "Phone aligned"
                        }
                    }

                    // Ambient light reading.
                    Sensor.TYPE_LIGHT -> {
                        light = if (event.values[0] < 50f) {
                            "Low light"
                        } else {
                            "Goode lighting"
                        }
                    }
                }
            }

            // Required by the interface.
            // Not used in this example.
            override fun onAccuracyChanged(
                sensor: Sensor?,
                accuracy: Int
            ) {
            }
        }

        // STEP 5:
        // Get and register the accelerometer.
        manager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)
            ?.let { sensor ->

                manager.registerListener(
                    listener,
                    sensor,
                    SensorManager.SENSOR_DELAY_NORMAL
                )
            }

        // STEP 6:
        // Get and register the light sensor.
        manager.getDefaultSensor(Sensor.TYPE_LIGHT)
            ?.let { sensor ->

                manager.registerListener(
                    listener,
                    sensor,
                    SensorManager.SENSOR_DELAY_NORMAL
                )
            }

        if(manager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER) == null){
            movement = "Sensor unavailable"
        }

        if(manager.getDefaultSensor(Sensor.TYPE_LIGHT) == null){
            light = "Sensor unavailable"
        }

        // STEP 7:
        // Stop listening when the UI is removed.
        onPauseOrDispose {
            manager.unregisterListener(listener)
        }
    }
    Column(modifier = modifier.fillMaxSize()) {
        Row {
            TextField(
                label = { Text("Customer Name ") },
                value = customerName,
                onValueChange = { customerName = it },
                modifier = Modifier.weight(1f)
            )
            TextField(
                label = { Text("Venue Name ") },
                value = venueName,
                onValueChange = { venueName = it },
                modifier = Modifier.weight(1f)
            )
        }
        TextField(
            label = { Text("Additional Information ") },
            value = additionalInfo,
            onValueChange = { additionalInfo = it },
            modifier = Modifier.fillMaxWidth()
        )
        Row {
            Text(
                text = "Mov.: $movement",
                fontSize = 10.sp,
                modifier = Modifier.weight(1f)
            )
            Text(
                text = "Light: $light",
                fontSize = 10.sp,
                modifier = Modifier.weight(1f)
            )
        }
        AndroidView(
            factory = { previewView },
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .clipToBounds()
        )

        Button(
            enabled = cameraPermissionGranted && customerName.isNotBlank(),
            onClick = {
                val outputFileOptions = ImageCapture.OutputFileOptions.Builder(
                    File(
                        baseContext.filesDir, "${customerName.replace("/", "_")}_${
                            System.currentTimeMillis()
                        }.jpg"
                    )
                ).build()

                imageCapture.takePicture(
                    outputFileOptions, ContextCompat.getMainExecutor(baseContext),
                    object : ImageCapture.OnImageSavedCallback {
                        override fun onError(error: ImageCaptureException) {
                            Toast.makeText(
                                baseContext,
                                "Error taking photo",
                                Toast.LENGTH_SHORT
                            ).show()
                        }

                        override fun onImageSaved(outputFileResults: ImageCapture.OutputFileResults) {
                            Toast.makeText(
                                baseContext,
                                "Photo saved successfully",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    }
                )
            }
        ) {
            Text(
                text = "Take Picture",
                textAlign = TextAlign.Center,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}