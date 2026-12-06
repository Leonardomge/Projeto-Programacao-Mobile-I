package com.example.projetoprogramacaomobilei.ui.components

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withLink
import androidx.compose.ui.unit.sp
import com.example.projetoprogramacaomobilei.R
import com.example.projetoprogramacaomobilei.data.model.CorpoCeleste
import com.example.projetoprogramacaomobilei.ui.theme.UniverseLabel

@Composable
fun ImageCredit(item: CorpoCeleste) {
    val sourceLabel = stringResource(R.string.image_source)
    val links = TextLinkStyles(SpanStyle(color = UniverseLabel, textDecoration = TextDecoration.Underline))
    Text(buildAnnotatedString {
        append(item.creditoImagem.orEmpty())
        item.fonteImagem?.let { source ->
            append("\n")
            withLink(LinkAnnotation.Url(source, links)) { append(sourceLabel) }
        }
        item.licencaImagem?.let { license ->
            append(" · ")
            val url = item.urlLicencaImagem
            if (url.isNullOrBlank()) append(license)
            else withLink(LinkAnnotation.Url(url, links)) { append(license) }
        }
    }, color = UniverseLabel, fontSize = 12.sp, lineHeight = 17.sp)
}
