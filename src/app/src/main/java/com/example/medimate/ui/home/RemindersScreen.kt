package com.example.medimate.ui.home

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.medimate.R

@Composable
fun RemindersScreen(
    onBackClick: () -> Unit,
    homeViewModel: HomeViewModel
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Top Bar
        IconButton(onClick = onBackClick) {
            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = stringResource(id = R.string.home_back))
        }

        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = stringResource(id = R.string.home_reminders),
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.padding(vertical = 16.dp),
            )
        }

        val scrollState = rememberScrollState()
        Column(
            modifier = Modifier.verticalScroll(scrollState)
        ) {
            // Morning Reminders Section
            ReminderTimeSection(
                title = stringResource(id = R.string.home_morning) + " - 8am",
                reminders = homeViewModel.morningReminders,
                onReminderToggled = { day, enabled ->
                    homeViewModel.toggleReminder(
                        "morning",
                        day,
                        enabled
                    )
                },
                onEditTime = { homeViewModel.editTime("morning") }
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Afternoon Reminders Section
            ReminderTimeSection(
                title = stringResource(id = R.string.home_afternoon) + " - 1pm",
                reminders = homeViewModel.afternoonReminders,
                onReminderToggled = { day, enabled ->
                    homeViewModel.toggleReminder(
                        "afternoon",
                        day,
                        enabled
                    )
                },
                onEditTime = { homeViewModel.editTime("afternoon") }
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Night Reminders Section
            ReminderTimeSection(
                title = stringResource(id = R.string.home_night) + " - 8pm",
                reminders = homeViewModel.nightReminders,
                onReminderToggled = { day, enabled ->
                    homeViewModel.toggleReminder(
                        "night",
                        day,
                        enabled
                    )
                },
                onEditTime = { homeViewModel.editTime("night") }
            )
        }
    }
}

@Composable
fun ReminderTimeSection(
    title: String,
    reminders: Map<String, Boolean>,
    onReminderToggled: (String, Boolean) -> Unit,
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
                    contentDescription = "Edit time"
                )
            }
        }

        // Days of the week
        val days = listOf("Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday")
        days.forEach { day ->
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
    day: String,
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
                text = day,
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