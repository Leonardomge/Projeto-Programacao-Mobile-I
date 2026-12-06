package com.example.projetoprogramacaomobilei.ui.components

import androidx.annotation.StringRes
import com.example.projetoprogramacaomobilei.R
import com.example.projetoprogramacaomobilei.data.model.Categoria

@get:StringRes
val Categoria.titleResource: Int get() = when (this) {
    Categoria.SISTEMA_SOLAR -> R.string.category_solar
    Categoria.ESTRELA -> R.string.category_stars
    Categoria.CONSTELACAO -> R.string.category_constellations
    Categoria.NEBULOSA -> R.string.category_nebulae
    Categoria.NEBULOSA_PLANETARIA -> R.string.category_planetary
    Categoria.AGLOMERADO -> R.string.category_clusters
    Categoria.GALAXIA -> R.string.category_galaxies
    Categoria.BURACO_NEGRO -> R.string.category_black_holes
}

@get:StringRes
val Categoria.introResource: Int get() = when (this) {
    Categoria.SISTEMA_SOLAR -> R.string.solar_system_description
    Categoria.ESTRELA -> R.string.stars_intro
    Categoria.CONSTELACAO -> R.string.constellations_intro
    Categoria.NEBULOSA -> R.string.nebulae_intro
    Categoria.NEBULOSA_PLANETARIA -> R.string.planetary_intro
    Categoria.AGLOMERADO -> R.string.clusters_intro
    Categoria.GALAXIA -> R.string.galaxies_intro
    Categoria.BURACO_NEGRO -> R.string.black_holes_intro
}
