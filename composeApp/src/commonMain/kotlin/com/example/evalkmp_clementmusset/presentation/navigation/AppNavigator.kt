package com.example.evalkmp_clementmusset.presentation.navigation

sealed class Screen {
    data object LocationList : Screen()
    data class LocationDetail(val locationId: Int) : Screen()
}
