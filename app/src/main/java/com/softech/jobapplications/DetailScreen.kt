package com.softech.jobs_ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForwardIos
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.softech.jobs_ui.data.Job
import com.softech.jobs_ui.data.jobList
import java.net.URLEncoder
import java.nio.charset.StandardCharsets

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun DetailScreen(navController: NavController, index: Int){
    val screenHeight = LocalConfiguration.current.screenHeightDp.dp
    val scrollState = rememberLazyListState()

    val context = LocalContext.current
    val firstVisibleItemScrollOffset = scrollState.firstVisibleItemScrollOffset
    val transitionProgress = (firstVisibleItemScrollOffset / 300f).coerceIn(0f, 1f)

    LazyColumn(
        state = scrollState,
        modifier = Modifier.fillMaxSize()
            .padding(bottom = 32.dp)
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Header with image and transition
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.background)
                    .height(screenHeight * 0.37f)
            ) {
                // Fading image
                AsyncImage(
                    model = ImageRequest.Builder(LocalContext.current)
                        .data(jobList[index].image)
                        .crossfade(true)
                        .build(),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    alignment = Alignment.TopEnd,
                    modifier = Modifier
                        .fillMaxSize()
                        .graphicsLayer {
                            alpha = (1f - transitionProgress).coerceIn(0f, 1f)
                            translationY = -transitionProgress * 150.dp.toPx() // Move up smoothly
                        }
                )
            }
        }
        stickyHeader {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.secondaryContainer)
                    .padding(top=26.dp, start = 12.dp, bottom = 12.dp, end = 12.dp)
            ) {
                Row {
                    Text(
                        text = jobList[index].title,
                        modifier = Modifier.fillMaxWidth(),
                        fontWeight = FontWeight.Bold,
                        fontSize = 28.sp,
                        textAlign = TextAlign.Center,
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                }
            }
        }
    item {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.Start
        ) {

//            Row(
//                modifier = Modifier.fillMaxWidth(),
//                verticalAlignment = Alignment.Top,
//                horizontalArrangement = Arrangement.Start
//            ) {
//                BoldText("Posted: ", 16)
//                Text(text =job.timePosted, fontSize = 16.sp)
//            }

            Row(
                modifier = Modifier.fillMaxWidth()
                    .padding(bottom = 12.dp),
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.Start
            ) {
                BoldText("Category: ", 16)
                Text(text =  jobList[index].category, fontSize = 16.sp)
            }
            BoldText("Description", 18)
            Text(text = jobList[index].description, fontSize = 14.sp, textAlign = TextAlign.Start)

            CourseInfo(courseLinks = jobList[index].courseLinks, courseDescriptions = jobList[index].courseDescriptions, navController)
        }
    }
        item {
            Spacer(modifier = Modifier.height(170.dp))
        }
    }
}



@Composable
fun CourseInfo(
    courseLinks: List<String>,
    courseDescriptions: List<String>,
    navController: NavController
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
    ) {
        courseLinks.zip(courseDescriptions) { link, description ->
            CourseItem(link = link, description = description, navController)
        }
    }
}

@Composable
fun CourseItem(link: String, description: String, navController: NavController) {
    val context = LocalContext.current
    val encodedLink = URLEncoder.encode(link, StandardCharsets.UTF_8.toString())

    Card(
        modifier = Modifier.padding(4.dp)
            .clickable {
                navController.navigate("Web/${encodedLink}")
            },
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = description,
                modifier = Modifier.padding(4.dp)
                    .weight(15f),
                fontWeight = FontWeight.W600,
            )
            Icon(
                Icons.AutoMirrored.Filled.ArrowForwardIos,
                contentDescription = "",
                modifier = Modifier.clickable {
                    navController.navigate("Web/${encodedLink}")
                }
                    .weight(1f)
            )
        }
    }
}

@Composable
fun BoldText(title: String, font:Int){
    Text(
        text = title,
        fontSize = font.sp,
        fontWeight = FontWeight.Bold
    )
}

