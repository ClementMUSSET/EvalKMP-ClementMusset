package com.example.evalkmp_clementmusset.presentation.locationlist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.evalkmp_clementmusset.audio.SoundManager
import com.example.evalkmp_clementmusset.domain.repository.LocationRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class LocationListViewModel(
    private val repository: LocationRepository,
    private val soundManager: SoundManager
) : ViewModel() {

    private val _state = MutableStateFlow(LocationListUiState())
    val state: StateFlow<LocationListUiState> = _state.asStateFlow()

    // Chargement automatique au démarrage : l'écran liste doit toujours s'afficher rempli,
    // sans que le Screen ait à émettre une action initiale.
    init {
        onAction(LocationListUiAction.LoadLocations)
    }

    fun onAction(action: LocationListUiAction) {
        when (action) {
            is LocationListUiAction.LoadLocations -> loadLocations()
            is LocationListUiAction.OnLocationClick -> {
                soundManager.playSelectionSound()
                _state.update { it.copy(selectedLocationId = action.locationId) }
            }
            is LocationListUiAction.DismissError -> {
                _state.update { it.copy(error = null) }
            }
        }
    }

    private fun loadLocations() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, error = null) }
            repository.getLocations()
                .onSuccess { locations ->
                    _state.update { it.copy(locations = locations, isLoading = false) }
                }
                .onFailure { throwable ->
                    _state.update { it.copy(error = throwable.message ?: "Erreur inconnue", isLoading = false) }
                }
        }
    }
}
