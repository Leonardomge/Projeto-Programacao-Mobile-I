package com.example.projetoprogramacaomobilei.ui.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.projetoprogramacaomobilei.R
import com.example.projetoprogramacaomobilei.data.model.Categoria
import com.example.projetoprogramacaomobilei.ui.components.CatalogButton
import com.example.projetoprogramacaomobilei.ui.components.titleResource
import com.example.projetoprogramacaomobilei.ui.theme.UniverseLabel

@Composable
fun HomeScreen(onCatalog: (Categoria) -> Unit, onDeepSky: () -> Unit) {
    Scaffold { padding ->
        LazyColumn(Modifier.padding(padding).testTag("home_list"), contentPadding = PaddingValues(bottom = 24.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            item {
                val painter = painterResource(R.drawable.universo)
                Image(painter, stringResource(R.string.universe_image_description), Modifier.fillMaxWidth().aspectRatio(painter.intrinsicSize.width / painter.intrinsicSize.height).background(Color.Black), contentScale = ContentScale.Fit)
            }
            item { Text(stringResource(R.string.universe_image_credit), Modifier.padding(horizontal = 16.dp), color = UniverseLabel, fontSize = 12.sp) }
            item { Text(stringResource(R.string.app_name), Modifier.padding(horizontal = 16.dp).semantics { heading() }, fontSize = 32.sp, lineHeight = 38.sp, fontWeight = FontWeight.Bold) }
            item { Text(stringResource(R.string.home_intro), Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) }
            listOf(Categoria.SISTEMA_SOLAR, Categoria.ESTRELA, Categoria.CONSTELACAO).forEach { categoria ->
                item(categoria.name) { CatalogButton(stringResource(categoria.titleResource), { onCatalog(categoria) }, Modifier.padding(horizontal = 16.dp)) }
            }
            item { CatalogButton(stringResource(R.string.category_deep_sky), onDeepSky, Modifier.padding(horizontal = 16.dp)) }
        }
    }
}
