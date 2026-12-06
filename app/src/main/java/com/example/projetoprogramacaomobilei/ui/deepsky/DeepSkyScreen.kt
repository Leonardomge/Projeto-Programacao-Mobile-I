package com.example.projetoprogramacaomobilei.ui.deepsky

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.projetoprogramacaomobilei.R
import com.example.projetoprogramacaomobilei.data.model.Categoria
import com.example.projetoprogramacaomobilei.ui.components.CatalogButton
import com.example.projetoprogramacaomobilei.ui.components.ScreenScaffold
import com.example.projetoprogramacaomobilei.ui.components.SectionCard
import com.example.projetoprogramacaomobilei.ui.components.titleResource

@Composable
fun DeepSkyScreen(onBack: () -> Unit, onCatalog: (Categoria) -> Unit) {
    ScreenScaffold(stringResource(R.string.category_deep_sky), onBack) { padding ->
        LazyColumn(Modifier.padding(padding).testTag("deep_sky_list"), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            item { SectionCard { Text(stringResource(R.string.deep_sky_intro)) } }
            listOf(Categoria.NEBULOSA, Categoria.NEBULOSA_PLANETARIA, Categoria.AGLOMERADO, Categoria.GALAXIA, Categoria.BURACO_NEGRO).forEach { categoria ->
                item(categoria.name) { CatalogButton(stringResource(categoria.titleResource), { onCatalog(categoria) }) }
            }
        }
    }
}
