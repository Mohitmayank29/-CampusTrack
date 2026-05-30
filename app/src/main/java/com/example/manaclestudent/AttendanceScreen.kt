package com.example.manaclestudent

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.manaclestudent.Common.CommonTopBar
import com.example.manaclestudent.ui.theme.CardBgColour
import kotlin.math.roundToInt

data class SubjectAttendance(
    val subject: String,
    val total: Int,
    val present: Int,
    val color: Color
) {
    val percentage: Float get() = if (total == 0) 0f else (present.toFloat() / total.toFloat()) * 100
}

@Composable
fun AttendanceScreen(navController: NavController) {
    val subjects = listOf(
        SubjectAttendance("Math", 40, 34, Color(0xFF2563EB)),
        SubjectAttendance("Physics", 42, 25, Color(0xFF22C55E)),
        SubjectAttendance("Chemistry", 38, 31, Color(0xFFEAB308)),
        SubjectAttendance("English", 45, 20, Color(0xFFE11D48)),
        SubjectAttendance("Biology", 41, 31, Color(0xFF8B5CF6)),
        SubjectAttendance("Computer", 39, 9, Color(0xFF0EA5E9)),
        SubjectAttendance("History", 40, 3, Color(0xFFFB923C))
    )

    val totalClasses = subjects.sumOf { it.total }
    val totalPresent = subjects.sumOf { it.present }
    val overallPercentage = if (totalClasses == 0) 0f else (totalPresent.toFloat() / totalClasses) * 100

    var selectedSubject by remember { mutableStateOf<SubjectAttendance?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        CommonTopBar(title = "Attendance", onBackClick = { navController.popBackStack() })

        LazyColumn(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // ---- Overall Attendance ----
            item {
                OverallAttendanceCard(overallPercentage)
                Spacer(modifier = Modifier.height(24.dp))
            }

            // ---- Selected Subject (Optional) ----
            item {
                selectedSubject?.let { subject ->
                    SelectedSubjectCard(subject)
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }

            // ---- Subject List ----
            items(subjects) { subject ->
                SubjectAttendanceCard(subject = subject, onClick = { selectedSubject = subject })
            }
        }
    }
}

@Composable
fun OverallAttendanceCard(overallPercentage: Float) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF1F5F9)),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Overall Attendance", fontSize = 20.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(12.dp))
            Box(contentAlignment = Alignment.Center) {
                CircularProgressIndicator(
                    progress = overallPercentage / 100f,
                    strokeWidth = 10.dp,
                    color = if (overallPercentage >= 75) Color(0xFF22C55E) else Color(0xFFE11D48),
                    modifier = Modifier.size(120.dp)
                )
                Text(
                    text = "${overallPercentage.roundToInt()}%",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
fun SubjectAttendanceCard(subject: SubjectAttendance, onClick: () -> Unit) {
    val barColor = if (subject.percentage >= 75) Color.Blue
    else {
        if (subject.percentage >= 50)Color.Yellow
        else{
              if (subject.percentage >= 25) Color.DarkGray
            else Color.Red
        }
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .clickable { onClick() }
            .padding(vertical = 8.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(CardBgColour),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(16.dp)
                        .background(subject.color, CircleShape)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(subject.subject, fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
            }

            Spacer(modifier = Modifier.height(8.dp))
            LinearProgressIndicator(
                progress = subject.percentage / 100f,
                color = barColor,
                trackColor = Color.LightGray.copy(alpha = 0.3f),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .clip(RoundedCornerShape(8.dp))
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "${subject.percentage.roundToInt()}%",
                fontSize = 14.sp,
                color = barColor,
                modifier = Modifier.align(Alignment.End)
            )
        }
    }
}

@Composable
fun SelectedSubjectCard(subject: SubjectAttendance) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = subject.color.copy(alpha = 0.1f)),
//        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(
            modifier = Modifier.padding(10.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = subject.subject,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = subject.color
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text("Total Classes: ${subject.total}", color = Color.Black)
            Text("Present: ${subject.present}", color = Color(0xFF22C55E))
            Text("Absent: ${subject.total - subject.present}", color = Color(0xFFE11D48))
            Text(
                "Attendance: ${subject.percentage.roundToInt()}%",
                fontWeight = FontWeight.Medium
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewAttendanceScreen() {
    AttendanceScreen(rememberNavController())
}
