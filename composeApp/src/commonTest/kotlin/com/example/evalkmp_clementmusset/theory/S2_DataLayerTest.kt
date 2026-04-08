package com.example.evalkmp_clementmusset.theory

import com.example.evalkmp_clementmusset.data.local.entity.LocationEntity
import com.example.evalkmp_clementmusset.data.mapper.toDomain
import com.example.evalkmp_clementmusset.data.mapper.toEntity
import com.example.evalkmp_clementmusset.data.remote.dto.LocationDto
import com.example.evalkmp_clementmusset.data.repository.LocationRepositoryImpl
import com.example.evalkmp_clementmusset.domain.model.Location
import com.example.evalkmp_clementmusset.fakes.FakeLocationDao
import com.example.evalkmp_clementmusset.fakes.FakeLocationService
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue

/**
 * S-2 — Théorie : couche Data.
 *
 * Démontre les trois principes fondamentaux de la couche Data :
 * 1. **Séparation des modèles** — DTO, Entity et Domain sont des types distincts.
 * 2. **Invariant mapper** — `residentCount` est toujours dérivé de `residents.size`.
 * 3. **Stratégie cache-first** — le réseau n'est jamais appelé si le cache contient des données.
 */
class S2_DataLayerTest {

    // ── Principe 1 : séparation des modèles ───────────────────────────────────

    @Test
    fun `LocationDto is a distinct type from Location domain model`() {
        // Le compilateur garantit la séparation : on ne peut pas affecter un LocationDto
        // à une variable de type Location sans passer par le mapper.
        val dto = LocationDto(1, "Earth", "Planet", "C-137", listOf("r1"), "url", "created")
        val domain: Location = dto.toDomain()
        // Les deux objets ont les mêmes données mais sont de types différents
        assertEquals(dto.name, domain.name)
        assertEquals(dto.id, domain.id)
    }

    @Test
    fun `LocationEntity is a distinct type from Location domain model`() {
        val entity = LocationEntity(1, "Earth", "Planet", "C-137", 27)
        val domain: Location = entity.toDomain()
        assertEquals(entity.name, domain.name)
        assertEquals(entity.residentCount, domain.residentCount)
    }

    // ── Principe 2 : invariant mapper ─────────────────────────────────────────

    @Test
    fun `residentCount is always derived from residents size in Dto to Domain`() {
        val residents = listOf("url1", "url2", "url3", "url4", "url5")
        val dto = LocationDto(1, "Earth", "Planet", "C-137", residents, "url", "created")
        assertEquals(residents.size, dto.toDomain().residentCount)
    }

    @Test
    fun `residentCount is always derived from residents size in Dto to Entity`() {
        val residents = listOf("url1", "url2")
        val dto = LocationDto(1, "Earth", "Planet", "C-137", residents, "url", "created")
        assertEquals(residents.size, dto.toEntity().residentCount)
    }

    @Test
    fun `mapper round-trip Domain to Entity to Domain preserves all data`() {
        val original = Location(7, "Citadel of Ricks", "Space station", "unknown", 204)
        assertEquals(original, original.toEntity().toDomain())
    }

    // ── Principe 3 : stratégie cache-first ────────────────────────────────────

    @Test
    fun `cache-first strategy never calls network when cache is populated`() = runTest {
        val service = FakeLocationService()
        val dao = FakeLocationDao(
            initialEntities = listOf(LocationEntity(1, "Earth", "Planet", "C-137", 5))
        )
        val repo = LocationRepositoryImpl(service, dao)

        repo.getLocations()

        assertEquals(0, service.callCount, "Le réseau ne doit pas être appelé si le cache est non vide")
    }

    @Test
    fun `cache-first strategy populates cache after network call`() = runTest {
        val dto = LocationDto(1, "Earth", "Planet", "C-137", listOf("r1", "r2"), "url", "c")
        val service = FakeLocationService(response = listOf(dto))
        val dao = FakeLocationDao()
        val repo = LocationRepositoryImpl(service, dao)

        repo.getLocations()

        assertEquals(1, service.callCount)
        assertEquals(1, dao.insertedCount, "Les données réseau doivent être mises en cache")
    }

    @Test
    fun `cache-first strategy returns cached data on network failure`() = runTest {
        val dao = FakeLocationDao(
            initialEntities = listOf(LocationEntity(1, "Earth", "Planet", "C-137", 3))
        )
        val service = FakeLocationService(shouldThrow = true)
        val repo = LocationRepositoryImpl(service, dao)

        val result = repo.getLocations()

        assertTrue(result.isSuccess, "Le fallback cache doit être retourné en cas d'erreur réseau")
    }
}
