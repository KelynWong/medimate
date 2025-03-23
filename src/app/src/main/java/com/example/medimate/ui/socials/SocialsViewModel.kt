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

data class FeedPost(val author: String, val content: String)

class SocialsViewModel : ViewModel() {
    private val _medicationTasks = MutableStateFlow(
        listOf(
            MedicationTask(personName = "Mum", medicationName = "Take Paracetamol", isCompleted = true, timeOfDay = "Morning"),
            MedicationTask(personName = "Mum", medicationName = "Take Paracetamol", isCompleted = true, timeOfDay = "Morning"),
            MedicationTask(personName = "Mum", medicationName = "Take Paracetamol", isCompleted = false, timeOfDay = "Morning"),
            MedicationTask(personName = "Dad", medicationName = "Take Paracetamol", isCompleted = true, timeOfDay = "Afternoon"),
            MedicationTask(personName = "Dad", medicationName = "Take Paracetamol", isCompleted = true, timeOfDay = "Afternoon"),
            MedicationTask(personName = "Dad", medicationName = "Take Paracetamol", isCompleted = false, timeOfDay = "Afternoon"),
            MedicationTask(personName = "Mum", medicationName = "Take Calcium Supplements", isCompleted = false, timeOfDay = "Afternoon"),
            MedicationTask(personName = "Mum", medicationName = "Take Paracetamol", isCompleted = true, timeOfDay = "Night"),
            MedicationTask(personName = "Mum", medicationName = "Take Paracetamol", isCompleted = true, timeOfDay = "Night"),
            MedicationTask(personName = "Mum", medicationName = "Take Paracetamol", isCompleted = false, timeOfDay = "Night"),
            MedicationTask(personName = "Dad", medicationName = "Use Eye Drops", isCompleted = false, timeOfDay = "Night")
        )
    )
    val medicationTasks: StateFlow<List<MedicationTask>> = _medicationTasks.asStateFlow()

    private val _feed = MutableStateFlow(listOf(FeedPost("Dad", "Good morning everyone!")))
    val feed: StateFlow<List<FeedPost>> = _feed.asStateFlow()

    fun toggleTask(task: MedicationTask) {
        _medicationTasks.update {
            it.map { t -> if (t.id == task.id) t.copy(isCompleted = !t.isCompleted) else t }
        }
    }

    fun sendReminder(personName: String, timeOfDay: String) {}

    fun getCompletionPercentage(): Float {
        val total = _medicationTasks.value.size
        val completed = _medicationTasks.value.count { it.isCompleted }
        return if (total > 0) completed.toFloat() / total else 0f
    }

    fun addPost(author: String, content: String) {
        _feed.update { old -> old + FeedPost(author, content) }
    }
}
