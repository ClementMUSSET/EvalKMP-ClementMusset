package com.example.evalkmp_clementmusset.fakes

import com.example.evalkmp_clementmusset.data.remote.dto.LocationDto
import com.example.evalkmp_clementmusset.data.remote.dto.LocationListResponseDto
import com.example.evalkmp_clementmusset.data.remote.service.LocationService

class FakeLocationService(
    private val response: List<LocationDto> = emptyList(),
    private val shouldThrow: Boolean = false
) : LocationService {
    var callCount = 0

    override suspend fun fetchLocations(): LocationListResponseDto {
        callCount++
        if (shouldThrow) throw Exception("Network error")
        return LocationListResponseDto(results = response)
    }

    override suspend fun fetchLocationById(id: Int): LocationDto {
        if (shouldThrow) throw Exception("Network error")
        return response.first { it.id == id }
    }
}
