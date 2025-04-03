package com.example.medimate.ui.socials

import androidx.lifecycle.ViewModel
import com.example.medimate.ui.socials.models.FeedPost
import com.example.medimate.ui.socials.models.MedicationTask
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.UUID

class SocialsViewModel : ViewModel() {
    private val _medicationTasks = MutableStateFlow<List<MedicationTask>>(emptyList())
    val medicationTasks: StateFlow<List<MedicationTask>> = _medicationTasks.asStateFlow()

    private val _feed = MutableStateFlow<List<FeedPost>>(emptyList())
    val feed: StateFlow<List<FeedPost>> = _feed.asStateFlow()

    init {
        // Initialize with sample data
        _medicationTasks.value = listOf(
            MedicationTask(
                id = UUID.randomUUID().toString(),
                medicationName = "Aspirin",
                dosage = "100mg",
                timeOfDay = "Morning",
                isCompleted = false
            ),
            MedicationTask(
                id = UUID.randomUUID().toString(),
                medicationName = "Vitamin D",
                dosage = "1000 IU",
                timeOfDay = "Afternoon",
                isCompleted = true
            ),
            MedicationTask(
                id = UUID.randomUUID().toString(),
                medicationName = "Omega-3",
                dosage = "500mg",
                timeOfDay = "Night",
                isCompleted = false
            )
        )
    }

    fun addPost(author: String, content: String) {
        val newPost = FeedPost(
            author = author,
            content = content,
            timeMillis = System.currentTimeMillis()
        )
        _feed.value = _feed.value + newPost
    }

    fun getCompletionPercentage(): Float {
        if (_medicationTasks.value.isEmpty()) return 0f
        val completed = _medicationTasks.value.count { it.isCompleted }
        return completed.toFloat() / _medicationTasks.value.size
    }

    fun toggleTaskCompletion(taskId: String) {
        _medicationTasks.value = _medicationTasks.value.map { task ->
            if (task.id == taskId) {
                task.copy(isCompleted = !task.isCompleted)
            } else {
                task
            }
        }
    }
}
