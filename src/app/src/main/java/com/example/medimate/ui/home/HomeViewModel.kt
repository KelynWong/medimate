package com.example.medimate.ui.home

import android.content.Context
import android.content.SharedPreferences
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.medimate.data.HomeDataRepository
import com.example.medimate.model.CalendarView
import com.example.medimate.model.CustomFrequency
import com.example.medimate.model.DayOfWeek
import com.example.medimate.model.Frequency
import com.example.medimate.model.MedicationTask
import com.example.medimate.model.Reminder
import com.example.medimate.model.TimeOfDay
import com.example.medimate.model.UserProfile
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import java.time.LocalDate

class HomeViewModel(private val repository: HomeDataRepository, context: Context) : ViewModel() {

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

    private val _streakData = MutableLiveData<Map<LocalDate, Int>>()
    val streakData: LiveData<Map<LocalDate, Int>> = _streakData

    private val _userProfile = MutableStateFlow(repository.getUserProfile())
    val userProfile: StateFlow<UserProfile> = _userProfile

    private val _morningReminders = MutableLiveData<Reminder>()
    val morningReminders: LiveData<Reminder> get() = _morningReminders

    private val _afternoonReminders = MutableLiveData<Reminder>()
    val afternoonReminders: LiveData<Reminder> get() = _afternoonReminders

    private val _nightReminders = MutableLiveData<Reminder>()
    val nightReminders: LiveData<Reminder> get() = _nightReminders

    private val sharedPreferences: SharedPreferences =
        context.getSharedPreferences("settings", Context.MODE_PRIVATE)

    private val _selectedLanguage = MutableStateFlow(getStoredLanguage())
    val selectedLanguage: StateFlow<String> = _selectedLanguage

    fun setLanguage(language: String) {
        _selectedLanguage.value = language
        sharedPreferences.edit().putString("selected_language", language).apply()
    }

    private fun getStoredLanguage(): String {
        return sharedPreferences.getString("selected_language", "English") ?: "English"
    }

    fun getSelectedLanguage(): String {
        return _selectedLanguage.value
    }

    fun updateUserProfile(profile: UserProfile) {
        repository.updateUserProfile(profile)
        _userProfile.value = profile
    }

    init {
        loadTasksForSelectedDate()
        loadStreakData()
        loadReminders()
    }

    private fun loadReminders() {
        _morningReminders.value = repository.getMorningReminders()
        _afternoonReminders.value = repository.getAfternoonReminders()
        _nightReminders.value = repository.getNightReminders()
    }

    fun toggleReminder(timeOfDay: String, day: DayOfWeek, enabled: Boolean) {
        when (timeOfDay) {
            "morning" -> {
                val currentReminders = _morningReminders.value ?: return
                val updatedDays = currentReminders.days.toMutableMap().apply { this[day] = enabled }
                _morningReminders.value = currentReminders.copy(days = updatedDays)
            }
            "afternoon" -> {
                val currentReminders = _afternoonReminders.value ?: return
                val updatedDays = currentReminders.days.toMutableMap().apply { this[day] = enabled }
                _afternoonReminders.value = currentReminders.copy(days = updatedDays)
            }
            "night" -> {
                val currentReminders = _nightReminders.value ?: return
                val updatedDays = currentReminders.days.toMutableMap().apply { this[day] = enabled }
                _nightReminders.value = currentReminders.copy(days = updatedDays)
            }
        }
    }

    fun updateMorningTime(time: String) {
        val currentReminders = _morningReminders.value ?: return
        _morningReminders.value = currentReminders.copy(time = time)
    }

    fun updateAfternoonTime(time: String) {
        val currentReminders = _afternoonReminders.value ?: return
        _afternoonReminders.value = currentReminders.copy(time = time)
    }

    fun updateNightTime(time: String) {
        val currentReminders = _nightReminders.value ?: return
        _nightReminders.value = currentReminders.copy(time = time)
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

        loadStreakData()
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
        _morningTasks.value = tasks[TimeOfDay.Morning] ?: emptyList()
        _afternoonTasks.value = tasks[TimeOfDay.Afternoon] ?: emptyList()
        _nightTasks.value = tasks[TimeOfDay.Night] ?: emptyList()
    }

    fun getTasksForDate(date: LocalDate): List<MedicationTask> {
        return repository.getTasksForDate(date).values.flatten()
    }

    fun getTasksForDateAndTimePeriod(date: LocalDate, timeOfDay: TimeOfDay): List<MedicationTask> {
        val tasks = repository.getTasksForDate(date)
        return tasks[timeOfDay] ?: emptyList()
    }

    fun addTask(task: MedicationTask) {
        repository.addTask(task)
        refreshTasks()
    }

    private fun refreshTasks() {
        val date = selectedDate.value
        val tasks = repository.getTasksForDate(date)
        _morningTasks.value = tasks[TimeOfDay.Morning] ?: emptyList()
        _afternoonTasks.value = tasks[TimeOfDay.Afternoon] ?: emptyList()
        _nightTasks.value = tasks[TimeOfDay.Night] ?: emptyList()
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
        repository.addRepeatedTasks(title, description, startDate, endDate, timeOfDay, frequency, customFrequency)
        refreshTasks()
        loadStreakData()
    }

    fun editTask(updatedTask: MedicationTask) {
        repository.editTask(updatedTask)
        refreshTasks()
        loadStreakData()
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
        repository.editRepeatedTasks(originalTask, newTitle, newStartDate, newEndDate, newTimeOfDay, newFrequency, newCustomFrequency)
        refreshTasks()
        loadStreakData()
    }

    private fun loadStreakData() {
        _streakData.value = getStreakCount()
    }

    private fun getStreakCount(): Map<LocalDate, Int> {
        val streakMap = mutableMapOf<LocalDate, Int>()
        val startOfYear = LocalDate.of(LocalDate.now().year, 1, 1)
        val endOfYear = LocalDate.of(LocalDate.now().year, 12, 31)

        var currentDate = startOfYear
        var streakCount = 0
        var streakStartDate: LocalDate? = null

        while (!currentDate.isAfter(endOfYear)) {
            val tasks = repository.getTasksForDate(currentDate).values.flatten()

            if (tasks.isNotEmpty() && tasks.all { it.isCompleted }) {
                streakCount++
                if (streakStartDate == null) {
                    streakStartDate = currentDate
                }
            } else {
                // Reset streak if tasks are not complete or no tasks exist
                if (streakCount >= 3) {
                    // Add incrementing streak count to each day
                    var dayCount = 1
                    var streakDate = streakStartDate
                    while (streakDate != null && !streakDate.isAfter(currentDate.minusDays(1))) {
                        streakMap[streakDate] = dayCount
                        dayCount++
                        streakDate = streakDate.plusDays(1)
                    }
                }
                streakCount = 0
                streakStartDate = null
            }

            currentDate = currentDate.plusDays(1)
        }

        // Handle streak that ends at the end of year
        if (streakCount >= 3) {
            var dayCount = 1
            var streakDate = streakStartDate
            while (streakDate != null && !streakDate.isAfter(currentDate.minusDays(1))) {
                streakMap[streakDate] = dayCount
                dayCount++
                streakDate = streakDate.plusDays(1)
            }
        }

        return streakMap
    }

    fun deleteTask(task: MedicationTask) {
        repository.deleteTask(task)
        refreshTasks()
        loadStreakData()
    }

    fun deleteRepeatingTask(task: MedicationTask) {
        repository.deleteRepeatingTasks(task)
        refreshTasks()
        loadStreakData()
    }

    fun recognizeMedicationsFromImage(): List<MedicationTask> {
        return repository.recognizeMedicationsFromImage()
    }
}