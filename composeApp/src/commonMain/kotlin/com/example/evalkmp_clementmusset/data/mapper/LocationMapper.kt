package com.example.evalkmp_clementmusset.data.mapper

import com.example.evalkmp_clementmusset.data.local.entity.LocationEntity
import com.example.evalkmp_clementmusset.data.remote.dto.LocationDto
import com.example.evalkmp_clementmusset.domain.model.Location

// ── Dto → Domain ─────────────────────────────────────────────────────────────
// residents est une List<String> d'URLs dans l'API Rick & Morty.
// On ne stocke que le count — les URLs individuelles ne sont jamais utilisées dans l'app.
fun LocationDto.toDomain(): Location = Location(
    id = id,
    name = name,
    type = type,
    dimension = dimension,
    residentCount = residents.size
)

// ── Dto → Entity ─────────────────────────────────────────────────────────────
fun LocationDto.toEntity(): LocationEntity = LocationEntity(
    id = id,
    name = name,
    type = type,
    dimension = dimension,
    residentCount = residents.size
)

// ── Entity → Domain ───────────────────────────────────────────────────────────
fun LocationEntity.toDomain(): Location = Location(
    id = id,
    name = name,
    type = type,
    dimension = dimension,
    residentCount = residentCount
)

// ── Domain → Entity ───────────────────────────────────────────────────────────
fun Location.toEntity(): LocationEntity = LocationEntity(
    id = id,
    name = name,
    type = type,
    dimension = dimension,
    residentCount = residentCount
)
