package com.example.medimate.model

import java.time.LocalDate

data class MedicationTask(
    val id: String,
    val title: String,
    val isCompleted: Boolean = false,
    val timeOfDay: TimeOfDay,
    val hasCheckbox: Boolean = true,
    val date: LocalDate
)

enum class TimeOfDay {
    MORNING,
    AFTERNOON,
    NIGHT
}

enum class Frequency {
    DAILY,
    ONCEAWEEK,
    ONCEAMONTH
}

enum class CalendarView {
    WEEK,
    MONTH,
    YEAR
}

data class DayData(
    val date: Int,
    val hasStreak: Boolean = false,
    val isSelected: Boolean = false
)