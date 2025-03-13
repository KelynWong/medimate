package com.example.medimate.model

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
    Night
}

data class CustomFrequency(
    val days: Int
)

enum class Frequency {
    Daily,
    Weekly,
    Custom;

    companion object {
        fun getDisplayName(frequency: Frequency): String = when (frequency) {
            Daily -> "Every day"
            Weekly -> "Every week"
            Custom -> "Custom interval"
        }
    }
}

enum class CalendarView {
    WEEK,
    MONTH,
    YEAR
}

enum class DayOfWeek {
    Monday, Tuesday, Wednesday, Thursday, Friday, Saturday, Sunday
}