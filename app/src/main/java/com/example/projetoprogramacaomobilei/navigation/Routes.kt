package com.example.projetoprogramacaomobilei.navigation

import androidx.navigation3.runtime.NavKey
import com.example.projetoprogramacaomobilei.data.model.Categoria
import kotlinx.serialization.Serializable

@Serializable data object HomeRoute : NavKey
@Serializable data object DeepSkyRoute : NavKey
@Serializable data class CatalogRoute(val categoria: Categoria) : NavKey
@Serializable data class DetailRoute(val categoria: Categoria, val itemId: String) : NavKey
