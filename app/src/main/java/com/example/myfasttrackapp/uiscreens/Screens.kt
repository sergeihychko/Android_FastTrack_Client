package com.example.myfasttrackapp.uiscreens

sealed class Screens(val screen: String) {
    data object Login : Screens("login")
    data object Home : Screens("home")
    data object Days : Screens("days")
    data object Reports : Screens("reports")
    data object Profile : Screens("profile")
}