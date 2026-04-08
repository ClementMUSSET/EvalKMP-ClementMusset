package com.example.evalkmp_clementmusset.theory

import com.example.evalkmp_clementmusset.domain.model.Location
import com.example.evalkmp_clementmusset.fakes.FakeLocationRepository
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotEquals
import kotlin.test.assertTrue

/**
 * S-1 — Théorie : couche Domain.
 *
 * Démontre que le Domain est indépendant de toute couche externe :
 * - [Location] est un pur modèle métier (data class, pas d'import réseau/UI/DB).
 * - [LocationRepository] définit un contrat que n'importe quelle implémentation peut satisfaire.
 * - Les comportements attendus (égalité, copie, contrat) fonctionnent sans infrastructure.
 */
class S1_DomainLayerTest {

    // ── Location : pur modèle métier ──────────────────────────────────────────

    @Test
    fun `Location equality is structural - two instances with same data are equal`() {
        val a = Location(1, "Earth (C-137)", "Planet", "Dimension C-137", 27)
        val b = Location(1, "Earth (C-137)", "Planet", "Dimension C-137", 27)
        assertEquals(a, b)
    }

    @Test
    fun `Location copy preserves unmodified fields`() {
        val original = Location(1, "Earth (C-137)", "Planet", "Dimension C-137", 27)
        val renamed = original.copy(name = "Earth (Replacement)")
        assertEquals(original.id, renamed.id)
        assertEquals(original.type, renamed.type)
        assertNotEquals(original.name, renamed.name)
    }

    @Test
    fun `Location with different id are not equal`() {
        val a = Location(1, "Earth", "Planet", "C-137", 10)
        val b = Location(2, "Earth", "Planet", "C-137", 10)
        assertNotEquals(a, b)
    }

    // ── LocationRepository : contrat découplé de l'infrastructure ─────────────

    @Test
    fun `LocationRepository contract is fulfilled by any implementation`() = runTest {
        // Un Fake suffit — aucune infrastructure (Ktor, Room) requise
        val repo = FakeLocationRepository(
            locationsResult = Result.success(
                listOf(Location(1, "Earth", "Planet", "C-137", 27))
            )
        )
        val result = repo.getLocations()
        assertTrue(result.isSuccess)
        assertEquals(1, result.getOrThrow().size)
    }

    @Test
    fun `LocationRepository getLocationById returns failure for unknown id`() = runTest {
        val repo = FakeLocationRepository()
        val result = repo.getLocationById(999)
        assertTrue(result.isFailure)
    }

    @Test
    fun `LocationRepository getLocations returns empty list when no data`() = runTest {
        val repo = FakeLocationRepository(locationsResult = Result.success(emptyList()))
        val result = repo.getLocations()
        assertTrue(result.isSuccess)
        assertTrue(result.getOrThrow().isEmpty())
    }
}
