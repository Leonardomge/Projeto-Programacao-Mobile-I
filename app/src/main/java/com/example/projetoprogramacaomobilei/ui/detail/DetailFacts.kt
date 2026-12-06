package com.example.projetoprogramacaomobilei.ui.detail

import androidx.annotation.StringRes
import com.example.projetoprogramacaomobilei.R
import com.example.projetoprogramacaomobilei.data.model.Categoria
import com.example.projetoprogramacaomobilei.data.model.CorpoCeleste
import java.text.DecimalFormat
import java.text.DecimalFormatSymbols
import java.util.Locale

data class DetailFact(@param:StringRes val label: Int, val value: String, @param:StringRes val note: Int? = null)

fun formatMagnitude(value: Double): String = DecimalFormat("0.0#", DecimalFormatSymbols(Locale.forLanguageTag("pt-BR"))).format(value)

fun detailFacts(item: CorpoCeleste, categoria: Categoria, text: (Int) -> String): List<DetailFact> = buildList {
    fun addValue(label: Int, value: String?, note: Int? = null) { value?.let { add(DetailFact(label, it, note)) } }
    fun magnitude() = addValue(R.string.magnitude, item.magnitudeDescricao ?: item.magnitudeAparente?.let(::formatMagnitude), R.string.magnitude_note)
    fun visibility() = addValue(R.string.naked_eye, item.observacaoVisibilidade ?: item.visivelAOlhoNu?.let { text(if (it) R.string.yes else R.string.no) })
    when (categoria) {
        Categoria.SISTEMA_SOLAR -> {
            addValue(R.string.temperature, item.temperatura)
            addValue(R.string.size, item.tamanho)
            addValue(R.string.distance_from_earth, item.distancia ?: if (item.id == "terra") text(R.string.you_are_here) else null)
        }
        Categoria.ESTRELA -> {
            addValue(R.string.designation, item.designacao)
            addValue(R.string.constellation, item.constelacao)
            addValue(R.string.object_type, item.tipo)
            addValue(R.string.distance, item.distancia)
            magnitude()
            addValue(R.string.temperature, item.temperatura)
            addValue(R.string.size, item.tamanho)
            visibility()
        }
        Categoria.CONSTELACAO -> {
            addValue(R.string.latin_name, item.nomeLatino)
            addValue(R.string.abbreviation, item.abreviacao)
            addValue(R.string.hemisphere, item.hemisferio)
            addValue(R.string.best_season, item.melhorEpoca)
            addValue(R.string.brightest_star, item.estrelaMaisBrilhante)
            addValue(R.string.is_zodiac, text(if (item.zodiaco) R.string.yes else R.string.no))
            addValue(R.string.origin, item.origem)
        }
        Categoria.BURACO_NEGRO -> {
            addValue(R.string.object_type, item.tipo)
            addValue(R.string.constellation, item.constelacao)
            addValue(R.string.distance, item.distancia)
            addValue(R.string.mass, item.massa)
            addValue(R.string.discovery, item.descoberta)
        }
        else -> {
            addValue(R.string.messier_catalog, item.numeroMessier?.let { "M$it" })
            addValue(R.string.ngc_catalog, item.numeroNgc?.let { "NGC $it" })
            addValue(R.string.object_type, item.tipo)
            addValue(R.string.constellation, item.constelacao)
            addValue(R.string.distance, item.distancia)
            addValue(R.string.size, item.tamanho)
            magnitude()
            visibility()
        }
    }
}
