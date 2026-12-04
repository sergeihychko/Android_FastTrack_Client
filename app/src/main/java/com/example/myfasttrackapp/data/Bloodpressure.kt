package com.example.myfasttrackapp.data

import java.util.Date

data class Bloodpressure (
    val ID: Int,
    val actualDate: Date,
    val systolic: String,
    val diastolic: String,
    val userID: Int
)
