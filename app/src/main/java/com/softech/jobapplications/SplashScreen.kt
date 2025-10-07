package com.softech.jobs_ui

import android.window.SplashScreen
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import coil.compose.AsyncImagePainter
import coil.compose.rememberAsyncImagePainter
import com.softech.jobs_ui.data.Job
import com.softech.jobs_ui.data.jobList

@Composable
fun SplashScreen(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.primaryContainer)
            .padding(8.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        val job: MutableState<Job> = remember { mutableStateOf(jobList.random()) }
        val painter = rememberAsyncImagePainter(job.value.image)
        val imageState = painter.state
        val isLoading = remember { mutableStateOf(true) }

        LaunchedEffect(imageState) {
            if (imageState is AsyncImagePainter.State.Success) {
                isLoading.value = false
                navController.navigate(Screens.Home.name)
            }
        }
        val progress = remember { Animatable(0f) }
        LaunchedEffect(!isLoading.value) {
            if (!isLoading.value) {
                progress.animateTo(
                    targetValue = 1f,
                    animationSpec = tween(durationMillis = 2000) // 1 second
                )
                navController.navigate(Screens.Home.name)
            }
        }

        if(!isLoading.value) {
            Text(
                text = //"Learn Courses\n" +
                        "Land Your Dream Job",
                fontWeight = FontWeight.Bold,
                fontSize = 24.sp,
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.onPrimary,
            )
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp)
                .border(
                    4.dp,
                    if(!isLoading.value) {
                    MaterialTheme.colorScheme.secondaryContainer
                    }else{Color.Transparent},
                    RoundedCornerShape(12.dp)

                )
                .clip(RoundedCornerShape(12.dp))
        ) {
            AsyncImage(
                model = job.value.image,
                contentDescription = job.value.title,
                // contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxWidth(),
                onState = { state ->
                    isLoading.value = state is AsyncImagePainter.State.Loading
                }
            )
        }

        // Show progress bar while image is loading
        if (!isLoading.value) {
            LinearProgressIndicator(
                progress = { progress.value },
                modifier = Modifier
                    .fillMaxWidth(0.8f)
                    .padding(12.dp),
                trackColor = MaterialTheme.colorScheme.primary,
                color = MaterialTheme.colorScheme.secondaryContainer
            )
        }
    }
}
