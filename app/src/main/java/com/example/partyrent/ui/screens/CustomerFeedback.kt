package com.example.partyrent.ui.screens

import java.io.File
import android.Manifest
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts

import androidx.core.content.ContextCompat
import androidx.camera.core.CameraSelector
import androidx.camera.core.ImageCapture
import androidx.camera.core.ImageCaptureException
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.lifecycle.awaitInstance
import androidx.camera.view.PreviewView

import androidx.lifecycle.compose.LocalLifecycleOwner

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView


import androidx.camera.core.Preview as CameraPreview

//https://developer.android.com/media/camera/camerax/architecture
//https://developer.android.com/codelabs/camerax-getting-started
//https://developer.android.com/media/camera/camerax/preview
//https://developer.android.com/media/camera/camerax/take-photo

@Composable
fun CustomerFeedback(modifier: Modifier = Modifier) {
    val baseContext = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    val previewView = remember { PreviewView(baseContext) }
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
    Column(modifier = modifier) {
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
        AndroidView(
            factory = { previewView },
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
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