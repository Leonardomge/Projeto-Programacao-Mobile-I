package com.example.projetoprogramacaomobilei.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.projetoprogramacaomobilei.R
import com.example.projetoprogramacaomobilei.data.model.Categoria
import com.example.projetoprogramacaomobilei.data.model.CorEspectral
import com.example.projetoprogramacaomobilei.data.model.CorpoCeleste
import com.example.projetoprogramacaomobilei.ui.theme.UniverseTheme
import kotlin.random.Random

@Composable
fun CelestialImage(item: CorpoCeleste, categoria: Categoria) {
    val drawable = item.imagem?.let { celestialDrawables[it] }
    val modifier = Modifier.fillMaxWidth().height(300.dp).background(Color.Black)
    if (drawable != null) {
        val description = item.legendaImagem ?: stringResource(
            if (categoria == Categoria.CONSTELACAO) R.string.map_description else R.string.celestial_body_image,
            item.nome,
        )
        Image(painterResource(drawable), description,
            modifier, contentScale = ContentScale.Fit)
    } else {
        val description = stringResource(R.string.illustration_description, item.nome)
        val stars = remember(item.id) { Random(item.id.hashCode()).let { random -> List(70) { Offset(random.nextFloat(), random.nextFloat()) } } }
        Box(modifier.semantics { contentDescription = description }, contentAlignment = Alignment.Center) {
            Canvas(Modifier.fillMaxSize()) {
                if (categoria == Categoria.ESTRELA) {
                    val color = when (item.corEspectral) {
                        CorEspectral.AZUL -> Color(0xFF9BB0FF)
                        CorEspectral.BRANCO_AZULADA -> Color(0xFFCAD7FF)
                        CorEspectral.AMARELO_CLARA -> Color(0xFFFFF4EA)
                        CorEspectral.AMARELA -> Color(0xFFFFE29A)
                        CorEspectral.LARANJA -> Color(0xFFFFB56C)
                        CorEspectral.VERMELHA -> Color(0xFFFF7A5C)
                        CorEspectral.BRANCA, null -> Color(0xFFF8F7FF)
                    }
                    val radius = size.minDimension * 0.4f
                    drawCircle(Brush.radialGradient(listOf(color, color.copy(alpha = 0.5f), Color.Transparent), center, radius), radius)
                    drawCircle(Brush.radialGradient(listOf(Color.White, color), center, radius * 0.32f), radius * 0.32f)
                } else {
                    stars.forEachIndexed { index, position -> drawCircle(Color.White.copy(alpha = 0.35f + (index % 4) * 0.2f), (1 + index % 3).dp.toPx() / 2, Offset(position.x * size.width, position.y * size.height)) }
                }
            }
            if (categoria != Categoria.ESTRELA) Text(item.nome, Modifier.padding(24.dp), textAlign = TextAlign.Center, color = Color.White)
        }
    }
}

@Preview
@Composable
private fun CelestialImagePreview() = UniverseTheme { CelestialImage(CorpoCeleste("rigel", "Rigel", "", corEspectral = CorEspectral.AZUL), Categoria.ESTRELA) }
