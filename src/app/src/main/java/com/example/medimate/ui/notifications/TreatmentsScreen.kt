package com.example.medimate.ui.notifications

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.medimate.R
import com.example.medimate.ui.notifications.NotificationHelper.createNotificationChannel


@Composable
fun TreatmentsScreen(onHealthDataClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Spacer(Modifier.height(42.dp))

        TreatmentSection()

        Spacer(modifier = Modifier.height(32.dp))

        NotificationButton()

        SymptomsSection()

        Spacer(modifier = Modifier.height(32.dp))

        ViewHealthDataButton(onHealthDataClick)
    }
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
    Text("Health", fontSize = 36.sp, color = Color(0xFF3B82F6))

    Spacer(modifier = Modifier.height(60.dp))

    Text("Medication", color = Color(0xFF5169F1), fontSize = 21.sp)

    Spacer(modifier = Modifier.height(32.dp))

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
            Text(
                "How are you feeling today?",
                fontSize = 14.sp,
                color = Color(0xFF5169F1),
                modifier = Modifier
                    .padding(8.dp)
            )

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
fun ViewHealthDataButton(onHealthDataClick: () -> Unit) {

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
        onClick = onHealthDataClick,
        colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent)
    ) {
        Text("View Health Data", fontSize = 16.sp, color = Color(0xFF5169F1))
    }
}