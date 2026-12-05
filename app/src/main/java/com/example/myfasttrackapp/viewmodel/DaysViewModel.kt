package com.example.myfasttrackapp.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.myfasttrackapp.data.Days

class DaysViewModel: ViewModel() {

    var displayDays = mutableStateListOf<Days>()
        private set

    fun getDays() {

    }

    fun clearDays() {
        displayDays.clear()
    }

}