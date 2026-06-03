package com.example.manaclestudent.gallery

import android.net.Uri
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter
import com.example.manaclestudent.Common.CommonTopBar
import com.example.manaclestudent.routes
import com.example.manaclestudent.ui.theme.CardBgColour

data class GalleryEvent(
    val title: String,
    val date: String,
    val description: String,
    val images: List<String>
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GalleryScreen(navController: NavController) {
//
    // work dfcbgvnhbmjnk,
    val galleryEvents = listOf(
        GalleryEvent(
            title = "Mother Day Activity",
            date = "08 May 2025",
            description = "There is no role in life that is more essential than that of motherhood.",
            images = listOf(
                "https://picsum.photos/id/1015/600/400",
                "https://picsum.photos/id/1016/600/400",
                "https://picsum.photos/id/1018/600/400"
            )
        ),
        GalleryEvent(
            title = "Earth Day",
            date = "24 Apr 2025",
            description = "Earth is our home, let's treat it with love and respect.",
            images = listOf(
                "https://picsum.photos/id/1020/600/400",
                "https://picsum.photos/id/1021/600/400",
                "https://picsum.photos/id/1024/600/400"
            )
        )
    )


    Box(
        modifier = Modifier
            .fillMaxSize()
            .navigationBarsPadding()
            .imePadding()
            .background(Color.White)
    ) {
        Column {
            CommonTopBar(
                title = "Albums ",
                onBackClick = { navController.popBackStack() }
            )

            LazyColumn(
                contentPadding = PaddingValues(10.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                items(galleryEvents) { event ->
                    Card(
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(10.dp))
                            .clickable {
                                val imageUrls = event.images
                                println("🔄 ORIGINAL IMAGES: $imageUrls")

                                val encodedImages = imageUrls.joinToString(",") { imageUrl ->
                                    val encoded = Uri.encode(imageUrl)
                                    println("🔗 Encoding: $imageUrl -> $encoded")
                                    encoded
                                }
                                println("📤 NAVIGATING WITH: $encodedImages")
                                navController.navigate("${routes.photos.route}/$encodedImages")

                            },
                        colors = CardDefaults.cardColors(CardBgColour)
                    ) {
                        Column(Modifier.padding(10.dp)) {
                            Text(event.title, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                            Text(event.date, color = Color.Gray, fontSize = 13.sp)
                            Text(
                                event.description,
                                fontSize = 14.sp,
                                modifier = Modifier.padding(vertical = 4.dp)
                            )

                            Row(horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                                event.images.take(3).forEach {
                                    Image(
                                        painter = rememberAsyncImagePainter(it),
                                        contentDescription = null,
                                        modifier = Modifier
                                            .size(80.dp)
                                            .background(Color.LightGray),
                                        contentScale = ContentScale.Crop
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
