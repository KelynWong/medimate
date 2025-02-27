package com.example.medimate.data

import android.os.Build
import androidx.annotation.RequiresApi
import com.example.medimate.model.CustomFrequency
import com.example.medimate.model.Frequency
import com.example.medimate.model.MedicationTask
import com.example.medimate.model.TimeOfDay
import java.time.LocalDate

@RequiresApi(Build.VERSION_CODES.O)
class HomeDataRepository {

    @RequiresApi(Build.VERSION_CODES.O)
    private val currentDate = LocalDate.now()

    private val taskCompletionStatus = mutableMapOf<String, Boolean>()
    private val tasks = mutableListOf<MedicationTask>()

    init {
        populateFakeData()
    }

    @RequiresApi(Build.VERSION_CODES.O)
    private fun populateFakeData() {
        val startDate = currentDate.minusDays(7) // Fake data for the past 7 days
        val endDate = currentDate.plusDays(7) // Fake data for the next 7 days

        var date = startDate
        while (!date.isAfter(endDate)) { // Iterate through date range
            tasks.addAll(
                listOf(
                    MedicationTask(
                        id = "morning-${date}-1",
                        title = "Take Paracetamol",
                        isCompleted = taskCompletionStatus["morning-${date}-1"] ?: date.isBefore(currentDate),
                        timeOfDay = TimeOfDay.Morning,
                        date = date
                    ),
                    MedicationTask(
                        id = "morning-${date}-2",
                        title = "Drink 250ml Water",
                        isCompleted = taskCompletionStatus["morning-${date}-2"] ?: date.isBefore(currentDate),
                        timeOfDay = TimeOfDay.Morning,
                        date = date
                    ),
                    MedicationTask(
                        id = "afternoon-${date}-1",
                        title = "Take Vitamin C",
                        isCompleted = taskCompletionStatus["afternoon-${date}-1"] ?: date.isBefore(currentDate),
                        timeOfDay = TimeOfDay.Afternoon,
                        date = date
                    ),
                    MedicationTask(
                        id = "night-${date}-1",
                        title = "Take Paracetamol",
                        isCompleted = taskCompletionStatus["night-${date}-1"] ?: date.isBefore(currentDate),
                        timeOfDay = TimeOfDay.Night,
                        date = date
                    )
                )
            )
            date = date.plusDays(1) // Move to the next day
        }
    }

    @RequiresApi(Build.VERSION_CODES.O)
    fun getTasksForDate(date: LocalDate): Map<TimeOfDay, List<MedicationTask>> {
        return mapOf(
            TimeOfDay.Morning to getMorningTasksForDate(date),
            TimeOfDay.Afternoon to getAfternoonTasksForDate(date),
            TimeOfDay.Night to getNightTasksForDate(date)
        )
    }

    @RequiresApi(Build.VERSION_CODES.O)
    private fun getMorningTasksForDate(date: LocalDate): List<MedicationTask> {
        return tasks.filter { it.date == date && it.timeOfDay == TimeOfDay.Morning }
    }

    @RequiresApi(Build.VERSION_CODES.O)
    private fun getAfternoonTasksForDate(date: LocalDate): List<MedicationTask> {
        return tasks.filter { it.date == date && it.timeOfDay == TimeOfDay.Afternoon }
    }

    @RequiresApi(Build.VERSION_CODES.O)
    private fun getNightTasksForDate(date: LocalDate): List<MedicationTask> {
        return tasks.filter { it.date == date && it.timeOfDay == TimeOfDay.Night }
    }

    fun updateTaskCompletion(taskId: String, isCompleted: Boolean) {
        taskCompletionStatus[taskId] = isCompleted

        tasks.find { it.id == taskId }?.let { task ->
            val updatedTask = task.copy(isCompleted = isCompleted)
            tasks[tasks.indexOf(task)] = updatedTask
        }
    }

    @RequiresApi(Build.VERSION_CODES.O)
    fun addRepeatedTasks(
        title: String,
        startDate: LocalDate,
        endDate: LocalDate,
        timeOfDay: TimeOfDay,
        frequency: Frequency,
        customFrequency: CustomFrequency? = null
    ) {
        var currentDate = startDate
        while (!currentDate.isAfter(endDate)) {
            val taskId = "${timeOfDay.name}-$currentDate-$title"
            val task = MedicationTask(
                id = taskId,
                title = title,
                timeOfDay = timeOfDay,
                date = currentDate,
                isCompleted = false,
                hasCheckbox = true
            )
            tasks.add(task)

            currentDate = when (frequency) {
                Frequency.Daily -> currentDate.plusDays(1)
                Frequency.Weekly -> currentDate.plusWeeks(1)
                Frequency.Custom -> currentDate.plusDays(customFrequency?.days?.toLong() ?: 1)
            }
        }
    }

    fun addTask(task: MedicationTask) {
        tasks.add(task)
        taskCompletionStatus[task.id] = task.isCompleted
    }
}
