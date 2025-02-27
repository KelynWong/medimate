package com.example.medimate.ui.home

import android.os.Build
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.fragment.app.Fragment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.ComposeView
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.medimate.model.CalendarView
import com.example.medimate.model.MedicationTask
import androidx.compose.material.icons.Icons
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp
import com.example.medimate.data.HomeDataRepository
import com.example.medimate.ui.theme.MediMateTheme
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.YearMonth
import java.time.format.DateTimeFormatter
import java.time.format.TextStyle
import java.time.temporal.ChronoUnit
import java.time.temporal.TemporalAdjusters
import java.util.Locale
import android.content.Intent
import android.provider.MediaStore
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Settings
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.window.Dialog
import com.example.medimate.model.Frequency
import com.example.medimate.model.TimeOfDay
import java.time.Instant
import java.time.ZoneId
import com.example.medimate.model.CustomFrequency


class HomeFragment : Fragment() {

    private lateinit var homeViewModel: HomeViewModel

    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val homeDataRepository = HomeDataRepository()
        homeViewModel = HomeViewModel(homeDataRepository)

        val composeView = ComposeView(requireContext()).apply {
            setContent {
                MediMateTheme {
                    Surface(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(bottom = 72.dp)
                    ) {
                        HomeScreen(homeViewModel)
                    }
                }
            }
        }

        return composeView
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun HomeScreen(homeViewModel: HomeViewModel) {
    val streakData by homeViewModel.streakData.observeAsState(emptyMap())

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Header()
        Spacer(modifier = Modifier.height(8.dp))
        CalendarViewSelector(
            selectedView = homeViewModel.selectedView.value,
            onViewSelected = homeViewModel::setCalendarView
        )
        Spacer(modifier = Modifier.height(16.dp))
        when (homeViewModel.selectedView.value) {
            CalendarView.WEEK -> {
                val selectedDate = homeViewModel.selectedDate.value
                val startOfWeek = selectedDate.with(DayOfWeek.MONDAY)
                val weekDays = (0..6).map { startOfWeek.plusDays(it.toLong()) }

                WeekView(
                    selectedDate = selectedDate,
                    onDateSelected = homeViewModel::setSelectedDate,
                    streakData = streakData,
                    weekDays = weekDays,
                    homeViewModel = homeViewModel
                )
            }
            CalendarView.MONTH -> MonthView(
                selectedDate = homeViewModel.selectedDate.value,
                onDateSelected = homeViewModel::setSelectedDate,
                streakData = streakData,
                homeViewModel = homeViewModel
            )
            CalendarView.YEAR -> YearView(
                selectedMonth = homeViewModel.selectedDate.value.monthValue,
                onMonthSelected = { month ->
                    if (homeViewModel.selectedDate.value.monthValue != month) {
                        val currentDay = homeViewModel.selectedDate.value.dayOfMonth
                        val daysInNewMonth = YearMonth.of(LocalDate.now().year, month).lengthOfMonth()
                        val validDay = currentDay.coerceAtMost(daysInNewMonth)
                        homeViewModel.setSelectedDate(LocalDate.of(LocalDate.now().year, month, validDay))
                    }
                },
                selectedDate = homeViewModel.selectedDate.value,
                onDateSelected = homeViewModel::setSelectedDate,
                streakData = streakData,
                homeViewModel = homeViewModel
            )
        }

        Spacer(modifier = Modifier.height(16.dp))
        DateHeader(homeViewModel.selectedDate.value, homeViewModel) // Pass the ViewModel here
        TasksList(
            morningTasks = homeViewModel.morningTasks.value,
            afternoonTasks = homeViewModel.afternoonTasks.value,
            nightTasks = homeViewModel.nightTasks.value,
            onTaskCompleted = { taskId, isCompleted ->
                homeViewModel.updateTaskCompletion(taskId, isCompleted)
            }
        )
    }
}

@Composable
fun Header() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = "Hello, ",
                style = MaterialTheme.typography.headlineMedium
            )
            Text(
                text = "Kelyn Wong!",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.primary
            )
        }
        Icon(
            imageVector = Icons.Default.Settings,
            contentDescription = "Settings",
            modifier = Modifier.size(40.dp)
        )
    }
}

@Composable
fun CalendarViewSelector(
    selectedView: CalendarView,
    onViewSelected: (CalendarView) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp))
            .background(Color(0xFFE0E0E0))
            .padding(4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        CalendarViewOption(
            text = "This week",
            isSelected = selectedView == CalendarView.WEEK,
            onClick = { onViewSelected(CalendarView.WEEK) }
        )
        CalendarViewOption(
            text = "This month",
            isSelected = selectedView == CalendarView.MONTH,
            onClick = { onViewSelected(CalendarView.MONTH) }
        )
        CalendarViewOption(
            text = "This year",
            isSelected = selectedView == CalendarView.YEAR,
            onClick = { onViewSelected(CalendarView.YEAR) }
        )
    }
}

@Composable
fun CalendarViewOption(
    text: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(20.dp))
            .background(if (isSelected) Color(0xFF81D4FA) else Color.Transparent)
            .clickable(onClick = onClick)
            .padding(vertical = 8.dp, horizontal = 12.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            color = if (isSelected) Color.White else Color.Gray
        )
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun WeekView(
    selectedDate: LocalDate,
    onDateSelected: (LocalDate) -> Unit,
    streakData: Map<LocalDate, Int>,
    weekDays: List<LocalDate>,
    homeViewModel: HomeViewModel
) {
    Column(modifier = Modifier.fillMaxWidth()) {  // Add Column wrapper
        // Column headers for days of week
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            DayOfWeek.entries.forEach { day ->
                Text(
                    text = day.name.take(3),
                    modifier = Modifier.weight(1f),
                    textAlign = TextAlign.Center,
                    fontSize = 12.sp
                )
            }
        }

        LazyVerticalGrid(
            columns = GridCells.Fixed(7),
            modifier = Modifier
                .fillMaxWidth()
                .height(68.dp)
                .padding(4.dp)
        ) {
            items(weekDays.size) { index ->
                val date = weekDays[index]
                val tasksForDate = homeViewModel.getTasksForDate(date)
                CalendarDay(
                    date = date,
                    isSelected = date == selectedDate,
                    streakCount = streakData[date],
                    tasks = tasksForDate,
                    onClick = { onDateSelected(date) }
                )
            }
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun MonthView(
    selectedDate: LocalDate,
    onDateSelected: (LocalDate) -> Unit,
    streakData: Map<LocalDate, Int>,
    homeViewModel: HomeViewModel
) {
    val month = selectedDate.month
    val year = selectedDate.year

    // Get the first day of the month and determine the start of the first week
    val firstDayOfMonth = LocalDate.of(year, month, 1)
    val lastDayOfMonth = LocalDate.of(year, month, firstDayOfMonth.lengthOfMonth())

    // Find the Monday before or on the first day of month
    val startOfFirstWeek = firstDayOfMonth.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY))

    // Calculate the last Monday we need to display (the one containing or before the last day)
    val endOfLastWeek = lastDayOfMonth.with(TemporalAdjusters.nextOrSame(DayOfWeek.SUNDAY))

    // Calculate number of weeks to display
    val numberOfDays = ChronoUnit.DAYS.between(startOfFirstWeek, endOfLastWeek) + 1
    val numberOfWeeks = (numberOfDays / 7).toInt()

    Column(
        modifier = Modifier
            .fillMaxWidth()
    ) {
        // Column headers for days of week
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            DayOfWeek.entries.forEach { day ->
                Text(
                    text = day.name.take(3),
                    modifier = Modifier.weight(1f),
                    textAlign = TextAlign.Center,
                    fontSize = 12.sp
                )
            }
        }

        // Calendar grid
        LazyVerticalGrid(
            columns = GridCells.Fixed(7),
            modifier = Modifier
                .fillMaxWidth()
                .height((numberOfWeeks * 55).dp)
                .padding(4.dp)
        ) {
            // Calculate all days to display
            val allDays = mutableListOf<Pair<LocalDate, Boolean>>()

            // Add days from previous month (but mark them as not in current month)
            var currentDate = startOfFirstWeek
            while (currentDate.isBefore(firstDayOfMonth)) {
                allDays.add(Pair(currentDate, false))
                currentDate = currentDate.plusDays(1)
            }

            // Add days from current month
            while (currentDate.month == month) {
                allDays.add(Pair(currentDate, true))
                currentDate = currentDate.plusDays(1)
            }

            // Add days from next month to fill the grid
            while (allDays.size < numberOfWeeks * 7) {
                allDays.add(Pair(currentDate, false))
                currentDate = currentDate.plusDays(1)
            }

            items(allDays.size) { index ->
                val (date, isCurrentMonth) = allDays[index]
                Box(
                    modifier = Modifier
                        .aspectRatio(1f)
                ) {
                    if (isCurrentMonth) {
                        val tasksForDate = homeViewModel.getTasksForDate(date)
                        CalendarDay(
                            date = date,
                            isSelected = date == selectedDate,
                            streakCount = streakData[date],
                            tasks = tasksForDate,
                            onClick = { onDateSelected(date) }
                        )
                    } else {
                        // Empty space or faded text for days outside current month
                        Text(
                            text = date.dayOfMonth.toString(),
                            modifier = Modifier
                                .fillMaxSize()
                                .alpha(0.3f),
                            textAlign = TextAlign.Center,
                            color = Color.Gray,
                            fontSize = 18.sp
                        )
                    }
                }
            }
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun YearView(
    selectedMonth: Int,
    onMonthSelected: (Int) -> Unit,
    selectedDate: LocalDate,
    onDateSelected: (LocalDate) -> Unit,
    streakData: Map<LocalDate, Int>,
    homeViewModel: HomeViewModel
) {
    val currentYear = LocalDate.now().year
    val months = (1..12).map { month -> LocalDate.of(currentYear, month, 1) }

    val pagerState = rememberPagerState(
        initialPage = selectedMonth - 1,
        pageCount = { months.size }
    )

    Column(modifier = Modifier.fillMaxWidth()) {
        // Month header
        Text(
            text = months[pagerState.currentPage].month.getDisplayName(TextStyle.FULL, Locale.getDefault()),
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 8.dp),
            textAlign = TextAlign.Center,
            fontWeight = FontWeight.Bold,
            fontSize = 18.sp
        )

        // Column headers for days of week
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            DayOfWeek.entries.forEach { day ->
                Text(
                    text = day.name.take(3),
                    modifier = Modifier.weight(1f),
                    textAlign = TextAlign.Center,
                    fontSize = 12.sp
                )
            }
        }

        HorizontalPager(
            state = pagerState,
            modifier = Modifier.fillMaxWidth()
        ) { page ->
            val month = months[page].month
            val year = months[page].year

            // Get the first day of the month and determine the start of the first week
            val firstDayOfMonth = LocalDate.of(year, month, 1)
            val lastDayOfMonth = LocalDate.of(year, month, firstDayOfMonth.lengthOfMonth())

            // Find the Monday before or on the first day of month
            val startOfFirstWeek = firstDayOfMonth.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY))

            // Calculate the last Sunday we need to display
            val endOfLastWeek = lastDayOfMonth.with(TemporalAdjusters.nextOrSame(DayOfWeek.SUNDAY))

            // Calculate number of weeks to display
            val numberOfDays = ChronoUnit.DAYS.between(startOfFirstWeek, endOfLastWeek) + 1
            val numberOfWeeks = (numberOfDays / 7).toInt()

            // Calendar grid with proper alignment
            LazyVerticalGrid(
                columns = GridCells.Fixed(7),
                modifier = Modifier
                    .fillMaxWidth()
                    .height((numberOfWeeks * 55).dp)
                    .padding(4.dp)
            ) {
                // Calculate all days to display
                val allDays = mutableListOf<Pair<LocalDate, Boolean>>()

                // Add days from previous month (but mark them as not in current month)
                var currentDate = startOfFirstWeek
                while (currentDate.isBefore(firstDayOfMonth)) {
                    allDays.add(Pair(currentDate, false))
                    currentDate = currentDate.plusDays(1)
                }

                // Add days from current month
                while (currentDate.month == month) {
                    allDays.add(Pair(currentDate, true))
                    currentDate = currentDate.plusDays(1)
                }

                // Add days from next month to fill the grid
                while (allDays.size < numberOfWeeks * 7) {
                    allDays.add(Pair(currentDate, false))
                    currentDate = currentDate.plusDays(1)
                }

                items(allDays.size) { index ->
                    val (date, isCurrentMonth) = allDays[index]
                    Box(
                        modifier = Modifier
                            .aspectRatio(1f)
                    ) {
                        if (isCurrentMonth) {
                            val tasksForDate = homeViewModel.getTasksForDate(date)
                            CalendarDay(
                                date = date,
                                isSelected = date == selectedDate,
                                streakCount = streakData[date],
                                tasks = tasksForDate,
                                onClick = { onDateSelected(date) }
                            )
                        } else {
                            // Faded text for days outside current month
                            Text(
                                text = date.dayOfMonth.toString(),
                                modifier = Modifier
                                    .fillMaxSize()
                                    .alpha(0.3f),
                                textAlign = TextAlign.Center,
                                color = Color.Gray,
                                fontSize = 18.sp
                            )
                        }
                    }
                }
            }
        }
    }

    LaunchedEffect(pagerState.currentPage) {
        onMonthSelected(months[pagerState.currentPage].monthValue)
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun CalendarDay(
    date: LocalDate,
    isSelected: Boolean,
    streakCount: Int? = null,
    onClick: () -> Unit,
    tasks: List<MedicationTask> = emptyList()
) {
    val currentDate = LocalDate.now()

    // Calculate background color based on task completion status and date
    val backgroundColor = when {
        date.isAfter(currentDate) -> Color.Transparent // Future dates are always transparent
        tasks.isEmpty() -> Color.Transparent // No tasks
        tasks.all { it.isCompleted } -> Color(0xFFB2DFBA) // Light green - all completed
        tasks.none { it.isCompleted } -> Color(0xFFFFCDD2) // Light red - none completed
        else -> Color(0xFFFFE0B2) // Light yellow - partially completed
    }

    Box(
        modifier = Modifier
            .width(56.dp)
            .height(56.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(
                when {
                    isSelected -> MaterialTheme.colorScheme.primary.copy(alpha = 0.2f)
                    else -> backgroundColor
                }
            )
            .border(
                width = 1.dp,
                color = if (isSelected) MaterialTheme.colorScheme.primary else Color.LightGray,
                shape = RoundedCornerShape(12.dp)
            )
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxSize()
        ) {
            Text(
                text = date.dayOfMonth.toString(),
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = if (isSelected) MaterialTheme.colorScheme.primary else Color.Black
            )
            if (streakCount != null) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Text(text = streakCount.toString(), fontSize = 12.sp, color = Color.Black)
                    Text(text = "🔥", fontSize = 14.sp)
                }
            }
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun DateHeader(selectedDate: LocalDate, homeViewModel: HomeViewModel) {
    val context = LocalContext.current
    val dateFormatter = DateTimeFormatter.ofPattern("dd MMM, EEEE")

    val showTaskDialog = remember { mutableStateOf(false) }

    val cameraLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult()
    ) { result ->
        // Handle camera result here
    }

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = selectedDate.format(dateFormatter),
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.primary
        )
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(
                onClick = {
                    val cameraIntent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
                    if (cameraIntent.resolveActivity(context.packageManager) != null) {
                        cameraLauncher.launch(cameraIntent)
                    } else {
                        Toast.makeText(context, "Cannot open camera", Toast.LENGTH_SHORT).show()
                    }
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF81D4FA)
                )
            ) {
                Text("Add via 📷")
            }
            Button(
                onClick = { showTaskDialog.value = true },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF81D4FA)
                )
            ) {
                Text("Add")
            }
        }
    }

    if (showTaskDialog.value) {
        CreateTaskDialog(
            onDismiss = { showTaskDialog.value = false },
            onTaskCreated = {
                // Handle new task creation
                showTaskDialog.value = false
            },
            homeViewModel = homeViewModel
        )
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreateTaskDialog(onDismiss: () -> Unit, onTaskCreated: () -> Unit, homeViewModel: HomeViewModel) {
    val taskName = remember { mutableStateOf("") }
    val isRepeatEnabled = remember { mutableStateOf(false) } // Toggle state

    val startDate = remember { mutableStateOf<LocalDate?>(null) }
    val endDate = remember { mutableStateOf<LocalDate?>(null) }
    val selectedDate = remember { mutableStateOf<LocalDate?>(null) } // For non-repeating tasks

    val selectedTimeOfDay = remember { mutableStateOf(TimeOfDay.Morning) }
    val selectedFrequency = remember { mutableStateOf(Frequency.Daily) }

    val showDatePicker = remember { mutableStateOf(false) }
    val showStartDatePicker = remember { mutableStateOf(false) }
    val showEndDatePicker = remember { mutableStateOf(false) }

    val customDays = remember { mutableStateOf(2) } // Default to 2 days for custom frequency

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(8.dp),
            color = Color.White
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                // Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Create New Task",
                        style = MaterialTheme.typography.titleLarge
                    )
                    IconButton(onClick = onDismiss) {
                        Icon(Icons.Default.Close, contentDescription = "Close")
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Task name field
                Text("Task name")
                OutlinedTextField(
                    value = taskName.value,
                    onValueChange = { taskName.value = it },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Repeat Toggle
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Repeat Task")
                    Switch(
                        checked = isRepeatEnabled.value,
                        onCheckedChange = { isRepeatEnabled.value = it }
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Conditional UI based on Repeat Toggle
                if (isRepeatEnabled.value) {
                    // Start and End Date Fields
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("Start date")
                            OutlinedTextField(
                                value = startDate.value?.toString() ?: "",
                                onValueChange = {},
                                readOnly = true,
                                trailingIcon = {
                                    IconButton(onClick = { showStartDatePicker.value = true }) {
                                        Icon(
                                            imageVector = Icons.Default.DateRange,
                                            contentDescription = "Select start date"
                                        )
                                    }
                                },
                                modifier = Modifier.fillMaxWidth()
                            )
                        }

                        Spacer(modifier = Modifier.width(8.dp))

                        Column(modifier = Modifier.weight(1f)) {
                            Text("End date")
                            OutlinedTextField(
                                value = endDate.value?.toString() ?: "",
                                onValueChange = {},
                                readOnly = true,
                                trailingIcon = {
                                    IconButton(onClick = { showEndDatePicker.value = true }) {
                                        Icon(
                                            imageVector = Icons.Default.DateRange,
                                            contentDescription = "Select end date"
                                        )
                                    }
                                },
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    // Frequency Dropdown
                    FrequencySelector(
                        frequency = selectedFrequency.value,
                        customDays = customDays.value,
                        onFrequencyChange = { selectedFrequency.value = it },
                        onCustomDaysChange = { customDays.value = it }
                    )

                    Spacer(modifier = Modifier.height(8.dp))
                } else {
                    // Single Date Field
                    Text("Date")
                    OutlinedTextField(
                        value = selectedDate.value?.toString() ?: "",
                        onValueChange = {},
                        readOnly = true,
                        trailingIcon = {
                            IconButton(onClick = { showDatePicker.value = true }) {
                                Icon(
                                    imageVector = Icons.Default.DateRange,
                                    contentDescription = "Select date"
                                )
                            }
                        },
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(8.dp))
                }

                // Time of Day Dropdown
                Text("Time of Day")
                var expandedTimeOfDay by remember { mutableStateOf(false) }
                ExposedDropdownMenuBox(
                    expanded = expandedTimeOfDay,
                    onExpandedChange = { expandedTimeOfDay = it }
                ) {
                    OutlinedTextField(
                        value = selectedTimeOfDay.value.name,
                        onValueChange = {},
                        readOnly = true,
                        trailingIcon = {
                            ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedTimeOfDay)
                        },
                        colors = ExposedDropdownMenuDefaults.outlinedTextFieldColors(),
                        modifier = Modifier
                            .menuAnchor(type = MenuAnchorType.PrimaryNotEditable, enabled = true)
                            .fillMaxWidth()
                    )

                    ExposedDropdownMenu(
                        expanded = expandedTimeOfDay,
                        onDismissRequest = { expandedTimeOfDay = false }
                    ) {
                        TimeOfDay.entries.forEach { timeOfDay ->
                            DropdownMenuItem(
                                text = { Text(timeOfDay.name) },
                                onClick = {
                                    selectedTimeOfDay.value = timeOfDay
                                    expandedTimeOfDay = false
                                }
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Create button
                Button(
                    onClick = {
                        if (isRepeatEnabled.value) {
                            // Add multiple tasks based on repeat logic
                            homeViewModel.addRepeatedTasks(
                                title = taskName.value,
                                startDate = startDate.value ?: LocalDate.now(),
                                endDate = endDate.value ?: LocalDate.now(),
                                timeOfDay = selectedTimeOfDay.value,
                                frequency = selectedFrequency.value,
                                customFrequency = if (selectedFrequency.value == Frequency.Custom)
                                    CustomFrequency(customDays.value) else null
                            )
                        } else {
                            // Add a single task
                            val newTask = MedicationTask(
                                id = "${selectedTimeOfDay.value}-${selectedDate.value}-new",
                                title = taskName.value,
                                timeOfDay = selectedTimeOfDay.value,
                                date = selectedDate.value ?: LocalDate.now()
                            )
                            homeViewModel.addTask(newTask)
                        }
                        onTaskCreated()
                        onDismiss()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4FC3F7)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Create New")
                }
            }
        }
    }

    if (showDatePicker.value) {
        val datePickerState = rememberDatePickerState()

        DatePickerDialog(
            onDismissRequest = { showDatePicker.value = false },
            confirmButton = {
                TextButton(onClick = {
                    datePickerState.selectedDateMillis?.let {
                        selectedDate.value = Instant.ofEpochMilli(it)
                            .atZone(ZoneId.systemDefault())
                            .toLocalDate()
                    }
                    showDatePicker.value = false
                }) {
                    Text("OK")
                }
            },
            dismissButton = {
                TextButton(onClick = { showDatePicker.value = false }) {
                    Text("Cancel")
                }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }

    if (showStartDatePicker.value) {
        val datePickerState = rememberDatePickerState()

        DatePickerDialog(
            onDismissRequest = { showStartDatePicker.value = false },
            confirmButton = {
                TextButton(onClick = {
                    datePickerState.selectedDateMillis?.let {
                        startDate.value = Instant.ofEpochMilli(it)
                            .atZone(ZoneId.systemDefault())
                            .toLocalDate()
                    }
                    showStartDatePicker.value = false
                }) {
                    Text("OK")
                }
            },
            dismissButton = {
                TextButton(onClick = { showStartDatePicker.value = false }) {
                    Text("Cancel")
                }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }

    if (showEndDatePicker.value) {
        val datePickerState = rememberDatePickerState()

        DatePickerDialog(
            onDismissRequest = { showEndDatePicker.value = false },
            confirmButton = {
                TextButton(onClick = {
                    datePickerState.selectedDateMillis?.let {
                        endDate.value = Instant.ofEpochMilli(it)
                            .atZone(ZoneId.systemDefault())
                            .toLocalDate()
                    }
                    showEndDatePicker.value = false
                }) {
                    Text("OK")
                }
            },
            dismissButton = {
                TextButton(onClick = { showEndDatePicker.value = false }) {
                    Text("Cancel")
                }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FrequencySelector(
    frequency: Frequency,
    customDays: Int,
    onFrequencyChange: (Frequency) -> Unit,
    onCustomDaysChange: (Int) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    Column {
        // Frequency dropdown
        Text("Frequency")
        ExposedDropdownMenuBox(
            expanded = expanded,
            onExpandedChange = { expanded = it }
        ) {
            OutlinedTextField(
                value = Frequency.getDisplayName(frequency),
                onValueChange = {},
                readOnly = true,
                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded)
                },
                colors = ExposedDropdownMenuDefaults.outlinedTextFieldColors(),
                modifier = Modifier
                    .menuAnchor(type = MenuAnchorType.PrimaryNotEditable, enabled = true)
                    .fillMaxWidth()
            )

            ExposedDropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                Frequency.entries.forEach { frequencyOption ->
                    DropdownMenuItem(
                        text = { Text(Frequency.getDisplayName(frequencyOption)) },
                        onClick = {
                            onFrequencyChange(frequencyOption)
                            expanded = false
                        }
                    )
                }
            }
        }

        // Custom frequency input
        AnimatedVisibility(visible = frequency == Frequency.Custom) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Every",
                    modifier = Modifier.padding(end = 8.dp)
                )
                OutlinedTextField(
                    value = customDays.toString(),
                    onValueChange = { value ->
                        value.toIntOrNull()?.let {
                            if (it > 0) onCustomDaysChange(it)
                        }
                    },
                    modifier = Modifier.width(64.dp),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                )
                Text(
                    text = "days",
                    modifier = Modifier.padding(start = 8.dp)
                )
            }
        }
    }
}

@Composable
fun TasksList(
    morningTasks: List<MedicationTask>,
    afternoonTasks: List<MedicationTask>,
    nightTasks: List<MedicationTask>,
    onTaskCompleted: (String, Boolean) -> Unit
) {
    val scrollState = rememberScrollState()
    Column (
        modifier = Modifier.verticalScroll(scrollState)
    ) {
        TaskSection("Morning", morningTasks, onTaskCompleted)
        TaskSection("Afternoon", afternoonTasks, onTaskCompleted)
        TaskSection("Night", nightTasks, onTaskCompleted)
    }
}

@Composable
fun TaskSection(
    title: String,
    tasks: List<MedicationTask>,
    onTaskCompleted: (String, Boolean) -> Unit
) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleMedium,
        color = Color.Gray,
        modifier = Modifier.padding(vertical = 8.dp)
    )
    if (tasks.isEmpty()) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "No task",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.Gray
            )
        }
    } else {
        tasks.forEach { task ->
            TaskItem(task, onTaskCompleted)
        }
    }
}

@Composable
fun TaskItem(
    task: MedicationTask,
    onTaskCompleted: (String, Boolean) -> Unit = { _, _ -> }
) {
    val currentDate = LocalDate.now()
    val isTaskInFuture = task.date.isAfter(currentDate)

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (task.isCompleted) Color(0xFF81D4FA) else Color.White
        )
    ) {
        Row(
            modifier = Modifier
                .padding(8.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(task.title)
            if (task.hasCheckbox) {
                Checkbox(
                    checked = task.isCompleted,
                    onCheckedChange = { isChecked ->
                        if (!isTaskInFuture) { // Only allow changes for past or current dates
                            onTaskCompleted(task.id, isChecked)
                        }
                    },
                    enabled = !isTaskInFuture, // Disable checkbox for future dates
                    colors = CheckboxDefaults.colors(
                        checkedColor = MaterialTheme.colorScheme.primary,
                        uncheckedColor = Color.Gray,
                        disabledCheckedColor = Color.Gray,
                        disabledUncheckedColor = Color.LightGray
                    )
                )
            }
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Preview
@Composable
fun PreviewHomeScreen() {
    HomeScreen(homeViewModel = HomeViewModel(HomeDataRepository()))
}
