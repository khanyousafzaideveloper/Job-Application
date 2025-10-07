package com.softech.jobs_ui

import androidx.compose.material3.DropdownMenu
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.softech.imei_27jan25.WebPage_Icloud
import com.softech.jobs_ui.data.jobList
import java.net.URLDecoder
import java.nio.charset.StandardCharsets


@Composable
fun Destinations(navController : NavHostController){
    NavHost(navController, Screens.Splash.name) {
        composable(Screens.Splash.name) {
            SplashScreen(navController)
        }
        composable(Screens.Home.name) {
            HomeScreen(navController)
        }
        composable(Screens.Notification.name) {
            NotificationDataComposable(navController)
        }
        composable(Screens.Favorite.name){
            MyFav(navController)
        }
        composable("job_detail/{index}") {backStackEntry ->
            val index = backStackEntry.arguments?.getString("index")?.toIntOrNull() ?: 0
            DetailScreen(navController, index)
        }
        composable("Web/{url}") {backStackEntry ->
            val encodedUrl = backStackEntry.arguments?.getString("url") ?: ""
            val decodedUrl = URLDecoder.decode(encodedUrl, StandardCharsets.UTF_8.toString())
            WebPage_Icloud(decodedUrl)
        }
    }
}

enum class Screens{
    Splash,
    Home,
    Notification,
    Favorite,
    Detail,
    Web,
    Menu
}