package com.softech.imei_27jan25

import androidx.compose.ui.graphics.vector.ImageVector

data class DrawerScreen(
    val onClicked: () -> Unit,
    val icon: ImageVector, // Resource ID for the icon
    val title: String
)
