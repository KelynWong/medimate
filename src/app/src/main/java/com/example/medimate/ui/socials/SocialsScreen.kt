package com.example.medimate.ui.socials

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch
import java.time.LocalDate

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FamilyScheduleScreen(viewModel: SocialsViewModel) {
    val medicationTasks by viewModel.medicationTasks.collectAsState()
    val feedPosts by viewModel.feed.collectAsState()
    var isDarkMode by remember { mutableStateOf(false) }
    val streakCount = 3
    val tips = listOf(
        "Stay hydrated while taking meds.",
        "Set daily reminders.",
        "Ask your doctor about side effects.",
        "Keep your meds in one place.",
        "Use a weekly pill organizer!"
    )
    val dailyTip = tips[LocalDate.now().dayOfWeek.value % tips.size]
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    var newPost by remember { mutableStateOf("") }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            Row(
                modifier = Modifier.fillMaxWidth().padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                ProfileCard("Kelyn")
                IconButton(onClick = { isDarkMode = !isDarkMode }) {
                    Icon(
                        imageVector = if (isDarkMode) Icons.Default.LightMode else Icons.Default.DarkMode,
                        contentDescription = ""
                    )
                }
            }
        },
        bottomBar = {
            NavigationBar {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                    NavigationBarItem(icon = { Icon(Icons.Default.Chat, "") }, selected = false, onClick = { })
                    NavigationBarItem(icon = { Icon(Icons.Default.Notifications, "") }, selected = false, onClick = { })
                    NavigationBarItem(icon = { Icon(Icons.Default.Home, "") }, selected = true, onClick = { })
                    NavigationBarItem(icon = { Icon(Icons.Default.EmojiEvents, "") }, selected = false, onClick = { })
                    NavigationBarItem(icon = { Icon(Icons.Default.Group, "") }, selected = false, onClick = { })
                }
            }
        }
    ) { paddingValues ->
        MaterialTheme(colorScheme = if (isDarkMode) darkColorScheme() else lightColorScheme()) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
            ) {
                LazyColumn(modifier = Modifier.weight(1f).padding(horizontal = 16.dp)) {
                    item {
                        StreakTracker(streakCount)
                        if (streakCount >= 3) {
                            Text(
                                "🎉 Amazing! You're on fire!",
                                modifier = Modifier.padding(vertical = 8.dp),
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                    item {
                        ProgressSection(viewModel.getCompletionPercentage())
                    }
                    item {
                        FamilyDashboard()
                    }
                    item {
                        MedicationHistory("Mum")
                    }
                    item {
                        TimeSection(
                            "Morning",
                            "Mum",
                            medicationTasks.filter { it.timeOfDay == "Morning" },
                            onTaskToggle = {},
                            onSendReminder = {
                                scope.launch {
                                    snackbarHostState.showSnackbar("Reminder sent! 📬")
                                }
                            }
                        )
                    }
                    item {
                        TimeSection(
                            "Afternoon",
                            "Dad",
                            medicationTasks.filter { it.timeOfDay == "Afternoon" },
                            onTaskToggle = {},
                            onSendReminder = {
                                scope.launch {
                                    snackbarHostState.showSnackbar("Reminder sent! 📬")
                                }
                            }
                        )
                    }
                    item {
                        TimeSection(
                            "Night",
                            "Mum",
                            medicationTasks.filter { it.timeOfDay == "Night" },
                            onTaskToggle = {},
                            onSendReminder = {
                                scope.launch {
                                    snackbarHostState.showSnackbar("Reminder sent! 📬")
                                }
                            }
                        )
                    }
                    item {
                        TipSection(dailyTip)
                    }
                    item {
                        Text("Family Feed", fontSize = 18.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 16.dp))
                    }
                    items(feedPosts) { post ->
                        Text("${post.author}: ${post.content}", fontSize = 14.sp, modifier = Modifier.padding(vertical = 4.dp))
                    }
                }
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedTextField(
                        value = newPost,
                        onValueChange = { newPost = it },
                        modifier = Modifier.weight(1f),
                        placeholder = { Text("Write a post...") }
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Button(onClick = {
                        if (newPost.isNotBlank()) {
                            viewModel.addPost("Susy", newPost)
                            newPost = ""
                        }
                    }) {
                        Text("Post")
                    }
                }
            }
        }
    }
}

@Composable
fun ProfileCard(name: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Surface(modifier = Modifier.size(48.dp), shape = CircleShape, color = Color(0xFFB39DDB)) {
            Icon(Icons.Default.Person, "", tint = Color.White, modifier = Modifier.padding(8.dp))
        }
        Spacer(modifier = Modifier.width(12.dp))
        Column {
            Text("Welcome back,", fontSize = 14.sp, color = Color.Gray)
            Text(name, fontSize = 20.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun StreakTracker(streakCount: Int) {
    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp), shape = RoundedCornerShape(12.dp)) {
        Column(modifier = Modifier.padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text("🔥 You're on a $streakCount-day streak!", fontSize = 16.sp, fontWeight = FontWeight.Medium)
        }
    }
}

@Composable
fun ProgressSection(percentage: Float) {
    Column(modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Text("Daily Progress: ${(percentage * 100).toInt()}%", fontSize = 16.sp, fontWeight = FontWeight.Bold)
        LinearProgressIndicator(
            progress = percentage,
            modifier = Modifier.fillMaxWidth().padding(horizontal = 32.dp)
        )
    }
}

@Composable
fun FamilyDashboard() {
    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp), shape = RoundedCornerShape(12.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("📊 Family Overview", fontSize = 18.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(bottom = 8.dp))
            Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Mum")
                    Text("66%", fontWeight = FontWeight.SemiBold)
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Dad")
                    Text("33%", fontWeight = FontWeight.SemiBold)
                }
            }
        }
    }
}

@Composable
fun MedicationHistory(person: String) {
    val days = listOf("Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun")
    val completion = listOf(true, true, false, true, true, true, false)
    Column(modifier = Modifier.padding(vertical = 8.dp)) {
        Text("$person's Medication History", fontSize = 16.sp, fontWeight = FontWeight.Medium)
        Row(modifier = Modifier.padding(top = 8.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            days.zip(completion).forEach { (day, done) ->
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Surface(modifier = Modifier.size(32.dp), shape = CircleShape, color = if (done) Color(0xFF81C784) else Color(0xFFE57373)) {}
                    Text(day, fontSize = 12.sp)
                }
            }
        }
    }
}

@Composable
fun TipSection(tip: String) {
    Card(modifier = Modifier.fillMaxWidth().padding(16.dp), shape = RoundedCornerShape(12.dp)) {
        Box(modifier = Modifier.padding(16.dp)) {
            Text(tip, fontSize = 16.sp)
        }
    }
}

@Composable
fun TimeSection(
    title: String,
    person: String,
    tasks: List<MedicationTask>,
    onTaskToggle: (MedicationTask) -> Unit,
    onSendReminder: () -> Unit
) {
    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp).border(1.dp, Color(0xFFE0E0E0), RoundedCornerShape(12.dp)), shape = RoundedCornerShape(12.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(title, fontSize = 16.sp, fontWeight = FontWeight.Medium, modifier = Modifier.padding(bottom = 12.dp))
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(bottom = 12.dp)) {
                Surface(modifier = Modifier.size(40.dp), shape = CircleShape, color = Color(0xFFFF9999)) {
                    Icon(Icons.Default.Person, "", tint = Color.White, modifier = Modifier.padding(8.dp).size(24.dp))
                }
                Spacer(modifier = Modifier.width(8.dp))
                Text(person, fontSize = 16.sp, fontWeight = FontWeight.Medium)
            }
            tasks.forEach {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp).background(Color(0xFFA8E1F0), RoundedCornerShape(8.dp)).padding(8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Checkbox(
                            checked = it.isCompleted,
                            onCheckedChange = {},
                            enabled = false,
                            colors = CheckboxDefaults.colors(checkedColor = Color.White, checkmarkColor = Color(0xFF4A6EE0))
                        )
                        Text(it.medicationName)
                    }
                    IconButton(onClick = {}) {
                        Icon(Icons.Default.MoreVert, "")
                    }
                }
            }
            Button(
                onClick = { onSendReminder() },
                modifier = Modifier.align(Alignment.End).padding(top = 8.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD8FFD8), contentColor = Color(0xFF008000))
            ) {
                Text("Send Reminder")
            }
        }
    }
}
