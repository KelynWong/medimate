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
            // Morning tasks
            MedicationTask(
                personName = "Mum",
                medicationName = "Take Paracetamol",
                isCompleted = true,
                timeOfDay = "Morning"
            ),
            MedicationTask(
                personName = "Mum",
                medicationName = "Take Paracetamol",
                isCompleted = true,
                timeOfDay = "Morning"
            ),
            MedicationTask(
                personName = "Mum",
                medicationName = "Take Paracetamol",
                isCompleted = false,
                timeOfDay = "Morning"
            ),

            // Afternoon tasks
            MedicationTask(
                personName = "Dad",
                medicationName = "Take Paracetamol",
                isCompleted = true,
                timeOfDay = "Afternoon"
            ),
            MedicationTask(
                personName = "Dad",
                medicationName = "Take Paracetamol",
                isCompleted = true,
                timeOfDay = "Afternoon"
            ),
            MedicationTask(
                personName = "Dad",
                medicationName = "Take Paracetamol",
                isCompleted = false,
                timeOfDay = "Afternoon"
            ),

            // Night tasks
            MedicationTask(
                personName = "Mum",
                medicationName = "Take Paracetamol",
                isCompleted = true,
                timeOfDay = "Night"
            ),
            MedicationTask(
                personName = "Mum",
                medicationName = "Take Paracetamol",
                isCompleted = true,
                timeOfDay = "Night"
            ),
            MedicationTask(
                personName = "Mum",
                medicationName = "Take Paracetamol",
                isCompleted = false,
                timeOfDay = "Night"
            )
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
        // In a real app, this would send an actual reminder
        // For now, it just marks the action as done
        // The UI handles showing the notification
    }
}