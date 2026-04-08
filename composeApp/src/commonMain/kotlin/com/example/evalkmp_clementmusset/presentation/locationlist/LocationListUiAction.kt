package com.example.evalkmp_clementmusset.presentation.locationlist

sealed interface LocationListUiAction {
    data object LoadLocations : LocationListUiAction
    data class OnLocationClick(val locationId: Int) : LocationListUiAction
    data object DismissError : LocationListUiAction
}
