package com.example.evalkmp_clementmusset.data.remote.service

import com.example.evalkmp_clementmusset.data.remote.dto.LocationDto
import com.example.evalkmp_clementmusset.data.remote.dto.LocationListResponseDto
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get

private const val BASE_URL = "https://rickandmortyapi.com/api"

/**
 * Implémentation de [LocationService] utilisant Ktor pour interroger l'API Rick & Morty.
 * @param client Client Ktor configuré avec ContentNegotiation JSON.
 */
class LocationServiceImpl(private val client: HttpClient) : LocationService {

    override suspend fun fetchLocations(): LocationListResponseDto =
        client.get("$BASE_URL/location").body()

    override suspend fun fetchLocationById(id: Int): LocationDto =
        client.get("$BASE_URL/location/$id").body()
}
