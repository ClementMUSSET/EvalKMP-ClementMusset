package com.example.evalkmp_clementmusset.data.local.entity

/**
 * Entité de cache local représentant une location.
 * Distincte du Domain Model [com.example.evalkmp_clementmusset.domain.model.Location].
 *
 * @param id Identifiant unique.
 * @param name Nom de la location.
 * @param type Type de la location.
 * @param dimension Dimension de la location.
 * @param residentCount Nombre de résidents, dérivé de [LocationDto.residents] lors du mapping.
 */
data class LocationEntity(
    val id: Int,
    val name: String,
    val type: String,
    val dimension: String,
    val residentCount: Int
)
