package com.example.manaclestudent.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.manaclestudent.Common.CommonTopBar
import com.example.manaclestudent.HomeworkItem
import java.text.SimpleDateFormat
import java.util.*
import com.example.manaclestudent.R
import com.example.manaclestudent.ui.theme.BtnPrimary

@Composable
fun HomeWorkDetailScreen(
    navController: NavController,
) {
    val homework = HomeworkItem(
        id = 1,
        subject = "Mathematics",
        type = "Assignment",
        date = "2025-10-12",
        title = "Chapter 5\nLinear Equations ",
        description = "Solve all the questions from Exercise 5.1 to 5.5 neatly in your notebook. Submit before the deadline.",
        Teachername = "Mr. Rajesh Kumar",
        fileUrl = "https://example.com/homework.pdf",
        status = "Pending"
    )

    val formattedDate = try {
        val input = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
        val output = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())
        output.format(input.parse(homework.date)!!)
    } catch (e: Exception) {
        homework.date
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .navigationBarsPadding()
            .background(Color.White)
            .imePadding()
    ) {
        Column {
            CommonTopBar(
                title = "HomeWork Details",
                onBackClick = { navController.popBackStack() }
            )



            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.White)
                    .padding( 10.dp)
            ) {
                item {
                    HomeWorkDetailsScreenCard(homework = homework)
                }
                item {
                    Spacer(modifier = Modifier.height(8.dp))
                 Row(Modifier.fillMaxWidth(),
                     horizontalArrangement = Arrangement.Center) {
                     Text(
                         text = homework.title,
                         style = MaterialTheme.typography.titleLarge.copy(
                             fontWeight = FontWeight.SemiBold,
                             color = Color(0xFF0D47A1),
                             textAlign = TextAlign.Center
                         )
                     )
                 }

                    Spacer(modifier = Modifier.height(8.dp))

                    // Description
                    Text(
                        text = homework.description,
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color(0xFF424242),
                        lineHeight = 22.sp
                    )
                }

                item {
                    Spacer(modifier = Modifier.height(20.dp))

                    // File Section
                    Text(
                        text = "File by Teacher",
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF0D47A1)
                        )
                    )


                    Spacer(modifier = Modifier.height(8.dp))

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(
                                1.dp, Color(0xFFBBDEFB),
                                RoundedCornerShape(12.dp)
                            )
                            .clip(RoundedCornerShape(12.dp))
                            .clickable { },
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFE3F2FD)),
                        elevation = CardDefaults.cardElevation(2.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(4.dp),
                            verticalAlignment = Alignment.CenterVertically,
//                            horizontalArrangement = Arrangement.Center
                        ) {
                            Box(modifier = Modifier.width(100.dp).height(50.dp)
                                .border(1.dp,Color.Gray,RoundedCornerShape(8.dp)),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(text = "See Preview",
                                    fontSize = 12.sp,
                                    color = Color.Gray)
//                                Icon(
//                                    painter = painterResource(R.drawable.pdf_svg),
//                                    contentDescription = "PDF",
//                                    tint = Color.Unspecified,
//                                    modifier = Modifier.size(36.dp)
//                                )
                            }
                            Spacer(modifier = Modifier.width(10.dp))
                            Column(
                            ) {
                                Text(
                                    text = "Homework_File.pdf",
                                    fontWeight = FontWeight.Medium,
                                    color = Color(0xFF0D47A1)
                                )
                                Text(
                                    text = "Tap to view",
                                    color = Color.Gray,
                                    fontSize = 13.sp
                                )
                            }

                        }
                    }
                }
                item {
                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = "Last Date : $formattedDate *",
                        color = Color.Red,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 18.sp
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // PDF Preview area (simulated)
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(300.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(Color(0xFFFAFAFA))
                            .border(1.dp, Color(0xFFB0BEC5), RoundedCornerShape(12.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Icon(
                                painter = painterResource(R.drawable.pdfoutline_svg),
                                contentDescription = "",
                                modifier = Modifier.size(80.dp),
                                tint = Color.Gray
                            )
                            Spacer(Modifier.height(10.dp))
                            Text(
                                text = "PDF Preview (Placeholder)",
                                color = Color.Gray,
                                fontSize = 15.sp
                            )
                        }
                    }

                    Spacer(Modifier.height(10.dp))
                }

                item {
                    Column(
                        Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.Bottom
                    ) {
                        Button(
                            onClick = {},
                            modifier = Modifier.fillMaxWidth()
                                .height(45.dp),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = BtnPrimary,
                                contentColor = Color.White
                            )
                        ) {
                            Text(
                                text = "Submit Work",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.SemiBold,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun HomeWorkDetailsScreenCard(homework: HomeworkItem) {
    val formattedDate = try {
        val input = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
        val output = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())
        output.format(input.parse(homework.date)!!)
    } catch (e: Exception) {
        homework.date
    }

    Card(
        modifier = Modifier
            .fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF5F9FF)),
        elevation = CardDefaults.cardElevation(4.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            Modifier
                .fillMaxWidth()
                .padding(6.dp)
        ) {
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = homework.subject,
                    style = MaterialTheme.typography.headlineSmall.copy(
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1565C0)
                    )
                )
                StatusWithLogo(homework.status)

            }
            Spacer(modifier = Modifier.height(4.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier.size(30.dp)
                        .clip(CircleShape)
                        .border(width = 1.dp, color = Color.Black, shape = CircleShape)
                        .background(Color.White)
                ) {
                    Icon(
                        painter = painterResource(R.drawable.user_rounded_svg),
                        contentDescription = null,
                        tint = Color.Unspecified,
                        modifier =
                            Modifier.size(30.dp)
                    )
                }
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "By ${homework.Teachername}",
                    fontSize = 15.sp,
                    color = Color.Gray
                )
            }

            Spacer(modifier = Modifier.height(6.dp))
            Row(Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End) {
            Text(
                text = "$formattedDate",
                fontSize = 14.sp,
                color = Color(0xFF616161),
                textAlign = TextAlign.End
            )
        }
    }
    }

}


@Composable
fun StatusWithLogo(status: String) {
    val (bgColor, textColor) = when (status) {
        "Submitted" -> Color(0xFF4CAF50) to Color.White
        "Pending" -> Color(0xFFFFF59D) to Color.Black
        else -> Color(0xFFB0BEC5) to Color.Black
    }


    Box(
        modifier = Modifier
            .background(bgColor, RoundedCornerShape(10.dp))
            .padding(horizontal = 10.dp, vertical = 4.dp),
        contentAlignment = Alignment.Center
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = status,
                color = textColor,
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium
            )
        }
    }
}
