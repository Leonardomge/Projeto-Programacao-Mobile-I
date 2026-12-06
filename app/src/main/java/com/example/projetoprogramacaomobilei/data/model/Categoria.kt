package com.example.projetoprogramacaomobilei.data.model

import kotlinx.serialization.Serializable

@Serializable
enum class Categoria(val arquivo: String) {
    SISTEMA_SOLAR("sistema_solar.json"),
    ESTRELA("estrelas.json"),
    CONSTELACAO("constelacoes.json"),
    NEBULOSA("nebulosas.json"),
    NEBULOSA_PLANETARIA("nebulosas_planetarias.json"),
    AGLOMERADO("aglomerados.json"),
    GALAXIA("galaxias.json"),
    BURACO_NEGRO("buracos_negros.json"),
}
