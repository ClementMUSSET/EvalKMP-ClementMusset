package com.example.evalkmp_clementmusset.theory

import app.cash.turbine.test
import com.example.evalkmp_clementmusset.domain.model.Location
import com.example.evalkmp_clementmusset.fakes.FakeLocationRepository
import com.example.evalkmp_clementmusset.fakes.FakeSoundManager
import com.example.evalkmp_clementmusset.presentation.locationlist.LocationListUiAction
import com.example.evalkmp_clementmusset.presentation.locationlist.LocationListUiState
import com.example.evalkmp_clementmusset.presentation.locationlist.LocationListViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue

/**
 * S-3 — Théorie : couche Presentation (MVI / UDF).
 *
 * Démontre les quatre principes du pattern MVI avec flux unidirectionnel (UDF) :
 * 1. **État unique** — l'UI est entièrement décrite par [LocationListUiState].
 * 2. **Flux unidirectionnel** — seul `onAction()` modifie l'état.
 * 3. **StateFlow read-only** — le ViewModel n'expose jamais de MutableStateFlow.
 * 4. **Effets de bord isolés** — le son est joué dans le ViewModel, jamais dans l'UI.
 */
@OptIn(ExperimentalCoroutinesApi::class)
class S3_PresentationLayerTest {

    private val testDispatcher = StandardTestDispatcher()

    @BeforeTest
    fun setUp() { Dispatchers.setMain(testDispatcher) }

    @AfterTest
    fun tearDown() { Dispatchers.resetMain() }

    // ── Principe 1 : état unique ──────────────────────────────────────────────

    @Test
    fun `UiState is the single source of truth for the UI`() = runTest {
        val locations = listOf(
            Location(1, "Earth (C-137)", "Planet", "Dimension C-137", 27),
            Location(2, "Abadango", "Cluster", "unknown", 1)
        )
        val vm = buildViewModel(locations = locations)

        vm.state.test {
            val state = awaitItem()
            // L'UI n'a besoin que de state — aucune autre source de données
            assertFalse(state.isLoading)
            assertNull(state.error)
            assertEquals(2, state.locations.size)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `UiState error field is set when repository fails`() = runTest {
        val vm = buildViewModel(error = Exception("Timeout"))

        vm.state.test {
            val state = awaitItem()
            assertNotNull(state.error)
            assertFalse(state.isLoading)
            cancelAndIgnoreRemainingEvents()
        }
    }

    // ── Principe 2 : flux unidirectionnel ─────────────────────────────────────

    @Test
    fun `UDF cycle - OnLocationClick action flows through ViewModel to UiState`() = runTest {
        val vm = buildViewModel()
        // Action → ViewModel → UiState (flux unidirectionnel)
        vm.onAction(LocationListUiAction.OnLocationClick(locationId = 7))
        assertEquals(7, vm.state.value.selectedLocationId)
    }

    @Test
    fun `UDF cycle - DismissError action clears error in UiState`() = runTest {
        val vm = buildViewModel(error = Exception("err"))
        testDispatcher.scheduler.advanceUntilIdle()

        vm.onAction(LocationListUiAction.DismissError)

        assertNull(vm.state.value.error)
    }

    @Test
    fun `UDF cycle - multiple sequential actions each produce a distinct state`() = runTest {
        val vm = buildViewModel()
        vm.onAction(LocationListUiAction.OnLocationClick(locationId = 1))
        assertEquals(1, vm.state.value.selectedLocationId)

        vm.onAction(LocationListUiAction.OnLocationClick(locationId = 2))
        assertEquals(2, vm.state.value.selectedLocationId)
    }

    // ── Principe 3 : StateFlow read-only exposé ───────────────────────────────

    @Test
    fun `ViewModel exposes StateFlow not MutableStateFlow`() {
        val vm = buildViewModel()
        // StateFlow<UiState> est le type exposé — MutableStateFlow est privé
        val exposedState: StateFlow<LocationListUiState> = vm.state
        assertNotNull(exposedState.value)
    }

    // ── Principe 4 : effets de bord isolés dans le ViewModel ──────────────────

    @Test
    fun `side effect - sound is played in ViewModel not in UI`() = runTest {
        val soundManager = FakeSoundManager()
        val vm = LocationListViewModel(
            repository = FakeLocationRepository(),
            soundManager = soundManager
        )
        // Le Screen appelle onAction — le son est joué dans le ViewModel
        vm.onAction(LocationListUiAction.OnLocationClick(locationId = 1))
        assertEquals(1, soundManager.playCount)
    }

    @Test
    fun `side effect - sound is played once per click regardless of state`() = runTest {
        val soundManager = FakeSoundManager()
        val vm = LocationListViewModel(
            repository = FakeLocationRepository(),
            soundManager = soundManager
        )
        repeat(3) { vm.onAction(LocationListUiAction.OnLocationClick(locationId = it)) }
        assertEquals(3, soundManager.playCount)
    }

    // ── Helper ────────────────────────────────────────────────────────────────

    private fun buildViewModel(
        locations: List<Location> = emptyList(),
        error: Exception? = null
    ): LocationListViewModel {
        val result = if (error != null) Result.failure(error) else Result.success(locations)
        return LocationListViewModel(
            repository = FakeLocationRepository(locationsResult = result),
            soundManager = FakeSoundManager()
        )
    }
}
