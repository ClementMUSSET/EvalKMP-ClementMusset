package com.example.evalkmp_clementmusset.data.local.dao

import com.example.evalkmp_clementmusset.data.local.entity.LocationEntity

// Stub temporaire — remplacer par l'implémentation Room/SQLDelight
class InMemoryLocationDao : LocationDao {
    private val cache = mutableListOf<LocationEntity>()

    override suspend fun getAll(): List<LocationEntity> = cache.toList()

    override suspend fun getById(id: Int): LocationEntity? = cache.find { it.id == id }

    override suspend fun insertAll(locations: List<LocationEntity>) {
        cache.addAll(locations)
    }
}
