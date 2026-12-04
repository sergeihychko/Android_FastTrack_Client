package com.example.myfasttrackapp.data

import java.util.Date

data class Heartrate(
    val ID: Int,
    val actualDate: Date,
    val rate: String,
    val userID: Int
)
