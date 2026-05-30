package com.example.manaclestudent.gallery

import android.net.Uri
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter
import com.example.manaclestudent.Common.CommonTopBar
import com.example.manaclestudent.routes
import com.example.manaclestudent.R
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PhotosScreen(navController: NavController, encodedImages: String?) {
    val context = LocalContext.current

    val images = remember(encodedImages) {
        if (encodedImages.isNullOrEmpty()) {
            emptyList<String>()
        } else {
            // Debug: Print the encoded string
            println("🔍 ENCODED IMAGES STRING: $encodedImages")

            val decodedList = encodedImages.split(",").map { Uri.decode(it) }

            // Debug: Print each decoded URL
            decodedList.forEachIndexed { index, url ->
                println("🔍 Image $index: $url")
            }

            decodedList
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
                title = "Gallery",
                onBackClick = { navController.popBackStack() }
            )

            // Debug UI to show what we're getting
            if (images.isEmpty()) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text("No images found", color = Color.Red, fontSize = 18.sp)
                    Text("Encoded string: ${encodedImages ?: "NULL"}", color = Color.Gray)
                }
            } else {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(3),
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(8.dp),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    items(images) { image ->
                        // Add error handling for image loading
                        Box(
                            modifier = Modifier
                                .aspectRatio(1f)
                                .background(Color.LightGray)
                                .clickable {
                                    val encodedPhoto = Uri.encode(image)
                                    navController.navigate("${routes.preview.route}/${encodedPhoto}")
                                }
                        ) {
                            Image(
                                painter = rememberAsyncImagePainter(
                                    model = image,
                                    error = painterResource(id = R.drawable.cross_mark_svg) // Add error placeholder
                                ),
                                contentDescription = null,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.fillMaxSize()
                            )
                        }
                    }
                }
            }
        }
    }
}
