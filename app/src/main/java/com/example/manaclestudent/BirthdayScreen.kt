package com.example.manaclestudent

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.Image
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
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.manaclestudent.Common.CommonTopBar
import java.time.LocalDate

data class StudentBirthday(
    val name: String,
    val className: String,
    val date: String, // "yyyy-MM-dd"
    val imageRes: Int
)

@Composable
fun BirthdayScreen(navController: NavController, userClass: String = "10A") {
    // 🎉 Dummy list of students
    val students = listOf(
        StudentBirthday("Riya Sharma", "10A", "2025-11-13", R.drawable.user_rounded_svg),
        StudentBirthday("Aman Verma", "10A", "2025-11-15", R.drawable.user_rounded_svg),
        StudentBirthday("Neha Gupta", "10B", "2025-11-13", R.drawable.user_rounded_svg),
        StudentBirthday("Arjun Singh", "10A", "2025-11-20", R.drawable.user_rounded_svg)
    )

    // 🎂 Filter only same class
    val classStudents = students.filter { it.className == userClass }

    // 🎂 Filter today’s birthdays
    val today = LocalDate.now().toString()
    val todayBirthdays = classStudents.filter { it.date == today }

    // 🎉 Or show upcoming if none today
    val displayList = if (todayBirthdays.isNotEmpty()) todayBirthdays else classStudents

    Box(
        modifier = Modifier
            .fillMaxSize()
            .navigationBarsPadding()
            .imePadding()
            .background(Color.White)
    ) {
        Column {
            CommonTopBar(
                title = "🎂 Birthdays",
                onBackClick = { navController.popBackStack() }
            )
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(10.dp)
            ) {
                Spacer(modifier = Modifier.height(10.dp))
                if (displayList.isEmpty()) {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text(
                            "No birthdays in your class 🎈",
                            color = Color.DarkGray,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                } else {
                    LazyColumn(
                        Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        items(displayList) { student ->
                            BirthdayCard(student)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun BirthdayCard(student: StudentBirthday) {
    var wished by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(8.dp, RoundedCornerShape(20.dp)),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Row(
            modifier = Modifier
                .padding(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = student.imageRes),
                contentDescription = "Student",
                modifier = Modifier
                    .size(70.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFFFE0B2))
            )

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = student.name,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )
                Text(
                    text = "Class: ${student.className}",
                    color = Color.Gray,
                    fontSize = 14.sp
                )
                Text(
                    text = "Birthday: ${student.date}",
                    color = Color(0xFFFF7043),
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 14.sp
                )
            }

            Button(
                onClick = { wished = true },
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (!wished) Color(0xFFFF7043) else Color(0xFF43A047)
                ),
                shape = RoundedCornerShape(50)
            ) {
                Text(
                    text = if (!wished) "Wish 🎉" else "Wished ✅",
                    color = Color.White
                )
            }
        }

        AnimatedVisibility(
            visible = wished,
            enter = fadeIn(),
            exit = fadeOut()
        ) {
            Text(
                text = "🎊 You wished ${student.name}! 🎉",
                color = Color(0xFF2E7D32),
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 8.dp)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewBirthdayScreen() {
    BirthdayScreen(rememberNavController())
}
