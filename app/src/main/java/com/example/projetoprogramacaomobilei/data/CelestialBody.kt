package com.example.projetoprogramacaomobilei.data

import androidx.annotation.DrawableRes

data class CelestialBody(
    val id: String,
    val name: String,
    @param:DrawableRes val imageRes: Int,
    val description: String,
    val temperature: String,
    val size: String,
    // Nulo quando não faz sentido, como na própria Terra
    val distanceFromEarth: String?,
    val curiosities: List<String>,
    // Só a tela "Planetas Anões" lista os planetas anões
    val dwarfPlanets: List<DwarfPlanet> = emptyList(),
) {
    init {
        require(curiosities.isNotEmpty()) { "$name precisa ter pelo menos uma curiosidade" }
    }
}

data class DwarfPlanet(
    val name: String,
    val description: String,
)
