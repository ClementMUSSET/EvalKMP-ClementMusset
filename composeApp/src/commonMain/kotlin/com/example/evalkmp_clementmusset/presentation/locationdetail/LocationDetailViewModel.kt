package com.example.evalkmp_clementmusset.presentation.locationdetail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.evalkmp_clementmusset.domain.repository.LocationRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class LocationDetailViewModel(
    private val repository: LocationRepository
) : ViewModel() {

    private val _state = MutableStateFlow(LocationDetailUiState())
    val state: StateFlow<LocationDetailUiState> = _state.asStateFlow()

    fun onAction(action: LocationDetailUiAction) {
        when (action) {
            is LocationDetailUiAction.LoadLocation -> loadLocation(action.locationId)
            // La navigation est déléguée à l'appelant (NavHost Android / MasterDetailScreen Desktop)
            is LocationDetailUiAction.NavigateBack -> Unit
        }
    }

    private fun loadLocation(id: Int) {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, error = null) }
            repository.getLocationById(id)
                .onSuccess { location ->
                    _state.update { it.copy(location = location, isLoading = false) }
                }
                .onFailure { throwable ->
                    _state.update { it.copy(error = throwable.message ?: "Erreur inconnue", isLoading = false) }
                }
        }
    }
}
