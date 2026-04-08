package com.example.evalkmp_clementmusset.domain.model

/**
 * Modèle métier représentant une location de l'univers Rick & Morty.
 * Indépendant de toute couche externe (UI, réseau, base de données).
 *
 * @param id Identifiant unique de la location.
 * @param name Nom de la location (ex: "Earth (C-137)").
 * @param type Type de la location (ex: "Planet", "Space station").
 * @param dimension Dimension à laquelle appartient la location.
 * @param residentCount Nombre de résidents connus, dérivé de la liste residents de l'API.
 */
data class Location(
    val id: Int,
    val name: String,
    val type: String,
    val dimension: String,
    val residentCount: Int
)
