package com.example.myfasttrackapp.navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarDefaults
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.myfasttrackapp.uiscreens.DaysScreen
import com.example.myfasttrackapp.uiscreens.HomeScreen
import com.example.myfasttrackapp.uiscreens.ProfileScreen
import com.example.myfasttrackapp.uiscreens.ReportsScreen

@Composable
fun AppNavGraph() {
    val navController = rememberNavController()

    Scaffold(
        bottomBar = {
            BottomBarNavigaton((navController))
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier.fillMaxSize()
                .padding(paddingValues)
        ) {
            NavHost(
                navController, startDestination = "home"
            ) {
                composable(route = "home") {
                    HomeScreen()
                }
                composable(route = "days") {
                    DaysScreen()
                }
                composable(route = "reports") {
                    ReportsScreen()
                }
                composable(route = "profile") {
                    ProfileScreen()
                }
            }
        }
    }
}

@Composable
fun BottomBarNavigaton(navController: NavController){

    val items = listOf(
        BottomNavItem.Home,
        BottomNavItem.Days,
        BottomNavItem.Reports,
        BottomNavItem.Profile
    )

    NavigationBar(
        modifier = Modifier.background(
            Brush.verticalGradient(
                colors = listOf(
                    Color(0xff6a1b9a),
                    Color(0xff8e24aa),
                )
            )
        ),
        containerColor = Color.Transparent,
        tonalElevation = 6.dp
    ) {
        val currentRoute = navController.currentBackStackEntryAsState().value?.destination?.route

        items.forEach { item ->
            val selected = item.route == currentRoute

            NavigationBarItem(
                selected = selected,
                onClick = {
                    navController.navigate(item.route) {
                        popUpTo(navController.graph.startDestinationId)
                        launchSingleTop = true
                    }
                },
                icon = {
                    Icon(imageVector = item.icon,
                        contentDescription = "Icon",
                        tint = Color.White)
                },
                colors = NavigationBarItemDefaults.colors(
                    indicatorColor = Color.White.copy(alpha = 0.18f)
                )
            )
        }
    }

}