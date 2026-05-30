package com.example.manaclestudent.Common

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.manaclestudent.R
import com.example.manaclestudent.ui.theme.BtnPrimary
import com.example.manaclestudent.ui.theme.WhiteColour
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CommonDatePickerRow(
    modifier: Modifier = Modifier,
    onDateSelected: (fromDate: String, toDate: String) -> Unit = { _, _ -> }
) {
    val dateFormatter = remember { SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()) }
    val today = remember { System.currentTimeMillis() }

    // --- States ---
    var fromDateMillis by remember { mutableStateOf<Long?>(today) } // Default today
    var toDateMillis by remember { mutableStateOf<Long?>(null) }

    var fromDate by remember { mutableStateOf(dateFormatter.format(Date(today))) }
    var toDate by remember { mutableStateOf("To Date") }

    var showFromPicker by remember { mutableStateOf(false) }
    var showToPicker by remember { mutableStateOf(false) }

    // --- UI Row ---
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(8.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // FROM DATE BUTTON
        OutlinedButton(
            onClick = { showFromPicker = true },
            modifier = Modifier
                .weight(1f)
                .height(40.dp),
            shape = RoundedCornerShape(12.dp),
            border = BorderStroke(1.dp, BtnPrimary),
            colors = ButtonDefaults.outlinedButtonColors(
                containerColor = WhiteColour,
                contentColor = BtnPrimary
            )
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(fromDate, fontSize = 16.sp)
                Icon(
                    painter = painterResource(id = R.drawable.calendar_svg),
                    contentDescription = "From Date",
                    tint = BtnPrimary,
                    modifier = Modifier.size(22.dp)
                )
            }
        }

        // TO DATE BUTTON
        OutlinedButton(
            onClick = { if (fromDateMillis != null) showToPicker = true },
            modifier = Modifier
                .weight(1f)
                .height(40.dp),
            shape = RoundedCornerShape(12.dp),
            border = BorderStroke(1.dp, BtnPrimary),
            colors = ButtonDefaults.outlinedButtonColors(
                containerColor = WhiteColour,
                contentColor = BtnPrimary
            )
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(toDate, fontSize = 16.sp)
                Icon(
                    painter = painterResource(id = R.drawable.calendar_svg),
                    contentDescription = "To Date",
                    tint = BtnPrimary,
                    modifier = Modifier.size(22.dp)
                )
            }
        }
    }

    // ---- FROM DATE PICKER ----
    if (showFromPicker) {
        val fromState = rememberDatePickerState(
            initialSelectedDateMillis = fromDateMillis,
            selectableDates = object : SelectableDates {
                override fun isSelectableDate(utcTimeMillis: Long): Boolean {
                    // Only allow from today onward
                    return utcTimeMillis >= today
                }
            }
        )
        StyledDatePickerDialog(
            state = fromState,
            onDismiss = { showFromPicker = false },
            onConfirm = {
                fromState.selectedDateMillis?.let {
                    fromDateMillis = it
                    fromDate = dateFormatter.format(Date(it))

                    // Reset ToDate if invalid now
                    if (toDateMillis != null && toDateMillis!! < it) {
                        toDateMillis = null
                        toDate = "To Date"
                    }
                    onDateSelected(fromDate, toDate)
                }
                showFromPicker = false
            }
        )
    }

    // ---- TO DATE PICKER ----
    if (showToPicker) {
        val toState = rememberDatePickerState(
            selectableDates = object : SelectableDates {
                override fun isSelectableDate(utcTimeMillis: Long): Boolean {
                    // Allow only after fromDate
                    val minDate = fromDateMillis ?: today
                    return utcTimeMillis >= minDate
                }
            }
        )
        StyledDatePickerDialog(
            state = toState,
            onDismiss = { showToPicker = false },
            onConfirm = {
                toState.selectedDateMillis?.let {
                    toDateMillis = it
                    toDate = dateFormatter.format(Date(it))
                    onDateSelected(fromDate, toDate)
                }
                showToPicker = false
            }
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StyledDatePickerDialog(
    state: DatePickerState,
    onDismiss: () -> Unit,
    onConfirm: () -> Unit
) {
    DatePickerDialog(
        onDismissRequest = onDismiss,
        confirmButton = {
            TextButton(onClick = onConfirm) {
                Text("OK", color = Color.Black)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel", color = Color.Black)
            }
        },
        colors = DatePickerDefaults.colors(
            containerColor = Color.White,               // whole dialog background
            titleContentColor = BtnPrimary,               // title text
            headlineContentColor = BtnPrimary,            // headline text
            weekdayContentColor = BtnPrimary,             // weekdays (Mon, Tue…)
            subheadContentColor = BtnPrimary,             // month + year
            yearContentColor = BtnPrimary,                // year list text
            selectedYearContentColor = Color.White,     // selected year text
            selectedDayContainerColor = BtnPrimary,       // selected day circle
            selectedDayContentColor = Color.White,      // selected day number
            todayDateBorderColor = BtnPrimary             // today border highlight
        )
    ) {
        MaterialTheme(
            colorScheme = lightColorScheme(
                surface = Color.White,     // Dialog background
                background = Color.White,  // Another layer of background
                onSurface = Color.Black,   // Default text color
                primary = BtnPrimary,        // Accent color (selected highlights)
                onPrimary = Color.White    // Text/icons on primary
            )
        ) {
            DatePicker(
                state = state,
                colors = DatePickerDefaults.colors(
                    containerColor = Color.White,
                    titleContentColor = BtnPrimary,
                    headlineContentColor = BtnPrimary,
                    weekdayContentColor = BtnPrimary,
                    subheadContentColor = BtnPrimary,
                    yearContentColor = BtnPrimary,
                    selectedYearContentColor = Color.White,
                    selectedDayContainerColor = BtnPrimary,
                    selectedDayContentColor = Color.White,
                    todayDateBorderColor = BtnPrimary
                )
            )
        }
    }
}
