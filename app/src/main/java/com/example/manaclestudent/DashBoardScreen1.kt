//package com.example.manaclestudent
//
//
//import androidx.compose.animation.animateColor
//import androidx.compose.animation.core.*
//import androidx.compose.foundation.ExperimentalFoundationApi
//import androidx.compose.foundation.Image
//import androidx.compose.foundation.background
//import androidx.compose.foundation.border
//import androidx.compose.foundation.clickable
//import androidx.compose.foundation.layout.*
//import androidx.compose.foundation.lazy.LazyColumn
//import androidx.compose.foundation.lazy.LazyRow
//import androidx.compose.foundation.lazy.grid.GridCells
//import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
//import androidx.compose.foundation.lazy.items
//import androidx.compose.foundation.pager.HorizontalPager
//import androidx.compose.foundation.pager.rememberPagerState
//import androidx.compose.foundation.shape.CircleShape
//import androidx.compose.foundation.shape.RoundedCornerShape
//import androidx.compose.material.icons.Icons
//import androidx.compose.material.icons.filled.*
//import androidx.compose.material3.*
//import androidx.compose.runtime.*
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.draw.clip
//import androidx.compose.ui.draw.shadow
//import androidx.compose.ui.graphics.Brush
//import androidx.compose.ui.graphics.Color
//import androidx.compose.ui.graphics.ColorFilter
//import androidx.compose.ui.layout.ContentScale
//import androidx.compose.ui.res.painterResource
//import androidx.compose.ui.text.font.FontWeight
//import androidx.compose.ui.text.style.TextAlign
//import androidx.compose.ui.text.style.TextOverflow
//import androidx.compose.ui.tooling.preview.Preview
//import androidx.compose.ui.unit.dp
//import androidx.compose.ui.unit.sp
//import androidx.navigation.NavController
//import androidx.navigation.compose.rememberNavController
//import com.example.manaclestudent.Common.CommonTopBar
//import com.example.manaclestudent.R
//import kotlinx.coroutines.launch
//
//@Composable
//fun DashBoardScreen1(navController: NavController) {
//    Scaffold(
//        topBar = {
//            CommonTopBar(
//                title = "Mohit Kumar",
//                onBackClick = {navController.popBackStack()}
//            )
//        },
//        containerColor = Color.Transparent
//    ) { paddingValues ->
//        Box(
//            modifier = Modifier
//                .fillMaxSize()
//                .background(Color(0xFFF8FAFC))
//                .padding(paddingValues)
//        ) {
//            EnhancedHomeScreen(navController = navController, modifier = Modifier.fillMaxSize())
//        }
//    }
//}
//
//@OptIn(ExperimentalFoundationApi::class)
//@Composable
//fun EnhancedHomeScreen(navController: NavController, modifier: Modifier = Modifier) {
//    val masterModule = listOf(
//        ModuleMainCard(
//            title = "MY WorkSpace",
//            icon = Icons.Default.AccountBox,
//            submodule = listOf(
//                ModulesOfCard(1, "BirthDay", R.drawable.msell, ""),
//                ModulesOfCard(1, "Calendar", R.drawable.msell, ""),
//                ModulesOfCard(1, "Circular", R.drawable.msell, ""),
//                ModulesOfCard(1, "Communicate", R.drawable.msell, ""),
//                ModulesOfCard(1, "Gallery", R.drawable.msell, ""),
//                ModulesOfCard(1, "Leave", R.drawable.msell, ""),
//                ModulesOfCard(1, "School News", R.drawable.msell, "")
//            )
//        ),
//        ModuleMainCard(
//            title = "Communication",
//            icon = Icons.Default.Add,
//            submodule = listOf(
//                ModulesOfCard(1, "Attendance", R.drawable.msell, "routes.Attendance.route"),
//                ModulesOfCard(1, "HomeWork", R.drawable.msell, ""),
//                ModulesOfCard(1, "Remarks", R.drawable.msell, "")
//            )
//        ),
//        ModuleMainCard(
//            title = "Approval & Alert",
//            icon = Icons.Default.Notifications,
//            submodule = listOf(
//                ModulesOfCard(1, "Student leave", R.drawable.msell, "")
//            )
//        ),
//        ModuleMainCard(
//            title = "Finance",
//            icon = Icons.Default.Add,
//            submodule = listOf(
//                ModulesOfCard(1, "Fee Collection", R.drawable.msell, ""),
//                ModulesOfCard(1, "Fee Structure", R.drawable.msell, ""),
//                ModulesOfCard(1, "Fee Details", R.drawable.msell, "")
//            )
//        ),
//        ModuleMainCard(
//            title = "Others",
//            icon = Icons.Default.Add,
//            submodule = listOf(
//                ModulesOfCard(1, "Achievements", R.drawable.msell, ""),
//                ModulesOfCard(1, "Downloads", R.drawable.msell, ""),
//                ModulesOfCard(1, "StudentDetails", R.drawable.msell, "")
//            )
//        )
//    )
//
//    LazyColumn(
//        modifier = modifier.padding(horizontal = 16.dp),
//        verticalArrangement = Arrangement.spacedBy(16.dp)
//    ) {
//        item {
//            Spacer(modifier = Modifier.height(8.dp))
//            EnhancedStudentProfileCard()
//        }
//
//        item {
//            AnnouncementCarousel()
//        }
//
//        item {
//            PerformanceChartsSection()
//        }
//
//        item {
//            EnhancedModulesCard(navController, masterModule)
//        }
//
//        item {
//            Spacer(modifier = Modifier.height(16.dp))
//        }
//    }
//}
//
//@Composable
//fun EnhancedStudentProfileCard() {
//    Card(
//        modifier = Modifier
//            .fillMaxWidth()
//            .height(180.dp),
//        colors = CardDefaults.cardColors(containerColor = Color.White),
//        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
//        shape = RoundedCornerShape(20.dp)
//    ) {
//        Box(
//            modifier = Modifier
//                .fillMaxSize()
//                .background(
//                    brush = Brush.linearGradient(
//                        colors = listOf(
//                            Color(0xFF667EEA),
//                            Color(0xFF764BA2)
//                        )
//                    )
//                )
//        ) {
//            Row(
//                modifier = Modifier
//                    .fillMaxSize()
//                    .padding(20.dp),
//                verticalAlignment = Alignment.CenterVertically
//            ) {
//                // Profile Image
//                Box(
//                    modifier = Modifier
//                        .size(80.dp)
//                        .shadow(8.dp, CircleShape)
//                        .clip(CircleShape)
//                        .background(Color.White.copy(alpha = 0.2f))
//                        .border(2.dp, Color.White.copy(alpha = 0.5f), CircleShape),
//                    contentAlignment = Alignment.Center
//                ) {
//                    Image(
//                        painter = painterResource(id = R.drawable.msell),
//                        contentDescription = "Student Profile",
//                        modifier = Modifier.size(70.dp),
//                        contentScale = ContentScale.Crop
//                    )
//                }
//
//                Spacer(modifier = Modifier.width(16.dp))
//
//                // Student Info
//                Column(
//                    modifier = Modifier.weight(1f)
//                ) {
//                    Text(
//                        text = "Mohit Kumar",
//                        color = Color.White,
//                        fontSize = 20.sp,
//                        fontWeight = FontWeight.Bold
//                    )
//                    Text(
//                        text = "Class 10-B | Roll No: 23",
//                        color = Color.White.copy(alpha = 0.9f),
//                        fontSize = 14.sp,
//                        modifier = Modifier.padding(top = 4.dp)
//                    )
//
//
//                    Spacer(modifier = Modifier.height(8.dp))
//
//                    Row(
//                        horizontalArrangement = Arrangement.spacedBy(12.dp)
//                    ) {
//                        ProfileChip("Rank #5", Color(0xFFFFD700))
//                        ProfileChip("Section B", Color(0xFF4CAF50))
//                        ProfileChip("2024-25", Color(0xFF2196F3))
//                    }
//                }
//
//            }
//        }
//    }
//}
//
//@Composable
//fun ProfileChip(text: String, color: Color) {
//    Box(
//        modifier = Modifier
//            .clip(RoundedCornerShape(12.dp))
//            .background(color.copy(alpha = 0.2f))
//            .border(1.dp, color.copy(alpha = 0.3f), RoundedCornerShape(12.dp))
//            .padding(horizontal = 8.dp, vertical = 4.dp)
//    ) {
//        Text(
//            text = text,
//            color = Color.White,
//            fontSize = 10.sp,
//            fontWeight = FontWeight.Medium
//        )
//    }
//}
////
////@Composable
////fun AttendanceProgressCircle(attendance: Float) {
////    val animatedProgress = remember { Animatable(0f) }
////
////    LaunchedEffect(attendance) {
////        animatedProgress.animateTo(
////            targetValue = attendance / 100f,
////            animationSpec = tween(1500, easing = LinearEasing)
////        )
////    }
////
////    Box(
////        modifier = Modifier.size(70.dp),
////        contentAlignment = Alignment.Center
////    ) {
////        androidx.compose.foundation.Canvas(modifier = Modifier.size(70.dp)) {
////            drawCircle(
////                color = Color.White.copy(alpha = 0.3f),
////                radius = size.minDimension / 2 - 5f
////            )
////
////            drawArc(
////                color = Color.White.copy(alpha = 0.2f),
////                startAngle = -90f,
////                sweepAngle = 360f,
////                useCenter = false,
////                style = androidx.compose.ui.graphics.drawscope.Stroke(4f, cap = androidx.compose.ui.graphics.StrokeCap.Round)
////            )
////
////            drawArc(
////                color = Color.White,
////                startAngle = -90f,
////                sweepAngle = 360f * animatedProgress.value,
////                useCenter = false,
////                style = androidx.compose.ui.graphics.drawscope.Stroke(4f, cap = androidx.compose.ui.graphics.StrokeCap.Round)
////            )
////        }
////
////        Column(horizontalAlignment = Alignment.CenterHorizontally) {
////            Text(
////                text = "${attendance.toInt()}%",
////                color = Color.White,
////                fontSize = 14.sp,
////                fontWeight = FontWeight.Bold
////            )
////            Text(
////                text = "Attendance",
////                color = Color.White.copy(alpha = 0.9f),
////                fontSize = 10.sp
////            )
////        }
////    }
////}
//
//@OptIn(ExperimentalFoundationApi::class)
//@Composable
//fun AnnouncementCarousel() {
//    val announcements = remember {
//        listOf(
//            Announcement(
//                "Annual Sports Day",
//                "Join us for the annual sports day on December 15th",
//                R.drawable.msell,
//                Color(0xFFFF6B6B)
//            ),
//            Announcement(
//                "Parent-Teacher Meeting",
//                "PTM scheduled for November 20th, 10 AM",
//                R.drawable.msell,
//                Color(0xFF4ECDC4)
//            ),
//            Announcement(
//                "Science Exhibition",
//                "School science exhibition starting next week",
//                R.drawable.msell,
//                Color(0xFF45B7D1)
//            ),
//            Announcement(
//                "Fee Submission",
//                "Last date for fee payment: November 30th",
//                R.drawable.msell,
//                Color(0xFF96CEB4)
//            )
//        )
//    }
//
//    val pagerState = rememberPagerState(pageCount = { announcements.size })
//    val scope = rememberCoroutineScope()
//
//    Column {
//        Row(
//            modifier = Modifier.fillMaxWidth(),
//            horizontalArrangement = Arrangement.SpaceBetween,
//            verticalAlignment = Alignment.CenterVertically
//        ) {
//            Text(
//                text = "Announcements",
//                fontSize = 18.sp,
//                fontWeight = FontWeight.Bold,
//                color = Color(0xFF1E293B)
//            )
//            Text(
//                text = "${pagerState.currentPage + 1}/${announcements.size}",
//                fontSize = 12.sp,
//                color = Color(0xFF64748B)
//            )
//        }
//
//        Spacer(modifier = Modifier.height(12.dp))
//
//        HorizontalPager(
//            state = pagerState,
//            modifier = Modifier.height(140.dp)
//        ) { page ->
//            val announcement = announcements[page]
//            Card(
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .padding(horizontal = 4.dp),
//                shape = RoundedCornerShape(16.dp),
//                colors = CardDefaults.cardColors(containerColor = announcement.color.copy(alpha = 0.1f)),
////                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
//            ) {
//                Row(
//                    modifier = Modifier
//                        .fillMaxSize()
//                        .padding(16.dp),
//                    verticalAlignment = Alignment.CenterVertically
//                ) {
//                    Box(
//                        modifier = Modifier
//                            .size(60.dp)
//                            .clip(CircleShape)
//                            .background(announcement.color.copy(alpha = 0.2f))
//                            .padding(12.dp),
//                        contentAlignment = Alignment.Center
//                    ) {
//                        Image(
//                            painter = painterResource(id = announcement.icon),
//                            contentDescription = null,
//                            modifier = Modifier.size(24.dp),
//                            colorFilter = ColorFilter.tint(announcement.color)
//                        )
//                    }
//
//                    Spacer(modifier = Modifier.width(16.dp))
//
//                    Column(modifier = Modifier.weight(1f)) {
//                        Text(
//                            text = announcement.title,
//                            fontSize = 16.sp,
//                            fontWeight = FontWeight.Bold,
//                            color = Color(0xFF1E293B)
//                        )
//                        Spacer(modifier = Modifier.height(4.dp))
//                        Text(
//                            text = announcement.description,
//                            fontSize = 12.sp,
//                            color = Color(0xFF64748B),
//                            maxLines = 2,
//                            overflow = TextOverflow.Ellipsis
//                        )
//                    }
//                }
//            }
//        }
//
//        Spacer(modifier = Modifier.height(8.dp))
//
//        // Dots indicator
//        Row(
//            modifier = Modifier.fillMaxWidth(),
//            horizontalArrangement = Arrangement.Center
//        ) {
//            repeat(announcements.size) { index ->
//                Box(
//                    modifier = Modifier
//                        .size(8.dp)
//                        .clip(CircleShape)
//                        .background(
//                            if (index == pagerState.currentPage) Color(0xFF3B82F6)
//                            else Color(0xFFCBD5E1)
//                        )
//                        .padding(2.dp)
//                )
//                if (index < announcements.size - 1) Spacer(modifier = Modifier.width(4.dp))
//            }
//        }
//    }
//}
//
//
//
//
//@Composable
//fun PerformanceChartsSection() {
//    Column {
//        Text(
//            text = "Performance Overview",
//            fontSize = 18.sp,
//            fontWeight = FontWeight.Bold,
//            color = Color(0xFF1E293B),
//            modifier = Modifier.padding(bottom = 12.dp)
//        )
//
//        Row(
//            modifier = Modifier.fillMaxWidth(),
//            horizontalArrangement = Arrangement.spacedBy(12.dp)
//        ) {
//            // Attendance Chart
//            ChartCard(
//                title = "Attendance",
//                percentage = 92f,
//                color = Color(0xFF3B82F6),
//                modifier = Modifier.weight(1f)
//            )
//
//            // Performance Chart
//            ChartCard(
//                title = "Performance",
//                percentage = 88f,
//                color = Color(0xFF10B981),
//                modifier = Modifier.weight(1f)
//            )
//        }
//    }
//}
//
//@Composable
//fun ChartCard(title: String, percentage: Float, color: Color, modifier: Modifier = Modifier) {
//    val animatedProgress = remember { Animatable(0f) }
//
//    LaunchedEffect(percentage) {
//        animatedProgress.animateTo(percentage / 100f)
//    }
//
//    Card(
//        modifier = modifier,
//        colors = CardDefaults.cardColors(containerColor = Color.White),
//        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
//        shape = RoundedCornerShape(16.dp)
//    ) {
//        Column(
//            modifier = Modifier
//                .fillMaxWidth()
//                .padding(16.dp),
//            horizontalAlignment = Alignment.CenterHorizontally
//        ) {
//            Text(
//                text = title,
//                fontSize = 14.sp,
//                fontWeight = FontWeight.Medium,
//                color = Color(0xFF64748B)
//            )
//            Spacer(modifier = Modifier.height(8.dp))
//            Box(
//                modifier = Modifier.size(80.dp),
//                contentAlignment = Alignment.Center
//            ) {
//                CircularProgressIndicator(
//                    progress = animatedProgress.value,
//                    color = color,
//                    strokeWidth = 8.dp,
//                    modifier = Modifier.size(80.dp)
//                )
//                Text(
//                    text = "${percentage.toInt()}%",
//                    fontSize = 16.sp,
//                    fontWeight = FontWeight.Bold,
//                    color = Color(0xFF1E293B)
//                )
//            }
//        }
//    }
//}
//
//@Composable
//fun CircularProgressIndicator(
//    progress: Float,
//    color: Color,
//    strokeWidth: androidx.compose.ui.unit.Dp,
//    modifier: Modifier = Modifier
//) {
//    androidx.compose.foundation.Canvas(modifier = modifier) {
//        drawCircle(
//            color = color.copy(alpha = 0.2f),
//            radius = size.minDimension / 2 - strokeWidth.toPx() / 2,
//            style = androidx.compose.ui.graphics.drawscope.Stroke(strokeWidth.toPx())
//        )
//        drawArc(
//            color = color,
//            startAngle = -90f,
//            sweepAngle = 360f * progress,
//            useCenter = false,
//            style = androidx.compose.ui.graphics.drawscope.Stroke(strokeWidth.toPx(), cap = androidx.compose.ui.graphics.StrokeCap.Round)
//        )
//    }
//}
//
//@OptIn(ExperimentalFoundationApi::class)
//@Composable
//fun EnhancedModulesCard(navController: NavController, items: List<ModuleMainCard>) {
//    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
//        items.forEach { module ->
//            Card(
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .clip(RoundedCornerShape(16.dp)),
//                colors = CardDefaults.cardColors(containerColor = Color.White),
//                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
//            ) {
//                Column(modifier = Modifier.padding(16.dp)) {
//                    Row(
//                        modifier = Modifier.fillMaxWidth(),
//                        verticalAlignment = Alignment.CenterVertically
//                    ) {
//                        Icon(
//                            imageVector = module.icon,
//                            contentDescription = null,
//                            tint = Color(0xFF3B82F6),
//                            modifier = Modifier.size(20.dp)
//                        )
//                        Spacer(modifier = Modifier.width(8.dp))
//                        Text(
//                            text = module.title,
//                            fontSize = 16.sp,
//                            fontWeight = FontWeight.Bold,
//                            color = Color(0xFF1E293B)
//                        )
//                    }
//
//                    Spacer(modifier = Modifier.height(12.dp))
//
//                    LazyVerticalGrid(modifier = Modifier
//                        .fillMaxWidth()
//                        .heightIn(max = 400.dp),
//                        columns = GridCells.Fixed(4),
//                        verticalArrangement = Arrangement.spacedBy(12.dp),
//                        horizontalArrangement = Arrangement.spacedBy(8.dp)
//                    ) {
//                        items(module.submodule.size) { index ->
//                            val subModule = module.submodule[index]
//                            ModuleGridItem(subModule, navController)
//                        }
//                    }
//                }
//            }
//        }
//    }
//}
//
//@Composable
//fun ModuleGridItem(module: ModulesOfCard, navController: NavController) {
//    Column(
//        modifier = Modifier
//            .fillMaxWidth()
//            .clickable { navController.navigate(module.Route) },
//        horizontalAlignment = Alignment.CenterHorizontally
//    ) {
//        Box(
//            modifier = Modifier
//                .size(60.dp)
//                .clip(RoundedCornerShape(12.dp))
//                .background(Color(0xFF3B82F6).copy(alpha = 0.1f))
//                .padding(12.dp),
//            contentAlignment = Alignment.Center
//        ) {
//            Image(
//                painter = painterResource(id = module.Icon),
//                contentDescription = module.Name,
//                colorFilter = ColorFilter.tint(Color(0xFF3B82F6)),
//                modifier = Modifier.size(24.dp)
//            )
//        }
//        Spacer(modifier = Modifier.height(8.dp))
//        Text(
//            text = module.Name,
//            fontSize = 10.sp,
//            fontWeight = FontWeight.Medium,
//            color = Color(0xFF64748B),
//            textAlign = TextAlign.Center,
//            maxLines = 2,
//            overflow = TextOverflow.Ellipsis
//        )
//    }
//}
//
//// Data Classes
//data class ModuleMainCard(
//    val title: String,
//    val icon: androidx.compose.ui.graphics.vector.ImageVector,
//    val submodule: List<ModulesOfCard>
//)
//
//data class ModulesOfCard(
//    val Id: Int,
//    val Name: String,
//    val Icon: Int,
//    val Route: String
//)
//
//data class Announcement(
//    val title: String,
//    val description: String,
//    val icon: Int,
//    val color: Color
//)
//
//data class StatItem(
//    val value: String,
//    val label: String,
//    val icon: androidx.compose.ui.graphics.vector.ImageVector,
//    val color: Color
//)
//
//@Preview(showBackground = true)
//@Composable
//fun PreviewEnhancedDashboard1() {
//    DashBoardScreen1(navController = rememberNavController())
//}