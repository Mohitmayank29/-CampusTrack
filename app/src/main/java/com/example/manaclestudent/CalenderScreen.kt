@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.manaclestudent

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.manaclestudent.Common.CommonTopBar
import java.time.LocalDate
import java.time.YearMonth
import java.time.format.TextStyle
import java.util.*


data class CalendarEvent(
    val date: LocalDate,
    val title: String,
    val type: EventType,
    val color: Color,
    val description: String = ""
)

enum class EventType { HOLIDAY, FESTIVAL, EXAM }


@RequiresApi(Build.VERSION_CODES.O)
val sampleEvents = listOf(
    CalendarEvent(LocalDate.of(2025, 1, 1), "New Year", EventType.HOLIDAY, Color(0xFFFF6B6B), "Start of the new year"),
    CalendarEvent(LocalDate.of(2025, 1, 26), "Republic Day", EventType.HOLIDAY, Color(0xFFFF6B6B)),
    CalendarEvent(LocalDate.of(2025, 3, 15), "Mid Term Exams", EventType.EXAM, Color(0xFF4D96FF)),
    CalendarEvent(LocalDate.of(2025, 8, 15), "Independence Day", EventType.HOLIDAY, Color(0xFFFF6B6B)),
    CalendarEvent(LocalDate.of(2025, 11, 15), "Quarterly Exams", EventType.EXAM, Color(0xFF4D96FF)),
    CalendarEvent(LocalDate.of(2025, 12, 25), "Christmas", EventType.FESTIVAL, Color(0xFFFFD93D))
)


@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun CalendarScreen(navController: NavController) {
    var selectedTab by remember { mutableIntStateOf(1) } // 1 = Yearly, 0 = Monthly
    var selectedMonth by remember { mutableStateOf(YearMonth.now()) }
    var selectedEvents by remember { mutableStateOf<List<CalendarEvent>>(emptyList()) }
    Box(
        modifier = Modifier
            .fillMaxSize()
            .navigationBarsPadding()
            .imePadding()
            .background(Color.White)
    ) {
        Column {
            CommonTopBar(
                title = "Calender",
                onBackClick = { navController.popBackStack() }
            )

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(10.dp)
            ) {
                TabRow(selectedTabIndex = selectedTab, containerColor = Color.White) {
                    Tab(selected = selectedTab == 0, onClick = { selectedTab = 0 }) {
                        Text("Monthly", modifier = Modifier.padding(10.dp))
                    }
                    Tab(selected = selectedTab == 1, onClick = { selectedTab = 1 }) {
                        Text("Yearly", modifier = Modifier.padding(10.dp))
                    }
                }

                when (selectedTab) {
                    0 -> MonthlyCalendarView(
                        month = selectedMonth,
                        events = sampleEvents,
                        onBackToYear = { selectedTab = 1 },
                        onDateClick = { selectedEvents = it }
                    )


                    1 -> YearlyCalendarView(
                        selectedYear = selectedMonth.year,
                        onMonthClick = {
                            selectedMonth = it
                            selectedTab = 0
                        }
                    )
                }

                AnimatedVisibility(visible = selectedEvents.isNotEmpty()) {
                    EventDetailsCard(events = selectedEvents) { selectedEvents = emptyList() }
                }
            }
        }
    }
}


@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun MonthlyCalendarView(
    month: YearMonth,
    events: List<CalendarEvent>,
    onBackToYear: () -> Unit,
    onDateClick: (List<CalendarEvent>) -> Unit
) {
    var currentMonth by remember { mutableStateOf(month) }
    val today = LocalDate.now()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF9F9F9))
            .pointerInput(Unit) {
                detectHorizontalDragGestures { _, dragAmount ->
                    if (dragAmount > 100) onBackToYear()
                }
            }
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = { currentMonth = currentMonth.minusMonths(1) }) {
                Icon(Icons.Default.ArrowBack, contentDescription = "Prev", tint = Color(0xFF1565C0))
            }
            Text(
                text = "${currentMonth.month.name.lowercase().replaceFirstChar { it.uppercase() }} ${currentMonth.year}",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1565C0)
            )
            IconButton(onClick = { currentMonth = currentMonth.plusMonths(1) }) {
                Icon(Icons.Default.ArrowForward, contentDescription = "Next", tint = Color(0xFF1565C0))
            }
        }

        val daysInMonth = currentMonth.lengthOfMonth()
        val firstDay = currentMonth.atDay(1).dayOfWeek.value % 7
        val days = List(firstDay) { 0 } + (1..daysInMonth).toList()

        // Week Row
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceAround) {
            listOf("Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat").forEach {
                Text(it, color = Color.Gray, fontWeight = FontWeight.Bold, fontSize = 12.sp)
            }
        }

        LazyVerticalGrid(
            columns = GridCells.Fixed(7),
            modifier = Modifier.padding(8.dp),
            horizontalArrangement = Arrangement.spacedBy(4.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            items(days.size) { index ->
                val day = days[index]
                val date = if (day > 0) currentMonth.atDay(day) else null
                val eventList = date?.let { getEventsForDate(events, it) } ?: emptyList()
                val isToday = date == today

                Box(
                    modifier = Modifier
                        .aspectRatio(1f)
                        .clip(RoundedCornerShape(8.dp))
                        .background(
                            when {
                                isToday -> Color(0xFFE3F2FD)
                                eventList.isNotEmpty() -> eventList.first().color.copy(alpha = 0.2f)
                                else -> Color.White
                            }
                        )
                        .border(1.dp, Color.LightGray, RoundedCornerShape(8.dp))
                        .clickable(enabled = eventList.isNotEmpty()) { onDateClick(eventList) },
                    contentAlignment = Alignment.Center
                ) {
                    if (day > 0) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = day.toString(),
                                color = if (isToday) Color(0xFF1565C0) else Color.Black,
                                fontWeight = if (isToday) FontWeight.Bold else FontWeight.Normal
                            )
                            if (eventList.isNotEmpty()) {
                                Spacer(Modifier.height(2.dp))
                                Box(
                                    Modifier
                                        .size(6.dp)
                                        .background(eventList.first().color, RoundedCornerShape(50))
                                )
                            }
                        }
                    }
                }
            }
        }

    }
}

// -----------------------------
// Yearly View
// -----------------------------
@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun YearlyCalendarView(selectedYear: Int, onMonthClick: (YearMonth) -> Unit) {
    val months = (1..12).map { YearMonth.of(selectedYear, it) }

    LazyVerticalGrid(
        columns = GridCells.Fixed(3),
        contentPadding = PaddingValues(8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(months) { month ->
            MonthCard(month = month, onClick = { onMonthClick(month) })
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun MonthCard(month: YearMonth, onClick: () -> Unit) {
    val monthName = month.month.getDisplayName(TextStyle.SHORT, Locale.getDefault())
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(1.2f)
            .clickable { onClick() },
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(6.dp)
    ) {
        Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
            Text(
                text = monthName,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1565C0),
                fontSize = 18.sp
            )
        }
    }
}

// -----------------------------
// Event Helpers
// -----------------------------
@RequiresApi(Build.VERSION_CODES.O)
fun getEventsForDate(events: List<CalendarEvent>, date: LocalDate): List<CalendarEvent> {
    return events.filter { it.date == date }
}

// -----------------------------
// Event Details Card
// -----------------------------
@Composable
fun EventDetailsCard(events: List<CalendarEvent>, onClose: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp),
        elevation = CardDefaults.cardElevation(8.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(Modifier.padding(12.dp)) {
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "Events on ${events.first().date}",
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = Color(0xFF1565C0)
                )
                Text("✕", color = Color.Gray, modifier = Modifier.clickable { onClose() })
            }

            Spacer(Modifier.height(8.dp))
            events.forEach {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp)
                        .background(it.color.copy(alpha = 0.1f), RoundedCornerShape(8.dp))
                        .padding(8.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(10.dp)
                            .background(it.color, RoundedCornerShape(50))
                    )
                    Spacer(Modifier.width(8.dp))
                    Column {
                        Text(it.title, fontWeight = FontWeight.SemiBold)
                        Text(it.description, fontSize = 12.sp, color = Color.Gray)
                    }
                }
            }
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
@Preview(showBackground = true)
fun PreviewCalendar() {
    CalendarScreen(rememberNavController())
}
