package com.example.projetoprogramacaomobilei

import com.example.projetoprogramacaomobilei.data.model.Categoria
import com.example.projetoprogramacaomobilei.data.model.CorpoCeleste
import com.example.projetoprogramacaomobilei.ui.components.celestialDrawables
import com.example.projetoprogramacaomobilei.ui.detail.detailFacts
import com.example.projetoprogramacaomobilei.ui.detail.formatMagnitude
import kotlinx.serialization.json.Json
import org.junit.Assert.*
import org.junit.Test

class CatalogDataTest {
    private val json = Json { ignoreUnknownKeys = true }
    private fun resource(path: String): String = requireNotNull(javaClass.classLoader?.getResource(path)).readText()
    private fun catalog(categoria: Categoria) = json.decodeFromString<List<CorpoCeleste>>(resource("catalogo/${categoria.arquivo}"))

    @Test fun todosOsCatalogosTemQuantidadesIdsETexosValidos() {
        val counts = listOf(11, 25, 88, 11, 7, 8, 10, 6)
        Categoria.entries.forEachIndexed { index, categoria ->
            val items = catalog(categoria)
            assertEquals(categoria.name, counts[index], items.size)
            assertEquals(items.size, items.map { it.id }.distinct().size)
            items.forEach {
                assertTrue(it.id.isNotBlank() && it.nome.isNotBlank() && it.descricao.isNotBlank())
                assertFalse(it.descricao.contains("→"))
                assertNotNull("Imagem ausente: ${it.nome}", it.imagem)
                it.imagem?.let { image -> assertTrue("Recurso ausente: $image", celestialDrawables.containsKey(image)) }
                assertEquals(it.imagem == null, it.creditoImagem == null)
            }
        }
    }

    @Test fun sistemaSolarPreservaIntegralmenteAParcial() {
        val original = json.decodeFromString<List<CorpoCeleste>>(resource("sistema_solar_parcial.json"))
        assertEquals(original, catalog(Categoria.SISTEMA_SOLAR))
        assertEquals(5, original.last().planetasAnoes.size)
        assertNull(original.single { it.id == "terra" }.distancia)
    }

    @Test fun constelacoesTemAs88AbreviacoesEAsTresSecoes() {
        val items = catalog(Categoria.CONSTELACAO)
        assertEquals(88, items.map { it.abreviacao }.distinct().size)
        assertEquals(mapOf("ZODIACO" to 12, "DESTAQUE" to 18, "DEMAIS" to 58), items.groupingBy { it.secao }.eachCount())
        assertEquals("Áries", items.first().nome)
        assertEquals("Peixes", items[11].nome)
        assertEquals("Órion", items[12].nome)
        assertEquals(12, items.count { it.zodiaco })
        assertTrue(items.drop(30).all { it.melhorEpoca == null && it.estrelaMaisBrilhante == null && it.curiosidades.isEmpty() })
    }

    @Test fun opcionaisNaoInventamDadosENumerosSaoFormatados() {
        val earth = catalog(Categoria.SISTEMA_SOLAR).single { it.id == "terra" }
        assertTrue(detailFacts(earth, Categoria.SISTEMA_SOLAR) { "Você está aqui!" }.any { it.value == "Você está aqui!" })
        val carina = catalog(Categoria.NEBULOSA).single { it.id == "nebulosa-de-carina" }
        val facts = detailFacts(carina, Categoria.NEBULOSA) { "Sim" }
        assertFalse(facts.any { it.label == R.string.messier_catalog })
        assertTrue(facts.any { it.value == "NGC 3372" })
        assertEquals("-1,46", formatMagnitude(-1.46))
        assertEquals("4,0", formatMagnitude(4.0))
        assertNull(catalog(Categoria.ESTRELA).single { it.id == "acrux" }.tamanho)
    }

    @Test fun magnitudeVariavelEVisibilidadePreservamRessalvasDaFonte() {
        val betelgeuse = catalog(Categoria.ESTRELA).single { it.id == "betelgeuse" }
        assertEquals("de 0,0 a 1,6 (variável)", betelgeuse.magnitudeDescricao)
        val polaris = catalog(Categoria.ESTRELA).single { it.id == "estrela-polar-polaris" }
        assertEquals("Só no extremo norte do Brasil, bem baixa no horizonte", polaris.observacaoVisibilidade)
    }
}
