package com.example.projetoprogramacaomobilei.ui.catalog

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.Image
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.projetoprogramacaomobilei.R
import com.example.projetoprogramacaomobilei.data.model.Categoria
import com.example.projetoprogramacaomobilei.ui.components.*
import com.example.projetoprogramacaomobilei.ui.theme.UniverseLabel

@Composable
fun CatalogListScreen(categoria: Categoria, state: CatalogUiState, query: String,
    onQuery: (String) -> Unit, onRetry: () -> Unit, onItem: (String) -> Unit, onBack: () -> Unit) {
    ScreenScaffold(stringResource(categoria.titleResource), onBack) { padding ->
        LazyColumn(Modifier.padding(padding).testTag("catalog_list"), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            if (categoria == Categoria.SISTEMA_SOLAR) item("solar_image") {
                Image(painterResource(R.drawable.sistema_solar), stringResource(R.string.solar_system_image), Modifier.fillMaxWidth().height(200.dp), contentScale = ContentScale.Fit)
            }
            if (categoria == Categoria.SISTEMA_SOLAR) item("solar_credit") { Text(stringResource(R.string.solar_image_credit), color = UniverseLabel, fontSize = 12.sp) }
            item("intro") { SectionCard { Text(stringResource(categoria.introResource)) } }
            item("search") {
                OutlinedTextField(query, onQuery, Modifier.fillMaxWidth().testTag("catalog_search"), singleLine = true,
                    label = { Text(stringResource(R.string.search_hint)) }, leadingIcon = { Icon(Icons.Default.Search, null) })
            }
            when (state) {
                CatalogUiState.Loading -> item("loading") { LoadingView() }
                CatalogUiState.Error -> item("error") { ErrorView(onRetry) }
                is CatalogUiState.Empty -> item("empty") { EmptyView(state.busca) { onQuery("") } }
                is CatalogUiState.Success -> {
                    var previousSection: String? = null
                    state.itens.forEach { corpo ->
                        if (categoria == Categoria.CONSTELACAO && corpo.secao != previousSection) {
                            previousSection = corpo.secao
                            item("section_${corpo.secao}") {
                                Text(stringResource(when(corpo.secao) {
                                    "ZODIACO" -> R.string.zodiac_section
                                    "DESTAQUE" -> R.string.highlights_section
                                    else -> R.string.other_constellations_section
                                }), Modifier.padding(top = 12.dp).semantics { heading() }, color = UniverseLabel, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                            }
                            if (corpo.secao == "ZODIACO") item("zodiac_explanation") { Text(stringResource(R.string.zodiac_explanation)) }
                        }
                        item(corpo.id) { CatalogButton(corpo.nome, { onItem(corpo.id) }, solar = categoria == Categoria.SISTEMA_SOLAR) }
                    }
                }
            }
        }
    }
}
