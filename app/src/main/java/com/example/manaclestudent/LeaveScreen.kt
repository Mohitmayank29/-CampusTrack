package com.example.manaclestudent
import com.example.manaclestudent.Common.CommonTopBar
import com.example.manaclestudent.Common.CommonFAB

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

// Data class for leave items
data class LeaveItem(
    val id: Int,
    val leaveType: String,
    val fromDate: String,
    val toDate: String,
    val reason: String,
    val attachment: String?,
    val status: String
)

@Composable
fun LeaveScreen(
    navController: NavController,
) {
    // State for selected filter
    var selectedFilter by remember { mutableStateOf("All") }

    // Sample leave data
    val leaveItems = remember {
        listOf(
            LeaveItem(1, "Sick Leave", "12 Oct 2025", "14 Oct 2025", "Fever and rest advised by doctor", "Medical_Report.pdf", "Pending"),
            LeaveItem(2, "Casual Leave", "05 Oct 2025", "06 Oct 2025", "Family function", null, "Approved"),
            LeaveItem(3, "Annual Leave", "20 Sep 2025", "25 Sep 2025", "Vacation with family", "Travel_Plans.pdf", "Approved"),
            LeaveItem(4, "Emergency Leave", "15 Sep 2025", "15 Sep 2025", "Medical emergency", "Emergency_Note.pdf", "Rejected"),
            LeaveItem(5, "Sick Leave", "01 Sep 2025", "03 Sep 2025", "Seasonal flu", null, "Approved"),
            LeaveItem(6, "Maternity Leave", "01 Aug 2025", "30 Nov 2025", "Maternity break", "Medical_Certificate.pdf", "Pending"),
            LeaveItem(7, "Paternity Leave", "10 Aug 2025", "17 Aug 2025", "Newborn child", null, "Approved"),
            LeaveItem(8, "Study Leave", "15 Jul 2025", "20 Jul 2025", "Exam preparation", "Exam_Schedule.pdf", "Approved")
        )
    }

    // Filtered leaves based on selection
    val filteredLeaves = remember(selectedFilter, leaveItems) {
        when (selectedFilter) {
            "Pending" -> leaveItems.filter { it.status == "Pending" }
            "Approved" -> leaveItems.filter { it.status == "Approved" }
            "Rejected" -> leaveItems.filter { it.status == "Rejected" }
            else -> leaveItems
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .navigationBarsPadding()
            .imePadding()
            .background(Color.White)
    ) {
        Column {
            CommonTopBar(
                title = "Leaves",
                onBackClick = { navController.popBackStack() }
            )

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(10.dp)
            ) {
                Spacer(modifier = Modifier.height(10.dp))

                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize(),
                ) {
                    item {
                        // Filter buttons in LazyRow
                        LazyRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 2.dp, vertical = 8.dp)
                        ) {
                            // Define filter options
                            val filterOptions = listOf("All", "Pending", "Approved", "Rejected")

                            items(filterOptions) { filter ->
                                FilterButton(
                                    title = filter,
                                    count = when (filter) {
                                        "All" -> leaveItems.size
                                        "Pending" -> leaveItems.count { it.status == "Pending" }
                                        "Approved" -> leaveItems.count { it.status == "Approved" }
                                        "Rejected" -> leaveItems.count { it.status == "Rejected" }
                                        else -> 0
                                    },
                                    isSelected = selectedFilter == filter,
                                    onClick = { selectedFilter = filter }
                                )
                            }
                        }
                    }

                    // Leave Cards
                    if (filteredLeaves.isNotEmpty()) {
                        items(filteredLeaves) { leave ->
                            Spacer(modifier = Modifier.height(10.dp))
                            LeaveApplyCard(
                                leaveType = leave.leaveType,
                                fromDate = leave.fromDate,
                                toDate = leave.toDate,
                                reason = leave.reason,
                                attachment = leave.attachment,
                                status = leave.status
                            )
                        }
                    } else {
                        item {
                            // Show message when no leaves found
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(40.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center
                            ) {
                                Text(
                                    text = "No leaves found",
                                    fontSize = 16.sp,
                                    color = Color.Gray,
                                    fontWeight = FontWeight.Medium
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = "Try selecting a different filter",
                                    fontSize = 14.sp,
                                    color = Color.LightGray
                                )
                            }
                        }
                    }
                }

            }
        }
        CommonFAB(
            onClick = {navController.navigate(routes.LeaveApply.route)}
        )
    }
}

@Composable
fun FilterButton(
    title: String,
    count: Int,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    val backgroundColor = if (isSelected) Color(0xFF2563EB) else Color.Transparent
    val borderColor = if (isSelected) Color(0xFF2563EB) else Color.Gray
    val textColor = if (isSelected) Color.White else Color.Gray

    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(16.dp))
            .border(width = 2.dp, color = borderColor, shape = RoundedCornerShape(16.dp))
            .background(backgroundColor)
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 10.dp)
            .wrapContentWidth(),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = title,
            color = textColor,
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium
        )
        Spacer(Modifier.width(6.dp))
        Text(
            text = "$count",
            color = textColor,
            fontWeight = FontWeight.Bold,
            fontSize = 14.sp
        )
    }
}

@Composable
fun LeaveApplyCard(
    leaveType: String = "Sick Leave",
    fromDate: String = "12 Oct 2025",
    toDate: String = "14 Oct 2025",
    reason: String = "Fever and rest advised by doctor",
    attachment: String? = "Medical_Report.pdf",
    status: String = "Pending"
) {
    val (statusColor, statusBg) = when (status) {
        "Approved" -> Pair(Color(0xFF2E7D32), Color(0xFFE8F5E9))
        "Rejected" -> Pair(Color(0xFFD32F2F), Color(0xFFFFEBEE))
        else -> Pair(Color(0xFFFFA000), Color(0xFFFFF8E1))
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .shadow(2.dp, RoundedCornerShape(16.dp)),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White,
            contentColor = Color.Black
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp)
        ) {
            // Header Row — Leave type & status
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = leaveType,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1E3A8A)
                )
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(10.dp))
                        .background(statusBg)
                        .padding(horizontal = 10.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = status,
                        color = statusColor,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Dates row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text("From", color = Color.Gray, fontSize = 12.sp)
                    Text(fromDate, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
                }
                Column(horizontalAlignment = Alignment.End) {
                    Text("To", color = Color.Gray, fontSize = 12.sp)
                    Text(toDate, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Reason
            Text("Reason", color = Color.Gray, fontSize = 12.sp)
            Text(
                text = reason,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = Color(0xFF374151),
                modifier = Modifier.padding(top = 2.dp, bottom = 6.dp)
            )

            // Attachment (if available)
            if (attachment != null) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .background(Color(0xFFF1F5F9))
                        .padding(horizontal = 10.dp, vertical = 6.dp)
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.pdf_svg), // Replace with your actual icon
                        contentDescription = null,
                        tint = Color.Unspecified,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = attachment,
                        fontSize = 13.sp,
                        color = Color(0xFF2563EB),
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PreviewLeaveScreen() {
    LeaveScreen(rememberNavController())
}