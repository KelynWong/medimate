package com.example.medimate.ui.games

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp

@Composable
fun SemiCircularProgressBar(progress: Float, color: Color) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(300.dp), // Match Canvas height
        contentAlignment = Alignment.Center // Center the Canvas horizontally
    ) {
        Canvas(
            modifier = Modifier
                .fillMaxWidth(0.8f)
                .height(500.dp) // Adjust height as needed
        ) {
            val strokeWidth = 9.dp.toPx() // Thicker stroke for smoothness
            val startAngle = 180f
            val fullSweepAngle = 180f
            val progressSweepAngle = fullSweepAngle * progress

            // Draw background arc (white)
            drawArc(
                color = Color.White,
                startAngle = startAngle,
                sweepAngle = fullSweepAngle,
                useCenter = false,
                style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
            )

            // Draw progress arc on top
            drawArc(
                color = color,
                startAngle = startAngle,
                sweepAngle = progressSweepAngle,
                useCenter = false,
                style = Stroke(width = strokeWidth,cap = StrokeCap.Round)
            )
        }
    }
}
