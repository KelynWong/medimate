package com.example.medimate.ui.socials

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.MoreVert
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
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.time.LocalDate

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FamilyScheduleScreen(viewModel: SocialsViewModel) {
    // Collect the hardcoded tasks from your ViewModel
    val medicationTasks by viewModel.medicationTasks.collectAsState()

    // UI states
    var showNotification by remember { mutableStateOf(false) }
    var isDarkMode by remember { mutableStateOf(false) }
    var showChatReply by remember { mutableStateOf(false) }

    // Example streak count
    val streakCount = 3

    // Hardcoded tips
    val tips = listOf(
        "Stay hydrated while taking meds.",
        "Set daily reminders.",
        "Ask your doctor about side effects.",
        "Keep your meds in one place.",
        "Use a weekly pill organizer!"
    )
    // Simple rotation by day-of-week
    val dailyTip = tips[LocalDate.now().dayOfWeek.value % tips.size]

    // When a reminder is sent, show a “Reminder sent!” bar for 2s, then show a chat bubble
    LaunchedEffect(showNotification) {
        if (showNotification) {
            delay(2000)
            showNotification = false
            showChatReply = true
        }
    }

    // Theme toggling: simple dark/light mode
    MaterialTheme(colorScheme = if (isDarkMode) darkColorScheme() else lightColorScheme()) {
        Scaffold(
            topBar = {
                Column(modifier = Modifier.fillMaxWidth().padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        ProfileCard(name = "Susy")
                        IconButton(onClick = { isDarkMode = !isDarkMode }) {
                            Icon(
                                imageVector = if (isDarkMode) Icons.Default.LightMode else Icons.Default.DarkMode,
                                contentDescription = "Toggle theme"
                            )
                        }
                    }
                }
            },
            bottomBar = {
                NavigationBar {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        NavigationBarItem(icon = { Icon(Icons.Default.Chat, "Chat") }, selected = false, onClick = { })
                        NavigationBarItem(icon = { Icon(Icons.Default.Notifications, "Notifications") }, selected = false, onClick = { })
                        NavigationBarItem(icon = { Icon(Icons.Default.Home, "Home") }, selected = true, onClick = { })
                        NavigationBarItem(icon = { Icon(Icons.Default.EmojiEvents, "Trophy") }, selected = false, onClick = { })
                        NavigationBarItem(icon = { Icon(Icons.Default.Group, "People") }, selected = false, onClick = { })
                    }
                }
            }
        ) { paddingValues ->
            // Scrollable Column
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(horizontal = 16.dp)
            ) {
                // Show streak & confetti
                item {
                    StreakTracker(streakCount = streakCount)
                    if (streakCount >= 3) {
                        Text(
                            "🎉 Amazing! You're on fire!",
                            modifier = Modifier.padding(vertical = 8.dp),
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                // Daily progress
                item {
                    ProgressSection(percentage = viewModel.getCompletionPercentage())
                }

                // Basic family completion stats
                item {
                    FamilyDashboard()
                }

                // Hardcoded medication history visualization
                item {
                    MedicationHistory(person = "Mum")
                }

                // Morning tasks
                item {
                    TimeSection(
                        title = "Morning",
                        person = "Mum",
                        tasks = medicationTasks.filter { it.timeOfDay == "Morning" },
                        onTaskToggle = { task ->
                            viewModel.toggleTask(task)
                        },
                        onSendReminder = {
                            viewModel.sendReminder("Mum", "Morning")
                            showNotification = true
                        }
                    )
                }

                // Fake chat bubble after we show the reminder
                item {
                    if (showChatReply) {
                        Text(
                            text = "💬 Mum: \"Thanks for reminding me! ❤️\"",
                            fontSize = 14.sp,
                            modifier = Modifier.padding(start = 8.dp, bottom = 16.dp)
                        )
                    }
                }

                // Afternoon tasks
                item {
                    TimeSection(
                        title = "Afternoon",
                        person = "Dad",
                        tasks = medicationTasks.filter { it.timeOfDay == "Afternoon" },
                        onTaskToggle = { task -> viewModel.toggleTask(task) },
                        onSendReminder = {
                            viewModel.sendReminder("Dad", "Afternoon")
                            showNotification = true
                        }
                    )
                }

                // Night tasks
                item {
                    TimeSection(
                        title = "Night",
                        person = "Mum",
                        tasks = medicationTasks.filter { it.timeOfDay == "Night" },
                        onTaskToggle = { task -> viewModel.toggleTask(task) },
                        onSendReminder = {
                            viewModel.sendReminder("Mum", "Night")
                            showNotification = true
                        }
                    )
                }

                // Rotating tip of the day
                item {
                    TipSection(tip = dailyTip)
                }
            }
        }

        // The “Reminder sent!” animated banner
        AnimatedVisibility(
            visible = showNotification,
            enter = slideInVertically(
                initialOffsetY = { fullHeight -> -fullHeight },
                animationSpec = tween(300)
            ) + fadeIn(),
            exit = slideOutVertically(
                targetOffsetY = { fullHeight -> -fullHeight },
                animationSpec = tween(300)
            ) + fadeOut()
        ) {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                shape = RoundedCornerShape(8.dp),
                color = Color(0xFF4CAF50),
                shadowElevation = 4.dp
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = "Reminder sent! 📬", color = Color.White, fontWeight = FontWeight.Medium)
                }
            }
        }
    }
}

@Composable
fun ProfileCard(name: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Surface(
            modifier = Modifier.size(48.dp),
            shape = CircleShape,
            color = Color(0xFFB39DDB)
        ) {
            Icon(
                imageVector = Icons.Default.Person,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.padding(8.dp)
            )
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
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 16.dp),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("🔥 You're on a $streakCount-day streak!", fontSize = 16.sp, fontWeight = FontWeight.Medium)
        }
    }
}

@Composable
fun ProgressSection(percentage: Float) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Daily Progress: ${(percentage * 100).toInt()}%",
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold
        )
        LinearProgressIndicator(
            progress = percentage,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 32.dp)
        )
    }
}

@Composable
fun FamilyDashboard() {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        shape = RoundedCornerShape(12.dp)
    ) {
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
        Row(
            modifier = Modifier.padding(top = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            days.zip(completion).forEach { (day, done) ->
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Surface(
                        modifier = Modifier.size(32.dp),
                        shape = CircleShape,
                        color = if (done) Color(0xFF81C784) else Color(0xFFE57373)
                    ) {}
                    Text(day, fontSize = 12.sp)
                }
            }
        }
    }
}

@Composable
fun TipSection(tip: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = "Tip of the Day", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = tip)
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
    var reminderSent by remember { mutableStateOf(false) }
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    Column(modifier = Modifier.padding(bottom = 16.dp)) {
        Text(title, fontSize = 16.sp, fontWeight = FontWeight.Medium, modifier = Modifier.padding(bottom = 8.dp))
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .border(width = 1.dp, color = Color(0xFFE0E0E0), shape = RoundedCornerShape(12.dp)),
            shape = RoundedCornerShape(12.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(bottom = 12.dp)) {
                    Surface(modifier = Modifier.size(40.dp), shape = CircleShape, color = Color(0xFFFF9999)) {
                        Icon(
                            imageVector = Icons.Default.Person,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.padding(8.dp).size(24.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = person, fontSize = 16.sp, fontWeight = FontWeight.Medium)
                }
                tasks.forEach { task ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                            .background(Color(0xFFA8E1F0), RoundedCornerShape(8.dp))
                            .padding(8.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Checkbox(
                                checked = task.isCompleted,
                                onCheckedChange = {
                                    onTaskToggle(task)
                                    scope.launch {
                                        // Show a quick snackbar: "Marked 'Take Paracetamol' as complete"
                                        snackbarHostState.showSnackbar(
                                            "Marked '${task.medicationName}' as ${if (!task.isCompleted) "complete" else "incomplete"}."
                                        )
                                    }
                                },
                                colors = CheckboxDefaults.colors(
                                    checkedColor = Color.White,
                                    checkmarkColor = Color(0xFF4A6EE0)
                                )
                            )
                            Text(task.medicationName)
                        }
                        IconButton(onClick = { /* More options if needed */ }) {
                            Icon(Icons.Default.MoreVert, contentDescription = "More options")
                        }
                    }
                }
                Button(
                    onClick = {
                        if (!reminderSent) {
                            onSendReminder()
                            reminderSent = true
                        }
                    },
                    modifier = Modifier
                        .align(Alignment.End)
                        .padding(top = 8.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (reminderSent) Color.Gray else Color(0xFFD8FFD8),
                        contentColor = if (reminderSent) Color.White else Color(0xFF008000)
                    ),
                    enabled = !reminderSent
                ) {
                    Text("Send Reminder")
                }
                // Show snackbars at the bottom of this card
                SnackbarHost(hostState = snackbarHostState)
            }
        }
    }
}
