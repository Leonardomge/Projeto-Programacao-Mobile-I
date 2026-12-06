package com.example.projetoprogramacaomobilei.data.model

import kotlinx.serialization.Serializable

@Serializable
data class CorpoCeleste(
    val id: String,
    val nome: String,
    val descricao: String,
    val curiosidades: List<String> = emptyList(),
    val imagem: String? = null,
    val creditoImagem: String? = null,
    val legendaImagem: String? = null,
    val fonteImagem: String? = null,
    val licencaImagem: String? = null,
    val urlLicencaImagem: String? = null,
    val secao: String? = null,
    val temperatura: String? = null,
    val tamanho: String? = null,
    val distancia: String? = null,
    val planetasAnoes: List<PlanetaAnao> = emptyList(),
    val designacao: String? = null,
    val tipo: String? = null,
    val constelacao: String? = null,
    val magnitudeAparente: Double? = null,
    // Preserva intervalos e ressalvas da fonte, sem reduzir uma estrela variável a um valor fixo.
    val magnitudeDescricao: String? = null,
    val corEspectral: CorEspectral? = null,
    val visivelAOlhoNu: Boolean? = null,
    val observacaoVisibilidade: String? = null,
    val numeroMessier: Int? = null,
    val numeroNgc: Int? = null,
    val objetosNotaveis: List<String> = emptyList(),
    val nomeLatino: String? = null,
    val abreviacao: String? = null,
    val hemisferio: String? = null,
    val melhorEpoca: String? = null,
    val estrelaMaisBrilhante: String? = null,
    val zodiaco: Boolean = false,
    val origem: String? = null,
    val massa: String? = null,
    val descoberta: String? = null,
)
