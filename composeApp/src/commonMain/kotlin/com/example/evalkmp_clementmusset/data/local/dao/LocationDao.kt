package com.example.evalkmp_clementmusset.data.local.dao

import com.example.evalkmp_clementmusset.data.local.entity.LocationEntity

/**
 * Contrat d'accès au stockage local des locations.
 * Abstrait l'implémentation (Room, SQLDelight, in-memory) — permet de substituer un fake en tests.
 */
interface LocationDao {

    /**
     * Retourne toutes les locations stockées localement.
     * @return Liste vide si le cache est vide.
     */
    suspend fun getAll(): List<LocationEntity>

    /**
     * Retourne une location par son identifiant, ou null si absente du cache.
     * @param id Identifiant de la location recherchée.
     */
    suspend fun getById(id: Int): LocationEntity?

    /**
     * Insère ou remplace les locations données dans le cache local.
     * @param locations Liste des entities à persister.
     */
    suspend fun insertAll(locations: List<LocationEntity>)
}
