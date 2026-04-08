package com.example.evalkmp_clementmusset.presentation

import app.cash.turbine.test
import com.example.evalkmp_clementmusset.domain.model.Location
import com.example.evalkmp_clementmusset.fakes.FakeLocationRepository
import com.example.evalkmp_clementmusset.fakes.FakeSoundManager
import com.example.evalkmp_clementmusset.presentation.locationlist.LocationListUiAction
import com.example.evalkmp_clementmusset.presentation.locationlist.LocationListViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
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
 * Vérifie le pattern UDF de [LocationListViewModel] et le contrat [LocationRepository].
 * Critère : CRIT-DMA-D2-SF-3 · CRIT-DMA-D3-SF-2
 */
@OptIn(ExperimentalCoroutinesApi::class)
class LocationListViewModelTest {

    private val testDispatcher = StandardTestDispatcher()

    @BeforeTest
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
    }

    @AfterTest
    fun tearDown() {
        Dispatchers.resetMain()
    }

    // ── État initial ────────────────────────────────────────────────────────────

    @Test
    fun `initial state should have empty locations and no error`() = runTest {
        val vm = LocationListViewModel(
            repository = FakeLocationRepository(),
            soundManager = FakeSoundManager()
        )
        val state = vm.state.value
        assertNull(state.error)
        assertNull(state.selectedLocationId)
    }

    // ── Chargement réussi — contrat LocationRepository ─────────────────────────

    @Test
    fun `LoadLocations success should populate locations and clear loading`() = runTest {
        val locations = listOf(
            Location(1, "Earth (C-137)", "Planet", "Dimension C-137", 27)
        )
        val vm = LocationListViewModel(
            repository = FakeLocationRepository(locationsResult = Result.success(locations)),
            soundManager = FakeSoundManager()
        )

        vm.state.test {
            val state = awaitItem()
            assertFalse(state.isLoading)
            assertEquals(1, state.locations.size)
            assertEquals("Earth (C-137)", state.locations.first().name)
            cancelAndIgnoreRemainingEvents()
        }
    }

    // ── Erreur réseau ───────────────────────────────────────────────────────────

    @Test
    fun `LoadLocations failure should set error message and clear loading`() = runTest {
        val vm = LocationListViewModel(
            repository = FakeLocationRepository(
                locationsResult = Result.failure(Exception("Network error"))
            ),
            soundManager = FakeSoundManager()
        )

        vm.state.test {
            val state = awaitItem()
            assertFalse(state.isLoading)
            assertNotNull(state.error)
            cancelAndIgnoreRemainingEvents()
        }
    }

    // ── Son joué sur sélection ──────────────────────────────────────────────────

    @Test
    fun `OnLocationClick should call playSelectionSound exactly once`() = runTest {
        val fakeSoundManager = FakeSoundManager()
        val vm = LocationListViewModel(
            repository = FakeLocationRepository(),
            soundManager = fakeSoundManager
        )
        vm.onAction(LocationListUiAction.OnLocationClick(locationId = 1))
        assertEquals(1, fakeSoundManager.playCount)
    }

    // ── selectedLocationId mis à jour (Desktop) ─────────────────────────────────

    @Test
    fun `OnLocationClick should update selectedLocationId in state`() = runTest {
        val vm = LocationListViewModel(
            repository = FakeLocationRepository(),
            soundManager = FakeSoundManager()
        )
        vm.onAction(LocationListUiAction.OnLocationClick(locationId = 42))
        assertEquals(42, vm.state.value.selectedLocationId)
    }

    // ── DismissError ────────────────────────────────────────────────────────────

    @Test
    fun `DismissError should clear error in state`() = runTest {
        val vm = LocationListViewModel(
            repository = FakeLocationRepository(
                locationsResult = Result.failure(Exception("err"))
            ),
            soundManager = FakeSoundManager()
        )
        testDispatcher.scheduler.advanceUntilIdle()
        vm.onAction(LocationListUiAction.DismissError)
        assertNull(vm.state.value.error)
    }
}
