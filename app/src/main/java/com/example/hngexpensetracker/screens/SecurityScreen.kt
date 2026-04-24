package com.example.hngexpensetracker.screens

import androidx.camera.core.CameraSelector
import androidx.camera.core.ImageAnalysis
import androidx.camera.core.Preview
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.view.PreviewView
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import com.example.hngexpensetracker.R
import com.example.hngexpensetracker.components.LivenessRing
import com.example.hngexpensetracker.components.boldfontFamily1
import com.example.hngexpensetracker.components.regularfontFamily2
import com.example.hngexpensetracker.livenessanalysis.FaceAnalyzer
import kotlinx.coroutines.delay
import java.util.concurrent.Executors

@Composable
fun SecurityScreen(
    modifier: Modifier = Modifier,
    onVerificationComplete: () -> Unit = {}
){
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    var isVerifying by remember { mutableStateOf(true) }
    var blinkCount by remember { mutableIntStateOf(0) }
    val executor = remember { Executors.newSingleThreadExecutor() }

    val cameraProviderFuture = remember { ProcessCameraProvider.getInstance(context) }

    Surface(
        Modifier
            .fillMaxSize()
            .padding(vertical = 80.dp, horizontal = 20.dp),
    ) {
        Column(
            modifier
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(10.dp, Alignment.Top)
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFD6E3FF)),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.securityicon),
                    contentDescription = null,
                    colorFilter = ColorFilter.tint(Color(0xFF001B3D)),
                    modifier = Modifier.size(20.dp)
                )
            }

            Text(
                "Identity Verification",
                fontFamily = boldfontFamily1,
                lineHeight = 40.sp,
                fontSize = 32.sp,
                color = Color(0xFF002046),
                letterSpacing = (-0.02).em
            )

            Text(
                if (isVerifying) "Blink twice to verify your identity." else "Verification Successful!",
                textAlign = TextAlign.Center,
                fontFamily = regularfontFamily2,
                fontSize = 16.sp,
                lineHeight = 24.sp,
                color = Color(0xFF44474E),
                letterSpacing = (-0.02).em,
            )

            Box(
                modifier = Modifier
                    .size(280.dp),
                contentAlignment = Alignment.Center
            ) {
                if (isVerifying) {
                    // Camera Preview
                    AndroidView(
                        factory = { ctx ->
                            val previewView = PreviewView(ctx)
                            val cameraProvider = cameraProviderFuture.get()
                            val preview = Preview.Builder().build().also {
                                it.surfaceProvider = previewView.surfaceProvider
                            }

                            val imageAnalysis = ImageAnalysis.Builder()
                                .setBackpressureStrategy(ImageAnalysis.STRATEGY_KEEP_ONLY_LATEST)
                                .build()
                                .also {
                                    it.setAnalyzer(executor, FaceAnalyzer {
                                        blinkCount++
                                        if (blinkCount >= 2) {
                                            isVerifying = false
                                        }
                                    })
                                }

                            val cameraSelector = CameraSelector.DEFAULT_FRONT_CAMERA

                            try {
                                cameraProvider.unbindAll()
                                cameraProvider.bindToLifecycle(
                                    lifecycleOwner,
                                    cameraSelector,
                                    preview,
                                    imageAnalysis
                                )
                            } catch (e: Exception) {
                                e.printStackTrace()
                            }
                            previewView
                        },
                        modifier = Modifier
                            .size(280.dp)
                            .clip(CircleShape)
                    )

                    LivenessRing()
                } else {
                    // Success State UI
                    Box(
                        modifier = Modifier
                            .size(280.dp)
                            .clip(CircleShape)
                            .background(Color(0xFF00FF6A).copy(alpha = 0.1f))
                            .border(4.dp, Color(0xFF00FF6A), CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            "Verified!",
                            fontFamily = boldfontFamily1,
                            fontSize = 24.sp,
                            color = Color(0xFF002046)
                        )
                    }

                    LaunchedEffect(Unit) {
                        delay(1500)
                        onVerificationComplete()
                    }
                }
            }

        }
    }
}
