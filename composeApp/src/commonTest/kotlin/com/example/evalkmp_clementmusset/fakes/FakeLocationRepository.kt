package com.example.evalkmp_clementmusset.fakes

import com.example.evalkmp_clementmusset.domain.model.Location
import com.example.evalkmp_clementmusset.domain.repository.LocationRepository

class FakeLocationRepository(
    private val locationsResult: Result<List<Location>> = Result.success(emptyList()),
    private val detailResult: (Int) -> Result<Location> = {
        Result.failure(NoSuchElementException("Location $it introuvable"))
    }
) : LocationRepository {
    override suspend fun getLocations(): Result<List<Location>> = locationsResult
    override suspend fun getLocationById(id: Int): Result<Location> = detailResult(id)
}
