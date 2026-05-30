// CommonFilePicker.kt
package com.example.manaclestudent.Common

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.manaclestudent.R
import com.example.manaclestudent.ui.theme.BtnPrimary

data class SelectedFile(
    val uri: Uri,
    val name: String,
    val type: String // "image" or "pdf"
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CommonFilePicker(
    selectedFile: SelectedFile?,
    onFileSelected: (SelectedFile?) -> Unit,
    modifier: Modifier = Modifier
) {
    var showFilePickerBottomSheet by remember { mutableStateOf(false) }
    val context = LocalContext.current

    // Launchers for different file types - SINGLE FILE ONLY
    val galleryLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia(),
        onResult = { uri ->
            uri?.let {
                val file = SelectedFile(
                    uri = it,
                    name = getFileName(context, it),
                    type = "image"
                )
                onFileSelected(file)
            }
        }
    )

    val documentLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent(),
        onResult = { uri ->
            uri?.let {
                val file = SelectedFile(
                    uri = it,
                    name = getFileName(context, it),
                    type = "pdf"
                )
                onFileSelected(file)
            }
        }
    )

    Column(modifier = modifier) {
        // Preview Section (200dp) - SINGLE FILE ONLY
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(Color(0xFFFAFAFA))
                .border(1.dp, Color(0xFFB0BEC5), RoundedCornerShape(12.dp)),
            contentAlignment = Alignment.Center
        ) {
            when {
                selectedFile == null -> {
                    // Empty state - Tap to add file
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center,
                        modifier = Modifier
                            .fillMaxSize()
                            .clickable { showFilePickerBottomSheet = true }
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.pdfoutline_svg),
                            contentDescription = "Add file",
                            modifier = Modifier.size(60.dp),
                            tint = Color.Gray
                        )
                        Spacer(Modifier.height(12.dp))
                        Text(
                            text = "Tap to add file",
                            color = Color.Gray,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Medium
                        )
                        Text(
                            text = "PDF or Image",
                            color = Color.Gray,
                            fontSize = 12.sp
                        )
                    }
                }
                else -> {
                    // File selected - WhatsApp style preview with BIG cross button
                    Box(
                        modifier = Modifier.fillMaxSize()
                    ) {
                        // File Preview
                        FilePreview(file = selectedFile)

                        // ✅ BADA Cross button - Top Right corner with black background
                        Box(
                            modifier = Modifier
                                .size(36.dp) // ✅ Bada size
                                .align(Alignment.TopEnd)
                                .padding(8.dp)
                                .background(Color.Black, RoundedCornerShape(18.dp)) // ✅ Black background
                                .clickable { onFileSelected(null) },
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = "Remove file",
                                modifier = Modifier.size(20.dp), // ✅ Bada icon
                                tint = Color.White // ✅ White color
                            )
                        }

                        // File name - Bottom bar (WhatsApp style)
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(40.dp)
                                .align(Alignment.BottomCenter)
                                .background(Color.Black.copy(alpha = 0.8f)),
                            contentAlignment = Alignment.CenterStart
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(horizontal = 12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    // File icon based on type
                                    Icon(
                                        painter = if (selectedFile.type == "pdf") {
                                            painterResource(R.drawable.pdf_svg)
                                        } else {
                                            painterResource(id = android.R.drawable.ic_menu_gallery)
                                        },
                                        contentDescription = "File type",
                                        modifier = Modifier.size(20.dp),
                                        tint = Color.White
                                    )
                                    Spacer(Modifier.width(8.dp))
                                    Text(
                                        text = selectedFile.name,
                                        color = Color.White,
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.Medium,
                                        maxLines = 1
                                    )
                                }

                                // File type indicator
                                Text(
                                    text = selectedFile.type.uppercase(),
                                    color = Color.White,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Normal
                                )
                            }
                        }
                    }
                }
            }
        }

        Spacer(Modifier.height(12.dp))

        // Change File Button (only when file is selected)
        if (selectedFile != null) {
            OutlinedButton(
                onClick = { showFilePickerBottomSheet = true },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(40.dp),
                shape = RoundedCornerShape(8.dp),
                border = BorderStroke(1.dp, BtnPrimary),
                colors = ButtonDefaults.outlinedButtonColors(
                    containerColor = Color.White,
                    contentColor = BtnPrimary
                )
            ) {
                Icon(
                    painter = painterResource(id = android.R.drawable.ic_menu_upload),
                    contentDescription = "Change file",
                    modifier = Modifier.size(20.dp)
                )
                Spacer(Modifier.width(8.dp))
                Text("Change File", fontSize = 14.sp)
            }
        }
    }

    // ✅ BOTTOM SHEET for file selection
    if (showFilePickerBottomSheet) {
        ModalBottomSheet(
            onDismissRequest = { showFilePickerBottomSheet = false },
            sheetState = rememberModalBottomSheetState(),
            containerColor = Color.White
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 20.dp)
            ) {
                // Title
                Text(
                    text = "Select File From",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black,
                    modifier = Modifier.padding(bottom = 24.dp)
                )

                // ✅ Camera Option
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            // Camera implementation yahan add karein
                            showFilePickerBottomSheet = false
                        }
                        .padding(vertical = 16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(50.dp)
                            .background(BtnPrimary.copy(alpha = 0.1f), RoundedCornerShape(12.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            painter = painterResource(id = android.R.drawable.ic_menu_camera),
                            contentDescription = "Camera",
                            modifier = Modifier.size(28.dp),
                            tint = BtnPrimary
                        )
                    }
                    Spacer(Modifier.width(16.dp))
                    Column {
                        Text(
                            text = "Camera",
                            fontSize = 16.sp,
                            color = Color.Black,
                            fontWeight = FontWeight.Medium
                        )
                        Text(
                            text = "Take a photo",
                            fontSize = 14.sp,
                            color = Color.Gray
                        )
                    }
                }

                // ✅ Gallery Option
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            galleryLauncher.launch(
                                PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                            )
                            showFilePickerBottomSheet = false
                        }
                        .padding(vertical = 16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(50.dp)
                            .background(BtnPrimary.copy(alpha = 0.1f), RoundedCornerShape(12.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            painter = painterResource(id = android.R.drawable.ic_menu_gallery),
                            contentDescription = "Gallery",
                            modifier = Modifier.size(28.dp),
                            tint = BtnPrimary
                        )
                    }
                    Spacer(Modifier.width(16.dp))
                    Column {
                        Text(
                            text = "Gallery",
                            fontSize = 16.sp,
                            color = Color.Black,
                            fontWeight = FontWeight.Medium
                        )
                        Text(
                            text = "Choose from gallery",
                            fontSize = 14.sp,
                            color = Color.Gray
                        )
                    }
                }

                // ✅ Documents Option
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            documentLauncher.launch("application/pdf")
                            showFilePickerBottomSheet = false
                        }
                        .padding(vertical = 16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(50.dp)
                            .background(BtnPrimary.copy(alpha = 0.1f), RoundedCornerShape(12.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.pdf_svg),
                            contentDescription = "Documents",
                            modifier = Modifier.size(28.dp),
                            tint = Color.Unspecified
                        )
                    }
                    Spacer(Modifier.width(16.dp))
                    Column {
                        Text(
                            text = "Documents",
                            fontSize = 16.sp,
                            color = Color.Black,
                            fontWeight = FontWeight.Medium
                        )
                        Text(
                            text = "Choose PDF file",
                            fontSize = 14.sp,
                            color = Color.Gray
                        )
                    }
                }

                Spacer(Modifier.height(20.dp))

                // Cancel Button
                OutlinedButton(
                    onClick = { showFilePickerBottomSheet = false },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, Color.Gray)
                ) {
                    Text("Cancel", fontSize = 16.sp, color = Color.Gray)
                }
            }
        }
    }
}

@Composable
private fun FilePreview(file: SelectedFile) {
    when (file.type) {
        "image" -> {
            AsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data(file.uri)
                    .build(),
                contentDescription = "Image preview",
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
        }
        "pdf" -> {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        brush = androidx.compose.ui.graphics.Brush.verticalGradient(
                            colors = listOf(Color(0xFFF8F9FA), Color(0xFFE9ECEF))
                        )
                    )
            ) {
                // PDF Icon with shadow effect
                Box(
                    modifier = Modifier
                        .size(100.dp)
                        .background(Color.White, RoundedCornerShape(16.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        painter = painterResource(R.drawable.pdf_svg),
                        contentDescription = "PDF file",
                        modifier = Modifier.size(80.dp),
                        tint = Color.Unspecified
                    )
                }

                Spacer(Modifier.height(10.dp))

                Text(
                    text = file.name,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF212529),
                    maxLines = 1,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )

                Spacer(Modifier.height(8.dp))




                Text(
                    text = "Tap 'Change File' to select different file",
                    fontSize = 12.sp,
                    color = Color.Gray
                )
            }
        }
        else -> {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
                modifier = Modifier.fillMaxSize()
            ) {
                Icon(
                    painter = painterResource(id = android.R.drawable.ic_menu_save),
                    contentDescription = "File",
                    modifier = Modifier.size(80.dp),
                    tint = Color.Gray
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    text = file.name,
                    fontSize = 14.sp,
                    color = Color.Gray,
                    maxLines = 2
                )
            }
        }
    }
}

// Helper function to get file name from URI
private fun getFileName(context: android.content.Context, uri: Uri): String {
    return try {
        context.contentResolver.query(uri, null, null, null, null)?.use { cursor ->
            val nameIndex = cursor.getColumnIndex(android.provider.OpenableColumns.DISPLAY_NAME)
            cursor.moveToFirst()
            cursor.getString(nameIndex) ?: "Unknown"
        } ?: "Unknown"
    } catch (e: Exception) {
        "Unknown"
    }
}