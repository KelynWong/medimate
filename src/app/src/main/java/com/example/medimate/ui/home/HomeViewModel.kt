package com.example.medimate.ui.home

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.medimate.data.CalendarView
import com.example.medimate.data.HomeDataRepository
import com.example.medimate.data.MedicationTask
import com.example.medimate.data.TimeOfDay
import java.time.LocalDate

@RequiresApi(Build.VERSION_CODES.O)
class HomeViewModel : ViewModel() {
    private val repository = HomeDataRepository()

    @RequiresApi(Build.VERSION_CODES.O)
    private val _selectedDate = mutableStateOf(LocalDate.now())
    @RequiresApi(Build.VERSION_CODES.O)
    val selectedDate: State<LocalDate> = _selectedDate

    private val _selectedView = mutableStateOf(CalendarView.WEEK)
    val selectedView: State<CalendarView> = _selectedView

    private val _morningTasks = mutableStateOf<List<MedicationTask>>(emptyList())
    val morningTasks: State<List<MedicationTask>> = _morningTasks

    private val _afternoonTasks = mutableStateOf<List<MedicationTask>>(emptyList())
    val afternoonTasks: State<List<MedicationTask>> = _afternoonTasks

    private val _nightTasks = mutableStateOf<List<MedicationTask>>(emptyList())
    val nightTasks: State<List<MedicationTask>> = _nightTasks

    init {
        loadTasksForSelectedDate()
    }

    @RequiresApi(Build.VERSION_CODES.O)
    fun setSelectedDate(date: LocalDate) {
        _selectedDate.value = date
        loadTasksForSelectedDate()
    }

    fun setCalendarView(view: CalendarView) {
        _selectedView.value = view
    }

    @RequiresApi(Build.VERSION_CODES.O)
    private fun loadTasksForSelectedDate() {
        val tasks = repository.getTasksForDate(_selectedDate.value)
        _morningTasks.value = tasks[TimeOfDay.MORNING] ?: emptyList()
        _afternoonTasks.value = tasks[TimeOfDay.AFTERNOON] ?: emptyList()
        _nightTasks.value = tasks[TimeOfDay.NIGHT] ?: emptyList()
    }


    fun updateTaskCompletion(taskId: String, isCompleted: Boolean) {
        // Update the completion status in the repository
        repository.updateTaskCompletion(taskId, isCompleted)

        // Refresh the task lists to reflect the changes
        refreshTasks()
    }

    private fun refreshTasks() {
        val date = selectedDate.value
        val tasks = repository.getTasksForDate(date)
        _morningTasks.value = tasks[TimeOfDay.MORNING] ?: emptyList()
        _afternoonTasks.value = tasks[TimeOfDay.AFTERNOON] ?: emptyList()
        _nightTasks.value = tasks[TimeOfDay.NIGHT] ?: emptyList()
    }
}