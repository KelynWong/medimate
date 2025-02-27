package com.example.medimate.ui.home

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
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

    private val _streakCount = mutableStateOf(0)
    val streakCount: State<Int> = _streakCount

    private val _streakData = MutableLiveData<Map<LocalDate, Int>>()
    val streakData: LiveData<Map<LocalDate, Int>> = _streakData

    init {
        loadTasksForSelectedDate()
        updateStreakCount()
        loadStreakData()
    }

    fun updateTaskCompletion(taskId: String, isCompleted: Boolean) {
        repository.updateTaskCompletion(taskId, isCompleted)

        _morningTasks.value = _morningTasks.value.map { task ->
            if (task.id == taskId) task.copy(isCompleted = isCompleted) else task
        }
        _afternoonTasks.value = _afternoonTasks.value.map { task ->
            if (task.id == taskId) task.copy(isCompleted = isCompleted) else task
        }
        _nightTasks.value = _nightTasks.value.map { task ->
            if (task.id == taskId) task.copy(isCompleted = isCompleted) else task
        }
        updateStreakCount()
    }

    fun setSelectedDate(date: LocalDate) {
        _selectedDate.value = date
        loadTasksForSelectedDate()
        updateStreakCount()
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

    @RequiresApi(Build.VERSION_CODES.O)
    fun getTasksForDate(date: LocalDate): List<MedicationTask> {
        return repository.getTasksForDate(date).values.flatten()
    }

    fun addTask(task: MedicationTask) {
        repository.addTask(task)
        refreshTasks()
    }

    private fun refreshTasks() {
        val date = selectedDate.value
        val tasks = repository.getTasksForDate(date)
        _morningTasks.value = tasks[TimeOfDay.MORNING] ?: emptyList()
        _afternoonTasks.value = tasks[TimeOfDay.AFTERNOON] ?: emptyList()
        _nightTasks.value = tasks[TimeOfDay.NIGHT] ?: emptyList()
        updateStreakCount()
    }

    private fun loadStreakData() {
        _streakData.value = repository.getStreakCount()
    }

    private fun calculateStreakCount(date: LocalDate): Int {
        var count = 0
        var currentDate = date
        val startOfYear = LocalDate.of(date.year, 1, 1)

        // Go backwards until start of year or until we find an incomplete day
        while (currentDate.isAfter(startOfYear.minusDays(1))) {
            val tasks = repository.getTasksForDate(currentDate).values.flatten()
            if (tasks.isNotEmpty() && tasks.all { it.isCompleted }) {
                count++
            } else {
                break
            }
            currentDate = currentDate.minusDays(1)
        }

        return if (count >= 3) count else 0
    }

    private fun calculateConsecutiveDays(startDate: LocalDate): Int {
        var count = 0
        var currentDate = startDate
        val endOfYear = LocalDate.of(startDate.year, 12, 31)

        while (!currentDate.isAfter(endOfYear)) {
            val tasks = repository.getTasksForDate(currentDate).values.flatten()
            if (tasks.isNotEmpty() && tasks.all { it.isCompleted }) {
                count++
                currentDate = currentDate.plusDays(1)
            } else {
                break
            }
        }

        return count
    }

    private fun updateStreakCount() {
        val currentStreak = calculateStreakCount(selectedDate.value)
        _streakCount.value = currentStreak
    }
}