package com.example.evalkmp_clementmusset.data.remote.service

import com.example.evalkmp_clementmusset.data.remote.dto.LocationDto
import com.example.evalkmp_clementmusset.data.remote.dto.LocationListResponseDto

/**
 * Contrat du service réseau pour l'API Rick & Morty.
 * Abstrait les détails Ktor — permet de substituer un fake en tests.
 */
interface LocationService {

    /**
     * Récupère la liste paginée des locations depuis l'API.
     * @return [LocationListResponseDto] contenant les résultats et les infos de pagination.
     */
    suspend fun fetchLocations(): LocationListResponseDto

    /**
     * Récupère le détail d'une location par son identifiant.
     * @param id Identifiant unique de la location.
     * @return [LocationDto] correspondant à l'id demandé.
     */
    suspend fun fetchLocationById(id: Int): LocationDto
}
