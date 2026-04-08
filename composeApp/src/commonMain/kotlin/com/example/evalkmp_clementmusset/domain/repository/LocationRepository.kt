package com.example.evalkmp_clementmusset.domain.repository

import com.example.evalkmp_clementmusset.domain.model.Location

/**
 * Contrat du repository pour les locations.
 * Définit les opérations disponibles sans exposer les détails d'implémentation
 * (réseau, base de données, cache).
 */
interface LocationRepository {

    /**
     * Retourne la liste complète des locations.
     * @return [Result.success] contenant la liste, ou [Result.failure] en cas d'erreur.
     */
    suspend fun getLocations(): Result<List<Location>>

    /**
     * Retourne le détail d'une location par son identifiant.
     * @param id Identifiant unique de la location recherchée.
     * @return [Result.success] contenant la [Location], ou [Result.failure] si introuvable.
     */
    suspend fun getLocationById(id: Int): Result<Location>
}
