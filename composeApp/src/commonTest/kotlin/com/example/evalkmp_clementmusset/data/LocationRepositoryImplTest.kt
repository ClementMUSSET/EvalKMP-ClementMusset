package com.example.evalkmp_clementmusset.data

import com.example.evalkmp_clementmusset.data.local.entity.LocationEntity
import com.example.evalkmp_clementmusset.data.remote.dto.LocationDto
import com.example.evalkmp_clementmusset.data.repository.LocationRepositoryImpl
import com.example.evalkmp_clementmusset.fakes.FakeLocationDao
import com.example.evalkmp_clementmusset.fakes.FakeLocationService
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

/**
 * Vérifie la stratégie cache-first de [LocationRepositoryImpl].
 * Critère : CRIT-DMA-D2-SF-4
 */
class LocationRepositoryImplTest {

    // ── Cache non vide → données locales, réseau non appelé ──────────────────

    @Test
    fun `getLocations should return cached data without calling remote`() = runTest {
        val cached = listOf(LocationEntity(1, "Earth", "Planet", "C-137", 5))
        val dao = FakeLocationDao(initialEntities = cached)
        val service = FakeLocationService()
        val repo = LocationRepositoryImpl(service, dao)

        val result = repo.getLocations()

        assertTrue(result.isSuccess)
        assertEquals(1, result.getOrThrow().size)
        assertEquals(0, service.callCount) // réseau non sollicité
    }

    // ── Cache vide → appel réseau + mise en cache ─────────────────────────────

    @Test
    fun `getLocations should fetch remote and cache result when local is empty`() = runTest {
        val dto = LocationDto(
            id = 1, name = "Earth", type = "Planet", dimension = "C-137",
            residents = listOf("r1", "r2"), url = "url", created = "created"
        )
        val dao = FakeLocationDao()
        val service = FakeLocationService(response = listOf(dto))
        val repo = LocationRepositoryImpl(service, dao)

        val result = repo.getLocations()

        assertTrue(result.isSuccess)
        assertEquals(1, service.callCount)
        assertEquals(1, dao.insertedCount)
        assertEquals(2, result.getOrThrow().first().residentCount)
    }

    // ── Erreur réseau + cache disponible → fallback ───────────────────────────

    @Test
    fun `getLocations should fallback to local cache on network error`() = runTest {
        val cached = listOf(LocationEntity(1, "Earth", "Planet", "C-137", 3))
        val dao = FakeLocationDao(initialEntities = cached)
        val service = FakeLocationService(shouldThrow = true)
        val repo = LocationRepositoryImpl(service, dao)

        val result = repo.getLocations()

        assertTrue(result.isSuccess)
        assertEquals("Earth", result.getOrThrow().first().name)
    }

    // ── Erreur réseau + cache vide → failure ──────────────────────────────────

    @Test
    fun `getLocations should return failure when network fails and cache is empty`() = runTest {
        val dao = FakeLocationDao()
        val service = FakeLocationService(shouldThrow = true)
        val repo = LocationRepositoryImpl(service, dao)

        val result = repo.getLocations()

        assertTrue(result.isFailure)
    }

    // ── getLocationById cache-hit ─────────────────────────────────────────────

    @Test
    fun `getLocationById should return cached entity without network call`() = runTest {
        val cached = listOf(LocationEntity(42, "Citadel", "Space station", "unknown", 204))
        val dao = FakeLocationDao(initialEntities = cached)
        val service = FakeLocationService()
        val repo = LocationRepositoryImpl(service, dao)

        val result = repo.getLocationById(42)

        assertTrue(result.isSuccess)
        assertEquals("Citadel", result.getOrThrow().name)
        assertEquals(0, service.callCount)
    }
}
