package com.example.manaclestudent.TimeTable


import androidx.compose.animation.core.Animatable
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.manaclestudent.Common.CommonTopBar
import com.example.manaclestudent.ui.theme.BtnPrimary
import com.example.manaclestudent.ui.theme.WhiteColour
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

data class Period(
    val time: String,
    val subject: String,
    val teacher: String
)
@Composable
fun TimeTableScreen(navController: NavController) {
    val tabs = listOf("Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday")
//    val  CUrrentDate  = "Tuesday"

    val currentDay = SimpleDateFormat("EEEE", Locale.getDefault()).format(Date())
    val todayIndex = tabs.indexOfFirst { it.equals(currentDay, ignoreCase = true) }.coerceAtLeast(0)
    var selectedTab by remember { mutableIntStateOf(todayIndex) }
    val currentDate = SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(Date())
//    val currentDate = "03 Nov 2025"
//    val currentDay = "Monday"
    val timeTableData = mapOf(
        "Monday" to listOf(
            Period("9:00 AM\nto\n9:50 AM", "Maths", "Mr. Mohit"),
            Period("9:50 AM\nto\n10:40 AM", "Science", "Mrs. Priya"),
            Period("10:50 AM\nto\n11:40 AM", "English", "Mr. Raj"),
            Period("11:40 AM\nto\n12:30 PM", "History", "Ms. Neha"),
            Period("1:00 PM\nto\n1:50 PM", "Geography", "Mr. Ankit"),
        ),
        "Tuesday" to listOf(
            Period("9:00 AM\nto\n9:50 AM", "Physics", "Mr. Mohit"),
            Period("9:50 AM\nto\n10:40 AM", "Maths", "Mrs. Priya"),
            Period("10:50 AM\nto\n11:40 AM","LUNCH","-"),
            Period("10:50 AM\nto\n11:40 AM", "Chemistry", "Mr. Raj"),
            Period("11:40 AM\nto\n12:30 PM", "English", "Ms. Neha"),
        ),
        "Friday" to listOf(
            Period("9:00 AM\nto\n9:50 AM", "Computer", "Mr. Manoj Yadav"),
            Period("9:50 AM\nto\n10:40 AM", "Science", "Mrs. Neha Sharma"),
            Period("10:50 AM\nto\n11:40 AM","LUNCH","-"),
            Period("10:50 AM\nto\n11:40 AM", "Hindi", "Mr. Yuvraj Singh "),
            Period("11:40 AM\nto\n12:30 PM", "English", "Ms. Ritu Chaoudhary")
        )
        // Add more days as needed...
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(WhiteColour)
            .navigationBarsPadding()
    ) {
        Column {
            CommonTopBar(
                title = "Time Table",
                onBackClick = { navController.popBackStack() }
            )
//
//            Card(
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .padding(10.dp),
//                colors = CardDefaults.cardColors(containerColor = Color.White),
//                elevation = CardDefaults.cardElevation(3.dp)
//            ) {
//                Column(
//                    modifier = Modifier
//                        .fillMaxWidth()
//                        .padding(vertical = 12.dp),
//                    horizontalAlignment = Alignment.CenterHorizontally
//                ) {
//                    Text(
//                        text = tabs[selectedTab],
//                        fontWeight = FontWeight.Bold,
//                        color = Color(0xFF1565C0),
//                        fontSize = MaterialTheme.typography.titleLarge.fontSize
//                    )
//                    Text(
//                        text = currentDate,
//                        color = Color.Gray,
//                        fontSize = MaterialTheme.typography.bodySmall.fontSize
//                    )
//                }
//            }

            ScrollableTabRow(
                selectedTabIndex = selectedTab,
                edgePadding = 8.dp,
                containerColor = Color.White,
                contentColor = Color.Blue,
                indicator = { tabPositions ->
                    TabRowDefaults.Indicator(
                        Modifier
                            .tabIndicatorOffset(tabPositions[selectedTab])
                            .height(4.dp),
                        color = Color.Blue
                    )

                }
            ) {
                tabs.forEachIndexed { index, title ->
                    Tab(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        text = {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                if (title.equals(currentDay, ignoreCase = true)) {
                                    Text(
                                        text = "(Today)",
                                        color = Color(0xFF4CAF50),
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Medium
                                    )
                                }
                                Text(
                                    title,
                                    color = if (selectedTab == index) Color.Blue else Color.Gray,
                                    fontWeight = if (selectedTab == index) FontWeight.Bold else FontWeight.Normal
                                )

                            }
                        }
                    )
                }
            }

            val selectedDay = tabs[selectedTab]
            val periods = timeTableData[selectedDay] ?: emptyList()
            val offsetX = remember { Animatable(0f) }
            val coroutineScope = rememberCoroutineScope()

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .pointerInput(selectedTab) {
                        detectHorizontalDragGestures(
                            onHorizontalDrag = { change, dragAmount ->
                                change.consume()
                                coroutineScope.launch {
                                    val newOffset = offsetX.value + dragAmount
                                    offsetX.snapTo(newOffset.coerceIn(-400f, 400f))
                                }
                            },
                            onDragEnd = {
                                when {
                                    offsetX.value > 150 && selectedTab > 0 -> {
                                        selectedTab -= 1
                                    }
                                    offsetX.value < -150 && selectedTab < tabs.lastIndex -> {
                                        selectedTab += 1
                                    }
                                }
                                coroutineScope.launch {
                                    offsetX.animateTo(0f)
                                }
                            }
                        )
                    }
            ) {
                Box(
                    modifier = Modifier
                        .offset(x = offsetX.value.dp)
                ) {
                    TimeTableDay(periods)
                }
            }
        }
    }
}

@Composable
fun TimeTableDay(periods: List<Period>) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(10.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
//            .border(1.dp, BtnPrimary, RectangleShape)
                .background(BtnPrimary ,RectangleShape)
                .padding(vertical = 8.dp, horizontal = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
               TableCell("Time",Color.White)
            VerticalDivider(Modifier.height(30.dp), color = Color.White)

            TableCell("Subject",Color.White)
            VerticalDivider(Modifier.height(30.dp), color = Color.White)

            TableCell("Teacher",Color.White)
        }
//        TimeTableRow("Time", "Subject", "Teacher", isHeader = true)
//        Spacer(Modifier.height(6.dp))

        LazyColumn() {
            items(periods.size) { index ->
                val period = periods[index]
                TimeTableRow(period.time, period.subject, period.teacher)
            }
        }
    }
}

@Composable
fun TimeTableRow(time: String, subject: String, teacher: String, isHeader: Boolean = false) {
    val bgColor = if (isHeader) BtnPrimary else Color.White
    val textColor = if (isHeader) Color.White else Color.Black
   val dividerColor = if (isHeader) Color.White else Color.Gray
    Divider(Modifier.fillMaxWidth(), color = Color.Gray)
    Row(
        modifier = Modifier
            .fillMaxWidth()
//            .border(1.dp, BtnPrimary, RectangleShape)
            .background(bgColor,RectangleShape)
            .padding(vertical = 8.dp, horizontal = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        TableCell(time, textColor)
        VerticalDivider(Modifier.height(30.dp), color = dividerColor)
        TableCell(subject, textColor)
        VerticalDivider(Modifier.height(30.dp), color = dividerColor)
        TableCell(teacher, textColor)
    }

}

@Composable
fun RowScope.TableCell(text: String, textColor: Color) {
    Text(
        text = text,
        modifier = Modifier.weight(1f),
        color = textColor,
        fontSize = 14.sp,
//        fontWeight = FontWeight.SemiBold,
        textAlign = TextAlign.Center
    )
}

@Preview
@Composable
fun PreviewTimeTableScreen() {
    TimeTableScreen(rememberNavController())
}
