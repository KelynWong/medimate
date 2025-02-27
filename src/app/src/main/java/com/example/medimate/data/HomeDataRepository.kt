package com.example.medimate.data

import android.os.Build
import androidx.annotation.RequiresApi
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
                        timeOfDay = TimeOfDay.MORNING,
                        date = date
                    ),
                    MedicationTask(
                        id = "morning-${date}-2",
                        title = "Drink 250ml Water",
                        isCompleted = taskCompletionStatus["morning-${date}-2"] ?: date.isBefore(currentDate),
                        timeOfDay = TimeOfDay.MORNING,
                        date = date
                    ),
                    MedicationTask(
                        id = "afternoon-${date}-1",
                        title = "Take Vitamin C",
                        isCompleted = taskCompletionStatus["afternoon-${date}-1"] ?: date.isBefore(currentDate),
                        timeOfDay = TimeOfDay.AFTERNOON,
                        date = date
                    ),
                    MedicationTask(
                        id = "night-${date}-1",
                        title = "Take Paracetamol",
                        isCompleted = taskCompletionStatus["night-${date}-1"] ?: date.isBefore(currentDate),
                        timeOfDay = TimeOfDay.NIGHT,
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
            TimeOfDay.MORNING to getMorningTasksForDate(date),
            TimeOfDay.AFTERNOON to getAfternoonTasksForDate(date),
            TimeOfDay.NIGHT to getNightTasksForDate(date)
        )
    }

    @RequiresApi(Build.VERSION_CODES.O)
    private fun getMorningTasksForDate(date: LocalDate): List<MedicationTask> {
        return tasks.filter { it.date == date && it.timeOfDay == TimeOfDay.MORNING }
    }

    @RequiresApi(Build.VERSION_CODES.O)
    private fun getAfternoonTasksForDate(date: LocalDate): List<MedicationTask> {
        return tasks.filter { it.date == date && it.timeOfDay == TimeOfDay.AFTERNOON }
    }

    @RequiresApi(Build.VERSION_CODES.O)
    private fun getNightTasksForDate(date: LocalDate): List<MedicationTask> {
        return tasks.filter { it.date == date && it.timeOfDay == TimeOfDay.NIGHT }
    }

    fun updateTaskCompletion(taskId: String, isCompleted: Boolean) {
        taskCompletionStatus[taskId] = isCompleted

        tasks.find { it.id == taskId }?.let { task ->
            val updatedTask = task.copy(isCompleted = isCompleted)
            tasks[tasks.indexOf(task)] = updatedTask
        }
    }

    @RequiresApi(Build.VERSION_CODES.O)
    fun getStreakCount(): Map<LocalDate, Int> {
        val streakMap = mutableMapOf<LocalDate, Int>()
        val completedTasksByDate = tasks
            .filter { it.isCompleted }
            .groupBy { it.date }
            .mapValues { (_, tasks) -> tasks.size } // Count completed tasks per day

        var streakCount = 0
        var lastDate: LocalDate? = null

        completedTasksByDate.keys.sorted().forEach { date ->
            if (completedTasksByDate[date]!! >= 3) { // Only count days with 3+ completed tasks
                if (lastDate == null || lastDate!!.plusDays(1) == date) {
                    streakCount++
                } else {
                    streakCount = 1 // Reset streak if the day is not consecutive
                }
                streakMap[date] = streakCount
            } else {
                streakCount = 0 // Reset if the day doesn't have enough completed tasks
            }
            lastDate = date
        }

        return streakMap
    }

    fun addTask(task: MedicationTask) {
        tasks.add(task)
        taskCompletionStatus[task.id] = task.isCompleted
    }
}
