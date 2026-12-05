package com.example.myfasttrackapp.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Search
import androidx.compose.ui.graphics.vector.ImageVector

sealed class BottomNavItem(
    val route: String,
    val icon: ImageVector,
) {
    object Home: BottomNavItem("home", Icons.Default.Home)
    object Days: BottomNavItem("days", Icons.Default.Search)
    object Reports: BottomNavItem("reports", Icons.Default.Home)
    object Profile: BottomNavItem("profile", Icons.Default.Home)
}