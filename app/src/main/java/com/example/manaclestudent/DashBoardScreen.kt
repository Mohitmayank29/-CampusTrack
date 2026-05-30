//package com.example.manaclestudent
//
//import androidx.compose.animation.animateColor
//import androidx.compose.animation.core.Animatable
//import androidx.compose.animation.core.LinearEasing
//import androidx.compose.animation.core.RepeatMode
//import androidx.compose.animation.core.infiniteRepeatable
//import androidx.compose.animation.core.rememberInfiniteTransition
//import androidx.compose.animation.core.tween
//import androidx.compose.foundation.BorderStroke
//import androidx.compose.foundation.background
//import androidx.compose.foundation.layout.Box
//import androidx.compose.foundation.layout.fillMaxSize
//import androidx.compose.foundation.layout.padding
//import androidx.compose.material3.Scaffold
//import androidx.compose.foundation.ExperimentalFoundationApi
//import androidx.compose.foundation.Image
//import androidx.compose.foundation.border
//import androidx.compose.foundation.clickable
//import androidx.compose.foundation.layout.Arrangement
//import androidx.compose.foundation.layout.Column
//import androidx.compose.foundation.layout.Row
//import androidx.compose.foundation.layout.Spacer
//import androidx.compose.foundation.layout.fillMaxWidth
//import androidx.compose.foundation.layout.height
//import androidx.compose.foundation.layout.heightIn
//import androidx.compose.foundation.layout.size
//import androidx.compose.foundation.layout.width
//import androidx.compose.foundation.layout.wrapContentHeight
//import androidx.compose.foundation.layout.wrapContentSize
//import androidx.compose.foundation.layout.wrapContentWidth
//import androidx.compose.foundation.lazy.LazyColumn
//import androidx.compose.foundation.lazy.LazyRow
//import androidx.compose.foundation.lazy.items
//import androidx.compose.foundation.lazy.grid.GridCells
//import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
//import androidx.compose.foundation.pager.rememberPagerState
//import androidx.compose.foundation.shape.CircleShape
//import androidx.compose.foundation.shape.RoundedCornerShape
//import androidx.compose.material3.Card
//import androidx.compose.material3.CardDefaults
//import androidx.compose.material3.Divider
//import androidx.compose.material3.Text
//import androidx.compose.runtime.Composable
//import androidx.compose.runtime.LaunchedEffect
//import androidx.compose.runtime.getValue
//import androidx.compose.runtime.remember
//import androidx.compose.runtime.rememberCoroutineScope
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.draw.alpha
//import androidx.compose.ui.draw.clip
//import androidx.compose.ui.draw.shadow
//import androidx.compose.ui.graphics.Brush
//import androidx.compose.ui.graphics.Color
//import androidx.compose.ui.graphics.ColorFilter
//import androidx.compose.ui.layout.ContentScale
//import androidx.compose.ui.res.painterResource
//import androidx.compose.ui.text.font.FontWeight
//import androidx.compose.ui.tooling.preview.Preview
//import androidx.compose.ui.unit.dp
//import androidx.compose.ui.unit.sp
//import androidx.navigation.NavController
//import androidx.navigation.compose.rememberNavController
//import androidx.compose.foundation.Canvas
//import androidx.compose.foundation.layout.PaddingValues
//import androidx.compose.ui.geometry.Offset
//import androidx.compose.ui.graphics.drawscope.Stroke
//import androidx.compose.ui.graphics.StrokeCap
//import com.example.manaclestudent.Common.CommonTopBar
//
//@Composable
//fun DashBoardScreen(navController: NavController) {
//    Scaffold(
//        topBar = {
//            CommonTopBar(
//                title = "Mohit Kumar",
//            )
//        },
//        containerColor = Color.Transparent
//    ) { paddingValues ->
//        Box(
//            modifier = Modifier
//                .fillMaxSize()
//                .background(Color.White)
//                .padding(paddingValues)
//        ) {
//            HomeScreen(navController = navController, modifier = Modifier.fillMaxSize())
//        }
//    }
//}
//
//@Composable
//fun HomeScreen(navController: NavController, modifier: Modifier = Modifier) {
//    val mastermodule = listOf(
//        Modulemaincard(title = "MY WorkSpace",
//            submodule =  listOf(
//                ModulesofCard(1,"BirthDay",R.drawable.msell, ""),
//                ModulesofCard(1,"Calender",R.drawable.msell,""),
//                ModulesofCard(1,"Circular",R.drawable.msell,""),
//                ModulesofCard(1,"Communicate",R.drawable.msell,""),
//                ModulesofCard(1,"Gallery",R.drawable.msell,""),
//                ModulesofCard(1,"Leave",R.drawable.msell, ""),
//                ModulesofCard(1,"School News",R.drawable.msell,"")
//            )),
//        Modulemaincard(title = "Communication",
//            submodule = listOf(
//                ModulesofCard(1,"Attendance",R.drawable.msell,"routes.Attendance.route"),
//                ModulesofCard(1,"HomeWork",R.drawable.msell,""),
//                ModulesofCard(1,"Remarks",R.drawable.msell,"")
//            )),
//        Modulemaincard(title = "Approval & Alert",
//            submodule = listOf(
//                ModulesofCard(1,"Student leave",R.drawable.msell, "")
//            )),
//        Modulemaincard(title = "Finance",
//            submodule = listOf(
//                ModulesofCard(1,"Fee Collection",R.drawable.msell,""),
//                ModulesofCard(1,"Fee Structure",R.drawable.msell,""),
//                ModulesofCard(1,"Fee Details",R.drawable.msell,"")
//            )),
//        Modulemaincard(title = "Others",
//            submodule = listOf(
//                ModulesofCard(1,"Achievements",R.drawable.msell,""),
//                ModulesofCard(1,"Downloads",R.drawable.msell,""),
//                ModulesofCard(1,"StudentDetails",R.drawable.msell,"")
//            ))
//    )
//
//    val images = listOf(
//        R.drawable.msell,
//        R.drawable.msell,
//        R.drawable.msell,
//        R.drawable.msell
//    )
//    val pagerState = rememberPagerState(pageCount = { images.size })
//    val scope = rememberCoroutineScope()
//
//    LazyColumn(
//        modifier = Modifier
//            .fillMaxSize()
//            .padding(10.dp),
//        horizontalAlignment = Alignment.CenterHorizontally
//    ) {
//        item {
//            Column(
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .wrapContentHeight(),
//                horizontalAlignment = Alignment.CenterHorizontally
//            ) {
//                Spacer(Modifier.height(10.dp))
//                StudentProfileCard()
//                Spacer(Modifier.height(10.dp))
//
//                // Causal Line Chart
////                AttendanceTrendChart()
//                Spacer(Modifier.height(10.dp))
//
//                ImportantNotificationsLazyRow()
//                Spacer(Modifier.height(10.dp))
//            }
//        }
//        item {
//            ModulesCard(navController, item = mastermodule)
//        }
//    }
//}
//@Composable
//fun StudentProfileCard() {
//    val transition = rememberInfiniteTransition(label = "profilePulse")
//    val pulse by transition.animateColor(
//        initialValue = Color(0xFF1E40AF),
//        targetValue = Color(0xFF3B82F6),
//        animationSpec = infiniteRepeatable(
//            animation = tween(2000, easing = LinearEasing),
//            repeatMode = RepeatMode.Reverse
//        ),
//        label = "pulse"
//    )
//
//    // Student data
//    val studentName = "Mohit Kumar"
//    val className = "Class 10-B"
//    val rollNo = "Roll No: 23"
//    val schoolName = "Modern Public School"
//    val attendancePercent = 92f
//    val studentRank = 5
//    val section = "B"
//    val session = "2024-25"
//
//    Card(
//        modifier = Modifier
//            .fillMaxWidth()
//            .height(220.dp)
//            .clip(RoundedCornerShape(16.dp))
//            .shadow(
//                elevation = 12.dp,
//                shape = RoundedCornerShape(16.dp),
//                clip = true
//            ),
//        colors = CardDefaults.cardColors(containerColor = Color.Transparent)
//    ) {
//        Box(
//            modifier = Modifier
//                .fillMaxSize()
//                .background(
//                    brush = Brush.verticalGradient(
//                        colors = listOf(
//                            pulse.copy(alpha = 0.9f),
//                            Color(0xFF60A5FA),
//                            Color(0xFF93C5FD)
//                        )
//                    )
//                )
//        ) {
//            // Background pattern
//            Canvas(
//                modifier = Modifier
//                    .fillMaxSize()
//                    .alpha(0.1f)
//            ) {
//                drawCircle(
//                    color = Color.White,
//                    radius = 80f,
//                    center = Offset(size.width * 0.8f, size.height * 0.2f)
//                )
//                drawCircle(
//                    color = Color.White,
//                    radius = 60f,
//                    center = Offset(size.width * 0.2f, size.height * 0.8f)
//                )
//            }
//
//            Column(
//                modifier = Modifier
//                    .fillMaxSize()
//                    .padding(16.dp)
//            ) {
//                // Header Row - Profile and Basic Info
//                Row(
//                    modifier = Modifier.fillMaxWidth(),
//                    verticalAlignment = Alignment.Top
//                ) {
//                    // Profile Image with decorative border
//                    Box(
//                        modifier = Modifier
//                            .size(80.dp)
//                            .shadow(
//                                elevation = 8.dp,
//                                shape = CircleShape,
//                                clip = false
//                            ),
//                        contentAlignment = Alignment.Center
//                    ) {
//                        // Outer glow
//                        Canvas(modifier = Modifier.matchParentSize()) {
//                            drawCircle(
//                                brush = Brush.radialGradient(
//                                    colors = listOf(
//                                        Color.White.copy(alpha = 0.3f),
//                                        Color.Transparent
//                                    ),
//                                    radius = size.minDimension
//                                ),
//                                radius = size.minDimension / 2
//                            )
//                        }
//
//                        // Profile image
//                        Image(
//                            painter = painterResource(id = R.drawable.msell),
//                            contentDescription = "Student Profile",
//                            modifier = Modifier
//                                .size(70.dp)
//                                .clip(CircleShape)
//                                .border(
//                                    width = 2.dp,
//                                    color = Color.White.copy(alpha = 0.9f),
//                                    shape = CircleShape
//                                ),
//                            contentScale = ContentScale.Crop
//                        )
//                    }
//
//                    Spacer(modifier = Modifier.width(16.dp))
//
//                    // Student Information
//                    Column(
//                        modifier = Modifier.weight(1f),
//                        verticalArrangement = Arrangement.Center
//                    ) {
//                        Text(
//                            text = studentName,
//                            color = Color.White,
//                            fontSize = 20.sp,
//                            fontWeight = FontWeight.Bold,
//                            modifier = Modifier.padding(bottom = 2.dp)
//                        )
//
//                        Text(
//                            text = className,
//                            color = Color.White.copy(alpha = 0.95f),
//                            fontSize = 14.sp,
//                            fontWeight = FontWeight.SemiBold
//                        )
//
//                        Text(
//                            text = rollNo,
//                            color = Color.White.copy(alpha = 0.9f),
//                            fontSize = 12.sp
//                        )
//
//                        Text(
//                            text = schoolName,
//                            color = Color.White.copy(alpha = 0.85f),
//                            fontSize = 12.sp,
//                            modifier = Modifier.padding(top = 2.dp)
//                        )
//
//                        Spacer(modifier = Modifier.height(8.dp))
//
//                        // Status indicator
//                        Row(
//                            verticalAlignment = Alignment.CenterVertically
//                        ) {
//                            Box(
//                                modifier = Modifier
//                                    .size(8.dp)
//                                    .clip(CircleShape)
//                                    .background(Color(0xFF10B981))
//                            )
//                            Spacer(modifier = Modifier.width(6.dp))
//                            Text(
//                                text = "Active Student",
//                                color = Color.White.copy(alpha = 0.95f),
//                                fontSize = 12.sp,
//                                fontWeight = FontWeight.Medium
//                            )
//                        }
//                    }
//
//                    // Attendance Progress Circle
//                    AnimatedAttendanceCircle(attendancePercent = attendancePercent)
//                }
//
//                Spacer(modifier = Modifier.height(16.dp))
//
//                // Bottom Info Chips
//                Row(
//                    modifier = Modifier.fillMaxWidth(),
//                    horizontalArrangement = Arrangement.SpaceEvenly
//                ) {
//                    InfoChip(
//                        text = "Rank #$studentRank",
//                        iconRes = R.drawable.msell,
//                        backgroundColor = Color(0xFFFFFBEB),
//                        textColor = Color(0xFFD97706)
//                    )
//
//                    InfoChip(
//                        text = "Section $section",
//                        iconRes = R.drawable.msell,
//                        backgroundColor = Color(0xFFF0FDF4),
//                        textColor = Color(0xFF16A34A)
//                    )
//
//                    InfoChip(
//                        text = session,
//                        iconRes = R.drawable.msell,
//                        backgroundColor = Color(0xFFEFF6FF),
//                        textColor = Color(0xFF2563EB)
//                    )
//                }
//
//                // Quick Stats Row
//                Row(
//                    modifier = Modifier
//                        .fillMaxWidth()
//                        .padding(top = 12.dp),
//                    horizontalArrangement = Arrangement.SpaceBetween
//                ) {
//                    QuickStatItem(
//                        value = "98%",
//                        label = "Performance",
//                        iconRes = R.drawable.msell
//                    )
//
//                    Divider(
//                        modifier = Modifier
//                            .height(20.dp)
//                            .width(1.dp)
//                            .background(Color.White.copy(alpha = 0.3f))
//                    )
//
//                    QuickStatItem(
//                        value = "15",
//                        label = "Present",
//                        iconRes = R.drawable.msell
//                    )
//
//                    Divider(
//                        modifier = Modifier
//                            .height(20.dp)
//                            .width(1.dp)
//                            .background(Color.White.copy(alpha = 0.3f))
//                    )
//
//                    QuickStatItem(
//                        value = "2",
//                        label = "Absent",
//                        iconRes = R.drawable.msell
//                    )
//                }
//            }
//        }
//    }
//}
//
//@Composable
//fun AnimatedAttendanceCircle(attendancePercent: Float) {
//    val animatedProgress = remember { Animatable(0f) }
//
//    LaunchedEffect(attendancePercent) {
//        animatedProgress.animateTo(
//            targetValue = attendancePercent / 100f,
//            animationSpec = tween(durationMillis = 1500, easing = LinearEasing)
//        )
//    }
//
//    Box(
//        modifier = Modifier.size(70.dp),
//        contentAlignment = Alignment.Center
//    ) {
//        Canvas(modifier = Modifier.size(70.dp)) {
//            // Background circle
//            drawCircle(
//                color = Color.White.copy(alpha = 0.3f),
//                radius = size.minDimension / 2 - 5f
//            )
//
//            // Progress track
//            drawArc(
//                color = Color.White.copy(alpha = 0.2f),
//                startAngle = -90f,
//                sweepAngle = 360f,
//                useCenter = false,
//                style = Stroke(width = 4f, cap = StrokeCap.Round)
//            )
//
//            // Progress indicator
//            drawArc(
//                color = Color.White,
//                startAngle = -90f,
//                sweepAngle = 360f * animatedProgress.value,
//                useCenter = false,
//                style = Stroke(width = 4f, cap = StrokeCap.Round)
//            )
//        }
//
//        Column(
//            horizontalAlignment = Alignment.CenterHorizontally
//        ) {
//            Text(
//                text = "${(attendancePercent).toInt()}%",
//                color = Color.White,
//                fontSize = 14.sp,
//                fontWeight = FontWeight.Bold
//            )
//            Text(
//                text = "Attendance",
//                color = Color.White.copy(alpha = 0.9f),
//                fontSize = 10.sp
//            )
//        }
//    }
//}
//
//@Composable
//fun InfoChip(
//    text: String,
//    iconRes: Int,
//    backgroundColor: Color,
//    textColor: Color
//) {
//    Box(
//        modifier = Modifier
//            .clip(RoundedCornerShape(20.dp))
//            .background(backgroundColor)
//            .border(
//                width = 1.dp,
//                color = textColor.copy(alpha = 0.3f),
//                shape = RoundedCornerShape(20.dp)
//            )
//            .padding(horizontal = 12.dp, vertical = 6.dp)
//    ) {
//        Row(
//            verticalAlignment = Alignment.CenterVertically,
//            horizontalArrangement = Arrangement.spacedBy(4.dp)
//        ) {
//            Image(
//                painter = painterResource(id = iconRes),
//                contentDescription = null,
//                modifier = Modifier.size(12.dp),
//                colorFilter = ColorFilter.tint(textColor)
//            )
//            Text(
//                text = text,
//                color = textColor,
//                fontSize = 11.sp,
//                fontWeight = FontWeight.Medium
//            )
//        }
//    }
//}
//
//@Composable
//fun QuickStatItem(
//    value: String,
//    label: String,
//    iconRes: Int
//) {
//    Column(
//        horizontalAlignment = Alignment.CenterHorizontally
//    ) {
//        Row(
//            verticalAlignment = Alignment.CenterVertically,
//            horizontalArrangement = Arrangement.spacedBy(4.dp)
//        ) {
//            Image(
//                painter = painterResource(id = iconRes),
//                contentDescription = null,
//                modifier = Modifier.size(12.dp),
//                colorFilter = ColorFilter.tint(Color.White)
//            )
//            Text(
//                text = value,
//                color = Color.White,
//                fontSize = 12.sp,
//                fontWeight = FontWeight.Bold
//            )
//        }
//        Text(
//            text = label,
//            color = Color.White.copy(alpha = 0.8f),
//            fontSize = 10.sp
//        )
//    }
//}
//
//// Enhanced version with more compact design
//@Composable
//fun CompactStudentProfileCard() {
//    val studentName = "Mohit Kumar"
//    val className = "10-B | Roll: 23"
//    val attendancePercent = 92f
//
//    Card(
//        modifier = Modifier
//            .fillMaxWidth()
//            .height(160.dp)
//            .clip(RoundedCornerShape(16.dp))
//            .shadow(8.dp, RoundedCornerShape(16.dp)),
//        colors = CardDefaults.cardColors(
//            containerColor = Color(0xFF1E40AF)
//        )
//    ) {
//        Box(
//            modifier = Modifier
//                .fillMaxSize()
//                .background(
//                    brush = Brush.linearGradient(
//                        colors = listOf(
//                            Color(0xFF1E40AF),
//                            Color(0xFF3B82F6),
//                            Color(0xFF60A5FA)
//                        )
//                    )
//                )
//                .padding(16.dp)
//        ) {
//            Row(
//                modifier = Modifier.fillMaxSize(),
//                verticalAlignment = Alignment.CenterVertically
//            ) {
//                // Profile Image
//                Image(
//                    painter = painterResource(id = R.drawable.msell),
//                    contentDescription = "Student",
//                    modifier = Modifier
//                        .size(70.dp)
//                        .clip(CircleShape)
//                        .border(2.dp, Color.White, CircleShape),
//                    contentScale = ContentScale.Crop
//                )
//
//                Spacer(modifier = Modifier.width(16.dp))
//
//                // Student Info
//                Column(
//                    modifier = Modifier.weight(1f)
//                ) {
//                    Text(
//                        text = studentName,
//                        color = Color.White,
//                        fontSize = 18.sp,
//                        fontWeight = FontWeight.Bold
//                    )
//                    Text(
//                        text = className,
//                        color = Color.White.copy(alpha = 0.9f),
//                        fontSize = 12.sp,
//                        modifier = Modifier.padding(top = 2.dp)
//                    )
//                    Text(
//                        text = "Modern Public School",
//                        color = Color.White.copy(alpha = 0.8f),
//                        fontSize = 11.sp
//                    )
//
//                    Spacer(modifier = Modifier.height(8.dp))
//
//                    Row(
//                        horizontalArrangement = Arrangement.spacedBy(12.dp)
//                    ) {
//                        MiniStat("Rank #5", R.drawable.msell)
//                        MiniStat("98%", R.drawable.msell)
//                        MiniStat("Sec B", R.drawable.msell)
//                    }
//                }
//
//                // Attendance
//                Column(
//                    horizontalAlignment = Alignment.CenterHorizontally
//                ) {
//                    Box(
//                        modifier = Modifier
//                            .size(50.dp)
//                            .background(Color.White.copy(alpha = 0.2f), CircleShape),
//                        contentAlignment = Alignment.Center
//                    ) {
//                        Text(
//                            text = "${attendancePercent.toInt()}%",
//                            color = Color.White,
//                            fontSize = 14.sp,
//                            fontWeight = FontWeight.Bold
//                        )
//                    }
//                    Text(
//                        text = "Attendance",
//                        color = Color.White.copy(alpha = 0.8f),
//                        fontSize = 10.sp,
//                        modifier = Modifier.padding(top = 4.dp)
//                    )
//                }
//            }
//        }
//    }
//}
//
//@Composable
//fun MiniStat(text: String, iconRes: Int) {
//    Row(
//        verticalAlignment = Alignment.CenterVertically,
//        horizontalArrangement = Arrangement.spacedBy(2.dp)
//    ) {
//        Image(
//            painter = painterResource(id = iconRes),
//            contentDescription = null,
//            modifier = Modifier.size(10.dp),
//            colorFilter = ColorFilter.tint(Color.White)
//        )
//        Text(
//            text = text,
//            color = Color.White,
//            fontSize = 10.sp,
//            fontWeight = FontWeight.Medium
//        )
//    }
//}
//
//@Preview(showBackground = true)
//@Composable
//fun StudentProfileCardPreview() {
//    Column(
//        modifier = Modifier
//            .fillMaxSize()
//            .background(Color.White)
//            .padding(16.dp)
//    ) {
//        StudentProfileCard()
//        Spacer(modifier = Modifier.height(16.dp))
//        CompactStudentProfileCard()
//    }
//}
//
////@Composable
////fun AttendanceTrendChart() {
////    val attendanceData = remember {
////        listOf(
////            AttendanceData("Mon", 85f),
////            AttendanceData("Tue", 92f),
////            AttendanceData("Wed", 78f),
////            AttendanceData("Thu", 95f),
////            AttendanceData("Fri", 88f),
////            AttendanceData("Sat", 82f),
////            AttendanceData("Sun", 90f)
////        )
////    }
////
////    Card(
////        modifier = Modifier
////            .fillMaxWidth()
////            .height(200.dp)
////            .padding(horizontal = 4.dp),
////        colors = CardDefaults.cardColors(containerColor = Color.White),
////        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
////    ) {
////        Column(
////            modifier = Modifier
////                .fillMaxSize()
////                .padding(16.dp)
////        ) {
////            Row(
////                modifier = Modifier.fillMaxWidth(),
////                horizontalArrangement = Arrangement.SpaceBetween,
////                verticalAlignment = Alignment.CenterVertically
////            ) {
////                Text(
////                    text = "Weekly Attendance Trend",
////                    fontSize = 16.sp,
////                    fontWeight = FontWeight.Bold,
////                    color = Color(0xFF1E3A8A)
////                )
////                Text(
////                    text = "92% Avg",
////                    fontSize = 14.sp,
////                    fontWeight = FontWeight.SemiBold,
////                    color = Color(0xFF10B981)
////                )
////            }
////
////            Spacer(modifier = Modifier.height(16.dp))
////
////            // Line Chart
////            CausalLineChart(
////                data = attendanceData,
////                modifier = Modifier
////                    .fillMaxWidth()
////                    .height(120.dp)
////            )
////        }
////    }
////}
////
////@Composable
////fun CausalLineChart(
////    data: List<AttendanceData>,
////    modifier: Modifier = Modifier
////) {
////    val maxValue = data.maxOfOrNull { it.attendance } ?: 100f
////    val minValue = data.minOfOrNull { it.attendance } ?: 0f
////    val valueRange = maxValue - minValue
////
////    Canvas(modifier = modifier) {
////        val chartWidth = size.width
////        val chartHeight = size.height
////        val pointSpacing = chartWidth / (data.size - 1)
////
////        // Draw grid lines and labels
////        val gridSteps = 4
////        repeat(gridSteps + 1) { i ->
////            val y = chartHeight - (chartHeight / gridSteps) * i
////            val value = minValue + (valueRange / gridSteps) * i
////
////            // Grid line
////            drawLine(
////                color = Color.LightGray.copy(alpha = 0.3f),
////                start = androidx.compose.ui.geometry.Offset(0f, y),
////                end = androidx.compose.ui.geometry.Offset(chartWidth, y),
////                strokeWidth = 1f
////            )
////
////            // Y-axis labels
////            drawContext.canvas.nativeCanvas.drawText(
////                "${value.toInt()}%",
////                0f,
////                y - 8f,
////                android.graphics.Paint().apply {
////                    color = android.graphics.Color.GRAY
////                    textSize = 10f
////                    textAlign = android.graphics.Paint.Align.LEFT
////                }
////            )
////        }
////
////        // Draw causal line path
////        val path = androidx.compose.ui.graphics.Path()
////        data.forEachIndexed { index, dataPoint ->
////            val x = pointSpacing * index
////            val y = chartHeight - ((dataPoint.attendance - minValue) / valueRange) * chartHeight
////
////            if (index == 0) {
////                path.moveTo(x, y)
////            } else {
////                path.lineTo(x, y)
////            }
////        }
////
////        // Draw the line
////        drawPath(
////            path = path,
////            color = Color(0xFF3B82F6),
////            style = Stroke(
////                width = 3f,
////                cap = StrokeCap.Round
////            )
////        )
////
////        // Draw data points
////        data.forEachIndexed { index, dataPoint ->
////            val x = pointSpacing * index
////            val y = chartHeight - ((dataPoint.attendance - minValue) / valueRange) * chartHeight
////
////            // Draw point
////            drawCircle(
////                color = Color(0xFF1E40AF),
////                radius = 4f,
////                center = androidx.compose.ui.geometry.Offset(x, y)
////            )
////
////            // Draw day labels
////            drawContext.canvas.nativeCanvas.drawText(
////                dataPoint.day,
////                x - 10f,
////                chartHeight + 15f,
////                android.graphics.Paint().apply {
////                    color = android.graphics.Color.GRAY
////                    textSize = 10f
////                    textAlign = android.graphics.Paint.Align.CENTER
////                }
////            )
////        }
////    }
////}
//
//@Composable
//fun ImportantNotificationsLazyRow() {
//    val notifications = remember {
//        listOf(
//            NotificationCard(
//                title = "Exam Schedule",
//                message = "Mid-term exams start from 15th Nov",
//                icon = R.drawable.msell,
//                type = NotificationType.URGENT
//            ),
//            NotificationCard(
//                title = "Fee Submission",
//                message = "Last date for fee payment: 10th Nov",
//                icon = R.drawable.msell,
//                type = NotificationType.IMPORTANT
//            ),
//            NotificationCard(
//                title = "Sports Day",
//                message = "Annual sports day on 20th Nov",
//                icon = R.drawable.msell,
//                type = NotificationType.INFO
//            ),
//            NotificationCard(
//                title = "PTM Notice",
//                message = "Parent-teacher meeting on 12th Nov",
//                icon = R.drawable.msell,
//                type = NotificationType.REMINDER
//            )
//        )
//    }
//
//    Column(modifier = Modifier.fillMaxWidth()) {
//        Row(
//            modifier = Modifier
//                .fillMaxWidth()
//                .padding(horizontal = 8.dp, vertical = 4.dp),
//            horizontalArrangement = Arrangement.SpaceBetween,
//            verticalAlignment = Alignment.CenterVertically
//        ) {
//            Text(
//                text = "Important Notifications",
//                fontSize = 16.sp,
//                fontWeight = FontWeight.Bold,
//                color = Color(0xFF1E3A8A)
//            )
//            Text(
//                text = "View All",
//                fontSize = 12.sp,
//                color = Color(0xFF3B82F6),
//                modifier = Modifier.clickable { /* Handle view all */ }
//            )
//        }
//
//        LazyRow(
//            modifier = Modifier
//                .fillMaxWidth()
//                .height(140.dp),
//            horizontalArrangement = Arrangement.spacedBy(12.dp),
//            contentPadding = PaddingValues(horizontal = 8.dp)
//        ) {
//            items(notifications) { notification ->
//                NotificationCardItem(notification)
//            }
//        }
//    }
//}
//
//@Composable
//fun NotificationCardItem(notification: NotificationCard) {
//    val cardColor = when (notification.type) {
//        NotificationType.URGENT -> Color(0xFFFEF2F2)
//        NotificationType.IMPORTANT -> Color(0xFFF0F9FF)
//        NotificationType.INFO -> Color(0xFFF0FDF4)
//        NotificationType.REMINDER -> Color(0xFFFFFBEB)
//    }
//
//    val borderColor = when (notification.type) {
//        NotificationType.URGENT -> Color(0xFFFECACA)
//        NotificationType.IMPORTANT -> Color(0xFFBAE6FD)
//        NotificationType.INFO -> Color(0xFFBBF7D0)
//        NotificationType.REMINDER -> Color(0xFFFDE68A)
//    }
//
//    Card(
//        modifier = Modifier
//            .width(280.dp)
//            .height(120.dp),
//        colors = CardDefaults.cardColors(containerColor = cardColor),
//        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
//        border = BorderStroke(1.dp, borderColor)
//    ) {
//        Row(
//            modifier = Modifier
//                .fillMaxSize()
//                .padding(12.dp),
//            verticalAlignment = Alignment.CenterVertically
//        ) {
//            Box(
//                modifier = Modifier
//                    .size(50.dp)
//                    .background(borderColor.copy(alpha = 0.3f), CircleShape)
//                    .padding(8.dp),
//                contentAlignment = Alignment.Center
//            ) {
//                Image(
//                    painter = painterResource(id = notification.icon),
//                    contentDescription = null,
//                    modifier = Modifier.size(24.dp),
//                    colorFilter = ColorFilter.tint(getIconColor(notification.type))
//                )
//            }
//
//            Spacer(modifier = Modifier.width(12.dp))
//
//            Column(
//                modifier = Modifier.weight(1f)
//            ) {
//                Text(
//                    text = notification.title,
//                    fontSize = 14.sp,
//                    fontWeight = FontWeight.Bold,
//                    color = Color(0xFF1E3A8A)
//                )
//                Spacer(modifier = Modifier.height(4.dp))
//                Text(
//                    text = notification.message,
//                    fontSize = 12.sp,
//                    color = Color(0xFF6B7280),
//                    maxLines = 2
//                )
//                Spacer(modifier = Modifier.height(8.dp))
//                Text(
//                    text = "2 hours ago",
//                    fontSize = 10.sp,
//                    color = Color(0xFF9CA3AF)
//                )
//            }
//        }
//    }
//}
//
//// Data classes and enums
//data class AttendanceData(val day: String, val attendance: Float)
//
//data class NotificationCard(
//    val title: String,
//    val message: String,
//    val icon: Int,
//    val type: NotificationType
//)
//
//enum class NotificationType {
//    URGENT, IMPORTANT, INFO, REMINDER
//}
//
//@Composable
//fun getIconColor(type: NotificationType): Color {
//    return when (type) {
//        NotificationType.URGENT -> Color(0xFFDC2626)
//        NotificationType.IMPORTANT -> Color(0xFF2563EB)
//        NotificationType.INFO -> Color(0xFF16A34A)
//        NotificationType.REMINDER -> Color(0xFFD97706)
//    }
//}
//
//// Keep your existing composables (StudentProfileCard, ModulesCard, etc.) as they are
//// ... [Your existing StudentProfileCard, ModulesCard, and other composables remain the same]
//
//@Preview(showBackground = true)
//@Composable
//private fun PreviewHomeScreen() {
//    HomeScreen(navController = rememberNavController())
//}
//data class Modulemaincard(
//    val title: String,
//    val submodule: List<ModulesofCard>
//)
//
//data class ModulesofCard(
//    val Id: Int,
//    val Name: String,
//    val Icon: Int,
//    val Route: String
//
//)
//@OptIn(ExperimentalFoundationApi::class)
//@Composable
//fun ModulesCard(navController: NavController,
//                item: List<Modulemaincard>
//) {
//
//    Column {
//        Spacer(Modifier.height(10.dp))
//        item.forEach { modules ->
//            Card(
//                Modifier
//                    .fillMaxWidth()
////            .padding(10.dp)
//
//                    .clip(RoundedCornerShape(10.dp))
//                    .wrapContentHeight(),
//                colors = CardDefaults.cardColors(
//                    containerColor = Color(0xFFE8F1FB)
//                ),
//            ) {
//                Column(
//                    Modifier
//                        .fillMaxSize()
//                        .padding(8.dp)
//                ) {
////            Spacer(Modifier.height(10.dp))
//                    Row(
//                        Modifier
//                            .padding(8.dp)
//                            .fillMaxWidth(),
//                        horizontalArrangement = Arrangement.SpaceBetween,
//                    ) {
//                        Text(text = modules.title)
//                    }
//
//                    LazyVerticalGrid(
//                        modifier = Modifier
//                            .fillMaxWidth()
//                            .heightIn(max = 400.dp), // apne use ke hisaab se adjust
//                        columns = GridCells.Fixed(4),
//                        horizontalArrangement = Arrangement.SpaceEvenly,
//                        verticalArrangement = Arrangement.spacedBy(16.dp),
//                        userScrollEnabled = false
//                    ) {
//                        items(modules.submodule.size) { index ->
//                            val module = modules.submodule[index]
////                    Card(
////                        modifier = Modifier
////                            .padding(4.dp)
////                            .clip(RoundedCornerShape(8.dp))
////                            .clickable { module.route },
////                        colors = CardDefaults.cardColors(
////                            containerColor = Color.LightGray.copy(alpha = 0.42f)
////                        ),
////                        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
////                    ) {
//                            Column(
//                                modifier = Modifier
//                                    .fillMaxSize()
//                                    .padding(4.dp)
//                                    .wrapContentSize(),
//                                verticalArrangement = Arrangement.Center,
//                                horizontalAlignment = Alignment.CenterHorizontally
//                            ) {
//                                Box(
//                                    modifier = Modifier
//                                        .size(40.dp)
//                                        .clip(RoundedCornerShape(12.dp))
//                                        .background(Color.Blue.copy(alpha = 0.67f))
//                                        .clickable { navController.navigate(module.Route) },
//                                    contentAlignment = Alignment.Center
//                                ) {
//                                    Image(
//                                        painter = painterResource(id = module.Icon),
//                                        contentDescription = module.Name,
//                                        colorFilter = ColorFilter.tint(Color.White),
//                                        modifier = Modifier.size(26.dp)
//
//                                    )
//                                }
//
//                                Spacer(modifier = Modifier.height(4.dp))
//
//                                Text(
//                                    text = module.Name,
//                                    modifier = Modifier
//                                        .wrapContentWidth(),
//                                    color = Color.Black,
//                                    fontSize = 10.sp
//                                )
//                            }
//
//
//                        }
//                    }
//                }
//            }
//            Spacer(Modifier.height(10.dp))
//
//        }
//
//    }
//}