package com.example.medimate.ui.notifications

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.res.painterResource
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
        Spacer(modifier = Modifier.height(16.dp))

        IconButton(onClick = onBackClick) {
            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
        }

        Text(
            "Health Data",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF3B82F6)
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Time Period Tabs
        Row(
            modifier = Modifier.padding(vertical = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            listOf("This week", "This month", "This year").forEach { period ->
                Text(
                    text = period,
                    modifier = Modifier
                        .clip(RoundedCornerShape(20.dp))
                        .background(
                            if (period == "This week") Color(0xFFA8E1F0)
                            else Color.Transparent
                        )
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    color = if (period == "This week") Color.Black else Color.Gray
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        GraphCard(
            title = "Medication adherence",
            subtitle = "Comparison by week",
            icon = R.drawable.ic_graph, // Replace with actual resource ID
            lineColor = Color(0xFF3B82F6),
            fillColor = Color(0xFF3B82F6).copy(alpha = 0.2f),
            dataPoints = listOf(3, 6, 5, 8, 7, 9, 10),
            infoBoxText = "100% completion for 5 days this week!"
        )

        Spacer(modifier = Modifier.height(16.dp))

        GraphCard(
            title = "Average Heart Rate",
            subtitle = "Comparison by week",
            icon = R.drawable.ic_heart, // Replace with actual resource ID
            lineColor = Color(0xFF60A5FA),
            fillColor = Color(0xFF60A5FA).copy(alpha = 0.2f),
            dataPoints = listOf(4, 7, 6, 9, 8, 10, 11),
            infoBoxText = "60 bpm"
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
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp)),
//        elevation = 4.dp
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    painter = painterResource(id = icon),
                    contentDescription = null,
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
            .height(100.dp)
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
            style = Stroke(width = 4.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round)
        )

        // Draw points at each data value
        dataPoints.forEachIndexed { index, value ->
            val x = index * spacing
            val y = size.height - ((value - minValue) / range * size.height)
            drawCircle(
                color = lineColor,
                radius = 6.dp.toPx(),
                center = androidx.compose.ui.geometry.Offset(x, y)
            )
        }
    }
}

@Composable
fun InfoBox(text: String) {
    Box(
        modifier = Modifier
            .background(Color(0xFFF1F5F9), shape = RoundedCornerShape(12.dp))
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
            .background(
                brush = Brush.horizontalGradient(
                    colors = listOf(
                        Color.White,
                        Color(0xFF8DAFEC),
                    )
                ), shape = ButtonDefaults.shape
            )
            .height(ButtonDefaults.MinHeight),
        onClick = onHistoryClick,
        colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent)
    ) {
        Text("View Health History", fontSize = 16.sp, color = Color(0xFF5169F1))
    }
}