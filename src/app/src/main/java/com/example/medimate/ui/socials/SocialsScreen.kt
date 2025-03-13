package com.example.medimate.ui.socials
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Preview(showBackground = true)
@Composable
fun FamilyScheduleScreenPreview() {
    // dummy ViewModel for preview
    val previewViewModel = SocialsViewModel()

    MaterialTheme {
        FamilyScheduleScreen(viewModel = previewViewModel)
    }
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FamilyScheduleScreen(viewModel: SocialsViewModel) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val medicationTasks by viewModel.medicationTasks.collectAsState()

    var showNotification by remember { mutableStateOf(false) }

    LaunchedEffect(showNotification) {
        if (showNotification) {
            delay(2000)
            showNotification = false
        }
    }

    Scaffold(
        topBar = {
            Column {
                // Status Bar
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("12:00")
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("▲")
                        Text("■")
                        Text("●")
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
                    NavigationBarItem(
                        icon = { Icon(Icons.Default.Chat, "Chat") },
                        selected = false,
                        onClick = { }
                    )
                    NavigationBarItem(
                        icon = { Icon(Icons.Default.Notifications, "Notifications") },
                        selected = false,
                        onClick = { }
                    )
                    NavigationBarItem(
                        icon = { Icon(Icons.Default.Home, "Home") },
                        selected = true,
                        onClick = { }
                    )
                    NavigationBarItem(
                        icon = { Icon(Icons.Default.EmojiEvents, "Trophy") },
                        selected = false,
                        onClick = { }
                    )
                    NavigationBarItem(
                        icon = { Icon(Icons.Default.Group, "People") },
                        selected = false,
                        onClick = { }
                    )
                }
            }
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp)
        ) {
            item {
                // Header
                Text(
                    text = buildAnnotatedString {
                        append("Hello, ")
                        withStyle(style = SpanStyle(color = Color(0xFF4A6EE0))) {
                            append("Susy!")
                        }
                    },
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(top = 16.dp)
                )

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

                // Calendar
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    val days = listOf(
                        "SUN" to "25",
                        "MON" to "26",
                        "TUE" to "27",
                        "WED" to "28",
                        "THU" to "29",
                        "FRI" to "30",
                        "SAT" to "31"
                    )
                    days.forEachIndexed { index, (day, date) ->
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(
                                    if (day == "MON") Color(0xFFE8E8FF)
                                    else Color(0xFFF5F5F5)
                                )
                                .padding(vertical = 8.dp, horizontal = 12.dp)
                        ) {
                            Text(
                                text = day,
                                fontSize = 12.sp,
                                color = Color.Gray
                            )
                            Text(
                                text = date,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }

                // Today Header
                Text(
                    text = "Today, 26 Monday",
                    color = Color(0xFF4A6EE0),
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Medium,
                    modifier = Modifier.padding(vertical = 16.dp)
                )
            }

            // Time Sections
            item {
                TimeSection(
                    title = "Morning",
                    person = "Mum",
                    tasks = medicationTasks.filter { it.timeOfDay == "Morning" },
                    onTaskToggle = { task -> viewModel.toggleTask(task) },
                    onSendReminder = {
                        viewModel.sendReminder("Mum", "Morning")
                        showNotification = true
                    }
                )
            }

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
        }
    }

    // Notification
    AnimatedVisibility(
        visible = showNotification,
        enter = slideInVertically(
            initialOffsetY = { -it },
            animationSpec = tween(300)
        ) + fadeIn(),
        exit = slideOutVertically(
            targetOffsetY = { -it },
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
                Text(
                    text = "Reminder sent! 📬",
                    color = Color.White,
                    fontWeight = FontWeight.Medium
                )
            }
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

    Column(
        modifier = Modifier.padding(bottom = 16.dp)
    ) {
        Text(
            text = title,
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .border(
                    width = 1.dp,
                    color = Color(0xFFE0E0E0),
                    shape = RoundedCornerShape(12.dp)
                ),
            shape = RoundedCornerShape(12.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                // Person Info
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(bottom = 12.dp)
                ) {
                    Surface(
                        modifier = Modifier.size(40.dp),
                        shape = CircleShape,
                        color = Color(0xFFFF9999)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Person,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier
                                .padding(8.dp)
                                .size(24.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = person,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Medium
                    )
                }

                // Tasks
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
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Checkbox(
                                checked = task.isCompleted,
                                onCheckedChange = { onTaskToggle(task) },
                                colors = CheckboxDefaults.colors(
                                    checkedColor = Color.White,
                                    checkmarkColor = Color(0xFF4A6EE0)
                                )
                            )
                            Text(text = task.medicationName)
                        }
                        IconButton(
                            onClick = { /* Show options */ }
                        ) {
                            Icon(
                                imageVector = Icons.Default.MoreVert,
                                contentDescription = "More options"
                            )
                        }
                    }
                }

                // Send Reminder Button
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
            }
        }
    }
}