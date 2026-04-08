package com.example.evalkmp_clementmusset.data.repository

import com.example.evalkmp_clementmusset.domain.model.Location
import com.example.evalkmp_clementmusset.domain.repository.LocationRepository

// Stub temporaire — remplacer par l'implémentation Ktor/Room (Critères 5 & 6)
class LocationRepositoryStub : LocationRepository {
    private val locations = listOf(
        Location(1, "Earth (C-137)", "Planet", "Dimension C-137", 27),
        Location(2, "Abadango", "Cluster", "unknown", 1),
        Location(3, "Citadel of Ricks", "Space station", "unknown", 204),
        Location(4, "Worldender's lair", "Planet", "unknown", 4),
        Location(5, "Anatomy Park", "Microverse", "Dimension C-137", 9)
    )

    override suspend fun getLocations(): Result<List<Location>> =
        Result.success(locations)

    override suspend fun getLocationById(id: Int): Result<Location> =
        locations.find { it.id == id }
            ?.let { Result.success(it) }
            ?: Result.failure(NoSuchElementException("Location $id introuvable"))
}
