package com.example.manaclestudent

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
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
import java.net.URLEncoder
import java.nio.charset.StandardCharsets

data class CuricularData(
    val title: String,
    val time: String,
    val date: String,
    val description: String,
    val file: String
)

@Composable
fun CurricularScreen(navController: NavController) {
    val curricularList = listOf(
        CuricularData(
            title = "Science Exhibition",
            time = "10:00 AM",
            date = "12 Nov 2025",
            description = "Students showcase innovative science projects and experiments.",
            file = "https://example.com/science_exhibition.pdf"
        ),
        CuricularData(
            title = "Annual Sports Day",
            time = "09:00 AM",
            date = "15 Nov 2025",
            description = "Track and field events for all grades, followed by an award ceremony.",
            file = "https://example.com/sports_day.pdf"
        ),
        CuricularData(
            title = "Cultural Fest",
            time = "05:00 PM",
            date = "20 Nov 2025",
            description = "A vibrant evening of music, dance, and drama by the students.",
            file = "https://example.com/cultural_fest.pdf"
        )
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .navigationBarsPadding()
            .imePadding()
            .background(Color.White)
    ) {
        Column {
            CommonTopBar(
                title = "Curricular Activities",
                onBackClick = { navController.popBackStack() }
            )

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(curricularList) { item ->

                    CuricularCard(item = item) {
//                        val encodedDescription = URLEncoder.encode(item.description, StandardCharsets.UTF_8.toString())
                        val encodedFile = URLEncoder.encode(item.file, StandardCharsets.UTF_8.toString())

                        navController.navigate(
                            "${routes.CuriculamDetails.route}/${item.title}/${item.time}/${item.date}/${item.description}/$encodedFile"
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun CuricularCard(item: CuricularData, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .clickable { onClick() },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(CardBgColour),
        elevation = CardDefaults.cardElevation(3.dp)
    ) {
        Column(
            Modifier
                .fillMaxWidth()
                .padding(12.dp)
        ) {
            Row(
                Modifier
                    .fillMaxWidth()
                    .padding(bottom = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(text = item.date, fontSize = 13.sp, color = Color.Gray)
                Text(text = item.time, fontSize = 13.sp, color = Color.Gray)
            }

            Text(
                text = item.title,
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1565C0)
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text = item.description,
                fontSize = 13.sp,
                color = Color.DarkGray
            )
        }
    }
}

//@Composable
//fun CuriculamDetailsScreen(navController: NavController, item: CuricularData) {
//    Box(
//        modifier = Modifier
//            .fillMaxSize()
//            .navigationBarsPadding()
//            .imePadding()
//            .background(Color.White)
//    ) {
//        Column {
//            CommonTopBar(
//                title = "Event Details",
//                onBackClick = { navController.popBackStack() }
//            )
//
//            Column(
//                Modifier
//                    .fillMaxSize()
//                    .padding(16.dp),
//                horizontalAlignment = Alignment.CenterHorizontally
//            ) {
//                Text(text = item.title, fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1565C0))
//                Spacer(Modifier.height(10.dp))
//                Text(text = "${item.date} • ${item.time}", fontSize = 14.sp, color = Color.Gray)
//                Spacer(Modifier.height(20.dp))
//                Text(
//                    text = item.description,
//                    fontSize = 15.sp,
//                    color = Color.DarkGray,
//                    lineHeight = 20.sp
//                )
//                Spacer(Modifier.height(20.dp))
//
//                if (item.file.isNotEmpty()) {
//                    Button(
//                        onClick = {
//                            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(item.file))
//                            navController.context.startActivity(intent)
//                        },
//                        colors = ButtonDefaults.buttonColors(Color(0xFF1565C0))
//                    ) {
//                        Text("Open Attached File", color = Color.White)
//                    }
//                }
//            }
//        }
//    }
//}

@Preview
@Composable
private fun PreviewCurricularScreen() {
    CurricularScreen(rememberNavController())
}
