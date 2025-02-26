package com.example.medimate.ui.home

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.medimate.model.CalendarView
import com.example.medimate.data.HomeDataRepository
import com.example.medimate.model.MedicationTask
import com.example.medimate.model.TimeOfDay
import java.time.LocalDate

@RequiresApi(Build.VERSION_CODES.O)
class HomeViewModel(private val repository: HomeDataRepository) : ViewModel() {

    private val _selectedDate = mutableStateOf(LocalDate.now())
    val selectedDate: State<LocalDate> = _selectedDate

    private val _selectedView = mutableStateOf(CalendarView.WEEK)
    val selectedView: State<CalendarView> = _selectedView

    private val _morningTasks = mutableStateOf(listOf<MedicationTask>())
    val morningTasks: State<List<MedicationTask>> = _morningTasks

    private val _afternoonTasks = mutableStateOf(listOf<MedicationTask>())
    val afternoonTasks: State<List<MedicationTask>> = _afternoonTasks

    private val _nightTasks = mutableStateOf(listOf<MedicationTask>())
    val nightTasks: State<List<MedicationTask>> = _nightTasks

    init {
        loadTasksForSelectedDate()
    }

    fun updateTaskCompletion(taskId: String, isCompleted: Boolean) {
        _morningTasks.value = _morningTasks.value.map { task ->
            if (task.id == taskId) task.copy(isCompleted = isCompleted) else task
        }
        _afternoonTasks.value = _afternoonTasks.value.map { task ->
            if (task.id == taskId) task.copy(isCompleted = isCompleted) else task
        }
        _nightTasks.value = _nightTasks.value.map { task ->
            if (task.id == taskId) task.copy(isCompleted = isCompleted) else task
        }
    }

    fun setSelectedDate(date: LocalDate) {
        _selectedDate.value = date
        loadTasksForSelectedDate()
    }

    fun setCalendarView(view: CalendarView) {
        _selectedView.value = view
    }

    private fun loadTasksForSelectedDate() {
        val tasks = repository.getTasksForDate(_selectedDate.value)
        _morningTasks.value = tasks[TimeOfDay.MORNING] ?: emptyList()
        _afternoonTasks.value = tasks[TimeOfDay.AFTERNOON] ?: emptyList()
        _nightTasks.value = tasks[TimeOfDay.NIGHT] ?: emptyList()
    }

    private fun refreshTasks() {
        val date = selectedDate.value
        val tasks = repository.getTasksForDate(date)
        _morningTasks.value = tasks[TimeOfDay.MORNING] ?: emptyList()
        _afternoonTasks.value = tasks[TimeOfDay.AFTERNOON] ?: emptyList()
        _nightTasks.value = tasks[TimeOfDay.NIGHT] ?: emptyList()
    }

    fun addTask(task: MedicationTask) {
        // Add task to the repository
        repository.addTask(task)
        // Refresh the task lists to reflect the new task
        refreshTasks()
    }

    fun getStreakCount(): Map<LocalDate, Int> {
        return repository.getStreakCount()
    }
}