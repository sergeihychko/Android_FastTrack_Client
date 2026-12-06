package com.example.myfasttrackapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.paint
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.myfasttrackapp.ui.theme.MyFastTrackAppTheme
import com.example.myfasttrackapp.uiscreens.DaysScreen
import com.example.myfasttrackapp.uiscreens.HomeScreen
import com.example.myfasttrackapp.uiscreens.LoginScreen
import com.example.myfasttrackapp.uiscreens.ProfileScreen
import com.example.myfasttrackapp.uiscreens.ReportsScreen

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyFastTrackAppTheme {
                Box(modifier = Modifier
                    .fillMaxSize()
                    .paint(
                        painterResource(id = R.drawable.ft_background),
                        contentScale = ContentScale.FillBounds
                    )
                ){
                    val navController = rememberNavController()
                    NavGraph(navController)


                }
            }
        }
    }
}


@Composable
fun NavGraph(navController: NavHostController){
    NavHost(navController = navController, startDestination = "login"  ) {
        composable("login"){
            LoginScreen(onLoginSuccess = {
                navController.navigate("home"){
                    popUpTo(0)
                }
            })
        }
        composable("home") {
            HomeScreen()
        }
        composable("days") {
            DaysScreen()
        }
        composable("reports") {
            ReportsScreen()
        }
        composable("profile") {
            ProfileScreen()
        }
    }
}
