package com.example.manaclestudent

import android.os.Build
import android.util.EventLogTags
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.manaclestudent.Common.CommonButton
import com.example.manaclestudent.Common.CommonDatePickerRow
import com.example.manaclestudent.Common.CommonFilePicker
import com.example.manaclestudent.Common.CommonTextField
import com.example.manaclestudent.Common.CommonTopBar
import com.example.manaclestudent.Common.DropDownSelector
import com.example.manaclestudent.Common.SelectedFile
import com.example.manaclestudent.ui.theme.BtnPrimary
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoUnit

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun LeaveApplyScreen(navController: NavController) {
    var leave by remember { mutableStateOf("") }
    val typeofleave = listOf(
        "Sick", "Medical", "other",
    )
    var fromDate by remember { mutableStateOf("") }
    var toDate by remember { mutableStateOf("") }
    var noOfDays by remember { mutableStateOf(0) }
    var Description by remember { mutableStateOf("") }
    var selectedFile by remember { mutableStateOf<SelectedFile?>(null) }

    LaunchedEffect(fromDate, toDate) {
        if (fromDate.isNotEmpty() && toDate.isNotEmpty()) {
            val formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy")
            try {
                val start = LocalDate.parse(fromDate, formatter)
                val end = LocalDate.parse(toDate, formatter)
                noOfDays = ChronoUnit.DAYS.between(start, end).toInt() + 1
            } catch (e: Exception) {
                noOfDays = 0
            }
        } else {
            noOfDays = 0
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
                title = "Apply Leaves",
                onBackClick = { navController.popBackStack() }
            )
            Column(
                Modifier
                    .fillMaxSize()
                    .padding(10.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Column(
                    Modifier
                        .fillMaxWidth()
                ) {
                    DropDownSelector(
                        placeholder = "Selected Leave Type*",
                        options = typeofleave,
                        selectedOption = leave,
                        onOptionSelected = { leave = it }
                    )

                    Spacer(Modifier.height(10.dp))
                    CommonDatePickerRow { from, to ->
                        fromDate = from
                        toDate = to
                    }

                    if (fromDate.isNotEmpty() && toDate.isNotEmpty() && noOfDays > 0) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 8.dp)
                                .background(Color(0xFFF0F9FF))
                                .border(1.dp, Color(0xFFBAE6FD), RoundedCornerShape(8.dp))
                                .padding(12.dp)
                        ) {
                            Column {
                                Text(
                                    text = "Leave Summary",
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF0369A1)
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = "Taking ${if (leave.isNotEmpty()) "$leave leave" else "leave"} for $noOfDays days",
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = Color(0xFF1E3A8A)
                                )
                                Text(
                                    text = "From $fromDate to $toDate",
                                    fontSize = 14.sp,
                                    color = Color(0xFF475569),
                                    modifier = Modifier.padding(top = 2.dp)
                                )
                            }
                        }
                    }

                    Spacer(Modifier.height(10.dp))
                    OutlinedTextField(
                        value = Description,
                        onValueChange = { if (it.length <= 300) Description = it },
                        label = { Text("Reason for Leave", color = Color.Gray) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 150.dp),
                        placeholder = { Text("\nYou have 300 words to explain...") },
                        textStyle = TextStyle(fontSize = 14.sp),
                        keyboardOptions = KeyboardOptions.Default.copy(imeAction = ImeAction.Done),
                        colors = TextFieldDefaults.colors(
                            focusedContainerColor = Color.White,
                            unfocusedContainerColor = Color.White,
                            focusedTextColor = Color.Black,
                            unfocusedTextColor = Color.Black,
                            cursorColor = Color.Black,
                            focusedIndicatorColor = BtnPrimary,
                            unfocusedIndicatorColor = Color.Gray,
                        )
                    )
                    Text("${Description.length}/300", fontSize = 12.sp, color = Color.Gray)
                    Spacer(Modifier.height(10.dp))
                    Text(
                        text = "Attachment",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )

                    CommonFilePicker(
                        selectedFile = selectedFile,
                        onFileSelected = { file ->
                            selectedFile = file
                        },
                        modifier = Modifier.fillMaxWidth()
                    )


                    Spacer(Modifier.height(10.dp))
                }
                Column(
                    modifier = Modifier
                        .fillMaxWidth(),
                    verticalArrangement = Arrangement.Bottom,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    CommonButton(
                        title = "Submit",
                        onClick = {}
                    )
                }
            }
        }

    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Preview
@Composable
private fun PreviewLeaveApplyScreen() {
    LeaveApplyScreen(rememberNavController())
}