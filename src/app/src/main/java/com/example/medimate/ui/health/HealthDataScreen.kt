package com.example.medimate.ui.health

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.medimate.R

@Composable
fun HealthDataScreen(onBackClick: () -> Unit, onHistoryClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Spacer(modifier = Modifier.height(8.dp))

        IconButton(onClick = onBackClick) {
            Icon(
                Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = stringResource(R.string.back_button_description)
            )
        }

        Text(
            stringResource(R.string.health_data_title),
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        GraphCard(
            title = stringResource(R.string.medication_adherence_title),
            subtitle = stringResource(R.string.comparison_by_week),
            icon = R.drawable.ic_graph, // Replace with actual resource ID
            lineColor = MaterialTheme.colorScheme.primary,
            fillColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.2f),
            dataPoints = listOf(30, 60, 50, 80, 70, 90, 100),
            infoBoxText = stringResource(R.string.medication_adherence_format, 100, 5)
        )

        Spacer(modifier = Modifier.height(16.dp))

        GraphCard(
            title = stringResource(R.string.average_heart_rate_title),
            subtitle = stringResource(R.string.comparison_by_week),
            icon = R.drawable.ic_heart, // Replace with actual resource ID
            lineColor = MaterialTheme.colorScheme.primary,
            fillColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.2f),
            dataPoints = listOf(40, 45, 51, 45, 52, 58, 60),
            infoBoxText = stringResource(R.string.heart_rate_format, 60)
        )

        Spacer(modifier = Modifier.height(16.dp))

        HistoryButton(onHistoryClick)
    }
}

@Composable
fun GraphCard(
    title: String,
    subtitle: String,
    icon: Int,
    lineColor: Color,
    fillColor: Color,
    dataPoints: List<Int>,
    infoBoxText: String
) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
        ),
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp)),
//        elevation = 4.dp
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    painter = painterResource(id = icon),
                    contentDescription = when (icon) {
                        R.drawable.ic_graph -> stringResource(R.string.graph_icon_description)
                        R.drawable.ic_heart -> stringResource(R.string.heart_icon_description)
                        else -> null
                    },
                    tint = Color.Unspecified,
                    modifier = Modifier.size(24.dp)
                )

                Spacer(modifier = Modifier.width(8.dp))

                Column {
                    Text(title, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    Text(subtitle, fontSize = 12.sp, color = Color.Gray)
                }

                Spacer(modifier = Modifier.weight(1f))

                InfoBox(text = infoBoxText)
            }

            Spacer(modifier = Modifier.height(8.dp))

            LineChart(dataPoints, lineColor, fillColor)
        }
    }
}

@Composable
fun LineChart(dataPoints: List<Int>, lineColor: Color, fillColor: Color) {
    Canvas(
        modifier = Modifier
            .fillMaxWidth()
            .height(150.dp)
            .padding(horizontal = 8.dp)
    ) {
        val maxValue = dataPoints.maxOrNull()?.toFloat() ?: 1f
        val minValue = dataPoints.minOrNull()?.toFloat() ?: 0f
        val range = maxValue - minValue
        val spacing = size.width / (dataPoints.size - 1)

        val path = Path()
        val fillPath = Path()

        dataPoints.forEachIndexed { index, value ->
            val x = index * spacing
            val y = size.height - ((value - minValue) / range * size.height)

            if (index == 0) {
                path.moveTo(x, y)
                fillPath.moveTo(x, size.height)
                fillPath.lineTo(x, y)
            } else {
                path.lineTo(x, y)
                fillPath.lineTo(x, y)
            }
        }

        fillPath.lineTo(size.width, size.height)
        fillPath.close()

        drawPath(
            path = fillPath,
            color = fillColor
        )

        drawPath(
            path = path,
            color = lineColor,
            style = Stroke(width = 3.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round)
        )

        // Draw points at each data value
        dataPoints.forEachIndexed { index, value ->
            val x = index * spacing
            val y = size.height - ((value - minValue) / range * size.height)
            drawCircle(
                color = lineColor,
                radius = 4.dp.toPx(),
                center = androidx.compose.ui.geometry.Offset(x, y)
            )


            // Skip label for the last point
            if (index != dataPoints.lastIndex) {  // <-- This condition excludes the last point
                drawIntoCanvas {
                    val textPaint = android.graphics.Paint().apply {
                        color = lineColor.toArgb()
                        textSize = 12.sp.toPx()
                        textAlign = android.graphics.Paint.Align.CENTER
                    }

                    // Position label above the point
                    val labelY = y - 10.dp.toPx()

                    // Ensure label stays within canvas bounds
                    val adjustedY = if (labelY < 0) y + 20.dp.toPx() else labelY

                    it.nativeCanvas.drawText(
                        value.toString(),
                        x,
                        adjustedY,
                        textPaint
                    )
                }
            }
        }
    }
}

@Composable
fun InfoBox(text: String) {
    Box(
        modifier = Modifier
            .background(Color.White, shape = RoundedCornerShape(12.dp))
            .padding(horizontal = 10.dp, vertical = 6.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(text, fontSize = 12.sp, fontWeight = FontWeight.Medium, color = Color.Gray)
    }
}

@Composable
fun HistoryButton(onHistoryClick: () -> Unit) {
    Button(
        modifier = Modifier
            .fillMaxWidth()
            .height(ButtonDefaults.MinHeight),
        onClick = onHistoryClick,
        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.inversePrimary)
    ) {
        Text(stringResource(R.string.view_history_button), fontSize = 18.sp, color = Color.White)
    }
}