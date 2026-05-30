package com.example.manaclestudent.Common


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.manaclestudent.ui.theme.BtnPrimary

import kotlinx.coroutines.delay
import kotlinx.coroutines.launch


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CommonTopBar(
    title: String,
    onBackClick: (() -> Unit)? = null,
    onRefreshClick: (() -> Unit)? = null
) {
    TopAppBar(
        title = {

            Text(text = title, textAlign = TextAlign.Center)
        },
        navigationIcon = {
            IconButton(onClick = { onBackClick?.invoke() }) {
                Icon(
                  imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Back",
                    tint = Color.White,
                    modifier = Modifier.size(30.dp),
                )
            }
        },
        actions = {
            onRefreshClick?.let {
                IconButton(onClick = { it() }) {
                    Icon(
                        imageVector = Icons.Default.Refresh,
                        contentDescription = "Refresh",
                        tint = Color.White
                    )
                }
            }
        },
        //0xffc9e3ea
        colors = TopAppBarDefaults.mediumTopAppBarColors(
            containerColor = BtnPrimary,
            titleContentColor = Color.White,
            navigationIconContentColor = Color.White,
            actionIconContentColor = Color.White,
        ),
        modifier = Modifier.drawBehind {
            drawRect(Color.Transparent)
        }
    )

}
@Composable
fun RefreshIcon() {
    var isRefreshing by remember { mutableStateOf(false) }
    var rotation by remember { mutableFloatStateOf(0f) }
    val scope = rememberCoroutineScope()

    IconButton(onClick = {
        if (!isRefreshing) {
            isRefreshing = true
            scope.launch {
                repeat(2) {
                    repeat(36) {
                        rotation += 10f
                        delay(20)
                    }
                }
                isRefreshing = false
                rotation = 0f
            }
        }
    }) {
        Icon(
            imageVector = Icons.Default.Refresh,
            contentDescription = "Refresh",
            tint = Color.Black,
            modifier = Modifier.rotate(rotation)
        )
    }
}



