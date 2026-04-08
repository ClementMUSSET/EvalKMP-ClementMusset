package com.example.evalkmp_clementmusset.presentation.locationlist

import com.example.evalkmp_clementmusset.domain.model.Location

data class LocationListUiState(
    val locations: List<Location> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val selectedLocationId: Int? = null
)
