package com.example.evalkmp_clementmusset.data

import com.example.evalkmp_clementmusset.data.local.entity.LocationEntity
import com.example.evalkmp_clementmusset.data.mapper.toDomain
import com.example.evalkmp_clementmusset.data.mapper.toEntity
import com.example.evalkmp_clementmusset.data.remote.dto.LocationDto
import com.example.evalkmp_clementmusset.domain.model.Location
import kotlin.test.Test
import kotlin.test.assertEquals

/**
 * Vérifie les trois directions de mapping de la couche Data.
 * Critère : CRIT-DMA-D2-SF-4
 */
class LocationMapperTest {

    // ── Dto → Domain ─────────────────────────────────────────────────────────

    @Test
    fun `LocationDto toDomain should derive residentCount from residents list size`() {
        val dto = LocationDto(
            id = 1,
            name = "Earth (C-137)",
            type = "Planet",
            dimension = "Dimension C-137",
            residents = listOf("url1", "url2", "url3"),
            url = "https://rickandmortyapi.com/api/location/1",
            created = "2017-11-10T12:42:04.162Z"
        )
        val domain = dto.toDomain()
        assertEquals(3, domain.residentCount)
        assertEquals("Earth (C-137)", domain.name)
        assertEquals("Planet", domain.type)
        assertEquals("Dimension C-137", domain.dimension)
        assertEquals(1, domain.id)
    }

    @Test
    fun `LocationDto toDomain with empty residents should give residentCount zero`() {
        val dto = LocationDto(
            id = 2, name = "Abadango", type = "Cluster",
            dimension = "unknown", residents = emptyList(),
            url = "", created = ""
        )
        assertEquals(0, dto.toDomain().residentCount)
    }

    // ── Entity → Domain ───────────────────────────────────────────────────────

    @Test
    fun `LocationEntity toDomain should map all fields correctly`() {
        val entity = LocationEntity(3, "Citadel of Ricks", "Space station", "unknown", 204)
        val domain = entity.toDomain()
        assertEquals(3, domain.id)
        assertEquals("Citadel of Ricks", domain.name)
        assertEquals("Space station", domain.type)
        assertEquals("unknown", domain.dimension)
        assertEquals(204, domain.residentCount)
    }

    // ── Domain → Entity → Domain (aller-retour) ───────────────────────────────

    @Test
    fun `Location toEntity then toDomain should preserve all fields`() {
        val original = Location(1, "Earth", "Planet", "C-137", 27)
        val roundTrip = original.toEntity().toDomain()
        assertEquals(original, roundTrip)
    }

    // ── Dto → Entity ──────────────────────────────────────────────────────────

    @Test
    fun `LocationDto toEntity should derive residentCount from residents size`() {
        val dto = LocationDto(
            id = 5, name = "Anatomy Park", type = "Microverse",
            dimension = "Dimension C-137",
            residents = listOf("r1", "r2", "r3", "r4", "r5"),
            url = "", created = ""
        )
        val entity = dto.toEntity()
        assertEquals(5, entity.residentCount)
        assertEquals("Anatomy Park", entity.name)
    }
}
