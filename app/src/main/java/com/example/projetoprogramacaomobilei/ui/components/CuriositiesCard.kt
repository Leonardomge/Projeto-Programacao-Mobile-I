package com.example.projetoprogramacaomobilei.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.projetoprogramacaomobilei.R
import com.example.projetoprogramacaomobilei.ui.theme.UniverseLabel
import com.example.projetoprogramacaomobilei.ui.theme.UniverseTheme

@Composable
fun CuriositiesCard(curiosities: List<String>, index: Int, onPrevious: () -> Unit, onNext: () -> Unit) {
    val curiosity = curiosities.getOrNull(index) ?: return
    SectionCard(stringResource(R.string.curiosities)) {
        Text(stringResource(R.string.curiosity_counter, index + 1, curiosities.size), color = UniverseLabel)
        Text(curiosity, Modifier.semantics { liveRegion = LiveRegionMode.Polite })
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Button(onPrevious, Modifier.weight(1f).heightIn(min = 48.dp), enabled = index > 0) { Text(stringResource(R.string.previous)) }
            Button(onNext, Modifier.weight(1f).heightIn(min = 48.dp), enabled = index < curiosities.lastIndex) { Text(stringResource(R.string.next)) }
        }
    }
}

@Preview
@Composable
private fun CuriositiesPreview() = UniverseTheme { CuriositiesCard(listOf("A luz leva tempo para viajar."), 0, {}, {}) }
