package com.example.medimate.model

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.example.medimate.R
import java.time.LocalDate

data class MedicationTask(
    val id: String,
    val title: String,
    val description: String? = null,
    val isCompleted: Boolean = false,
    val timeOfDay: TimeOfDay,
    val hasCheckbox: Boolean = true,
    val date: LocalDate,
    val isRepeating: Boolean = false,
    val frequency: Frequency? = null,
    val customFrequency: CustomFrequency? = null,
    val startDate: LocalDate? = null,
    val endDate: LocalDate? = null
)

data class UserProfile(
    val name: String,
    val email: String,
    val password: String,
    val birthday: String,
    val weight: String,
    val height: String,
    val gender: String
)

data class Reminder(
    val time: String,
    val days: Map<DayOfWeek, Boolean>
)

enum class TimeOfDay {
    Morning,
    Afternoon,
    Night;

    companion object {
        @Composable
        fun getDisplayName(timeOfDay: TimeOfDay): String = when (timeOfDay) {
            Morning -> stringResource(id = R.string.home_morning)
            Afternoon -> stringResource(id = R.string.home_afternoon)
            Night -> stringResource(id = R.string.home_night)
        }
    }
}

data class CustomFrequency(
    val days: Int
)

enum class Frequency {
    Daily,
    Weekly,
    Custom;

    companion object {
        @Composable
        fun getDisplayName(frequency: Frequency): String = when (frequency) {
            Daily -> stringResource(id = R.string.home_frequency_daily)
            Weekly -> stringResource(id = R.string.home_frequency_weekly)
            Custom -> stringResource(id = R.string.home_frequency_custom)
        }
    }
}

enum class CalendarView {
    WEEK,
    MONTH,
    YEAR
}

enum class DayOfWeek {
    Monday, Tuesday, Wednesday, Thursday, Friday, Saturday, Sunday;

    companion object {
        @Composable
        fun getDisplayName(dayOfWeek: DayOfWeek): String = when (dayOfWeek) {
            Monday -> stringResource(id = R.string.home_day_of_week_monday)
            Tuesday -> stringResource(id = R.string.home_day_of_week_tuesday)
            Wednesday -> stringResource(id = R.string.home_day_of_week_wednesday)
            Thursday -> stringResource(id = R.string.home_day_of_week_thursday)
            Friday -> stringResource(id = R.string.home_day_of_week_friday)
            Saturday -> stringResource(id = R.string.home_day_of_week_saturday)
            Sunday -> stringResource(id = R.string.home_day_of_week_sunday)
        }
    }
}