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
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter
import com.softech.jobs_ui.data.Job
import com.softech.jobs_ui.data.jobList
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

@Composable
fun HomeScreen(navController: NavController){
    Column(modifier = Modifier.fillMaxSize()) {
        LazyVerticalGrid(
            modifier = Modifier.fillMaxSize().padding(4.dp),
            columns = GridCells.Fixed(1)
        ) {
            itemsIndexed(jobList) { index, job ->
                JobCard(job, index, navController)
            }
        }
    }
}


//@Composable
//fun JobCard(job: Job, index:Int, navController: NavController, jobsViewModel: JobsViewModel = viewModel()) {
//    val painter = rememberAsyncImagePainter(job.image)
//    val context = LocalContext.current
//    val intList = remember { mutableStateListOf<Int>() }
//    LaunchedEffect(Unit) {
//        DataStoreManager.getIntList(context).collectLatest { list ->
//            intList.clear()
//            intList.addAll(list)
//        }
//    }
//
//    val isFavorite = intList.contains(index) // Check if index is in DataStore
//
//    Box(
//        modifier = Modifier
//            .fillMaxWidth()
//            .padding(4.dp)
//            .height(150.dp) // Adjust height as needed
//            .border(1.dp, MaterialTheme.colorScheme.primary, RoundedCornerShape(12.dp))
//            .clip(RoundedCornerShape(12.dp))
//            .background(Color.Transparent, RoundedCornerShape(16.dp))
//    ) {
//        // Background Image
//    Image(
//        painter = painter,
//        contentDescription = job.title,
//        contentScale = ContentScale.Crop, // Ensures the image fills the box
//        modifier = Modifier.fillMaxSize()
//            .clickable {
//                navController.navigate("job_detail/$index")
//            }
//            .background(Color.Transparent, RoundedCornerShape(16.dp))
//    )
//
//        // Text content at the bottom
//        Row(
//            modifier = Modifier.fillMaxSize(),
//            verticalAlignment = Alignment.Bottom,
//            horizontalArrangement = Arrangement.Start
//            ) {
//            Column(
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .weight(3f)
//                    .background(Color.Black.copy(alpha = 0.5f), RoundedCornerShape(2.dp))
//                    //.align(Alignment.BottomStart) // Aligns text to the bottom
//                    .padding(start = 8.dp),
//                verticalArrangement = Arrangement.Bottom
//            ) {
//                Text(
//                    text = job.title,
//                    modifier = Modifier.fillMaxWidth(),
//                    fontSize = 12.sp,
//                    fontWeight = FontWeight.ExtraBold,
//                    color = Color.White,
//                    lineHeight = 1.sp
//                )
//                Text(
//                    text = job.timePosted,
//                    fontSize = 10.sp,
//                    color = Color.White,
//                    lineHeight = 14.sp
//                )
//            }
//            Icon(
//                imageVector = if (isFavorite) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
//                contentDescription = "Favorite",
//                modifier = Modifier
//                    .weight(1f)
//                    .background(Color.Black.copy(alpha = 0.7f), RoundedCornerShape(2.dp))
//                    .padding(2.dp)
//                    .clickable {
//                        CoroutineScope(Dispatchers.IO).launch {
//                            if (isFavorite) {
//                                // Remove index if it's already in favorites
//                                val updatedList = intList.toMutableList().apply { remove(index) }
//                                DataStoreManager.saveIntList(context, updatedList)
//                            } else {
//                                // Add index if not in favorites
//                                val updatedList = intList + index
//                                DataStoreManager.saveIntList(context, updatedList)
//                            }
//                        }
//                    },
//                tint = MaterialTheme.colorScheme.primaryContainer
//            )
//        }
//    }
//}

//
//@Composable
//fun JobCard(
//    job: Job,
//    index: Int,
//    navController: NavController,
//    jobsViewModel: JobsViewModel = viewModel()
//) {
//    val painter = rememberAsyncImagePainter(job.image)
//    val context = LocalContext.current
//    val intList = remember { mutableStateListOf<Int>() }
//
//    LaunchedEffect(Unit) {
//        DataStoreManager.getIntList(context).collectLatest { list ->
//            intList.clear()
//            intList.addAll(list)
//        }
//    }
//
//    val isFavorite = intList.contains(index)
//
//    Card (
//        modifier = Modifier
//            .fillMaxWidth()
//            .padding(horizontal = 8.dp, vertical = 6.dp)
//            .height(180.dp)
//            .clickable {
//                navController.navigate("job_detail/$index")
//            },
//        shape = RoundedCornerShape(16.dp),
//        elevation = CardDefaults.cardElevation(6.dp)
//    ) {
//        Box(modifier = Modifier.fillMaxSize()) {
//            // Background Image
//            Image(
//                painter = painter,
//                contentDescription = job.title,
//                contentScale = ContentScale.Crop,
//                modifier = Modifier.fillMaxSize()
//            )
//
//            // Gradient overlay (for better text readability)
//            Box(
//                modifier = Modifier
//                    .fillMaxSize()
//                    .background(
//                        Brush.verticalGradient(
//                            colors = listOf(
//                                Color.Transparent,
//                                Color.Black.copy(alpha = 0.75f)
//                            ),
//                            startY = 150f
//                        )
//                    )
//            )
//
//            // Favorite Icon (top-right)
//            IconButton(
//                onClick = {
//                    CoroutineScope(Dispatchers.IO).launch {
//                        val updatedList = if (isFavorite) {
//                            intList.toMutableList().apply { remove(index) }
//                        } else {
//                            intList + index
//                        }
//                        DataStoreManager.saveIntList(context, updatedList)
//                    }
//                },
//                modifier = Modifier
//                    .align(Alignment.TopEnd)
//                    .padding(10.dp)
//                    .background(Color.Black.copy(alpha = 0.4f), shape = CircleShape)
//            ) {
//                Icon(
//                    imageVector = if (isFavorite) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
//                    contentDescription = "Favorite",
//                    tint = if (isFavorite)
//                        MaterialTheme.colorScheme.primary
//                    else
//                        Color.White
//                )
//            }
//
//            // Text content at the bottom
//            Column(
//                modifier = Modifier
//                    .align(Alignment.BottomStart)
//                    .padding(12.dp)
//            ) {
//                Text(
//                    text = job.title,
//                    fontSize = 16.sp,
//                    fontWeight = FontWeight.Bold,
//                    color = Color.White,
//                    maxLines = 1,
//                    overflow = TextOverflow.Ellipsis
//                )
//                Spacer(modifier = Modifier.height(2.dp))
//                Text(
//                    text = job.timePosted,
//                    fontSize = 12.sp,
//                    color = Color.White.copy(alpha = 0.85f)
//                )
//            }
//        }
//    }
//}

@Composable
fun JobCard(
    job: Job,
    index: Int = 0,
    navController: NavController
) {
    var isFavorite by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 8.dp)
            .clickable { navController.navigate("job_detail/$index")},
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(6.dp)
    ) {
        Row(
            modifier = Modifier
                .background(MaterialTheme.colorScheme.surface)
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Job Image (Logo)
            Image(
                painter = rememberAsyncImagePainter(model = job.image),
                contentDescription = job.title,
                modifier = Modifier
                    .size(58.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color.LightGray),
                contentScale = ContentScale.Crop
            )


            Spacer(modifier = Modifier.width(12.dp))

            // Job Info
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = job.title,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Text(
                    text = job.category,
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = job.description,
                    fontSize = 13.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = "Posted: ${job.timePosted}",
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            // Favorite Button
            IconButton(
                onClick = {
                    isFavorite = !isFavorite
                    CoroutineScope(Dispatchers.IO).launch {
                        // You can store favorite logic here (e.g., DataStore)
                    }
                }
            ) {
                Icon(
                    imageVector = if (isFavorite) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                    contentDescription = "Favorite",
                    tint = if (isFavorite) MaterialTheme.colorScheme.primary else Color.Gray
                )
            }
        }
    }
}
