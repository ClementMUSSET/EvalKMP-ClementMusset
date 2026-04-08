package com.example.evalkmp_clementmusset.data.repository

import com.example.evalkmp_clementmusset.data.local.dao.LocationDao
import com.example.evalkmp_clementmusset.data.mapper.toDomain
import com.example.evalkmp_clementmusset.data.mapper.toEntity
import com.example.evalkmp_clementmusset.data.remote.service.LocationService
import com.example.evalkmp_clementmusset.domain.model.Location
import com.example.evalkmp_clementmusset.domain.repository.LocationRepository

/**
 * Implémentation de [LocationRepository] avec stratégie cache-first.
 *
 * Stratégie de fetch pour [getLocations] :
 * 1. Lire le cache local via [LocationDao] — retourner immédiatement si non vide.
 * 2. Cache vide → appel réseau via [LocationService], mise en cache, retour données distantes.
 * 3. Erreur réseau et cache disponible → fallback sur le cache local.
 * 4. Erreur réseau et cache vide → propager l'exception dans un [Result.failure].
 *
 * @param service Service réseau Ktor pointant sur l'API Rick & Morty.
 * @param dao DAO responsable du stockage local des locations.
 */
class LocationRepositoryImpl(
    private val service: LocationService,
    private val dao: LocationDao
) : LocationRepository {

    override suspend fun getLocations(): Result<List<Location>> {
        val cached = dao.getAll()
        if (cached.isNotEmpty()) {
            return Result.success(cached.map { it.toDomain() })
        }
        return fetchAllFromNetworkWithFallback()
    }

    override suspend fun getLocationById(id: Int): Result<Location> {
        val cached = dao.getById(id)
        if (cached != null) {
            return Result.success(cached.toDomain())
        }
        return fetchOneFromNetwork(id)
    }

    // ── Helpers privés ───────────────────────────────────────────────────────

    /** Appelle le réseau, met en cache, et retombe sur le cache local en cas d'erreur. */
    private suspend fun fetchAllFromNetworkWithFallback(): Result<List<Location>> =
        try {
            val entities = service.fetchLocations().results.map { it.toEntity() }
            dao.insertAll(entities)
            Result.success(entities.map { it.toDomain() })
        } catch (e: Exception) {
            val fallback = dao.getAll()
            if (fallback.isNotEmpty()) Result.success(fallback.map { it.toDomain() })
            else Result.failure(e)
        }

    /** Récupère une seule location depuis le réseau et la met en cache. */
    private suspend fun fetchOneFromNetwork(id: Int): Result<Location> =
        try {
            val dto = service.fetchLocationById(id)
            dao.insertAll(listOf(dto.toEntity()))
            Result.success(dto.toDomain())
        } catch (e: Exception) {
            Result.failure(e)
        }
}
