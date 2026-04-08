package com.example.evalkmp_clementmusset.presentation.locationdetail

import com.example.evalkmp_clementmusset.domain.model.Location

data class LocationDetailUiState(
    val location: Location? = null,
    val isLoading: Boolean = false,
    val error: String? = null
)
