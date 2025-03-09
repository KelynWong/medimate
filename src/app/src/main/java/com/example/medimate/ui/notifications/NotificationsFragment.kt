package com.example.medimate.ui.notifications

import android.os.Build
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.annotation.RequiresApi
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.ProgressIndicatorDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.fragment.app.Fragment
import com.example.medimate.R
import com.example.medimate.ui.notifications.NotificationHelper.createNotificationChannel
import com.example.medimate.ui.theme.MediMateTheme

/*
TODO for this screen:

Separate screens

Add nicer graphs

Add additional screens for flow and CRUD.

find out why drawables arent working

Clean up the fonts.

 */

class NotificationsFragment : Fragment() {

//    private var notificationsViewModel: NotificationsViewModel

    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
//        val homeDataRepository = HomeDataRepository()
//        notificationsViewModel = NotificationsViewModel(homeDataRepository)

        val composeView = ComposeView(requireContext()).apply {
            setContent {
                MediMateTheme {
                    Surface(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(bottom = 72.dp)
                    ) {
//                        TreatmentsScreen(notificationsViewModel)
                        TreatmentsScreen()
                    }
                }
            }
        }

        return composeView
    }
}

@Composable
fun TreatmentsScreen(
//    notificationsViewModel: NotificationsViewModel
) {
//    Scaffold(
//        floatingActionButton = {
//            FloatingActionButton(
//                onClick = { /* Handle click */ },
//                containerColor = Color(0xFF3B82F6)
//            ) {
//                Icon(Icons.Filled.Add, contentDescription = "Add Treatment", tint = Color.White)
//            }
//        }
//    ) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        TreatmentSection()

        Spacer(modifier = Modifier.height(32.dp))

        NotificationButton()

        SymptomsSection()

        Spacer(modifier = Modifier.height(32.dp))

        ViewHealthDataButton()
    }
//    }
}

@Composable
fun NotificationButton() {
    // Notification test
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        createNotificationChannel(context)
    }

    Button(
        onClick = { NotificationHelper.sendNotification(context) },
        modifier = Modifier.padding(16.dp)
    ) {
        Text("Send Notification")
    }
}

@Composable
fun TreatmentSection() {
    Text("Treatments", fontSize = 36.sp)

    Spacer(modifier = Modifier.height(8.dp))

    TreatmentItem(
        "Migraine",
        "1 medication",
        "20 qty remaining",
        10,
        12,
        R.drawable.ic_pill,
        Color(0xFF34D399)
    )
    TreatmentItem(
        "Fever",
        "1 medication",
        "20 qty remaining",
        11,
        13,
        R.drawable.ic_thermometer,
        Color(0xFF8B5CF6)
    )
    TreatmentItem(
        "Thyroid disease",
        "2 medication",
        "20 qty remaining",
        5,
        10,
        R.drawable.ic_thyroid,
        Color(0xFFEC6B56)
    )
}

@Composable
fun TreatmentItem(
    title: String,
    subtitle: String,
    quantity: String,
    progress: Int,
    total: Int,
    iconRes: Int,
    color: Color
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
    ) {
        Icon(
            painter = painterResource(id = iconRes),
            contentDescription = null,
            tint = color,
            modifier = Modifier
                .size(48.dp)
                .background(color.copy(alpha = 0.2f), shape = CircleShape)
                .padding(12.dp)
        )

        Spacer(modifier = Modifier.width(12.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(title, fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Text(subtitle, fontSize = 12.sp)
            Text(quantity, fontSize = 12.sp)
        }

        CircularProgressIndicator(
            progress = { progress / total.toFloat() },
            color = color,
            modifier = Modifier.size(30.dp),
            trackColor = ProgressIndicatorDefaults.circularIndeterminateTrackColor,
        )

        Spacer(modifier = Modifier.width(8.dp))

        Text("$progress / $total days", fontSize = 12.sp, color = Color(0xFF606060))
    }
}

@Composable
fun SymptomsSection() {
    Column {
        Text("Symptoms", color = Color(0xFF5169F1), fontSize = 21.sp)

        Spacer(modifier = Modifier.height(8.dp))

        Card(
            colors = CardDefaults.cardColors(
                containerColor = Color.White,
            ),
            modifier = Modifier
                .size(width = 390.dp, height = 100.dp)
        ) {
            Text("How are you feeling today?", fontSize = 14.sp, color = Color(0xFF5169F1), modifier = Modifier
                .padding(8.dp))

            Row {
                SymptomChip("Headache", R.drawable.ic_headache, Color(0xFF00BCD4))
                Spacer(modifier = Modifier.width(8.dp))
                SymptomChip("Nausea", R.drawable.ic_nausea, Color(0xFF00BCD4))
            }
        }
    }
}

@Composable
fun SymptomChip(label: String, iconRes: Int, color: Color) {
    Row(
        modifier = Modifier
            .background(color.copy(alpha = 0.2f), shape = RoundedCornerShape(30.dp))
            .padding(horizontal = 12.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(id = iconRes),
            contentDescription = label,
            modifier = Modifier.size(30.dp)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(label, fontSize = 14.sp, fontWeight = FontWeight.Medium)
    }
}

@Composable
fun ViewHealthDataButton() {
//    Button(
//        onClick = { /* Navigate to health data */ },
//        modifier = Modifier
//            .fillMaxWidth()
//            .padding(vertical = 8.dp),
//        shape = RoundedCornerShape(12.dp),
//        colors = ButtonDefaults.buttonColors(Color(0xFF3B82F6))
//    ) {
//        Text("View Health Data", fontSize = 16.sp, color = Color.White)
//    }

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
        onClick = { /* Navigate to health data */},
        colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent)
    ) {
        Text("View Health Data", fontSize = 16.sp, color = Color(0xFF5169F1))
    }
}

@Composable
fun HealthDataScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text("Health data", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Color(0xFF3B82F6))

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
            drawCircle(color = lineColor, radius = 6.dp.toPx(), center = androidx.compose.ui.geometry.Offset(x, y))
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