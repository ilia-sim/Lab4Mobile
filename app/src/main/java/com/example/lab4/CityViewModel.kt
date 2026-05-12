package com.example.lab4

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class CityViewModel : ViewModel() {
    var currentTab by mutableStateOf(BottomNavItem.COFFEE.route)
        private set

    fun updateTab(route: String) {
        currentTab = route
    }
}
