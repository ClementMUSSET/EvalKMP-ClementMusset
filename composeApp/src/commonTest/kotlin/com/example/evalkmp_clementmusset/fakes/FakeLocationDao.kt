package com.example.evalkmp_clementmusset.fakes

import com.example.evalkmp_clementmusset.data.local.dao.LocationDao
import com.example.evalkmp_clementmusset.data.local.entity.LocationEntity

class FakeLocationDao(
    initialEntities: List<LocationEntity> = emptyList()
) : LocationDao {
    var insertedCount = 0
    private val entities = initialEntities.toMutableList()

    override suspend fun getAll(): List<LocationEntity> = entities.toList()

    override suspend fun getById(id: Int): LocationEntity? = entities.find { it.id == id }

    override suspend fun insertAll(locations: List<LocationEntity>) {
        entities.addAll(locations)
        insertedCount += locations.size
    }
}
