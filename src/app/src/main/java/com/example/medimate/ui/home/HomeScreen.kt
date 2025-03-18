package com.example.medimate.ui.home

import LocalExtendedColorScheme
import android.app.Activity
import android.content.Intent
import android.provider.MediaStore
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowRight
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.example.medimate.R
import com.example.medimate.model.CalendarView
import com.example.medimate.model.CustomFrequency
import com.example.medimate.model.Frequency
import com.example.medimate.model.MedicationTask
import com.example.medimate.model.TimeOfDay
import java.time.DayOfWeek
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.time.format.TextStyle
import java.time.temporal.ChronoUnit
import java.time.temporal.TemporalAdjusters
import java.util.Locale
import kotlin.math.min
import kotlin.random.Random
import com.example.medimate.model.DayOfWeek as MyDayOfWeek

@Composable
fun HomeScreen(
    homeViewModel: HomeViewModel,
    onSettingsClick: () -> Unit
) {
    val streakData by homeViewModel.streakData.observeAsState(emptyMap())

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(start = 16.dp, end = 16.dp, top = 8.dp)
    ) {
        Header(onSettingsClick)
        Spacer(modifier = Modifier.height(8.dp))
        CalendarViewSelector(
            selectedView = homeViewModel.selectedView.value,
            onViewSelected = homeViewModel::setCalendarView
        )
        Spacer(modifier = Modifier.height(8.dp))
        CalendarViewComponent(
            selectedDate = homeViewModel.selectedDate.value,
            onDateSelected = homeViewModel::setSelectedDate,
            streakData = streakData,
            homeViewModel = homeViewModel
        )
        Spacer(modifier = Modifier.height(8.dp))
        DateHeader(homeViewModel.selectedDate.value, homeViewModel)
        TasksList(
            morningTasks = homeViewModel.morningTasks.value,
            afternoonTasks = homeViewModel.afternoonTasks.value,
            nightTasks = homeViewModel.nightTasks.value,
            onTaskCompleted = { taskId, isCompleted ->
                homeViewModel.updateTaskCompletion(taskId, isCompleted)
            },
            homeViewModel = homeViewModel
        )
    }
}

@Composable
fun Header(onSettingsClick: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = stringResource(id = R.string.home_greeting) + " ",
                style = MaterialTheme.typography.headlineMedium
            )
            Text(
                text = stringResource(id = R.string.home_user_name),
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.primary
            )
        }
        IconButton(onClick = onSettingsClick) {
            Icon(
                imageVector = Icons.Default.Settings,
                contentDescription = stringResource(id = R.string.home_settings),
                modifier = Modifier.size(40.dp)
            )
        }
    }
}

@Composable
fun CalendarViewComponent(
    selectedDate: LocalDate,
    onDateSelected: (LocalDate) -> Unit,
    streakData: Map<LocalDate, Int>,
    homeViewModel: HomeViewModel
) {
    when (homeViewModel.selectedView.value) {
        CalendarView.WEEK -> WeekView(selectedDate, onDateSelected, streakData, homeViewModel)
        CalendarView.MONTH -> MonthView(selectedDate, onDateSelected, streakData, homeViewModel)
        CalendarView.YEAR -> YearView(selectedDate, onDateSelected, streakData, homeViewModel)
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
            .background(MaterialTheme.colorScheme.secondaryContainer)
            .padding(4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        CalendarViewOption(
            text = stringResource(id = R.string.home_this_week),
            isSelected = selectedView == CalendarView.WEEK,
            onClick = { onViewSelected(CalendarView.WEEK) }
        )
        CalendarViewOption(
            text = stringResource(id = R.string.home_this_month),
            isSelected = selectedView == CalendarView.MONTH,
            onClick = { onViewSelected(CalendarView.MONTH) }
        )
        CalendarViewOption(
            text = stringResource(id = R.string.home_this_year),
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
            .background(if (isSelected) MaterialTheme.colorScheme.inversePrimary else Color.Transparent)
            .clickable(onClick = onClick)
            .padding(vertical = 8.dp, horizontal = 12.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline
        )
    }
}

@Composable
fun CalendarHeader() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        MyDayOfWeek.entries.forEach { day ->
            Text(
                text = MyDayOfWeek.getDisplayName(day).take(3),
                modifier = Modifier.weight(1f),
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.bodyMedium,
            )
        }
    }
}

// Function to generate calendar days for month or year views
fun generateCalendarDays(firstDayOfMonth: LocalDate, lastDayOfMonth: LocalDate): List<Pair<LocalDate, Boolean>> {
    // Find the Monday before or on the first day of month
    val startOfFirstWeek = firstDayOfMonth.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY))

    // Find the Sunday after or on the last day of month
    val endOfLastWeek = lastDayOfMonth.with(TemporalAdjusters.nextOrSame(DayOfWeek.SUNDAY))

    // Calculate number of days to display
    val numberOfDays = ChronoUnit.DAYS.between(startOfFirstWeek, endOfLastWeek) + 1
    val numberOfWeeks = (numberOfDays / 7).toInt()

    val allDays = mutableListOf<Pair<LocalDate, Boolean>>()

    // Add days from previous month (but mark them as not in current month)
    var currentDate = startOfFirstWeek
    while (currentDate.isBefore(firstDayOfMonth)) {
        allDays.add(Pair(currentDate, false))
        currentDate = currentDate.plusDays(1)
    }

    // Add days from current month
    val month = firstDayOfMonth.month
    while (currentDate.month == month) {
        allDays.add(Pair(currentDate, true))
        currentDate = currentDate.plusDays(1)
    }

    // Add days from next month to fill the grid
    while (allDays.size < numberOfWeeks * 7) {
        allDays.add(Pair(currentDate, false))
        currentDate = currentDate.plusDays(1)
    }

    return allDays
}

@Composable
fun CalendarGrid(
    days: List<Pair<LocalDate, Boolean>>,
    selectedDate: LocalDate,
    onDateSelected: (LocalDate) -> Unit,
    streakData: Map<LocalDate, Int>,
    homeViewModel: HomeViewModel,
    columns: Int = 7
) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(columns),
        modifier = Modifier.fillMaxWidth()
    ) {
        items(days.size) { index ->
            val (date, isCurrentMonth) = days[index]
            Box(
                modifier = Modifier.aspectRatio(1f)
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
                        color = MaterialTheme.colorScheme.outlineVariant,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        }
    }
}

@Composable
fun WeekView(
    selectedDate: LocalDate,
    onDateSelected: (LocalDate) -> Unit,
    streakData: Map<LocalDate, Int>,
    homeViewModel: HomeViewModel
) {
    // Calculate week days
    val startOfWeek = selectedDate.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY))
    val weekDays = (0..6).map { startOfWeek.plusDays(it.toLong()) }

    Column(modifier = Modifier.fillMaxWidth()) {
        CalendarHeader()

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

@Composable
fun MonthView(
    selectedDate: LocalDate,
    onDateSelected: (LocalDate) -> Unit,
    streakData: Map<LocalDate, Int>,
    homeViewModel: HomeViewModel
) {
    val month = selectedDate.month
    val year = selectedDate.year

    // Get the first and last day of the month
    val firstDayOfMonth = LocalDate.of(year, month, 1)
    val lastDayOfMonth = LocalDate.of(year, month, firstDayOfMonth.lengthOfMonth())

    // Generate all days to display
    val allDays = generateCalendarDays(firstDayOfMonth, lastDayOfMonth)

    Column(modifier = Modifier.fillMaxWidth()) {
        CalendarHeader()
        CalendarGrid(
            days = allDays,
            selectedDate = selectedDate,
            onDateSelected = onDateSelected,
            streakData = streakData,
            homeViewModel = homeViewModel
        )
    }
}

@Composable
fun YearView(
    selectedDate: LocalDate,
    onDateSelected: (LocalDate) -> Unit,
    streakData: Map<LocalDate, Int>,
    homeViewModel: HomeViewModel
) {
    // Extract just the month for pager state
    val selectedMonth = selectedDate.monthValue
    val currentYear = LocalDate.now().year
    val months = (1..12).map { month -> LocalDate.of(currentYear, month, 1) }

    val pagerState = rememberPagerState(
        initialPage = selectedMonth - 1,
        pageCount = { months.size }
    )

    // Function to handle month selection
    val onMonthSelected: (Int) -> Unit = { month ->
        // Create a new date with the selected month but keep the day from selectedDate if possible
        val daysInNewMonth = LocalDate.of(currentYear, month, 1).lengthOfMonth()
        val newDay = min(selectedDate.dayOfMonth, daysInNewMonth)
        onDateSelected(LocalDate.of(currentYear, month, newDay))
    }

    Column(modifier = Modifier.fillMaxWidth()) {
        // Month header
        Text(
            text = months[pagerState.currentPage].month.getDisplayName(
                TextStyle.FULL,
                Locale.getDefault()
            ),
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 8.dp),
            textAlign = TextAlign.Center,
            fontWeight = FontWeight.Bold,
            style = MaterialTheme.typography.titleMedium
        )

        CalendarHeader()

        HorizontalPager(
            state = pagerState,
            modifier = Modifier.fillMaxWidth()
        ) { page ->
            val month = months[page].month
            val year = months[page].year

            // Get the first and last day of the month
            val firstDayOfMonth = LocalDate.of(year, month, 1)
            val lastDayOfMonth = LocalDate.of(year, month, firstDayOfMonth.lengthOfMonth())

            // Generate all days to display
            val allDays = generateCalendarDays(firstDayOfMonth, lastDayOfMonth)

            // Calendar grid with proper alignment
            CalendarGrid(
                days = allDays,
                selectedDate = selectedDate,
                onDateSelected = onDateSelected,
                streakData = streakData,
                homeViewModel = homeViewModel
            )
        }
    }

    LaunchedEffect(pagerState.currentPage) {
        onMonthSelected(months[pagerState.currentPage].monthValue)
    }
}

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
        tasks.all { it.isCompleted } -> LocalExtendedColorScheme.current.taskCompleted
        tasks.none { it.isCompleted } -> LocalExtendedColorScheme.current.taskNone
        else -> LocalExtendedColorScheme.current.taskPartial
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
                color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant,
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
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Bold,
                color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.inverseSurface
            )
            if (streakCount != null) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = streakCount.toString(),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.inverseSurface
                    )
                    Text(text = "🔥", style = MaterialTheme.typography.bodyMedium)
                }
            }
        }
    }
}

@Composable
fun DateHeader(selectedDate: LocalDate, homeViewModel: HomeViewModel) {
    val context = LocalContext.current
    val dateFormatter = DateTimeFormatter.ofPattern("dd MMM, EEEE")

    val showTaskDialog = remember { mutableStateOf(false) }
    val showRecommendedDialog = remember { mutableStateOf(false) }

    val cameraLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            showRecommendedDialog.value = true
        }
    }

    Row(modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.End,
    ) {
        Button(
            onClick = {
                val cameraIntent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
                if (cameraIntent.resolveActivity(context.packageManager) != null) {
                    cameraLauncher.launch(cameraIntent)
                } else {
                    Toast.makeText(context, context.getString(R.string.toast_camera_error), Toast.LENGTH_SHORT).show()
                }
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.inversePrimary
            )
        ) {
            Text(stringResource(id = R.string.home_add_via_camera))
        }
        Spacer(modifier = Modifier.width(8.dp))
        Button(
            onClick = { showTaskDialog.value = true },
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.inversePrimary
            )
        ) {
            Text(stringResource(id = R.string.home_add))
        }
    }

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = selectedDate.format(dateFormatter),
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.primary
        )
    }

    if (showTaskDialog.value) {
        TaskDialog(
            onDismiss = { showTaskDialog.value = false },
            onTaskSaved = {
                // Handle new task creation
                showTaskDialog.value = false
            },
            homeViewModel = homeViewModel
        )
    }

    if (showRecommendedDialog.value) {
        RecommendTaskDialog(
            onDismiss = { showRecommendedDialog.value = false },
            onTaskSaved = { showRecommendedDialog.value = false },
            homeViewModel = homeViewModel
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TaskDialog(
    onDismiss: () -> Unit,
    onTaskSaved: () -> Unit,
    homeViewModel: HomeViewModel,
    existingTask: MedicationTask? = null
) {
    val taskName = remember { mutableStateOf(existingTask?.title ?: "") }
    val isRepeatEnabled = remember { mutableStateOf(existingTask?.isRepeating ?: false) }
    val startDate = remember { mutableStateOf(existingTask?.startDate) }
    val endDate = remember { mutableStateOf(existingTask?.endDate) }
    val selectedDate = remember { mutableStateOf(existingTask?.date) }
    val selectedTimeOfDay = remember { mutableStateOf(existingTask?.timeOfDay ?: TimeOfDay.Morning) }
    val selectedFrequency = remember { mutableStateOf(existingTask?.frequency ?: Frequency.Daily) }
    val showDatePicker = remember { mutableStateOf(false) }
    val showStartDatePicker = remember { mutableStateOf(false) }
    val showEndDatePicker = remember { mutableStateOf(false) }
    val customDays = remember { mutableStateOf(existingTask?.customFrequency?.days ?: 2) }

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(8.dp),
            color = MaterialTheme.colorScheme.surface,
            modifier = Modifier
                .border(1.dp, MaterialTheme.colorScheme.primary, RoundedCornerShape(8.dp)),
            shadowElevation = 8.dp
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                // Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = if (existingTask == null) stringResource(id = R.string.home_create_new_task) else stringResource(id = R.string.home_edit_task),
                        style = MaterialTheme.typography.titleLarge
                    )
                    IconButton(onClick = onDismiss) {
                        Icon(Icons.Default.Close, contentDescription = stringResource(id = R.string.home_close))
                    }
                }

                HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

                Spacer(modifier = Modifier.height(8.dp))

                // Task name field
                Text(stringResource(id = R.string.home_task_name))
                OutlinedTextField(
                    value = taskName.value,
                    onValueChange = { taskName.value = it },
                    modifier = Modifier.fillMaxWidth(),
                    maxLines = 1,
                )

                Spacer(modifier = Modifier.height(4.dp))

                // Repeat Toggle
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(stringResource(id = R.string.home_repeat_task))
                    Switch(
                        checked = isRepeatEnabled.value,
                        onCheckedChange = { isRepeatEnabled.value = it }
                    )
                }

                Spacer(modifier = Modifier.height(4.dp))

                // Conditional UI based on Repeat Toggle
                if (isRepeatEnabled.value) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(stringResource(id = R.string.home_start_date))
                            OutlinedTextField(
                                value = startDate.value?.toString() ?: "",
                                onValueChange = {},
                                readOnly = true,
                                trailingIcon = {
                                    IconButton(onClick = { showStartDatePicker.value = true }) {
                                        Icon(
                                            Icons.Default.DateRange,
                                            contentDescription = stringResource(id = R.string.home_select_start_date)
                                        )
                                    }
                                },
                            )
                        }

                        Spacer(modifier = Modifier.width(8.dp))

                        Column(modifier = Modifier.weight(1f)) {
                            Text(stringResource(id = R.string.home_end_date))
                            OutlinedTextField(
                                value = endDate.value?.toString() ?: "",
                                onValueChange = {},
                                readOnly = true,
                                trailingIcon = {
                                    IconButton(onClick = { showEndDatePicker.value = true }) {
                                        Icon(
                                            Icons.Default.DateRange,
                                            contentDescription = stringResource(id = R.string.home_select_end_date)
                                        )
                                    }
                                },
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
                    Text(stringResource(id = R.string.home_date))
                    OutlinedTextField(
                        value = selectedDate.value?.toString() ?: "",
                        onValueChange = {},
                        readOnly = true,
                        trailingIcon = {
                            IconButton(onClick = { showDatePicker.value = true }) {
                                Icon(Icons.Default.DateRange, contentDescription = stringResource(id = R.string.home_select_date))
                            }
                        },
                    )

                    Spacer(modifier = Modifier.height(8.dp))
                }

                // Time of Day Dropdown
                Text(stringResource(id = R.string.home_time_of_day))
                var expandedTimeOfDay by remember { mutableStateOf(false) }
                ExposedDropdownMenuBox(
                    expanded = expandedTimeOfDay,
                    onExpandedChange = { expandedTimeOfDay = !expandedTimeOfDay }
                ) {
                    OutlinedTextField(
                        value = TimeOfDay.getDisplayName(selectedTimeOfDay.value),
                        onValueChange = {},
                        readOnly = true,
                        trailingIcon = {
                            ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedTimeOfDay)
                        },
                        colors = ExposedDropdownMenuDefaults.outlinedTextFieldColors(),
                        modifier = Modifier
                            .fillMaxWidth()
                            .menuAnchor(type = MenuAnchorType.PrimaryNotEditable, enabled = true)
                    )

                    ExposedDropdownMenu(
                        expanded = expandedTimeOfDay,
                        onDismissRequest = { expandedTimeOfDay = false }
                    ) {
                        TimeOfDay.entries.forEach { timeOfDay ->
                            DropdownMenuItem(
                                text = { Text(TimeOfDay.getDisplayName(timeOfDay)) },
                                onClick = {
                                    selectedTimeOfDay.value = timeOfDay
                                    expandedTimeOfDay = false
                                }
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Create/Update button
                Button(
                    onClick = {
                        if (existingTask == null) {
                            // New Task Creation
                            if (isRepeatEnabled.value) {
                                homeViewModel.addRepeatedTasks(
                                    title = taskName.value,
                                    description = "",
                                    startDate = startDate.value ?: LocalDate.now(),
                                    endDate = endDate.value ?: LocalDate.now(),
                                    timeOfDay = selectedTimeOfDay.value,
                                    frequency = selectedFrequency.value,
                                    customFrequency = if (selectedFrequency.value == Frequency.Custom) CustomFrequency(
                                        customDays.value
                                    ) else null
                                )
                            } else {
                                homeViewModel.addTask(
                                    MedicationTask(
                                        id = "${taskName.value}-${selectedTimeOfDay.value}-${selectedDate.value}",
                                        title = taskName.value,
                                        timeOfDay = selectedTimeOfDay.value,
                                        date = selectedDate.value ?: LocalDate.now(),
                                        isRepeating = isRepeatEnabled.value,
                                        frequency = if (isRepeatEnabled.value) selectedFrequency.value else null,
                                        customFrequency = if (isRepeatEnabled.value && selectedFrequency.value == Frequency.Custom)
                                            CustomFrequency(customDays.value) else null,
                                        startDate = if (isRepeatEnabled.value) startDate.value else null,
                                        endDate = if (isRepeatEnabled.value) endDate.value else null
                                    )
                                )
                            }
                        } else {
                            // Task Update (Single or Repeated)
                            if (existingTask.isRepeating) {
                                homeViewModel.editRepeatedTasks(
                                    originalTask = existingTask,
                                    newTitle = taskName.value,
                                    newStartDate = startDate.value ?: LocalDate.now(),
                                    newEndDate = endDate.value ?: LocalDate.now(),
                                    newTimeOfDay = selectedTimeOfDay.value,
                                    newFrequency = selectedFrequency.value,
                                    newCustomFrequency = if (selectedFrequency.value == Frequency.Custom) CustomFrequency(
                                        customDays.value
                                    ) else null
                                )
                            } else {
                                val updatedTask = existingTask.copy(
                                    title = taskName.value,
                                    timeOfDay = selectedTimeOfDay.value,
                                    date = selectedDate.value ?: LocalDate.now(),
                                    isRepeating = isRepeatEnabled.value,
                                    frequency = if (isRepeatEnabled.value) selectedFrequency.value else null,
                                    customFrequency = if (isRepeatEnabled.value && selectedFrequency.value == Frequency.Custom)
                                        CustomFrequency(customDays.value) else null,
                                    startDate = if (isRepeatEnabled.value) startDate.value else null,
                                    endDate = if (isRepeatEnabled.value) endDate.value else null
                                )
                                homeViewModel.editTask(updatedTask)
                            }
                        }
                        onTaskSaved()
                        onDismiss()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.inversePrimary),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(if (existingTask == null) stringResource(id = R.string.home_create_new) else stringResource(id = R.string.home_update_task))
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
                    Text(stringResource(id = R.string.home_ok))
                }
            },
            dismissButton = {
                TextButton(onClick = { showDatePicker.value = false }) {
                    Text(stringResource(id = R.string.home_cancel))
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
                    Text(stringResource(id = R.string.home_ok))
                }
            },
            dismissButton = {
                TextButton(onClick = { showStartDatePicker.value = false }) {
                    Text(stringResource(id = R.string.home_cancel))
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
                    Text(stringResource(id = R.string.home_ok))
                }
            },
            dismissButton = {
                TextButton(onClick = { showEndDatePicker.value = false }) {
                    Text(stringResource(id = R.string.home_cancel))
                }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }
}

@Composable
fun RecommendTaskDialog(
    onDismiss: () -> Unit,
    onTaskSaved: () -> Unit,
    homeViewModel: HomeViewModel
) {
    val tasks = remember { mutableStateListOf<MedicationTask>() }
    val description = remember { mutableStateOf("") }

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(8.dp),
            color = MaterialTheme.colorScheme.surface,
            modifier = Modifier
                .border(1.dp, MaterialTheme.colorScheme.primary, RoundedCornerShape(8.dp))
                .fillMaxWidth()
                .heightIn(max = LocalConfiguration.current.screenHeightDp.dp * 0.8f),
            shadowElevation = 8.dp
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                // Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = stringResource(id = R.string.home_create_new_tasks),
                        style = MaterialTheme.typography.titleLarge
                    )
                    IconButton(onClick = onDismiss) {
                        Icon(Icons.Default.Close, contentDescription = stringResource(id = R.string.home_close))
                    }
                }

                HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

                Spacer(modifier = Modifier.height(8.dp))

                // Summary Description
                Text(stringResource(id = R.string.home_summary_description))
                OutlinedTextField(
                    value = description.value,
                    onValueChange = { description.value = it },
                    modifier = Modifier.fillMaxWidth(),
                    maxLines = 3,
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = stringResource(id = R.string.home_recommended_tasks),
                    modifier = Modifier
                        .fillMaxWidth()
                        .wrapContentHeight(Alignment.CenterVertically)
                )

                // Divider
                HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

                LazyColumn(modifier = Modifier.weight(1f, false)) {
                    itemsIndexed(tasks) { index, task ->
                        DialogTaskItem(
                            task = task,
                            onUpdate = { updatedTask -> tasks[index] = updatedTask },
                            onRemove = { tasks.removeAt(index) }
                        )
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp) // Optional: Add spacing between buttons
                ) {
                    Button(
                        onClick = {
                            tasks.add(
                                MedicationTask(
                                    id = "",
                                    title = "",
                                    timeOfDay = TimeOfDay.Morning,
                                    date = LocalDate.now()
                                )
                            )
                        },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(stringResource(id = R.string.home_add_task))
                    }

                    Button(
                        onClick = {
                            tasks.forEach { task ->
                                val updatedTask = task.copy(
                                    id = "${task.timeOfDay.name}-${task.startDate ?: task.date}-${task.title}",
                                    description = description.value
                                )
                                if (task.isRepeating) {
                                    homeViewModel.addRepeatedTasks(
                                        title = updatedTask.title,
                                        description = updatedTask.description ?: "",
                                        startDate = updatedTask.startDate ?: LocalDate.now(),
                                        endDate = updatedTask.endDate ?: LocalDate.now(),
                                        timeOfDay = updatedTask.timeOfDay,
                                        frequency = updatedTask.frequency ?: Frequency.Daily,
                                        customFrequency = updatedTask.customFrequency
                                    )
                                } else {
                                    homeViewModel.addTask(updatedTask)
                                }
                            }
                            onTaskSaved()
                            onDismiss()
                        },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(stringResource(id = R.string.home_save_all_tasks))
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DialogTaskItem(
    task: MedicationTask,
    onUpdate: (MedicationTask) -> Unit,
    onRemove: () -> Unit
) {
    val taskName = remember { mutableStateOf(task.title) }
    val isRepeatEnabled = remember { mutableStateOf(task.isRepeating) }
    val startDate = remember { mutableStateOf(task.startDate) }
    val endDate = remember { mutableStateOf(task.endDate) }
    val selectedDate = remember { mutableStateOf(task.date) }
    val selectedTimeOfDay = remember { mutableStateOf(task.timeOfDay) }
    val selectedFrequency = remember { mutableStateOf(task.frequency) }
    val customDays = remember { mutableStateOf(task.customFrequency?.days ?: 2) }

    val showDatePicker = remember { mutableStateOf(false) }
    val showStartDatePicker = remember { mutableStateOf(false) }
    val showEndDatePicker = remember { mutableStateOf(false) }

    Column(modifier = Modifier
        .fillMaxWidth()
        .padding(vertical = 8.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(stringResource(id = R.string.home_task_name))
            IconButton(onClick = onRemove) {
                Icon(Icons.Default.Delete, contentDescription = stringResource(id = R.string.home_delete_task))
            }
        }
        OutlinedTextField(
            value = taskName.value,
            onValueChange = {
                taskName.value = it
                onUpdate(task.copy(title = it))
            },
            modifier = Modifier.fillMaxWidth(),
            maxLines = 1,
        )

        Spacer(modifier = Modifier.height(4.dp))

        // Repeat Toggle
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(stringResource(id = R.string.home_repeat_task))
            Switch(
                checked = isRepeatEnabled.value,
                onCheckedChange = {
                    isRepeatEnabled.value = it
                    onUpdate(task.copy(isRepeating = it))
                }
            )
        }

        Spacer(modifier = Modifier.height(4.dp))

        // Conditional UI based on Repeat Toggle
        if (isRepeatEnabled.value) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(stringResource(id = R.string.home_start_date))
                    OutlinedTextField(
                        value = startDate.value?.toString() ?: "",
                        onValueChange = {},
                        readOnly = true,
                        trailingIcon = {
                            IconButton(onClick = { showStartDatePicker.value = true }) {
                                Icon(
                                    Icons.Default.DateRange,
                                    contentDescription = stringResource(id = R.string.home_select_start_date)
                                )
                            }
                        },
                        modifier = Modifier.fillMaxWidth()
                    )
                }

                Spacer(modifier = Modifier.width(8.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(stringResource(id = R.string.home_end_date))
                    OutlinedTextField(
                        value = endDate.value?.toString() ?: "",
                        onValueChange = {},
                        readOnly = true,
                        trailingIcon = {
                            IconButton(onClick = { showEndDatePicker.value = true }) {
                                Icon(
                                    Icons.Default.DateRange,
                                    contentDescription = stringResource(id = R.string.home_select_end_date)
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
                frequency = selectedFrequency.value ?: Frequency.Daily,
                customDays = customDays.value,
                onFrequencyChange = {
                    selectedFrequency.value = it
                    onUpdate(task.copy(frequency = it))
                },
                onCustomDaysChange = {
                    customDays.value = it
                    onUpdate(task.copy(customFrequency = CustomFrequency(it)))
                }
            )

            Spacer(modifier = Modifier.height(8.dp))
        } else {
            // Single Date Field
            Text(stringResource(id = R.string.home_date))
            OutlinedTextField(
                value = selectedDate.value.toString(),
                onValueChange = {},
                readOnly = true,
                trailingIcon = {
                    IconButton(onClick = { showDatePicker.value = true }) {
                        Icon(Icons.Default.DateRange, contentDescription = stringResource(id = R.string.home_select_date))
                    }
                },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))
        }

        // Time of Day Dropdown
        Text(stringResource(id = R.string.home_time_of_day))
        var expandedTimeOfDay by remember { mutableStateOf(false) }
        ExposedDropdownMenuBox(
            expanded = expandedTimeOfDay,
            onExpandedChange = { expandedTimeOfDay = !expandedTimeOfDay }
        ) {
            OutlinedTextField(
                value = TimeOfDay.getDisplayName(selectedTimeOfDay.value),
                onValueChange = {},
                readOnly = true,
                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedTimeOfDay)
                },
                colors = ExposedDropdownMenuDefaults.outlinedTextFieldColors(),
                modifier = Modifier
                    .fillMaxWidth()
                    .menuAnchor(type = MenuAnchorType.PrimaryNotEditable, enabled = true)
            )

            ExposedDropdownMenu(
                expanded = expandedTimeOfDay,
                onDismissRequest = { expandedTimeOfDay = false }
            ) {
                TimeOfDay.entries.forEach { timeOfDay ->
                    DropdownMenuItem(
                        text = { Text(TimeOfDay.getDisplayName(timeOfDay)) },
                        onClick = {
                            selectedTimeOfDay.value = timeOfDay
                            onUpdate(task.copy(timeOfDay = timeOfDay))
                            expandedTimeOfDay = false
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Divider
        HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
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
                        onUpdate(task.copy(date = selectedDate.value))
                    }
                    showDatePicker.value = false
                }) {
                    Text(stringResource(id = R.string.home_ok))
                }
            },
            dismissButton = {
                TextButton(onClick = { showDatePicker.value = false }) {
                    Text(stringResource(id = R.string.home_cancel))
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
                        onUpdate(task.copy(startDate = startDate.value))
                    }
                    showStartDatePicker.value = false
                }) {
                    Text(stringResource(id = R.string.home_ok))
                }
            },
            dismissButton = {
                TextButton(onClick = { showStartDatePicker.value = false }) {
                    Text(stringResource(id = R.string.home_cancel))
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
                        onUpdate(task.copy(endDate = endDate.value))
                    }
                    showEndDatePicker.value = false
                }) {
                    Text(stringResource(id = R.string.home_ok))
                }
            },
            dismissButton = {
                TextButton(onClick = { showEndDatePicker.value = false }) {
                    Text(stringResource(id = R.string.home_cancel))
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
        Text(stringResource(id = R.string.home_frequency))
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
                    text = stringResource(id = R.string.home_every),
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
                    text = stringResource(id = R.string.home_days),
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
    onTaskCompleted: (String, Boolean) -> Unit,
    homeViewModel: HomeViewModel
) {
    val scrollState = rememberScrollState()
    Column(
        modifier = Modifier.verticalScroll(scrollState)
    ) {
        TaskSection(stringResource(id = R.string.home_morning), morningTasks, onTaskCompleted, homeViewModel)
        TaskSection(stringResource(id = R.string.home_afternoon), afternoonTasks, onTaskCompleted, homeViewModel)
        TaskSection(stringResource(id = R.string.home_night), nightTasks, onTaskCompleted, homeViewModel)
    }
}

@Composable
fun TaskSection(
    title: String,
    tasks: List<MedicationTask>,
    onTaskCompleted: (String, Boolean) -> Unit,
    homeViewModel: HomeViewModel
) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleMedium,
        color = MaterialTheme.colorScheme.outline,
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
                text = stringResource(id = R.string.home_no_task),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.inverseSurface
            )
        }
    } else {
        tasks.forEach { task ->
            TaskItem(task, onTaskCompleted, homeViewModel)
        }
    }
}

@Composable
fun TaskItem(
    task: MedicationTask,
    onTaskCompleted: (String, Boolean) -> Unit = { _, _ -> },
    homeViewModel: HomeViewModel
) {
    val context = LocalContext.current
    val currentDate = LocalDate.now()
    val isTaskInFuture = task.date.isAfter(currentDate)

    var showEditDialog by remember { mutableStateOf(false) }
    var showDeleteDialog by remember { mutableStateOf(false) }
    var deleteAllRepeating by remember { mutableStateOf(false) }
    var isExpanded by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .then(
                if (task.description.isNullOrEmpty()) Modifier else Modifier.clickable {
                    isExpanded = !isExpanded
                }
            ),
        colors = CardDefaults.cardColors(
            containerColor = if (task.isCompleted) MaterialTheme.colorScheme.inversePrimary else MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(modifier = Modifier.padding(8.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (!task.description.isNullOrEmpty()) {
                    Icon(
                        imageVector = if (isExpanded) Icons.Default.ArrowDropDown else Icons.AutoMirrored.Filled.ArrowRight,
                        contentDescription = stringResource(id = R.string.home_expand),
                        modifier = Modifier.size(24.dp)
                    )
                }
                Text(
                    text = task.title,
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier.weight(1f)
                )
                Checkbox(
                    checked = task.isCompleted,
                    onCheckedChange = {
                        onTaskCompleted(task.id, it)
                        if (it) {
                            val healthPoints = Random.nextInt(1, 6)
                            Toast.makeText(context, context.getString(R.string.toast_health_points, healthPoints), Toast.LENGTH_SHORT).show()
                        }
                    },
                    enabled = !isTaskInFuture
                )
                IconButton(onClick = { showEditDialog = true }) {
                    Icon(Icons.Default.Edit, contentDescription = stringResource(id = R.string.home_edit_task))
                }
                IconButton(onClick = { showDeleteDialog = true }) {
                    Icon(Icons.Default.Delete, contentDescription = stringResource(id = R.string.home_delete_task))
                }
            }

            // Display description if available and expanded
            if (isExpanded && !task.description.isNullOrEmpty()) {
                Text(
                    text = task.description,
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
        }
    }

    // Show the TaskDialog when editing
    if (showEditDialog) {
        TaskDialog(
            existingTask = task,
            onDismiss = { showEditDialog = false },
            onTaskSaved = { showEditDialog = false },
            homeViewModel = homeViewModel
        )
    }

    // Show the Delete Confirmation Dialog
    if (showDeleteDialog) {
        AlertDialog(
            onDismissRequest = { showDeleteDialog = false },
            title = { Text(stringResource(id = R.string.home_delete_task)) },
            text = {
                Column {
                    Text(stringResource(id = R.string.home_delete_task_description))
                    if (task.isRepeating) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Checkbox(
                                checked = deleteAllRepeating,
                                onCheckedChange = { deleteAllRepeating = it }
                            )
                            Text(stringResource(id = R.string.home_delete_all_repeating_tasks))
                        }
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (deleteAllRepeating && task.isRepeating) {
                            homeViewModel.deleteRepeatingTask(task)
                        } else {
                            homeViewModel.deleteTask(task)
                        }
                        showDeleteDialog = false
                    }
                ) {
                    Text(stringResource(id = R.string.home_delete))
                }
            },
            dismissButton = {
                Button(onClick = { showDeleteDialog = false }) {
                    Text(stringResource(id = R.string.home_cancel))
                }
            },
            shape = RoundedCornerShape(8.dp),
            containerColor = MaterialTheme.colorScheme.surface,
            modifier = Modifier
                .border(1.dp, MaterialTheme.colorScheme.primary, RoundedCornerShape(8.dp)),
            tonalElevation = 8.dp
        )
    }
}


//@Preview
//@Composable
//fun PreviewHomeScreen() {
//    HomeScreen(homeViewModel = HomeViewModel(HomeDataRepository()))
//}
