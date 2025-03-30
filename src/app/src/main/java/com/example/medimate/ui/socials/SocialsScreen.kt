package com.example.medimate.ui.socials

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import LocalExtendedColorScheme
import com.example.medimate.ui.socials.FeedPost
import com.example.medimate.ui.theme.MediMateTheme
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.time.LocalDate
import kotlin.random.Random

// ─────────────────────────────────────────────────────────────────────────────
// Enums for Medication History view and Person toggle
// ─────────────────────────────────────────────────────────────────────────────
enum class MedHistoryView { WEEK, MONTH, YEAR }
enum class Person { ME, MOM, DAD }

// ─────────────────────────────────────────────────────────────────────────────
// FamilyScheduleScreen: Main composable for the Socials screen.
// ─────────────────────────────────────────────────────────────────────────────
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FamilyScheduleScreen(viewModel: SocialsViewModel) {
    val context = LocalContext.current
    var isDarkMode by remember { mutableStateOf(false) }

    val medicationTasks by viewModel.medicationTasks.collectAsState()
    val feedPosts by viewModel.feed.collectAsState()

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

    // Use your custom theme; dynamicColor is false so API 31 code is not reached.
    MediMateTheme(
        context = context,
        darkTheme = isDarkMode,
        dynamicColor = false
    ) {
        Scaffold(
            snackbarHost = { SnackbarHost(snackbarHostState) },
            topBar = {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    ProfileCard(name = "Kelyn")
                    IconButton(onClick = { isDarkMode = !isDarkMode }) {
                        Icon(
                            imageVector = if (isDarkMode) Icons.Default.LightMode else Icons.Default.DarkMode,
                            contentDescription = "Toggle dark/light mode"
                        )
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
                            icon = { Icon(Icons.Default.Chat, contentDescription = null) },
                            selected = false,
                            onClick = {}
                        )
                        NavigationBarItem(
                            icon = { Icon(Icons.Default.Notifications, contentDescription = null) },
                            selected = false,
                            onClick = {}
                        )
                        NavigationBarItem(
                            icon = { Icon(Icons.Default.Home, contentDescription = null) },
                            selected = true,
                            onClick = {}
                        )
                        NavigationBarItem(
                            icon = { Icon(Icons.Default.EmojiEvents, contentDescription = null) },
                            selected = false,
                            onClick = {}
                        )
                        NavigationBarItem(
                            icon = { Icon(Icons.Default.Group, contentDescription = null) },
                            selected = false,
                            onClick = {}
                        )
                    }
                }
            }
        ) { paddingValues ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
            ) {
                LazyColumn(
                    modifier = Modifier
                        .weight(1f)
                        .padding(horizontal = 16.dp)
                ) {
                    // Streak and Progress
                    item {
                        StreakTracker(streakCount)
                        if (streakCount >= 3) {
                            Text(
                                text = "🎉 Amazing! You're on fire!",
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
                    // Enhanced Medication History with triple-user and view toggles
                    item {
                        EnhancedMedicationHistory()
                    }
                    // Time Sections for tasks
                    item {
                        TimeSection(
                            title = "Morning",
                            person = "Mum",
                            tasks = medicationTasks.filter { it.timeOfDay == "Morning" },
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
                            title = "Afternoon",
                            person = "Dad",
                            tasks = medicationTasks.filter { it.timeOfDay == "Afternoon" },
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
                            title = "Night",
                            person = "Mum",
                            tasks = medicationTasks.filter { it.timeOfDay == "Night" },
                            onTaskToggle = {},
                            onSendReminder = {
                                scope.launch {
                                    snackbarHostState.showSnackbar("Reminder sent! 📬")
                                }
                            }
                        )
                    }
                    // Modern Tip Section
                    item {
                        ModernTipSection(tip = dailyTip)
                    }
                    // Family Feed as chat messages
                    item {
                        Text(
                            text = "Family Feed",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(top = 16.dp)
                        )
                    }
                    items(feedPosts) { post: FeedPost ->
                        ChatMessage(post = post)
                    }
                }
                // Post Row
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
                    Button(
                        onClick = {
                            if (newPost.isNotBlank()) {
                                viewModel.addPost("Kelyn", newPost)
                                newPost = ""
                            }
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.primary,
                            contentColor = MaterialTheme.colorScheme.onPrimary
                        )
                    ) {
                        Text("Post")
                    }
                }
            }
        }
    }
}

// ─────────────────────────────────────────────────────────────────────────────
// ProfileCard, StreakTracker, ProgressSection, FamilyDashboard remain unchanged
// ─────────────────────────────────────────────────────────────────────────────
@Composable
fun ProfileCard(name: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Surface(
            modifier = Modifier.size(48.dp),
            shape = CircleShape,
            color = MaterialTheme.colorScheme.secondaryContainer
        ) {
            Icon(
                imageVector = Icons.Default.Person,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSecondaryContainer,
                modifier = Modifier.padding(8.dp)
            )
        }
        Spacer(modifier = Modifier.width(12.dp))
        Column {
            Text(
                text = "Welcome back,",
                fontSize = 14.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = name,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Composable
fun StreakTracker(streakCount: Int) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 16.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "🔥 You're on a $streakCount-day streak!",
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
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
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface
        )
        LinearProgressIndicator(
            progress = percentage,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 32.dp),
            color = MaterialTheme.colorScheme.primary
        )
    }
}

@Composable
fun FamilyDashboard() {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "📊 Family Overview",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 8.dp),
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Mum", color = MaterialTheme.colorScheme.onSurface)
                    Text("66%", fontWeight = FontWeight.SemiBold, color = MaterialTheme.colorScheme.primary)
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Dad", color = MaterialTheme.colorScheme.onSurface)
                    Text("33%", fontWeight = FontWeight.SemiBold, color = MaterialTheme.colorScheme.error)
                }
            }
        }
    }
}

// ─────────────────────────────────────────────────────────────────────────────
// Enhanced Medication History Section with triple-user toggle
// ─────────────────────────────────────────────────────────────────────────────
@Composable
fun EnhancedMedicationHistory() {
    var selectedUser by remember { mutableStateOf(Person.ME) }
    var selectedView by remember { mutableStateOf(MedHistoryView.WEEK) }

    // User toggle row: Me, Mom, Dad
    MedicationHistoryUserSelector(
        currentUser = selectedUser,
        onUserSelected = { selectedUser = it }
    )

    // Display dynamic title based on selected user
    val userLabel = when (selectedUser) {
        Person.ME -> "Me"
        Person.MOM -> "Mom"
        Person.DAD -> "Dad"
    }
    Text(
        text = "$userLabel's Medication History",
        fontSize = 16.sp,
        fontWeight = FontWeight.Medium,
        color = MaterialTheme.colorScheme.onSurface
    )

    // Toggle row for history view (Week, Month, Year)
    HistoryViewSelector(
        currentView = selectedView,
        onViewSelected = { selectedView = it }
    )

    // Determine total days based on view
    val totalDays = when (selectedView) {
        MedHistoryView.WEEK -> 7
        MedHistoryView.MONTH -> 30
        MedHistoryView.YEAR -> 90  // Or 365 if desired
    }

    // For demo: generate random Boolean status for each day
    val dayStatus = remember(selectedUser, selectedView) {
        List(totalDays) { Random.nextBoolean() }
    }

    Spacer(modifier = Modifier.height(8.dp))
    LazyVerticalGrid(
        columns = GridCells.Fixed(7),
        modifier = Modifier.heightIn(max = 200.dp)
    ) {
        items(dayStatus.size) { index ->
            val done = dayStatus[index]
            DayIndicator(dayIndex = index + 1, isDone = done)
        }
    }
}

@Composable
fun MedicationHistoryUserSelector(
    currentUser: Person,
    onUserSelected: (Person) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .clip(RoundedCornerShape(24.dp))
            .background(MaterialTheme.colorScheme.secondaryContainer)
            .padding(4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        HistoryOption("Me", currentUser == Person.ME) { onUserSelected(Person.ME) }
        HistoryOption("Mom", currentUser == Person.MOM) { onUserSelected(Person.MOM) }
        HistoryOption("Dad", currentUser == Person.DAD) { onUserSelected(Person.DAD) }
    }
}

// ─────────────────────────────────────────────────────────────────────────────
// History view selector (Week/Month/Year) & helper functions
// ─────────────────────────────────────────────────────────────────────────────
@Composable
fun HistoryViewSelector(
    currentView: MedHistoryView,
    onViewSelected: (MedHistoryView) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .clip(RoundedCornerShape(24.dp))
            .background(MaterialTheme.colorScheme.secondaryContainer)
            .padding(4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        HistoryOption("Week", currentView == MedHistoryView.WEEK) { onViewSelected(MedHistoryView.WEEK) }
        HistoryOption("Month", currentView == MedHistoryView.MONTH) { onViewSelected(MedHistoryView.MONTH) }
        HistoryOption("Year", currentView == MedHistoryView.YEAR) { onViewSelected(MedHistoryView.YEAR) }
    }
}

@Composable
fun HistoryOption(label: String, isSelected: Boolean, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(20.dp))
            .background(
                if (isSelected) MaterialTheme.colorScheme.inversePrimary else Color.Transparent
            )
            .clickable(onClick = onClick)
            .padding(vertical = 8.dp, horizontal = 12.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = label,
            color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline
        )
    }
}

@Composable
fun DayIndicator(dayIndex: Int, isDone: Boolean) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.padding(4.dp)
    ) {
        Surface(
            modifier = Modifier.size(32.dp),
            shape = CircleShape,
            color = if (isDone)
                LocalExtendedColorScheme.current.taskCompleted
            else
                LocalExtendedColorScheme.current.taskNone
        ) {}
        Text(
            text = dayIndex.toString(),
            fontSize = 12.sp,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}

// ─────────────────────────────────────────────────────────────────────────────
// Modern Tip Section for a sleek tip card
// ─────────────────────────────────────────────────────────────────────────────
@Composable
fun ModernTipSection(tip: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 16.dp),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.secondaryContainer
        )
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.EmojiEvents,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(28.dp)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = tip,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSecondaryContainer
            )
        }
    }
}

// ─────────────────────────────────────────────────────────────────────────────
// ChatMessage: Render feed posts as chat bubbles
// ─────────────────────────────────────────────────────────────────────────────
@Composable
fun ChatMessage(post: FeedPost) {
    val isCurrentUser = post.author == "Kelyn"
    val bubbleColor = if (isCurrentUser)
        MaterialTheme.colorScheme.primaryContainer
    else
        MaterialTheme.colorScheme.surfaceVariant

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = if (isCurrentUser) Arrangement.End else Arrangement.Start
    ) {
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = bubbleColor),
            modifier = Modifier
                .widthIn(max = 280.dp)
                .animateContentSize()
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                if (!isCurrentUser) {
                    Text(
                        text = post.author,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                }
                Text(
                    text = post.content,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

// ─────────────────────────────────────────────────────────────────────────────
// TimeSection with 6-hour cooldown for Send Reminder
// ─────────────────────────────────────────────────────────────────────────────
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TimeSection(
    title: String,
    person: String,
    tasks: List<MedicationTask>,
    onTaskToggle: (MedicationTask) -> Unit,
    onSendReminder: () -> Unit
) {
    var isReminderEnabled by remember { mutableStateOf(true) }
    var remainingTime by remember { mutableStateOf(0L) }

    if (!isReminderEnabled) {
        LaunchedEffect(remainingTime) {
            if (remainingTime > 0) {
                delay(1000L)
                remainingTime--
            } else {
                isReminderEnabled = true
            }
        }
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .border(
                width = 1.dp,
                color = MaterialTheme.colorScheme.outline,
                shape = RoundedCornerShape(12.dp)
            ),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = title,
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.padding(bottom = 12.dp),
                color = MaterialTheme.colorScheme.onSurface
            )
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(bottom = 12.dp)
            ) {
                Surface(
                    modifier = Modifier.size(40.dp),
                    shape = CircleShape,
                    color = MaterialTheme.colorScheme.secondaryContainer
                ) {
                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSecondaryContainer,
                        modifier = Modifier
                            .padding(8.dp)
                            .size(24.dp)
                    )
                }
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = person,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
            tasks.forEach { task ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                        .background(
                            color = MaterialTheme.colorScheme.surfaceVariant,
                            shape = RoundedCornerShape(8.dp)
                        )
                        .padding(8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Checkbox(
                            checked = task.isCompleted,
                            onCheckedChange = { onTaskToggle(task) },
                            colors = CheckboxDefaults.colors(
                                checkedColor = MaterialTheme.colorScheme.primary,
                                checkmarkColor = MaterialTheme.colorScheme.onPrimary,
                                uncheckedColor = MaterialTheme.colorScheme.onSurface
                            )
                        )
                        Text(
                            text = task.medicationName,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                    IconButton(onClick = { /* More options if needed */ }) {
                        Icon(
                            imageVector = Icons.Default.MoreVert,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
            Button(
                onClick = {
                    if (isReminderEnabled) {
                        onSendReminder()
                        isReminderEnabled = false
                        remainingTime = 21600L // 6 hours in seconds
                    }
                },
                enabled = isReminderEnabled,
                modifier = Modifier
                    .align(Alignment.End)
                    .padding(top = 8.dp),
                colors = if (isReminderEnabled)
                    ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary,
                        contentColor = MaterialTheme.colorScheme.onPrimary
                    )
                else
                    ButtonDefaults.buttonColors(
                        containerColor = Color.Gray,
                        contentColor = Color.LightGray
                    )
            ) {
                if (isReminderEnabled) {
                    Text("Send Reminder")
                } else {
                    val hours = remainingTime / 3600
                    val minutes = (remainingTime % 3600) / 60
                    val seconds = remainingTime % 60
                    Text(String.format("%02d:%02d:%02d", hours, minutes, seconds))
                }
            }
        }
    }
}
