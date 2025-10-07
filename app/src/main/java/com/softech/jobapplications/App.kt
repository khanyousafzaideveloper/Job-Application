package com.softech.jobs_ui

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController

@Composable
fun App(modifier: Modifier, navController: NavHostController){
    Column(modifier = modifier) {
        Destinations(navController)
    }
}