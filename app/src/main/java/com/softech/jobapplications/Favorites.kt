package com.softech.jobs_ui

import DataStoreManager
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter
import com.softech.jobs_ui.data.Job
import com.softech.jobs_ui.data.jobList
import kotlinx.coroutines.flow.collectLatest

@Composable
fun MyFav(navController: NavController) {
    val context = LocalContext.current
    val intList = remember { mutableStateListOf<Int>() }
    val scroll = rememberScrollState()

    LaunchedEffect(Unit) {
        DataStoreManager.getIntList(context).collectLatest { list ->
            intList.clear()
            intList.addAll(list) // Store the retrieved list
        }
    }

    if (intList.isEmpty()) {
        Text("No favorites found.")
    } else {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scroll)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth()
                    .background(MaterialTheme.colorScheme.primaryContainer)
                    .height(60.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Icon(
                    Icons.Default.ArrowBackIosNew,
                    contentDescription = "",
                    modifier = Modifier.padding(horizontal = 4.dp)
                        .clickable {
                            navController.popBackStack()
                        },
                    tint = MaterialTheme.colorScheme.onPrimaryContainer
                )
                Text(
                    text="Favorites",
                    modifier = Modifier.fillMaxWidth()
                        .padding(end = 8.dp),
                    textAlign = TextAlign.Center,
                    fontSize = 20.sp,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
            intList.forEach { number ->
                // Ensure index is within range
                if (number in jobList.indices) {
                    val job = jobList[number] // Get job safely
                    val painter = rememberAsyncImagePainter(job.image)

                    Box(
                        modifier = Modifier
                            //.fillMaxSize()
                            .padding(4.dp)
                            .height(180.dp) // Adjust height as needed
                            .border(2.dp, MaterialTheme.colorScheme.primary, RoundedCornerShape(12.dp))
                            .clip(RoundedCornerShape(12.dp))
                            .background(Color.Transparent, RoundedCornerShape(16.dp))
                            .clickable {
                                navController.navigate("job_detail/$number")
                            }
                    ) {
                        // Background Image
                        Image(
                            painter = painter,
                            contentDescription = job.title,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )

                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(8.dp),
                            verticalArrangement = Arrangement.Bottom
                        ) {
                            Text(
                                text = job.title,
                                modifier = Modifier
                                    .background(Color.Black.copy(alpha = 0.5f), RoundedCornerShape(2.dp)),
                                fontSize = 16.sp,
                                fontWeight = FontWeight.ExtraBold,
                                lineHeight = 12.sp,
                                color = Color.White
                            )
                            Text(
                                text = job.timePosted,
                                modifier = Modifier
                                    .background(Color.Black.copy(alpha = 0.5f), RoundedCornerShape(2.dp)),
                                fontSize = 12.sp,
                                lineHeight = 8.sp,
                                color = Color.White
                            )
                        }
                    }
                }
            }
        }
    }
}
