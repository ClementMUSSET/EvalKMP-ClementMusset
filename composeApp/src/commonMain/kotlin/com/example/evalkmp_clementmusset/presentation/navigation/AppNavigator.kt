package com.example.evalkmp_clementmusset.presentation.navigation

/**
 * Source de vérité unique pour les routes de navigation.
 *
 * Centralise les chaînes de route pour éviter les strings hardcodées dispersées dans
 * MainActivity et garantir la cohérence entre `startDestination` et les `composable()`.
 * La navigation Desktop n'utilise pas ces routes — elle passe par [LocationListUiState.selectedLocationId].
 */
sealed class Screen {
    data object LocationList : Screen()
    data class LocationDetail(val locationId: Int) : Screen()

    /** Route utilisée par le NavHost Android. */
    fun route(): String = when (this) {
        is LocationList -> ROUTE_LIST
        is LocationDetail -> "$ROUTE_DETAIL/$locationId"
    }

    companion object {
        const val ROUTE_LIST = "location_list"
        const val ROUTE_DETAIL = "location_detail"
        const val ROUTE_DETAIL_PATTERN = "$ROUTE_DETAIL/{locationId}"
    }
}
