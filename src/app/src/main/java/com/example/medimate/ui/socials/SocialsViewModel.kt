package com.example.medimate.ui.socials

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class MedicationTask(
    val id: String = java.util.UUID.randomUUID().toString(),
    val personName: String,
    val medicationName: String,
    val isCompleted: Boolean,
    val timeOfDay: String
)

class SocialsViewModel : ViewModel() {
    private val _medicationTasks = MutableStateFlow(
        listOf(
            // Morning
            MedicationTask(personName = "Mum", medicationName = "Take Paracetamol", isCompleted = true, timeOfDay = "Morning"),
            MedicationTask(personName = "Mum", medicationName = "Take Paracetamol", isCompleted = true, timeOfDay = "Morning"),
            MedicationTask(personName = "Mum", medicationName = "Take Paracetamol", isCompleted = false, timeOfDay = "Morning"),

            // Afternoon (Dad + NEW Mum task)
            MedicationTask(personName = "Dad", medicationName = "Take Paracetamol", isCompleted = true, timeOfDay = "Afternoon"),
            MedicationTask(personName = "Dad", medicationName = "Take Paracetamol", isCompleted = true, timeOfDay = "Afternoon"),
            MedicationTask(personName = "Dad", medicationName = "Take Paracetamol", isCompleted = false, timeOfDay = "Afternoon"),
            MedicationTask(personName = "Mum", medicationName = "Take Calcium Supplements", isCompleted = false, timeOfDay = "Afternoon"),

            // Night (Mum + NEW Dad task)
            MedicationTask(personName = "Mum", medicationName = "Take Paracetamol", isCompleted = true, timeOfDay = "Night"),
            MedicationTask(personName = "Mum", medicationName = "Take Paracetamol", isCompleted = true, timeOfDay = "Night"),
            MedicationTask(personName = "Mum", medicationName = "Take Paracetamol", isCompleted = false, timeOfDay = "Night"),
            MedicationTask(personName = "Dad", medicationName = "Use Eye Drops", isCompleted = false, timeOfDay = "Night")
        )
    )
    val medicationTasks: StateFlow<List<MedicationTask>> = _medicationTasks.asStateFlow()

    fun toggleTask(task: MedicationTask) {
        _medicationTasks.update { currentTasks ->
            currentTasks.map { currentTask ->
                if (currentTask.id == task.id) {
                    currentTask.copy(isCompleted = !currentTask.isCompleted)
                } else {
                    currentTask
                }
            }
        }
    }

    fun sendReminder(personName: String, timeOfDay: String) {
        // For demo: no actual reminder
    }

    fun getCompletionPercentage(): Float {
        val tasks = _medicationTasks.value
        val total = tasks.size
        val completed = tasks.count { it.isCompleted }
        return if (total > 0) completed.toFloat() / total else 0f
    }
}
