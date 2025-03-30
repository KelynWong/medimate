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
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDefaults
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.DisplayMode
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.medimate.R
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

@Composable
fun HistoryScreen(onBackClick: () -> Unit) {
    // for share button pop-up
    val openAlertDialog = remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Spacer(modifier = Modifier.height(16.dp))

        IconButton(onClick = onBackClick) {
            Icon(
                Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = stringResource(R.string.back_button_description)
            )
        }

        Row {
            Text(
                stringResource(R.string.health_history_title),
                style = MaterialTheme.typography.headlineMedium
            )

            Spacer(modifier = Modifier.height(16.dp))

            IconButton(onClick = {
                openAlertDialog.value = !openAlertDialog.value
            }) {
                Icon(
                    Icons.Default.Share,
                    contentDescription = stringResource(R.string.share_button_description)
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        FilterByDate()

        Spacer(modifier = Modifier.height(16.dp))

        // Scrolling history section
        Column(
            modifier = Modifier.verticalScroll(rememberScrollState())
        ) {
            HistoryCard(
                title = stringResource(R.string.sample_date_1),
                medications = listOf(
                    stringResource(R.string.sample_medication_1) + " " + stringResource(R.string.medication_status_format),
                    stringResource(R.string.sample_medication_2) + " " + stringResource(R.string.medication_status_format)
                ),
                symptoms = listOf(
                    stringResource(R.string.sample_symptom_1),
                    stringResource(R.string.sample_symptom_2)
                )
            )

            Spacer(modifier = Modifier.height(12.dp))

            HistoryCard(
                title = stringResource(R.string.sample_date_2),
                medications = listOf(
                    stringResource(R.string.sample_medication_1) + " " + stringResource(R.string.medication_status_format),
                    stringResource(R.string.sample_medication_2) + " " + stringResource(R.string.medication_status_format)
                ),
                symptoms = listOf(
                    stringResource(R.string.sample_symptom_1),
                    stringResource(R.string.sample_symptom_2)
                )
            )

            Spacer(modifier = Modifier.height(16.dp))

            HistoryCard(
                title = stringResource(R.string.sample_date_3),
                medications = listOf(
                    stringResource(R.string.sample_medication_1) + " " + stringResource(R.string.medication_status_format),
                    stringResource(R.string.sample_medication_2) + " " + stringResource(R.string.medication_status_format)
                ),
                symptoms = listOf(
                    stringResource(R.string.sample_symptom_1),
                    stringResource(R.string.sample_symptom_2)
                )
            )

            Spacer(modifier = Modifier.height(12.dp))

            HistoryCard(
                title = stringResource(R.string.sample_date_4),
                medications = listOf(
                    stringResource(R.string.sample_medication_1) + " " + stringResource(R.string.medication_status_format),
                    stringResource(R.string.sample_medication_2) + " " + stringResource(R.string.medication_status_format)
                ),
                symptoms = listOf(
                    stringResource(R.string.sample_symptom_1),
                    stringResource(R.string.sample_symptom_2)
                )
            )
        }
        // Conditional display of the DatePickerDialog based on the openDialog state
        if (openAlertDialog.value) {
            ShareAlertDialog(
                onDismissRequest = { openAlertDialog.value = false },
                onConfirmation = {
                    openAlertDialog.value = false
                    println("Confirmation registered") // Add logic here to handle confirmation.
                },
                dialogTitle = "Export your Health History to pdf?",
                dialogText = "This will create a pdf copy of your health history within the selected period.",
                icon = Icons.Default.Share
            )
        }
    }
}

@Composable
fun ShareAlertDialog(
    onDismissRequest: () -> Unit,
    onConfirmation: () -> Unit,
    dialogTitle: String,
    dialogText: String,
    icon: ImageVector,
) {
    AlertDialog(
        icon = {
            Icon(icon, contentDescription = "Share Icon")
        },
        title = {
            Text(text = dialogTitle)
        },
        text = {
            Text(text = dialogText)
        },
        onDismissRequest = {
            onDismissRequest()
        },
        confirmButton = {
            TextButton(
                onClick = {
                    onConfirmation()
                }
            ) {
                Text("Confirm")
            }
        },
        dismissButton = {
            TextButton(
                onClick = {
                    onDismissRequest()
                }
            ) {
                Text("Dismiss")
            }
        }
    )
}

@Composable
fun FilterByDate() {
    Column {
        Text(
            stringResource(R.string.filter_by_label),
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp,
        )

        Spacer(modifier = Modifier.height(8.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            DatePickerButton()
            Text(stringResource(R.string.date_range_to), fontSize = 14.sp)
            DatePickerButton()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DatePickerButton() {
    // Initial state setup for the DatePickerDialog. Specifies to show the picker initially
    val datePickerState = rememberDatePickerState(initialDisplayMode = DisplayMode.Picker)
    // State to hold the selected date as a String
    val selectedDateLabel = remember { mutableStateOf("Select date") }
    // State to control the visibility of the DatePickerDialog
    val openDialog = remember { mutableStateOf(false) }
    // Define the main color for the calendar picker
    val calendarPickerMainColor = Color(0xFF722276)

    Button(
        onClick = {
            openDialog.value = !openDialog.value
        },
        colors = ButtonDefaults.buttonColors(MaterialTheme.colorScheme.surfaceContainer),
    ) {
        Icon(
            Icons.Default.CalendarToday,
            contentDescription = "Calendar",
            tint = MaterialTheme.colorScheme.primary
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(selectedDateLabel.value, color = MaterialTheme.colorScheme.primary, fontSize = 14.sp)
    }
    // Conditional display of the DatePickerDialog based on the openDialog state
    if (openDialog.value) {
        // DatePickerDialog component with custom colors and button behaviors
        DatePickerDialog(
            colors = DatePickerDefaults.colors(
                containerColor = Color(0xFFF5F0FF),
            ),
            onDismissRequest = {
                // Action when the dialog is dismissed without selecting a date
                openDialog.value = false
            },
            confirmButton = {
                // Confirm button with custom action and styling
                TextButton(
                    onClick = {
                        // Action to set the selected date and close the dialog
                        openDialog.value = false
                        selectedDateLabel.value =
                            datePickerState.selectedDateMillis?.convertMillisToDate() ?: ""
                    }
                ) {
                    Text("OK", color = calendarPickerMainColor)
                }
            },
            dismissButton = {
                // Dismiss button to close the dialog without selecting a date
                TextButton(
                    onClick = {
                        openDialog.value = false
                    }
                ) {
                    Text("CANCEL", color = calendarPickerMainColor)
                }
            }
        ) {
            // The actual DatePicker component within the dialog
            DatePicker(
                state = datePickerState,
                colors = DatePickerDefaults.colors(
                    selectedDayContainerColor = calendarPickerMainColor,
                    selectedDayContentColor = Color.White,
                    selectedYearContainerColor = calendarPickerMainColor,
                    selectedYearContentColor = Color.White,
                    todayContentColor = calendarPickerMainColor,
                    todayDateBorderColor = calendarPickerMainColor
                )
            )
        }
    }
}

// for date picker
fun Long.convertMillisToDate(): String {
    // Create a calendar instance in the default time zone
    val calendar = Calendar.getInstance().apply {
        timeInMillis = this@convertMillisToDate
        // Adjust for the time zone offset to get the correct local date
        val zoneOffset = get(Calendar.ZONE_OFFSET)
        val dstOffset = get(Calendar.DST_OFFSET)
        add(Calendar.MILLISECOND, -(zoneOffset + dstOffset))
    }
    // Format the calendar time in the specified format
    val sdf = SimpleDateFormat("dd MMM yyyy", Locale.US)
    return sdf.format(calendar.time)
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

            // Medication taken:
            Text(
                stringResource(R.string.medication_taken_label),
                fontWeight = FontWeight.SemiBold,
                fontSize = 14.sp
            )
            medications.forEach {
                Text(
                    it,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Symptoms:
            Text(
                stringResource(R.string.symptoms_label),
                fontWeight = FontWeight.SemiBold,
                fontSize = 14.sp
            )
            symptoms.forEach {
                Text(it, fontSize = 14.sp, color = Color(0xFF374151))
            }
        }
    }
}
