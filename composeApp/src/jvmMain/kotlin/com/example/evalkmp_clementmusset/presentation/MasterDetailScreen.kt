package com.example.evalkmp_clementmusset.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.evalkmp_clementmusset.presentation.locationdetail.LocationDetailScreen
import com.example.evalkmp_clementmusset.presentation.locationdetail.LocationDetailUiAction
import com.example.evalkmp_clementmusset.presentation.locationdetail.LocationDetailViewModel
import com.example.evalkmp_clementmusset.presentation.locationlist.LocationListScreen
import com.example.evalkmp_clementmusset.presentation.locationlist.LocationListViewModel
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun MasterDetailScreen(modifier: Modifier = Modifier) {
    val listViewModel: LocationListViewModel = koinViewModel()
    val listState by listViewModel.state.collectAsState()

    val detailViewModel: LocationDetailViewModel = koinViewModel()
    val detailState by detailViewModel.state.collectAsState()

    // Pont entre les deux ViewModels : quand la sélection change dans la liste,
    // on déclenche le chargement du détail sans NavController ni callback explicite.
    LaunchedEffect(listState.selectedLocationId) {
        listState.selectedLocationId?.let { id ->
            detailViewModel.onAction(LocationDetailUiAction.LoadLocation(id))
        }
    }

    Row(modifier = modifier.fillMaxSize()) {
        LocationListScreen(
            state = listState,
            onAction = listViewModel::onAction,
            modifier = Modifier.weight(1f)
        )
        Box(
            modifier = Modifier
                .fillMaxHeight()
                .width(1.dp)
                .background(MaterialTheme.colorScheme.outlineVariant)
        )
        LocationDetailScreen(
            state = detailState,
            onAction = { action ->
                // La navigation est déléguée à l'appelant (NavHost Android / MasterDetailScreen Desktop)
                if (action !is LocationDetailUiAction.NavigateBack) {
                    detailViewModel.onAction(action)
                }
            },
            modifier = Modifier.weight(2f),
            showBackButton = false
        )
    }
}
