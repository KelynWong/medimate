package com.example.medimate.ui.health

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun HistoryScreen(onBackClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Spacer(modifier = Modifier.height(16.dp))

        IconButton(onClick = onBackClick) {
            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
        }

        Row {
            Text(
                "Health History",
                style = MaterialTheme.typography.headlineMedium
            )

            Spacer(modifier = Modifier.height(16.dp))

            IconButton(onClick = { /* Handle share action */ }) {
                Icon(Icons.Default.Share, contentDescription = "Share")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        FilterByDate()

        Spacer(modifier = Modifier.height(16.dp))

        Column(
            modifier = Modifier.verticalScroll(rememberScrollState())
        ) {
            HistoryCard(
                title = "Today",
                medications = listOf("Paracetamol (on time)", "Levothyroxine (on time)"),
                symptoms = listOf("Headache", "Nausea")
            )

            Spacer(modifier = Modifier.height(12.dp))

            HistoryCard(
                title = "Fri, 2 July 2024",
                medications = listOf("Paracetamol (on time)", "Levothyroxine (on time)"),
                symptoms = listOf("Headache", "Nausea")
            )

            Spacer(modifier = Modifier.height(16.dp))

            HistoryCard(
                title = "Today",
                medications = listOf("Paracetamol (on time)", "Levothyroxine (on time)"),
                symptoms = listOf("Headache", "Nausea")
            )

            Spacer(modifier = Modifier.height(12.dp))

            HistoryCard(
                title = "Fri, 2 July 2024",
                medications = listOf("Paracetamol (on time)", "Levothyroxine (on time)"),
                symptoms = listOf("Headache", "Nausea")
            )
        }
    }
}

@Composable
fun FilterByDate() {
    Column {
        Text(
            "Filter by",
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(8.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            DatePickerButton(date = "2 July 2024")
            Text("to", fontSize = 14.sp)
            DatePickerButton(date = "2 July 2024")
        }
    }
}

@Composable
fun DatePickerButton(date: String) {
    Button(
        onClick = { /* Handle date picker */ },
        colors = ButtonDefaults.buttonColors(MaterialTheme.colorScheme.surfaceContainer),
    ) {
        Icon(Icons.Default.CalendarToday, contentDescription = "Calendar", tint = Color(0xFF2563EB))
        Spacer(modifier = Modifier.width(6.dp))
        Text(date, color = Color(0xFF2563EB), fontSize = 14.sp)
    }
}

@Composable
fun HistoryCard(title: String, medications: List<String>, symptoms: List<String>) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
        ),
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
//        elevation = 4
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(title, fontWeight = FontWeight.Bold, fontSize = 16.sp)

            Spacer(modifier = Modifier.height(8.dp))

            Text("Medication taken:", fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
            medications.forEach {
                Text(
                    it,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text("Symptoms:", fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
            symptoms.forEach {
                Text(it, fontSize = 14.sp, color = Color(0xFF374151))
            }
        }
    }
}
