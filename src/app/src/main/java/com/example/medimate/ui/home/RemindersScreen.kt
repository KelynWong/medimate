package com.example.medimate.ui.home

import android.app.TimePickerDialog
import android.content.Context
import android.widget.TimePicker
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.medimate.R
import com.example.medimate.model.DayOfWeek
import com.example.medimate.ui.home.NotificationHelper.createNotificationChannel
import java.util.Calendar

@Composable
fun RemindersScreen(
    onBackClick: () -> Unit,
    homeViewModel: HomeViewModel
) {
    val context = LocalContext.current

    val morningReminders by homeViewModel.morningReminders.observeAsState()
    val afternoonReminders by homeViewModel.afternoonReminders.observeAsState()
    val nightReminders by homeViewModel.nightReminders.observeAsState()

    var showErrorDialog by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf("") }

    if (showErrorDialog) {
        AlertDialog(
            onDismissRequest = { showErrorDialog = false },
            title = {
                Column {
                    Text(stringResource(id = R.string.home_invalid_time))
                    HorizontalDivider(modifier = Modifier.padding(top = 8.dp))
                }
            },
            text = {
                Column {
                    Text(errorMessage)
                    HorizontalDivider(modifier = Modifier.padding(top = 8.dp))
                }
            },
            confirmButton = {
                TextButton(
                    onClick = { showErrorDialog = false },
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.inversePrimary)
                ) {
                    Text(stringResource(id = R.string.home_ok))
                }
            },
            shape = RoundedCornerShape(8.dp),
            containerColor = MaterialTheme.colorScheme.surface,
            modifier = Modifier
                .border(1.dp, MaterialTheme.colorScheme.primary, RoundedCornerShape(8.dp)),
            tonalElevation = 8.dp
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(start = 16.dp, end = 16.dp, top = 8.dp)
    ) {
        // Top Bar
        IconButton(onClick = onBackClick) {
            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = stringResource(id = R.string.home_back))
        }

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = stringResource(id = R.string.home_reminders),
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.padding(vertical = 16.dp),
            )
            ReminderButton(homeViewModel)
        }

        val scrollState = rememberScrollState()
        Column(
            modifier = Modifier.verticalScroll(scrollState)
        ) {
            val selectMorningTime = stringResource(id = R.string.home_select_morning_time)
            val selectAfternoonTime = stringResource(id = R.string.home_select_afternoon_time)
            val selectNightTime = stringResource(id = R.string.home_select_night_time)

            // Morning Reminders Section
            morningReminders?.let {
                ReminderTimeSection(
                    title = stringResource(id = R.string.home_morning) + " - ${it.time}",
                    reminders = it.days,
                    onReminderToggled = { day, enabled ->
                        homeViewModel.toggleReminder("morning", day, enabled)
                    },
                    onEditTime = {
                        showTimePickerDialog(
                            context,
                            8, 0,
                            selectMorningTime,
                            4, 0,
                            12, 0,
                            { time -> homeViewModel.updateMorningTime(time) },
                            { error ->
                                if (error.isNotEmpty()) {
                                    errorMessage = error
                                    showErrorDialog = true
                                }
                            }
                        )
                    }
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Afternoon Reminders Section
            afternoonReminders?.let {
                ReminderTimeSection(
                    title = stringResource(id = R.string.home_afternoon) + " - ${it.time}",
                    reminders = it.days,
                    onReminderToggled = { day, enabled ->
                        homeViewModel.toggleReminder("afternoon", day, enabled)
                    },
                    onEditTime = {
                        showTimePickerDialog(
                            context,
                            13, 0,
                            selectAfternoonTime,
                            12, 0,
                            18, 0,
                            { time -> homeViewModel.updateAfternoonTime(time) },
                            { error ->
                                if (error.isNotEmpty()) {
                                    errorMessage = error
                                    showErrorDialog = true
                                }
                            }
                        )
                    }
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Night Reminders Section
            nightReminders?.let {
                ReminderTimeSection(
                    title = stringResource(id = R.string.home_night) + " - ${it.time}",
                    reminders = it.days,
                    onReminderToggled = { day, enabled ->
                        homeViewModel.toggleReminder("night", day, enabled)
                    },
                    onEditTime = {
                        showTimePickerDialog(
                            context,
                            20, 0,
                            selectNightTime,
                            18, 0,
                            4, 0,
                            { time -> homeViewModel.updateNightTime(time) },
                            { error ->
                                if (error.isNotEmpty()) {
                                    errorMessage = error
                                    showErrorDialog = true
                                }
                            }
                        )
                    }
                )
            }
        }
    }
}

@Composable
fun ReminderButton(homeViewModel: HomeViewModel) {
    // Notification test
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        createNotificationChannel(context)
    }

    Button(
        onClick = { NotificationHelper.sendNotification(context, homeViewModel) },
    ) {
        Text("Remind")
    }
}

@Composable
fun ReminderTimeSection(
    title: String,
    reminders: Map<DayOfWeek, Boolean>,
    onReminderToggled: (DayOfWeek, Boolean) -> Unit,
    onEditTime: () -> Unit
) {
    Column {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.outline,
                modifier = Modifier.weight(1f)
            )

            IconButton(onClick = onEditTime) {
                Icon(
                    imageVector = Icons.Default.Edit,
                    contentDescription = stringResource(id = R.string.home_edit_time)
                )
            }
        }

        // Days of the week
        DayOfWeek.entries.forEach { day ->
            ReminderDayItem(
                day = day,
                isEnabled = reminders[day] ?: false,
                onToggle = { enabled -> onReminderToggled(day, enabled) }
            )
        }
    }
}

@Composable
fun ReminderDayItem(
    day: DayOfWeek,
    isEnabled: Boolean,
    onToggle: (Boolean) -> Unit
) {
    val backgroundColor = if (isEnabled) {
        MaterialTheme.colorScheme.primaryContainer
    } else {
        MaterialTheme.colorScheme.surfaceVariant
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        colors = CardDefaults.cardColors(
            containerColor = backgroundColor
        )
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = DayOfWeek.getDisplayName(day),
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.weight(1f)
            )

            Switch(
                checked = isEnabled,
                onCheckedChange = onToggle
            )
        }
    }
}

fun showTimePickerDialog(
    context: Context,
    initialHour: Int,
    initialMinute: Int,
    title: String,
    startHour: Int,
    startMinute: Int,
    endHour: Int,
    endMinute: Int,
    onTimeSelected: (String) -> Unit,
    onError: (String) -> Unit
) {
    TimePickerDialog(
        context,
        { _: TimePicker, hour: Int, minute: Int ->
            if (isTimeInRange(hour, minute, startHour, startMinute, endHour, endMinute)) {
                val calendar = Calendar.getInstance().apply {
                    set(Calendar.HOUR_OF_DAY, hour)
                    set(Calendar.MINUTE, minute)
                }
                onTimeSelected(android.text.format.DateFormat.format("h:mm a", calendar).toString())
            } else {
                onError(
                    context.getString(R.string.home_time_range_error, formatTime(startHour, startMinute), formatTime(endHour, endMinute))
                )
            }
        },
        initialHour, initialMinute, false
    ).apply {
        setTitle(title)
        setOnCancelListener { onError("") }
        show()
    }
}

fun formatTime(hour: Int, minute: Int): String {
    val calendar = Calendar.getInstance().apply {
        set(Calendar.HOUR_OF_DAY, hour)
        set(Calendar.MINUTE, minute)
    }
    return android.text.format.DateFormat.format("h:mm a", calendar).toString()
}

fun isTimeInRange(hour: Int, minute: Int, startHour: Int, startMinute: Int, endHour: Int, endMinute: Int): Boolean {
    val selectedTime = hour * 60 + minute
    val startTime = startHour * 60 + startMinute
    val endTime = endHour * 60 + endMinute
    return if (startTime < endTime) {
        selectedTime in startTime until endTime
    } else {
        selectedTime in startTime..<24 * 60 || selectedTime in 0 until endTime
    }
}