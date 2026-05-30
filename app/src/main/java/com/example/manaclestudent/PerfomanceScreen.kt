package com.example.manaclestudent

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.manaclestudent.Common.CommonTopBar

@Composable
fun PerformanceScreen(navController: NavController) {

    val performanceData = listOf(
        PerformanceCategory("Attendance", "📅", 88, Color(0xFF00C853)),
        PerformanceCategory("Marks", "📚", 76, Color(0xFF2979FF)),
        PerformanceCategory("Sports", "🏅", 91, Color(0xFFFF9100)),
        PerformanceCategory("Manners", "🙂", 96, Color(0xFFE91E63))
    )

    val average = performanceData.map { it.score }.average().toInt()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(
                        Color(0xFF0F2027),
                        Color(0xFF203A43),
                        Color(0xFF2C5364)
                    )
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {

            CommonTopBar(
                title = "Performance",
                onBackClick = { navController.popBackStack() }
            )

            Spacer(modifier = Modifier.height(24.dp))

            // 🧊 Overall Performance Card
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = Color.White.copy(alpha = 0.1f)
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .shadow(10.dp, RoundedCornerShape(20.dp)),
                shape = RoundedCornerShape(20.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.padding(24.dp)
                ) {
                    Text(
                        text = "Overall Performance",
                        color = Color.White,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = "$average%",
                        color = Color.White,
                        fontSize = 50.sp,
                        fontWeight = FontWeight.ExtraBold
                    )

                    Text(
                        text = when {
                            average >= 90 -> "🌟 Outstanding! Keep Shining!"
                            average >= 75 -> "👍 Great! You’re Doing Well"
                            average >= 60 -> "🙂 Decent! There’s Room to Improve"
                            average >= 40 -> "🙂 Work Hard!  to Improve"
                            else -> "⚠️ Needs More Consistency!"
                        },
                        color = Color.White.copy(alpha = 0.9f),
                        fontSize = 16.sp,
                        textAlign = TextAlign.Center
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            performanceData.forEach { category ->
                PerformanceCategoryCard(category)
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}

@Composable
fun PerformanceCategoryCard(category: PerformanceCategory) {
    val animatedProgress by animateFloatAsState(
        targetValue = category.score / 100f,
        label = "progressAnim"
    )

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(6.dp, RoundedCornerShape(16.dp)),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(38.dp)
                            .clip(CircleShape)
                            .background(category.color.copy(alpha = 0.2f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = category.icon,
                            fontSize = 22.sp
                        )
                    }

                    Spacer(modifier = Modifier.width(10.dp))

                    Text(
                        text = category.name,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Text(
                    text = "${category.score}%",
                    fontSize = 16.sp,
                    color = category.color,
                    fontWeight = FontWeight.SemiBold
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(10.dp)
                    .clip(RoundedCornerShape(50))
                    .background(Color(0xFFE0E0E0))
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(animatedProgress)
                        .height(10.dp)
                        .clip(RoundedCornerShape(50))
                        .background(category.color)
                )
            }

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = when {
                    category.score >= 90 -> "Excellent work!"
                    category.score >= 75 -> "Good effort!"
                    category.score >= 60 -> "Needs a bit more focus!"
                    else -> "Try to improve!"
                },
                fontSize = 13.sp,
                color = Color.Gray
            )
        }
    }
}

data class PerformanceCategory(
    val name: String,
    val icon: String,
    val score: Int,
    val color: Color
)

@Preview(showBackground = true)
@Composable
fun PreviewPerformanceScreen() {
    PerformanceScreen(rememberNavController())
}
