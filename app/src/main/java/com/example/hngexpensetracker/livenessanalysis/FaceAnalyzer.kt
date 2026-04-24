package com.example.hngexpensetracker.livenessanalysis

import androidx.annotation.OptIn
import androidx.camera.core.ExperimentalGetImage
import androidx.camera.core.ImageAnalysis
import androidx.camera.core.ImageProxy
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.face.Face
import com.google.mlkit.vision.face.FaceDetection
import com.google.mlkit.vision.face.FaceDetectorOptions

class FaceAnalyzer(
    private val onBlinkDetected: () -> Unit
) : ImageAnalysis.Analyzer {

    private val options = FaceDetectorOptions.Builder()
        .setPerformanceMode(FaceDetectorOptions.PERFORMANCE_MODE_FAST)
        .setClassificationMode(FaceDetectorOptions.CLASSIFICATION_MODE_ALL)
        .build()

    private val detector = FaceDetection.getClient(options)
    private var wasEyesOpen = true
    private var lastBlinkTime = 0L
    private val blinkDebounce = 300L // Minimum time between blinks in ms

    @OptIn(ExperimentalGetImage::class)
    override fun analyze(imageProxy: ImageProxy) {
        val mediaImage = imageProxy.image
        if (mediaImage != null) {
            val image = InputImage.fromMediaImage(mediaImage, imageProxy.imageInfo.rotationDegrees)
            detector.process(image)
                .addOnSuccessListener { faces ->
                    processFaces(faces)
                }
                .addOnCompleteListener {
                    imageProxy.close()
                }
        } else {
            imageProxy.close()
        }
    }

    private fun processFaces(faces: List<Face>) {
        if (faces.isEmpty()) return

        val face = faces.first()
        val leftEyeOpenProb = face.leftEyeOpenProbability ?: 1.0f
        val rightEyeOpenProb = face.rightEyeOpenProbability ?: 1.0f

        // Thresholds for detecting eye state
        val isEyesOpen = leftEyeOpenProb > 0.6f && rightEyeOpenProb > 0.6f
        val isEyesClosed = leftEyeOpenProb < 0.3f && rightEyeOpenProb < 0.3f

        if (wasEyesOpen && isEyesClosed) {
            val currentTime = System.currentTimeMillis()
            if (currentTime - lastBlinkTime > blinkDebounce) {
                onBlinkDetected()
                lastBlinkTime = currentTime
            }
            wasEyesOpen = false
        } else if (isEyesOpen) {
            wasEyesOpen = true
        }
    }
}
