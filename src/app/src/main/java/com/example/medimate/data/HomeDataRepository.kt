package com.example.medimate.data

import com.example.medimate.model.CustomFrequency
import com.example.medimate.model.DayOfWeek
import com.example.medimate.model.Frequency
import com.example.medimate.model.MedicationTask
import com.example.medimate.model.Reminder
import com.example.medimate.model.TimeOfDay
import com.example.medimate.model.UserProfile
import java.time.LocalDate

class HomeDataRepository {
    private val currentDate = LocalDate.now()

    private val taskCompletionStatus = mutableMapOf<String, Boolean>()
    private val tasks = mutableListOf<MedicationTask>()

    private var userProfile = UserProfile(
        name = "Kelyn Wong",
        email = "anEmail@gmail.com",
        password = "password",
        birthday = "28 Mar 2004",
        weight = "60",
        height = "170",
        gender = "Female"
    )

    private val morningReminders = Reminder("8:00 AM", mapOf(
        DayOfWeek.Monday to true,
        DayOfWeek.Tuesday to false,
        DayOfWeek.Wednesday to true,
        DayOfWeek.Thursday to false,
        DayOfWeek.Friday to true,
        DayOfWeek.Saturday to false,
        DayOfWeek.Sunday to true
    ))
    private val afternoonReminders = Reminder("1:00 PM", mapOf(
        DayOfWeek.Monday to true,
        DayOfWeek.Tuesday to true,
        DayOfWeek.Wednesday to false,
        DayOfWeek.Thursday to true,
        DayOfWeek.Friday to false,
        DayOfWeek.Saturday to true,
        DayOfWeek.Sunday to false
    ))
    private val nightReminders = Reminder("8:00 PM", mapOf(
        DayOfWeek.Monday to false,
        DayOfWeek.Tuesday to true,
        DayOfWeek.Wednesday to true,
        DayOfWeek.Thursday to false,
        DayOfWeek.Friday to true,
        DayOfWeek.Saturday to true,
        DayOfWeek.Sunday to true
    ))

    init {
        populateFakeData()
    }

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

    fun getTasksForDate(date: LocalDate): Map<TimeOfDay, List<MedicationTask>> {
        return mapOf(
            TimeOfDay.Morning to getMorningTasksForDate(date),
            TimeOfDay.Afternoon to getAfternoonTasksForDate(date),
            TimeOfDay.Night to getNightTasksForDate(date)
        )
    }

    private fun getMorningTasksForDate(date: LocalDate): List<MedicationTask> {
        return tasks.filter { it.date == date && it.timeOfDay == TimeOfDay.Morning }
    }

    private fun getAfternoonTasksForDate(date: LocalDate): List<MedicationTask> {
        return tasks.filter { it.date == date && it.timeOfDay == TimeOfDay.Afternoon }
    }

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

    fun addRepeatedTasks(
        title: String,
        description: String,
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
                description = description,
                title = title,
                timeOfDay = timeOfDay,
                date = currentDate,
                isCompleted = false,
                isRepeating = true,
                frequency = frequency,
                customFrequency = customFrequency,
                startDate = startDate,
                endDate = endDate
            )
            tasks.add(task)

            currentDate = when (frequency) {
                Frequency.Daily -> currentDate.plusDays(1)
                Frequency.Weekly -> currentDate.plusWeeks(1)
                Frequency.Custom -> currentDate.plusDays(customFrequency?.days?.toLong() ?: 1)
            }
        }
    }

    fun editTask(updatedTask: MedicationTask) {
        tasks.replaceAll { if (it.id == updatedTask.id) updatedTask else it }
    }

    fun editRepeatedTasks(
        originalTask: MedicationTask,
        newTitle: String,
        newStartDate: LocalDate,
        newEndDate: LocalDate,
        newTimeOfDay: TimeOfDay,
        newFrequency: Frequency,
        newCustomFrequency: CustomFrequency?
    ) {
        tasks.removeAll { it.isRepeating && it.title == originalTask.title && it.startDate == originalTask.startDate && it.endDate == originalTask.endDate && it.timeOfDay == originalTask.timeOfDay && it.frequency == originalTask.frequency && it.customFrequency == originalTask.customFrequency }

        var currentDate = newStartDate
        while (!currentDate.isAfter(newEndDate)) {
            tasks.add(
                MedicationTask(
                    id = "${newTimeOfDay.name}-$currentDate-$newTitle",
                    title = newTitle,
                    timeOfDay = newTimeOfDay,
                    date = currentDate,
                    isRepeating = true,
                    frequency = newFrequency,
                    customFrequency = if (newFrequency == Frequency.Custom) newCustomFrequency else null,
                    startDate = newStartDate,
                    endDate = newEndDate
                )
            )
            currentDate = when (newFrequency) {
                Frequency.Daily -> currentDate.plusDays(1)
                Frequency.Weekly -> currentDate.plusWeeks(1)
                Frequency.Custom -> currentDate.plusDays(newCustomFrequency?.days?.toLong() ?: 1)
            }
        }
    }

    fun addTask(task: MedicationTask) {
        tasks.add(task)
        taskCompletionStatus[task.id] = task.isCompleted
    }

    fun deleteTask(task: MedicationTask) {
        tasks.removeIf { it.id == task.id }
        taskCompletionStatus.remove(task.id)
    }

    fun deleteRepeatingTasks(task: MedicationTask) {
        tasks.removeAll {
            it.isRepeating && it.title == task.title && it.startDate == task.startDate && it.endDate == task.endDate && it.timeOfDay == task.timeOfDay && it.frequency == task.frequency && it.customFrequency == task.customFrequency
        }
    }

    fun getUserProfile(): UserProfile {
        return userProfile
    }

    fun updateUserProfile(profile: UserProfile) {
        userProfile = profile
    }

    fun recognizeMedicationsFromImage(): List<MedicationTask> {
        // In a real app, this would use ML or OCR to analyze the image
        // For now, we'll return mock data
        return listOf(
            MedicationTask(
                id = "",
                title = "Take 1 Enalapril 20 mg",
                description = "Enalapril 20 mg is an angiotensin-converting enzyme (ACE) inhibitor used primarily to treat high blood pressure (hypertension) and heart failure. It works by relaxing blood vessels, allowing blood to flow more easily and reducing the heart's workload. Enalapril is also prescribed to improve survival and reduce hospitalizations in patients with heart failure and to prevent kidney damage in individuals with diabetes or other conditions affecting kidney function. It is typically taken once or twice daily, with or without food. Common side effects include dizziness, fatigue, cough, and increased potassium levels. Severe but rare side effects include angioedema (swelling of the face, lips, or throat) and kidney dysfunction. Regular monitoring of blood pressure, kidney function, and electrolytes is recommended during treatment.",
                timeOfDay = TimeOfDay.Morning,
                date = LocalDate.now(),
                isRepeating = true,
                startDate = LocalDate.now(),
                endDate = LocalDate.now().plusDays(30),
                frequency = Frequency.Daily
            ),
            MedicationTask(
                id = "",
                title = "Take 2 Enalapril 20 mg",
                description = "Enalapril 20 mg is an angiotensin-converting enzyme (ACE) inhibitor used primarily to treat high blood pressure (hypertension) and heart failure. It works by relaxing blood vessels, allowing blood to flow more easily and reducing the heart's workload. Enalapril is also prescribed to improve survival and reduce hospitalizations in patients with heart failure and to prevent kidney damage in individuals with diabetes or other conditions affecting kidney function. It is typically taken once or twice daily, with or without food. Common side effects include dizziness, fatigue, cough, and increased potassium levels. Severe but rare side effects include angioedema (swelling of the face, lips, or throat) and kidney dysfunction. Regular monitoring of blood pressure, kidney function, and electrolytes is recommended during treatment.",
                timeOfDay = TimeOfDay.Afternoon,
                date = LocalDate.now(),
                isRepeating = true,
                startDate = LocalDate.now(),
                endDate = LocalDate.now().plusDays(30),
                frequency = Frequency.Daily
            ),
            MedicationTask(
                id = "",
                title = "Take 1 Enalapril 20 mg",
                description = "Enalapril 20 mg is an angiotensin-converting enzyme (ACE) inhibitor used primarily to treat high blood pressure (hypertension) and heart failure. It works by relaxing blood vessels, allowing blood to flow more easily and reducing the heart's workload. Enalapril is also prescribed to improve survival and reduce hospitalizations in patients with heart failure and to prevent kidney damage in individuals with diabetes or other conditions affecting kidney function. It is typically taken once or twice daily, with or without food. Common side effects include dizziness, fatigue, cough, and increased potassium levels. Severe but rare side effects include angioedema (swelling of the face, lips, or throat) and kidney dysfunction. Regular monitoring of blood pressure, kidney function, and electrolytes is recommended during treatment.",
                timeOfDay = TimeOfDay.Night,
                date = LocalDate.now(),
                isRepeating = true,
                startDate = LocalDate.now(),
                endDate = LocalDate.now().plusDays(30),
                frequency = Frequency.Daily
            )
        )
    }

    fun getMorningReminders(): Reminder = morningReminders
    fun getAfternoonReminders(): Reminder = afternoonReminders
    fun getNightReminders(): Reminder = nightReminders
}
