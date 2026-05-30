package com.example.manaclestudent

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StaffDashboardScreen(navController: NavController) {
    val masterModule = listOf(
        ModuleMainCard(
            title = "MY WorkSpace",
            icon = Icons.Default.Add,
            submodule = listOf(
                ModulesOfCard(1, "BirthDay", R.drawable.msell, ""),
                ModulesOfCard(1, "Calendar", R.drawable.msell, ""),
                ModulesOfCard(1, "Circular", R.drawable.msell, ""),
                ModulesOfCard(1, "Communicate", R.drawable.msell, ""),
                ModulesOfCard(1, "Gallery", R.drawable.msell, ""),
                ModulesOfCard(1, "Leave", R.drawable.msell, ""),
                ModulesOfCard(1, "School News", R.drawable.msell, ""),
                ModulesOfCard(1, "Timetable", R.drawable.msell, routes.TeachersTimeTable.route)
            )
        ),
        ModuleMainCard(
            title = "Communication",
            icon = Icons.Default.Add,
            submodule = listOf(
                ModulesOfCard(1, "Attendance", R.drawable.msell, "routes.Attendance.route"),
                ModulesOfCard(1, "HomeWork", R.drawable.msell, ""),
                ModulesOfCard(1, "Remarks", R.drawable.msell, "")
            )
        ),
        ModuleMainCard(
            title = "Student Details",
            icon = Icons.Default.Person,
            submodule = listOf(
                ModulesOfCard(1, "Student leave", R.drawable.msell, "")
            )
        ),
        ModuleMainCard(
            title = "Finance",
            icon = Icons.Default.Add,
            submodule = listOf(
                ModulesOfCard(1, "Salary", R.drawable.msell, ""),

            )
        ),
        ModuleMainCard(
            title = "Others",
            icon = Icons.Default.Add,
            submodule = listOf(
                ModulesOfCard(1, "Achievements", R.drawable.msell, ""),
                ModulesOfCard(1, "Downloads", R.drawable.msell, ""),
                ModulesOfCard(1, "PersonalDetails", R.drawable.msell, "")
            )
        )
    )
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .clip(CircleShape)
                                .background(Color.White)
                                .padding(8.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Image(
                                painter = painterResource(id = R.drawable.msell),
                                contentDescription = "School Logo",
                                modifier = Modifier.size(24.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(
                                text = "Modern Public School",
                                color = Color.White,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                lineHeight = 1.sp
                            )
                            Text(
                                text = "Delhi, India",
                                color = Color.White.copy(alpha = 0.8f),
                                fontSize = 12.sp,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                },
                actions = {
                    IconButton(onClick = {}) {
                        Icon(Icons.Default.Notifications, "Notifications", tint = Color.White)
                    }
                    IconButton(onClick = {}) {
                        Icon(Icons.Default.AccountCircle, "Profile", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF1E40AF))
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF8FAFC))
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // User Profile Card
            item {
                UserProfileCard()
            }

//            // Quick Stats
//            item {
//                QuickStatsRow()
//            }

            item {
                EventCarousel()
            }
            item {
                ModulesCard(navController, masterModule)
            }

//            // Quick Actions
//            item {
//                QuickActionsGrid()
//            }

            // School Statistics (Admin ke liye)
//            item {
//                SchoolStatsCard()
//                Spacer(Modifier.height(20.dp))
//            }
//
//            // Recent Activities
//            item {
//                RecentActivitiesCard()
//            }
        }
    }
}
@Composable
fun UserProfileCard() {
    Card(
        modifier = Modifier
            .fillMaxWidth() ,
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    brush = Brush.linearGradient(
                        colors = listOf(Color(0xFF1E40AF), Color(0xFF3730A3))
                    )
                )
                .padding(16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Start,
                modifier = Modifier.fillMaxWidth()
            ) {
                // Profile Icon
                Box(
                    modifier = Modifier
                        .size(70.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(Color.White.copy(alpha = 0.2f))
                        .border(2.dp, Color.White.copy(alpha = 0.3f), RoundedCornerShape(12.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        Icons.Default.Person,
                        contentDescription = "Profile",
                        tint = Color.White,
                        modifier = Modifier.size(36.dp)
                    )
                }

                Spacer(modifier = Modifier.width(16.dp))

                Column(
                    verticalArrangement = Arrangement.Center,
                    modifier = Modifier.weight(1f)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "Dr. Rajesh Kumar",
                            color = Color.White,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold
                        )

                    }

                    Spacer(modifier = Modifier.height(4.dp))
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(6.dp))
                            .background(Color.White.copy(alpha = 0.2f))
                            .padding(horizontal = 10.dp, vertical = 2.dp)
                    ) {
                        Text(
                            text = "TEACHER",
                            color = Color.White,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Text(
                        text = "Mathematics Teacher",
                        color = Color.White.copy(alpha = 0.9f),
                        fontSize = 14.sp
                    )

                    Text(
                        text = "Class 10-A, 8-B | Experience: 8 Years",
                        color = Color.White.copy(alpha = 0.8f),
                        fontSize = 12.sp
                    )
                }
            }
        }
    }
}

@Composable
fun QuickStatsRow() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Students
        StatCard(
            title = "Students",
            value = "85",
            icon = Icons.Default.Add,
            color = Color(0xFF3B82F6)
        )

        // Classes
        StatCard(
            title = "Classes",
            value = "4",
            icon = Icons.Default.Add,
            color = Color(0xFF10B981)
        )

        // Attendance
        StatCard(
            title = "Attendance",
            value = "92%",
            icon = Icons.Default.CheckCircle,
            color = Color(0xFFF59E0B)
        )

//        // Pending
//        StatCard(
//            title = "Pending",
//            value = "12",
//            icon = Icons.Default.Add,
//            color = Color(0xFFEF4444)
//        )
    }
}

@Composable
fun StatCard(title: String, value: String, icon: androidx.compose.ui.graphics.vector.ImageVector, color: Color) {
    Card(
        modifier = Modifier,
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(color.copy(alpha = 0.1f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = color,
                    modifier = Modifier.size(20.dp)
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = value,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1E293B)
            )
            Text(
                text = title,
                fontSize = 12.sp,
                color = Color(0xFF64748B)
            )
        }
    }
}

@Composable
fun ScheduleCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Today's Schedule",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1E293B)
                )
                Text(
                    text = "4 Classes",
                    fontSize = 14.sp,
                    color = Color(0xFF64748B)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Schedule Items
            ScheduleItem("09:00 AM", "Mathematics", "Class 10-A", "Room 101")
            ScheduleItem("11:00 AM", "Mathematics", "Class 8-B", "Room 102")
            ScheduleItem("01:00 PM", "Staff Meeting", "Conference Room", "All Staff")
            ScheduleItem("03:00 PM", "Extra Class", "Class 10-A", "Room 101")
        }
    }
}

@Composable
fun ScheduleItem(time: String, subject: String, @Suppress("SameParameterValue") classInfo: String, location: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = time,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = Color(0xFF1E293B)
            )
            Text(
                text = "$subject • $classInfo",
                fontSize = 12.sp,
                color = Color(0xFF64748B)
            )
            Text(
                text = location,
                fontSize = 11.sp,
                color = Color(0xFF94A3B8)
            )
        }
        Icon(
            Icons.Default.Add,
            contentDescription = "View",
            tint = Color(0xFFCBD5E1)
        )
    }
}

@Composable
fun QuickActionsGrid() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Quick Actions",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1E293B),
                modifier = Modifier.padding(bottom = 16.dp)
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Column 1
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    ActionItem("Attendance", Icons.Default.CheckCircle, Color(0xFF10B981))
                    ActionItem("Assignments", Icons.Default.Add, Color(0xFF3B82F6))
                    ActionItem("Students", Icons.Default.Person, Color(0xFF8B5CF6))
                }

                // Column 2
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    ActionItem("Grades", Icons.Default.Add, Color(0xFFF59E0B))
                    ActionItem("Reports", Icons.Default.Add, Color(0xFFEF4444))
                    ActionItem("Messages", Icons.Default.Email, Color(0xFF06B6D4))
                }
            }
        }
    }
}

@Composable
fun ActionItem(title: String, icon: androidx.compose.ui.graphics.vector.ImageVector, color: Color) {
    Card(
        onClick = { /* Handle action */ },
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = color.copy(alpha = 0.1f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = title,
                tint = color,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = title,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = Color(0xFF1E293B),
                modifier = Modifier.weight(1f)
            )
            Icon(
                Icons.Default.Add,
                contentDescription = "Go",
                tint = Color(0xFF64748B),
                modifier = Modifier.size(16.dp)
            )
        }
    }
}

@Composable
fun SchoolStatsCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "School Overview",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1E293B),
                modifier = Modifier.padding(bottom = 16.dp)
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                MiniStatCard("1,245", "Students", Color(0xFF3B82F6))
                MiniStatCard("45", "Teachers", Color(0xFF10B981))
                MiniStatCard("28", "Staff", Color(0xFFF59E0B))
//                MiniStatCard("32", "Classes", Color(0xFF8B5CF6))
            }
        }
    }
}

@Composable
fun MiniStatCard(value: String, title: String, color: Color) {
    Column(
        modifier = Modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = value,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = color
        )
        Text(
            text = title,
            fontSize = 10.sp,
            color = Color(0xFF64748B),
            textAlign = TextAlign.Center
        )
    }
}

@Composable
fun RecentActivitiesCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Recent Activities",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1E293B),
                modifier = Modifier.padding(bottom = 16.dp)
            )

            ActivityItem("Attendance marked for Class 10-A", "2 hours ago")
            ActivityItem("New assignment created", "4 hours ago")
            ActivityItem("Staff meeting completed", "Yesterday")
            ActivityItem("Student progress report generated", "2 days ago")
        }
    }
}

@Composable
fun ActivityItem(activity: String, time: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.Top
    ) {
        Box(
            modifier = Modifier
                .size(8.dp)
                .clip(CircleShape)
                .background(Color(0xFF3B82F6))
                .align(Alignment.CenterVertically)
        )
        Spacer(modifier = Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = activity,
                fontSize = 14.sp,
                color = Color(0xFF1E293B)
            )
            Text(
                text = time,
                fontSize = 12.sp,
                color = Color(0xFF64748B)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewStaffDashboard() {
    StaffDashboardScreen(navController = rememberNavController())
}