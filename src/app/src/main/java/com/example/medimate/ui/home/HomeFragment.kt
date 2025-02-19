package com.example.medimate.ui.home

import android.os.Build
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.ComposeView
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.medimate.data.CalendarView
import com.example.medimate.data.MedicationTask
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Person
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.medimate.data.HomeDataRepository
import com.example.medimate.ui.theme.MediMateTheme
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.format.DateTimeFormatter


class HomeFragment : Fragment() {

    private lateinit var homeViewModel: HomeViewModel

    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        homeViewModel = ViewModelProvider(this).get(HomeViewModel::class.java)

        // Replace the traditional view with ComposeView
        val composeView = ComposeView(requireContext()).apply {
            setContent {
                MediMateTheme {
                    Surface(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(bottom = 72.dp)
                    ) {
                        HomeScreen(homeViewModel)
                    }
                }
            }
        }

        return composeView
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun HomeScreen(homeViewModel: HomeViewModel) {
    val streakData = remember { HomeDataRepository().getStreakCount() }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Header()
        Spacer(modifier = Modifier.height(8.dp))
        CalendarViewSelector(
            selectedView = homeViewModel.selectedView.value,
            onViewSelected = homeViewModel::setCalendarView
        )
        Spacer(modifier = Modifier.height(16.dp))
        when (homeViewModel.selectedView.value) {
            CalendarView.WEEK -> WeekView(
                selectedDate = homeViewModel.selectedDate.value,
                onDateSelected = homeViewModel::setSelectedDate,
                streakData = streakData
            )
            CalendarView.MONTH -> MonthView(
                selectedDate = homeViewModel.selectedDate.value,
                onDateSelected = homeViewModel::setSelectedDate,
                streakData = streakData
            )
            CalendarView.YEAR -> YearView(
                selectedMonth = homeViewModel.selectedDate.value.monthValue,
                onMonthSelected = { month ->
                    homeViewModel.setSelectedDate(LocalDate.of(LocalDate.now().year, month, 1))
                },
                streakData = streakData,
                selectedDate = homeViewModel.selectedDate.value
            )
        }

        Spacer(modifier = Modifier.height(16.dp))
        DateHeader(homeViewModel.selectedDate.value)
        TasksList(
            morningTasks = homeViewModel.morningTasks.value,
            afternoonTasks = homeViewModel.afternoonTasks.value,
            nightTasks = homeViewModel.nightTasks.value
        )
    }
}

@Composable
fun Header() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = "Hello, ",
                style = MaterialTheme.typography.headlineMedium
            )
            Text(
                text = "Kelyn Wong!",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.primary
            )
        }
        Icon(
            imageVector = Icons.Default.Person,
            contentDescription = "Profile",
            modifier = Modifier.size(40.dp)
        )
    }
}

@Composable
fun CalendarViewSelector(
    selectedView: CalendarView,
    onViewSelected: (CalendarView) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp))
            .background(Color(0xFFE0E0E0))
            .padding(4.dp)
    ) {
        CalendarViewOption(
            text = "This week",
            isSelected = selectedView == CalendarView.WEEK,
            onClick = { onViewSelected(CalendarView.WEEK) }
        )
        CalendarViewOption(
            text = "This month",
            isSelected = selectedView == CalendarView.MONTH,
            onClick = { onViewSelected(CalendarView.MONTH) }
        )
        CalendarViewOption(
            text = "This year",
            isSelected = selectedView == CalendarView.YEAR,
            onClick = { onViewSelected(CalendarView.YEAR) }
        )
    }
}

@Composable
fun CalendarViewOption(
    text: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(20.dp))
            .background(if (isSelected) Color(0xFF81D4FA) else Color.Transparent)
            .clickable(onClick = onClick)
            .padding(vertical = 8.dp, horizontal = 12.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            color = if (isSelected) Color.White else Color.Gray
        )
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun WeekView(selectedDate: LocalDate, onDateSelected: (LocalDate) -> Unit, streakData: Map<LocalDate, Int>) {
    val startOfWeek = selectedDate.with(DayOfWeek.MONDAY) // Start from Monday
    val weekDays = (0..6).map { startOfWeek.plusDays(it.toLong()) }

    LazyRow(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(
            count = weekDays.size,
            key = { index -> weekDays[index].toString() }
        ) { index ->
            val date = weekDays[index]
            CalendarDay(
                date = weekDays[index],
                isSelected = weekDays[index] == selectedDate,
                streakCount = streakData[date],
                onClick = { onDateSelected(weekDays[index]) }
            )
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun MonthView(selectedDate: LocalDate, onDateSelected: (LocalDate) -> Unit, streakData: Map<LocalDate, Int>) {
    val firstDayOfMonth = selectedDate.withDayOfMonth(1)
    val daysInMonth = firstDayOfMonth.lengthOfMonth()
    val days = (1..daysInMonth).map { firstDayOfMonth.withDayOfMonth(it) }

    LazyVerticalGrid(
        columns = GridCells.Fixed(7),
        modifier = Modifier.fillMaxWidth()
    ) {
        items(
            count = days.size,
            key = { index -> days[index].toString() }
        ) { index ->
            val date = days[index]
            CalendarDay(
                date = days[index],
                isSelected = days[index] == selectedDate,
                streakCount = streakData[date],
                onClick = { onDateSelected(days[index]) }
            )
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun YearView(selectedMonth: Int, onMonthSelected: (Int) -> Unit, selectedDate: LocalDate, streakData: Map<LocalDate, Int>) {
    val currentYear = LocalDate.now().year
    val months = (1..12).map { month -> LocalDate.of(currentYear, month, 1) }

    val pagerState = rememberPagerState(
        initialPage = selectedMonth - 1,
        pageCount = { months.size }
    )

    HorizontalPager(
        state = pagerState,
        modifier = Modifier.fillMaxWidth()
    ) { page ->
        CalendarMonth(
            month = months[page],
            selectedDate = selectedDate,
            onDateSelected = { onMonthSelected(it.monthValue) },
            streakData = streakData
        )
    }

    LaunchedEffect(pagerState.currentPage) {
        onMonthSelected(months[pagerState.currentPage].monthValue)
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun CalendarDay(
    date: LocalDate,
    isSelected: Boolean,
    streakCount: Int? = null,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .width(56.dp)
            .height(80.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(
                when {
                    isSelected -> MaterialTheme.colorScheme.primary.copy(alpha = 0.2f)
                    else -> Color.Transparent
                }
            )
            .border(
                width = 1.dp,
                color = if (isSelected) MaterialTheme.colorScheme.primary else Color.LightGray,
                shape = RoundedCornerShape(12.dp)
            )
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxSize()
        ) {
            Text(
                text = date.dayOfWeek.name.take(3),
                fontSize = 12.sp,
                color = if (isSelected) MaterialTheme.colorScheme.primary else Color.Black
            )
            Text(
                text = date.dayOfMonth.toString(),
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = if (isSelected) MaterialTheme.colorScheme.primary else Color.Black
            )
            if (streakCount != null) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Text(text = streakCount.toString(), fontSize = 12.sp, color = Color.Black)
                    Text(text = "🔥", fontSize = 14.sp)
                }
            }
        }
    }
}


@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun CalendarMonth(month: LocalDate, selectedDate: LocalDate, onDateSelected: (LocalDate) -> Unit, streakData: Map<LocalDate, Int>) {
    val daysInMonth = month.lengthOfMonth()
    val firstDayOfMonth = month.withDayOfMonth(1)
    val days = (1..daysInMonth).map { firstDayOfMonth.withDayOfMonth(it) }

    LazyVerticalGrid(
        columns = GridCells.Fixed(7),
        modifier = Modifier.fillMaxWidth()
    ) {
        items(days.size) { index ->
            val date = days[index]
            CalendarDay(
                date = date,
                isSelected = date == selectedDate,
                streakCount = streakData[date],
                onClick = { onDateSelected(date) }
            )
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun DateHeader(selectedDate: LocalDate) {
    val dateFormatter = DateTimeFormatter.ofPattern("dd MMM, EEEE")
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = selectedDate.format(dateFormatter),
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.primary
        )
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(
                onClick = { /* TODO */ },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF81D4FA)
                )
            ) {
                Text("Add via 📷")
            }
            Button(
                onClick = { /* TODO */ },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF81D4FA)
                )
            ) {
                Text("Add")
            }
        }
    }
}

@Composable
fun TasksList(
    morningTasks: List<MedicationTask>,
    afternoonTasks: List<MedicationTask>,
    nightTasks: List<MedicationTask>
) {
    val scrollState = rememberScrollState()
    Column (
        modifier = Modifier.verticalScroll(scrollState)
    ) {
        TaskSection("Morning", morningTasks)
        TaskSection("Afternoon", afternoonTasks)
        TaskSection("Night", nightTasks)
    }
}

@Composable
fun TaskSection(title: String, tasks: List<MedicationTask>) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleMedium,
        color = Color.Gray,
        modifier = Modifier.padding(vertical = 8.dp)
    )
    tasks.forEach { task ->
        TaskItem(task)
    }
}

@Composable
fun TaskItem(task: MedicationTask) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (task.isCompleted) Color(0xFF81D4FA) else Color.White
        )
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(task.title)
            if (task.hasCheckbox) {
                if (task.isCompleted) {
                    Icon(
                        imageVector = Icons.Default.Check,
                        contentDescription = "Completed",
                        tint = Color.White
                    )
                } else {
                    Box(
                        modifier = Modifier
                            .size(24.dp)
                            .border(1.dp, Color.Gray, RoundedCornerShape(4.dp))
                    )
                }
            }
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Preview
@Composable
fun PreviewHomeScreen() {
    HomeScreen(homeViewModel = HomeViewModel()) // Use default or mock ViewModel for preview
}
