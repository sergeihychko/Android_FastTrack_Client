package com.example.myfasttrackapp.data

import java.util.Date

data class Days (
    val ID: Int,
    val name: String,
    val userID: Int,
    val actualDate: Date,
    val meal1: Int,
    val meal2: Int,
    val meal3: Int,
    val meal4: Int,
    val meal5: Int
)