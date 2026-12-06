package com.example.projetoprogramacaomobilei.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.projetoprogramacaomobilei.R
import com.example.projetoprogramacaomobilei.ui.theme.UniverseTheme

@Composable
private fun StateContainer(content: @Composable () -> Unit) {
    Column(Modifier.fillMaxWidth().padding(24.dp).semantics { liveRegion = LiveRegionMode.Polite },
        horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(16.dp)) { content() }
}

@Composable
fun LoadingView() = StateContainer {
    CircularProgressIndicator()
    Text(stringResource(R.string.loading_catalog))
}

@Composable
fun ErrorView(onAction: () -> Unit, message: String = stringResource(R.string.catalog_error), action: String = stringResource(R.string.retry)) = StateContainer {
    Icon(Icons.Default.Warning, null, Modifier.size(36.dp))
    Text(message, textAlign = TextAlign.Center)
    Button(onAction) { Text(action) }
}

@Composable
fun EmptyView(query: String, onClear: () -> Unit) = StateContainer {
    Icon(Icons.Default.Search, null, Modifier.size(36.dp))
    Text(if (query.isBlank()) stringResource(R.string.catalog_empty) else stringResource(R.string.search_empty, query), textAlign = TextAlign.Center)
    if (query.isNotBlank()) Button(onClear) { Text(stringResource(R.string.clear_search)) }
}

@Preview
@Composable
private fun StateViewsPreview() = UniverseTheme { ErrorView({}) }
