package com.example.evalkmp_clementmusset

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.evalkmp_clementmusset.presentation.designsystem.AppTheme
import com.example.evalkmp_clementmusset.presentation.locationdetail.LocationDetailScreen
import com.example.evalkmp_clementmusset.presentation.locationdetail.LocationDetailUiAction
import com.example.evalkmp_clementmusset.presentation.locationdetail.LocationDetailViewModel
import com.example.evalkmp_clementmusset.presentation.locationlist.LocationListScreen
import com.example.evalkmp_clementmusset.presentation.locationlist.LocationListUiAction
import com.example.evalkmp_clementmusset.presentation.locationlist.LocationListViewModel
import com.example.evalkmp_clementmusset.presentation.navigation.Screen
import org.koin.compose.viewmodel.koinViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        setContent {
            AppTheme {
                AppNavigation()
            }
        }
    }
}

@Composable
private fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Screen.LocationList.route()) {
        composable(Screen.ROUTE_LIST) {
            val viewModel: LocationListViewModel = koinViewModel()
            val state by viewModel.state.collectAsState()
            LocationListScreen(
                state = state,
                onAction = { action ->
                    viewModel.onAction(action)
                    if (action is LocationListUiAction.OnLocationClick) {
                        navController.navigate(Screen.LocationDetail(action.locationId).route())
                    }
                }
            )
        }

        composable(Screen.ROUTE_DETAIL_PATTERN) { backStackEntry ->
            val locationId = backStackEntry.arguments
                ?.getString("locationId")?.toIntOrNull() ?: return@composable
            val viewModel: LocationDetailViewModel = koinViewModel(
                key = locationId.toString()
            )
            androidx.compose.runtime.LaunchedEffect(locationId) {
                viewModel.onAction(LocationDetailUiAction.LoadLocation(locationId))
            }
            val state by viewModel.state.collectAsState()
            LocationDetailScreen(
                state = state,
                onAction = { action ->
                    when (action) {
                        is LocationDetailUiAction.NavigateBack -> navController.popBackStack()
                        else -> viewModel.onAction(action)
                    }
                }
            )
        }
    }
}
