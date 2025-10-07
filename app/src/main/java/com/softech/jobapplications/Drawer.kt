package com.softech.imei_27jan25

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Apps
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.softech.jobapplications.R
import com.softech.jobs_ui.JobsViewModel

@Composable
fun Drawer(
    homeViewModel: JobsViewModel = viewModel(),
    modifier: Modifier = Modifier
){

    val context = LocalContext.current


    val screensFromDrawer = listOf(
        DrawerScreen(
            onClicked = { homeViewModel.shareApp(context) },
            icon = Icons.Filled.Star, // Replace with your drawable resource ID
            title = "Rate"
        ),
        DrawerScreen(
            onClicked = { homeViewModel.shareApp(context) },
            icon = Icons.Filled.Share, // Replace with your drawable resource ID
            title = "Share"
        ),
        DrawerScreen(
            onClicked = {moreApps(context)},
            icon = Icons.Filled.Apps, // Replace with your drawable resource ID
            title = "More Apps"
        ),
    )
    Box(
        modifier = modifier
            .fillMaxHeight() // Fill max height to occupy the full screen
            .verticalScroll(rememberScrollState())
            .background(color = MaterialTheme.colorScheme.background) // Set primary color for the drawer background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(color = MaterialTheme.colorScheme.background) // Set primary color for the column background
        ) {
            // Top section with title and image
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(150.dp)
                    .background(MaterialTheme.colorScheme.primary), // Set primary color for the row background
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Image(
                    painter = painterResource(R.drawable.icon),
                    contentDescription = "logo",
                   // contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .padding(horizontal = 8.dp)
                        .size(100.dp)
                        .align(Alignment.CenterVertically)
                        //.clip(CircleShape)
                )

                Spacer(modifier = Modifier.padding(start = 16.dp))

            }
            HorizontalDivider()

            // Drawer item list
            screensFromDrawer.forEach { screen ->
                Spacer(Modifier.height(14.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable(onClick = screen.onClicked,)
                        .height(40.dp)
                        .background(color = MaterialTheme.colorScheme.background) // Set primary color for the row background
                ) {
                    Icon(
                        imageVector = screen.icon,
                        contentDescription = screen.title,
                        modifier = Modifier
                            .height(35.dp)
                            .width(35.dp)
                            .padding(start = 10.dp)
                    )

                    Spacer(modifier = Modifier.width(7.dp))
                    Text(
                        text = screen.title,
                        fontSize = 16.sp,
                        color = MaterialTheme.colorScheme.onBackground, // Text color for contrast on primary background
                        modifier = Modifier.padding(start = 10.dp),
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }
    }
}

fun moreApps(context: Context){
    val intent = Intent(Intent.ACTION_VIEW)
    intent.data = Uri.parse("https://play.google.com/store/apps/developer?id=FA+Apps+Mania&hl=en")
    context.startActivity(intent)
}