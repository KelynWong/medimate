package com.example.medimate.ui.socials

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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.People
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Preview(showBackground = true)
@Composable
fun SocialsScreenPreview() {
    val socialsViewModel = SocialsViewModel()
    SocialsScreen(viewModel = socialsViewModel)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SocialsScreen(viewModel: SocialsViewModel) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Health Profile") }
            )
        },
        bottomBar = {
            BottomAppBar {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    IconButton(onClick = { }) {
                        Icon(Icons.Filled.Home, contentDescription = "Home")
                    }
                    IconButton(onClick = { }) {
                        Icon(Icons.Filled.Chat, contentDescription = "Chat")
                    }
                    IconButton(onClick = { }) {
                        Icon(Icons.Filled.Add, contentDescription = "Add")
                    }
                    IconButton(onClick = { }) {
                        Icon(Icons.Filled.People, contentDescription = "Family")
                    }
                    IconButton(onClick = { }) {
                        Icon(Icons.Filled.Person, contentDescription = "User")
                    }
                }
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            Text(
                text = "Family",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            val members = listOf(
                FamilyMember("Mom", 20),
                FamilyMember("Dad", 85),
                FamilyMember("John Doe", 65)
            )
            LazyColumn {
                items(members) { member ->
                    FamilyMemberCard(member)
                }
            }
        }
    }
}

@Composable
fun FamilyMemberCard(member: FamilyMember) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(16.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(Color.LightGray),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    Icons.Filled.Person,
                    contentDescription = null,
                    tint = Color.DarkGray
                )
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(
                    text = member.name,
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = "Monthly Compliance: ${member.compliance}%",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}

data class FamilyMember(val name: String, val compliance: Int)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FamilyScheduleScreen(viewModel: SocialsViewModel) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Hello, Susy!") }
            )
        },
        bottomBar = {
            BottomAppBar {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    IconButton(onClick = { }) {
                        Icon(Icons.Filled.Home, contentDescription = "Home")
                    }
                    IconButton(onClick = { }) {
                        Icon(Icons.Filled.Chat, contentDescription = "Chat")
                    }
                    IconButton(onClick = { }) {
                        Icon(Icons.Filled.Add, contentDescription = "Add")
                    }
                    IconButton(onClick = { }) {
                        Icon(Icons.Filled.People, contentDescription = "Family")
                    }
                    IconButton(onClick = { }) {
                        Icon(Icons.Filled.Person, contentDescription = "User")
                    }
                }
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                TextButton(onClick = { }) {
                    Text("This week")
                }
                TextButton(onClick = { }) {
                    Text("This month")
                }
                TextButton(onClick = { }) {
                    Text("This year")
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                repeat(7) { index ->
                    Text(
                        text = "Day ${index + 1}",
                        modifier = Modifier.weight(1f),
                        textAlign = TextAlign.Center
                    )
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Today, 26 Monday",
                style = MaterialTheme.typography.titleMedium
            )
            Spacer(modifier = Modifier.height(16.dp))
            Column {
                Text(
                    text = "Morning",
                    style = MaterialTheme.typography.titleSmall
                )
                ScheduleItem("Mum", "Take Paracetamol")
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "Afternoon",
                    style = MaterialTheme.typography.titleSmall
                )
                ScheduleItem("Mum", "Take Paracetamol")
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "Night",
                    style = MaterialTheme.typography.titleSmall
                )
                ScheduleItem("Mum", "Take Paracetamol")
            }
        }
    }
}

@Composable
fun ScheduleItem(name: String, task: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(text = name, style = MaterialTheme.typography.bodyMedium)
                Text(text = task, style = MaterialTheme.typography.bodySmall)
            }
            Button(onClick = { }) {
                Text("Send Reminder")
            }
        }
    }
}