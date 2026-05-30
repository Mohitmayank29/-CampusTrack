package com.example.manaclestudent

import android.provider.ContactsContract
import android.widget.Toast
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.manaclestudent.Common.CommonButton
import com.example.manaclestudent.Common.CommonTopBar


@Composable
fun DashedDivider(
    modifier: Modifier = Modifier,
    color: Color = Color.LightGray.copy(alpha = 0.6f),
    thickness: Dp = 1.dp,
    dashWidth: Float = 8f,
    dashGap: Float = 8f
) {
    Canvas(
        modifier = modifier
            .fillMaxWidth()
            .height(thickness)
    ) {
        drawLine(
            color = color,
            start = Offset(0f, size.height / 2),
            end = Offset(size.width, size.height / 2),
            strokeWidth = thickness.toPx(),
            pathEffect = PathEffect.dashPathEffect(floatArrayOf(dashWidth, dashGap))
        )
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(navController: NavController) {
    val context = LocalContext.current

    val yourInfo = listOf(
        Settingsoption(13, "Personal Details", "", R.drawable.personal_details_svg),
        Settingsoption(12, "Academic Details", "", R.drawable.acdemic_detail_svg),
        Settingsoption(11, "Id Card", "", R.drawable.id_card_svg),
        Settingsoption(9, "Change Password", "", R.drawable.password_svg),
        Settingsoption(8, "College Connect", "", R.drawable.college_svg),
        Settingsoption(6, "FeedBack", "", R.drawable.feedback_svg),
        Settingsoption(2, "Notifications", "", R.drawable.notifications_outline_svg),
        Settingsoption(14, "Manage Accounts", routes.AccountSwitch.route, R.drawable.working_with_laptop_svg),

        )

    val otherInfo = listOf(
        Settingsoption(1, "Help & Support", "", R.drawable.helpsupport_svg),
        Settingsoption(3, "Terms and Conditions", "", R.drawable.term_and_condition_term_svg),
        Settingsoption(4, "About Us", "", R.drawable.logo_juce_svg),
        Settingsoption(4, "Share App", "", R.drawable.share_1_svg),
        Settingsoption(5, "Rate App", "", R.drawable.rate_svg),
    )

    var showLogoutDialog by remember { mutableStateOf(false) }
    var showAddStudentSheet by remember { mutableStateOf(false) }
    val bottomSheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    var accounts by remember {
        mutableStateOf(
            listOf(
                StudentAccount("Mohit Kumar", R.drawable.user_rounded_svg, isActive = true),
                StudentAccount("Anubhav Tyagi", R.drawable.user_rounded_svg),
                StudentAccount("Aman Singh", R.drawable.user_rounded_svg)
            )
        )
    }
    fun handleNavigation(route: String, featureName: String) {
        if (route.isNotEmpty()) {
            navController.navigate(route)
        } else {
            Toast.makeText(context, "$featureName - Added Soon!", Toast.LENGTH_SHORT).show()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .navigationBarsPadding()
    ) {
        CommonTopBar(title = "Settings", onBackClick = { navController.popBackStack() })

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            item {
                AddStudentProfileOption(onAddStudentClick = { showAddStudentSheet = true })
            }

            item {
                SettingsSection(
                    title = "Your Information",
                    settingsList = yourInfo,
                    onItemClick = { handleNavigation(it.Route, it.name) }
                )
            }

            item {
                SettingsSection(
                    title = "Other Information",
                    settingsList = otherInfo,
                    onItemClick = { handleNavigation(it.Route, it.name) }
                )
            }

            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    CommonButton(
                        title = "LOG OUT",
                        onClick = { showLogoutDialog = true }
                    )

                    Spacer(modifier = Modifier.height(10.dp))
                    Text("App Version: 1.00", fontSize = 12.sp, color = Color.Gray)
                    Text("v:1", fontSize = 10.sp, color = Color.Gray)
                }
            }
        }

        //  Logout Dialog
        if (showLogoutDialog) {
            AlertDialog(
                onDismissRequest = { showLogoutDialog = false },
                title = {
                    Text("CONFIRM LOGOUT", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                },
                text = { Text("Are you sure you want to logout?", fontSize = 14.sp) },
                confirmButton = {
                    TextButton(onClick = {
                        showLogoutDialog = false
                        navController.navigate("LoginScreen") {
                            popUpTo(0) { inclusive = true }
                        }
                    }) {
                        Text("OK", color = Color.Red, fontWeight = FontWeight.Bold)
                    }
                },
                dismissButton = {
                    TextButton(onClick = { showLogoutDialog = false }) {
                        Text("Cancel", color = Color.Black)
                    }
                }
            )
        }

        if (showAddStudentSheet) {
            ModalBottomSheet(
                onDismissRequest = { showAddStudentSheet = false },
                sheetState = bottomSheetState,
                containerColor = Color.White,
                tonalElevation = 8.dp
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(350.dp)
                        .padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Switch Student",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1A237E)
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "if you want to Add Or Remove user use manage Accounts.",
                        fontSize = 11.sp,
                        color = Color.Gray,
                        textAlign = androidx.compose.ui.text.style.TextAlign.Center
                    )

                    LazyColumn(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        items(accounts.size) { index ->
                            val account = accounts[index]
                            AccountRow(
                                account = account,
                                onClick = {
                                    accounts = accounts.map {
                                        it.copy(isActive = it.name == account.name)
                                    }
                                    Toast.makeText(context, "Switched to ${account.name}", Toast.LENGTH_SHORT).show()
                                }
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(10.dp))



                    Spacer(modifier = Modifier.height(10.dp))
                }
            }
        }

    }
}


@Composable
fun AddStudentProfileOption(onAddStudentClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFE8F1FB)),
        elevation = CardDefaults.cardElevation(3.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { onAddStudentClick() }
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .clip(CircleShape)
                    .background(Color.White)
                    .border(1.dp, Color(0xFF1976D2).copy(alpha = 0.3f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.Person, contentDescription = null, tint = Color(0xFF1976D2), modifier = Modifier.size(26.dp))
            }

            Spacer(Modifier.width(16.dp))
            Column(Modifier.weight(1f)) {
                Text("Mohit Kumar", fontSize = 17.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1A237E))
                Text("Class: 8 - A", fontSize = 13.sp, color = Color.Gray)
            }

            Icon(painterResource(R.drawable.switchuser), contentDescription = null, tint = Color.Blue, modifier = Modifier.size(30.dp))
        }
    }
}

@Composable
fun SettingsSection(title: String, settingsList: List<Settingsoption>, onItemClick: (Settingsoption) -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text(title, fontSize = 17.sp, fontWeight = FontWeight.SemiBold, color = Color(0xFF1A237E))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFF9FAFB)),
            elevation = CardDefaults.cardElevation(2.dp)
        ) {
            settingsList.forEachIndexed { index, item ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onItemClick(item) }
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Image(
                        painter = painterResource(item.Image),
                        contentDescription = item.name,
                        modifier = Modifier.size(22.dp)
                    )
                    Spacer(Modifier.width(16.dp))
                    Text(
                        text = item.name,
                        fontSize = 15.sp,
                        color = Color.Black,
                        fontWeight = FontWeight.Medium,
                        modifier = Modifier.weight(1f)
                    )
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                        contentDescription = null,
                        tint = Color.Gray
                    )
                }

                if (index < settingsList.lastIndex) {
                    DashedDivider(Modifier.padding(horizontal = 16.dp))
                }
            }
        }
    }
}


data class Settingsoption(
    val id: Int,
    val name: String,
    val Route: String,
    val Image: Int
)

@Preview
@Composable
private fun PreviewSettingScreen() {
    ProfileScreen(rememberNavController())
}