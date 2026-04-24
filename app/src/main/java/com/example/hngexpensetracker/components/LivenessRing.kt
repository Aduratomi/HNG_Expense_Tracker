package com.example.hngexpensetracker.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.dp

@Composable
fun LivenessRing() {

    val infiniteTransition = rememberInfiniteTransition()

    val rotation by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(2000, easing = LinearEasing)
        )
    )

    Box(
        modifier = Modifier.size(280.dp),
        contentAlignment = Alignment.Center
    ) {

        // OUTER STATIC RING
        Box(
            modifier = Modifier
                .matchParentSize()
                .clip(CircleShape)
                .border(
                    width = 4.dp,
                    color = Color(0xFF0051D5),
                    shape = CircleShape
                )
        )

        // INNER STATIC RING
        Box(
            modifier = Modifier
                .size(280.dp - 8.dp) // shrink to create inner ring space
                .clip(CircleShape)
                .border(
                    width = 8.dp,
                    color = Color(0xFF316BF3),
                    shape = CircleShape
                )
        )

        //  ROTATING SCAN LAYER
        /*Box(
            modifier = Modifier
                .matchParentSize()
                .graphicsLayer {
                    // This is what makes the animation work
                    rotationZ = rotation
                }
                .background(
                    // Creates the scanner light effect
                    brush = Brush.sweepGradient(
                        colors = listOf(
                            Color.Transparent,
                            Color(0xFF0051D5),
                            Color.Transparent
                        )
                    ),
                    shape = CircleShape
                )
                .clip(CircleShape)
                .border(
                    width = 2.dp,
                    color = Color.Transparent,
                    shape = CircleShape
                )
        )*/
    }
}

/*@Composable
fun VerticalScanCircle() {

    val infiniteTransition = rememberInfiniteTransition()

    val scanOffset by infiniteTransition.animateFloat(
        initialValue = -140f,
        targetValue = 140f,
        animationSpec = infiniteRepeatable(
            animation = tween(2000, easing = LinearEasing)
        )
    )

    Box(
        modifier = Modifier
            .size(280.dp)
            .clip(CircleShape)
            .border(
                width = 2.dp,
                color = Color(0xFF0051D5),
                shape = CircleShape
            ),
        contentAlignment = Alignment.Center
    ) {

        // Optional faint inner circle
        Box(
            modifier = Modifier
                .matchParentSize()
                .clip(CircleShape)
                .background(Color(0xFF0051D5).copy(alpha = 0.05f))
        )

        // 🔥 SCAN LINE
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(4.dp)
                .offset(y = scanOffset.dp)// It moves the green light from top to bottom continuously
                .background(
                    brush = Brush.horizontalGradient(
                        colors = listOf(
                            Color.Transparent,
                            Color(0xFF00FF6A),
                            Color.Transparent
                        )
                    )
                )
        )
    }
}*/

/*@Composable
fun LivenessRingg() {

    val infiniteTransition = rememberInfiniteTransition()

    val ringSize = 280.dp
    val innerStroke = 8.dp
    val outerStroke = 4.dp

    val scanOffset by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(2000, easing = LinearEasing)
        )
    )

    Box(
        modifier = Modifier.size(ringSize),
        contentAlignment = Alignment.Center
    ) {

        // OUTER RING
        Box(
            modifier = Modifier
                .matchParentSize()
                .clip(CircleShape)
                .border(
                    width = outerStroke,
                    color = Color(0xFF0051D5),
                    shape = CircleShape
                )
        )

        // INNER RING
        Box(
            modifier = Modifier
                .size(ringSize - innerStroke)
                .clip(CircleShape)
                .border(
                    width = innerStroke,
                    color = Color(0xFF316BF3),
                    shape = CircleShape
                )
        )

        // 🔥 SCAN LAYER (FIXED POSITIONING)
        Box(
            modifier = Modifier
                .matchParentSize()
                .clip(CircleShape)
                .drawWithContent {

                    drawContent()

                    val outerStroke = 4.dp.toPx()
                    val innerStroke = 8.dp.toPx()

                    val totalPadding = outerStroke + innerStroke

                    // 🔥 true usable scan area (inside strokes)
                    val usableHeight = size.height - (totalPadding * 2)

                    val startY = totalPadding

                    val y = startY + (scanOffset * usableHeight)

                    val lineHeight = 3.dp.toPx()

                    drawRect(
                        brush = Brush.verticalGradient(
                            colors = listOf(
                                Color.Transparent,
                                Color(0xFF00FF6A),
                                Color.Transparent
                            )
                        ),
                        topLeft = Offset(0f, y),
                        size = Size(size.width, lineHeight)
                    )
                }
        )
    }
}*/