package com.example.evalkmp_clementmusset.presentation.locationdetail

sealed interface LocationDetailUiAction {
    data class LoadLocation(val locationId: Int) : LocationDetailUiAction
    data object NavigateBack : LocationDetailUiAction
}
