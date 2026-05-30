package com.example.manaclestudent.gallery

import android.app.DownloadManager
import android.content.Context
import android.net.Uri
import android.os.Environment
import android.widget.Toast
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.ExperimentalAnimationApi
import androidx.compose.animation.core.tween
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter
import com.example.manaclestudent.R

@OptIn(ExperimentalMaterial3Api::class, ExperimentalAnimationApi::class)
@Composable
fun PreviewScreen(
    navController: NavController,
    encodedPhoto: String?,
    photoList: List<String> = emptyList(),
    currentIndex: Int = 0
) {
    val context = LocalContext.current
    val decodedUrl = Uri.decode(encodedPhoto)
    var currentPhotoIndex by remember { mutableIntStateOf(currentIndex) }
    var swipeDirection by remember { mutableStateOf(0) } // 1 -> left, -1 -> right

    val currentPhoto = if (photoList.isNotEmpty())
        photoList.getOrNull(currentPhotoIndex) ?: decodedUrl
    else decodedUrl

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        if (photoList.isNotEmpty())
                            "Preview (${currentPhotoIndex + 1}/${photoList.size})"
                        else "Preview",
                        color = Color.White
                    )
                },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color.White)
                    }
                },
                actions = {
                    IconButton(onClick = {
                        currentPhoto?.let { downloadImage(context, it) }
                    }) {
                        Icon(
                            painterResource(R.drawable.download_svg),
                            contentDescription = "Download",
                            tint = Color.White,
                            modifier = Modifier.size(28.dp)
                        )
                    }
                },
                colors = TopAppBarDefaults.mediumTopAppBarColors(containerColor = Color(0xFF1E40AF))
            )
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .background(Color.Black)
                .pointerInput(Unit) {
                    detectHorizontalDragGestures { change, dragAmount ->
                        when {
                            dragAmount > 100 && currentPhotoIndex > 0 -> { // Swipe right
                                swipeDirection = -1
                                currentPhotoIndex--
                            }
                            dragAmount < -100 && currentPhotoIndex < photoList.size - 1 -> { // Swipe left
                                swipeDirection = 1
                                currentPhotoIndex++
                            }
                        }
                    }
                },
            contentAlignment = Alignment.Center
        ) {
            AnimatedContent(
                targetState = currentPhoto,
                transitionSpec = {
                    if (swipeDirection == 1) {
                        slideInHorizontally(
                            initialOffsetX = { it },
                            animationSpec = tween(300)
                        ) togetherWith slideOutHorizontally(
                            targetOffsetX = { -it },
                            animationSpec = tween(300)
                        )
                    } else {
                        slideInHorizontally(
                            initialOffsetX = { -it },
                            animationSpec = tween(300)
                        ) togetherWith slideOutHorizontally(
                            targetOffsetX = { it },
                            animationSpec = tween(300)
                        )
                    }
                }, label = ""
            ) { photo ->
                Image(
                    painter = rememberAsyncImagePainter(photo),
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Fit
                )
            }

            // Left / Right arrows as visual hints
            if (photoList.size > 1) {
                if (currentPhotoIndex > 0) {
                    Icon(
                        painter = painterResource(id = android.R.drawable.ic_media_previous),
                        contentDescription = "Previous",
                        tint = Color.White.copy(alpha = 0.7f),
                        modifier = Modifier
                            .align(Alignment.CenterStart)
                            .padding(16.dp)
                            .size(48.dp)
                    )
                }
                if (currentPhotoIndex < photoList.size - 1) {
                    Icon(
                        painter = painterResource(id = android.R.drawable.ic_media_next),
                        contentDescription = "Next",
                        tint = Color.White.copy(alpha = 0.7f),
                        modifier = Modifier
                            .align(Alignment.CenterEnd)
                            .padding(16.dp)
                            .size(48.dp)
                    )
                }
            }
        }
    }
}

fun downloadImage(context: Context, url: String) {
    val fileName = url.substringAfterLast("/")
    val request = DownloadManager.Request(Uri.parse(url))
        .setTitle("Downloading Image")
        .setDescription(fileName)
        .setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED)
        .setDestinationInExternalPublicDir(Environment.DIRECTORY_PICTURES, fileName)
        .setAllowedOverMetered(true)
        .setAllowedOverRoaming(true)

    val downloadManager = context.getSystemService(Context.DOWNLOAD_SERVICE) as DownloadManager
    downloadManager.enqueue(request)
    Toast.makeText(context, "Downloading started...", Toast.LENGTH_SHORT).show()
}
