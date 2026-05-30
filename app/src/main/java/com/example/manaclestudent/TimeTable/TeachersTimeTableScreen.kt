package com.example.manaclestudent.TimeTable

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AccountBox
import androidx.compose.material.icons.outlined.AddCircle
import androidx.compose.material.icons.outlined.Face

import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.manaclestudent.Common.CommonTopBar
import com.example.manaclestudent.ui.theme.CardBgColour
import com.example.manaclestudent.ui.theme.WhiteColour
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun TeachersTimeTableScreen(navController: NavController) {

    val tabs = listOf("Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday")

    val currentDay = SimpleDateFormat("EEEE", Locale.getDefault()).format(Date())
    val todayIndex = tabs.indexOfFirst { it.equals(currentDay, ignoreCase = true) }.coerceAtLeast(0)
    var selectedTab by remember { mutableIntStateOf(todayIndex) }
    val currentDate = SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(Date())

    val pagerState = rememberPagerState(initialPage = todayIndex) { tabs.size }
    val coroutineScope = rememberCoroutineScope()

    // Sync pager state with tab selection
    LaunchedEffect(selectedTab) {
        pagerState.animateScrollToPage(selectedTab)
    }

    LaunchedEffect(pagerState.currentPage) {
        selectedTab = pagerState.currentPage
    }

    val teachersTimeTableData = mapOf(
        "Monday" to listOf(
            TeacherPeriod("Grade 10A", "Mathematics", "08:00 - 09:00", "Room 101", "Dr. Smith"),
            TeacherPeriod("Grade 9B", "Physics", "09:15 - 10:15", "Room 205", "Dr. Smith"),
            TeacherPeriod("Break", "Break Time", "10:15 - 10:30", "Staff Room", ""),
            TeacherPeriod("Grade 11A", "Advanced Math", "10:30 - 11:30", "Room 102", "Dr. Smith"),
            TeacherPeriod("Grade 10C", "Mathematics", "11:45 - 12:45", "Room 103", "Dr. Smith"),
            TeacherPeriod("Lunch", "Lunch Break", "12:45 - 13:30", "Cafeteria", ""),
            TeacherPeriod("Grade 12A", "Calculus", "13:30 - 14:30", "Room 301", "Dr. Smith")
        ),
        "Tuesday" to listOf(
            TeacherPeriod("Grade 9A", "Mathematics", "08:00 - 09:00", "Room 101", "Dr. Smith"),
            TeacherPeriod("Grade 11B", "Physics", "09:15 - 10:15", "Lab 1", "Dr. Smith"),
            TeacherPeriod("Break", "Break Time", "10:15 - 10:30", "Staff Room", ""),
            TeacherPeriod("Grade 10B", "Mathematics", "10:30 - 11:30", "Room 102", "Dr. Smith")
        ),
        "Wednesday" to listOf(
            TeacherPeriod("Grade 12B", "Advanced Physics", "08:00 - 09:00", "Lab 2", "Dr. Smith"),
            TeacherPeriod("Grade 10A", "Mathematics", "09:15 - 10:15", "Room 101", "Dr. Smith")
        ),
        "Thursday" to listOf(
            TeacherPeriod("Grade 11A", "Mathematics", "08:00 - 09:00", "Room 101", "Dr. Smith"),
            TeacherPeriod("Grade 9C", "Science", "09:15 - 10:15", "Room 205", "Dr. Smith")
        ),
        "Friday" to listOf(
            TeacherPeriod("Grade 12A", "Mathematics", "08:00 - 09:00", "Room 101", "Dr. Smith"),
            TeacherPeriod("Grade 10B", "Physics", "09:15 - 10:15", "Lab 1", "Dr. Smith")
        ),
        "Saturday" to listOf(
            TeacherPeriod("Special Class", "Math Workshop", "09:00 - 11:00", "Auditorium", "Dr. Smith")
        ),
        "Sunday" to listOf(
            TeacherPeriod("No Classes", "Weekly Off", "All Day", "", "")
        )
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(WhiteColour)
            .navigationBarsPadding()
    ) {
        Column {
            CommonTopBar(
                title = "Teacher's Time Table",
                onBackClick = { navController.popBackStack() }
            )

            // Current Date Display
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                ),
                elevation = CardDefaults.cardElevation(2.dp)
            ) {
                Text(
                    text = currentDate,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    textAlign = TextAlign.Center,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                    fontSize = 16.sp
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 10.dp)
            ) {
                ScrollableTabRow(
                    selectedTabIndex = selectedTab,
                    edgePadding = 8.dp,
                    containerColor = Color.Transparent,
                    contentColor = MaterialTheme.colorScheme.primary,
                    indicator = { tabPositions ->
                        TabRowDefaults.Indicator(
                            modifier = Modifier
                                .tabIndicatorOffset(tabPositions[selectedTab])
                                .height(3.dp)
                                .padding(horizontal = 8.dp),
                            color = Color.Blue
                        )
                    },
                    divider = {}
                ) {
                    tabs.forEachIndexed { index, title ->
                        val isToday = title.equals(currentDay, ignoreCase = true)
                        val isSelected = selectedTab == index

                        Tab(
                            selected = isSelected,
                            onClick = {
                                selectedTab = index
                                coroutineScope.launch {
                                    pagerState.animateScrollToPage(index)
                                }
                            },
                            text = {
                                Column(
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.spacedBy(2.dp)
                                ) {
                                    if (isToday) {
                                        Text(
                                            text = "Today",
                                            color = Color(0xFF4CAF50),
                                            fontSize = 10.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                    Text(
                                        text = title.take(3),
                                        color = when {
                                            isSelected -> Color.Blue
                                            isToday -> Color(0xFF4CAF50)
                                            else -> Color.Gray
                                        },
                                        fontWeight = if (isSelected || isToday) FontWeight.Bold else FontWeight.Normal,
                                        fontSize = 14.sp
                                    )
                                }
                            }
                        )
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                HorizontalPager(
                    state = pagerState,
                    modifier = Modifier
                        .fillMaxSize()
                        .pointerInput(Unit) {
                            detectHorizontalDragGestures(
                                onHorizontalDrag = { _, dragAmount ->
                                    // Handle drag if needed
                                }
                            )
                        }
                ) { page ->
                    val selectedDay = tabs[page]
                    val teacherPeriods = teachersTimeTableData[selectedDay] ?: emptyList()

                    TeachersTimeTableDay(
                        day = selectedDay,
                        periods = teacherPeriods,
                        modifier = Modifier.fillMaxSize()
                    )
                }
            }
        }
    }
}

@Composable
fun TeachersTimeTableDay(
    day: String,
    periods: List<TeacherPeriod>,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        // Day Header
        Text(
            text = "$day Schedule",
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 16.dp, horizontal = 8.dp),
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = Color.DarkGray
        )

        if (periods.isEmpty() || periods.all { it.subject == "No Classes" }) {
            // No classes state
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(32.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Icon(
                        imageVector = Icons.Outlined.AccountBox,
                        contentDescription = "No classes",
                        modifier = Modifier.size(64.dp),
                        tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                    )
                    Text(
                        text = "No Classes Scheduled",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
                        textAlign = TextAlign.Center
                    )
                    Text(
                        text = "Enjoy your day off!",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f),
                        textAlign = TextAlign.Center
                    )
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 8.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(periods) { period ->
                    TeacherPeriodCard(period = period)
                }
            }
        }
    }
}

@Composable
fun TeacherPeriodCard(period: TeacherPeriod) {
    val isBreak = period.subject.contains("Break", ignoreCase = true) ||
            period.subject.contains("Lunch", ignoreCase = true)
    val isSpecial = period.subject.contains("Workshop", ignoreCase = true) ||
            period.subject.contains("Special", ignoreCase = true)

    val cardColor = when {
        isBreak -> Color(0xFFFFF3E0) // Light orange for breaks
        isSpecial -> Color(0xFFE8F5E8) // Light green for special classes
        else -> CardBgColour
    }

    val textColor = when {
        isBreak -> Color(0xFFE65100) // Dark orange for breaks
        isSpecial -> Color(0xFF2E7D32) // Dark green for special classes
        else -> Color.DarkGray
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 4.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = cardColor),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            // Time and Subject Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = period.time,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = textColor,
                    fontSize = 14.sp
                )
                Text(
                    text = period.subject,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = textColor,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            PeriodDetailRow(
                icon = Icons.Outlined.Face,
                text = period.studentClass,
                isBreak = isBreak
            )

            if (period.roomNo.isNotEmpty() && !isBreak) {
                PeriodDetailRow(
                    icon = Icons.Outlined.AddCircle,
                    text = period.roomNo,
                    isBreak = isBreak
                )
            }

            if (period.teacherName.isNotEmpty() && !isBreak) {
                PeriodDetailRow(
                    icon = Icons.Outlined.AccountBox,
                    text = period.teacherName,
                    isBreak = isBreak
                )
            }
        }
    }
}

@Composable
fun PeriodDetailRow(
    icon: ImageVector,
    text: String,
    isBreak: Boolean = false
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            modifier = Modifier.size(20.dp),
            tint = if (isBreak) Color(0xFFE65100) else MaterialTheme.colorScheme.onPrimary
        )
        Spacer(modifier = Modifier.width(12.dp))
        Text(
            text = text,
            style = MaterialTheme.typography.bodyMedium,
            color = if (isBreak) Color(0xFFE65100) else Color.Blue,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Preview
@Composable
private fun PreviewTeachersTimeTableScreen() {
    TeachersTimeTableScreen(rememberNavController())
}

data class TeacherPeriod(
    val studentClass: String,
    val subject: String,
    val time: String,
    val roomNo: String,
    val teacherName: String
)