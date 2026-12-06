package com.example.projetoprogramacaomobilei.ui.detail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalResources
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.projetoprogramacaomobilei.R
import com.example.projetoprogramacaomobilei.data.model.Categoria
import com.example.projetoprogramacaomobilei.ui.components.*
import com.example.projetoprogramacaomobilei.ui.theme.UniverseLabel

@Composable
fun DetailScreen(categoria: Categoria, state: DetailUiState, onPrevious: () -> Unit, onNext: () -> Unit, onRetry: () -> Unit, onBack: () -> Unit) {
    ScreenScaffold((state as? DetailUiState.Success)?.item?.nome.orEmpty(), onBack) { padding ->
        LazyColumn(Modifier.padding(padding).testTag("detail_list"), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            when (state) {
                DetailUiState.Loading -> item { LoadingView() }
                DetailUiState.NotFound -> item { ErrorView(onBack, stringResource(R.string.not_found), stringResource(R.string.back)) }
                DetailUiState.Error -> item { ErrorView(onRetry) }
                is DetailUiState.Success -> {
                    val corpo = state.item
                    item("name") { Text(corpo.nome, Modifier.fillMaxWidth().semantics { heading() }, fontSize = 36.sp, lineHeight = 42.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center) }
                    item("image") { CelestialImage(corpo, categoria) }
                    corpo.legendaImagem?.let { caption -> item("image_caption") { Text(caption, color = UniverseLabel, fontSize = 14.sp) } }
                    corpo.creditoImagem?.let { item("credit") { ImageCredit(corpo) } }
                    item("description") { SectionCard(stringResource(R.string.description)) { Text(corpo.descricao) } }
                    item("facts") {
                        val resources = LocalResources.current
                        val facts = detailFacts(corpo, categoria) { resources.getString(it) }
                        if (facts.isNotEmpty()) SectionCard(stringResource(R.string.facts)) {
                            facts.forEach { fact -> InfoRow(stringResource(fact.label), fact.value, fact.note?.let { stringResource(it) }) }
                        }
                    }
                    if (corpo.planetasAnoes.isNotEmpty()) item("dwarf_planets") {
                        SectionCard(stringResource(R.string.dwarf_planets_of_the_solar_system)) { corpo.planetasAnoes.forEach { InfoRow(it.nome, it.descricao) } }
                    }
                    if (corpo.objetosNotaveis.isNotEmpty()) item("notable_objects") {
                        SectionCard(stringResource(R.string.notable_objects)) { corpo.objetosNotaveis.forEach { Text("• $it") } }
                    }
                    if (corpo.curiosidades.isNotEmpty()) item("curiosities") {
                        CuriositiesCard(corpo.curiosidades, state.indiceCuriosidade, onPrevious, onNext)
                    }
                }
            }
        }
    }
}
