package com.example.projetoprogramacaomobilei.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.projetoprogramacaomobilei.ui.theme.UniverseLabel
import com.example.projetoprogramacaomobilei.ui.theme.UniverseTheme

@Composable
fun InfoRow(label: String, value: String, note: String? = null) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(label, color = UniverseLabel, fontSize = 14.sp, fontWeight = FontWeight.Bold)
        Text(value)
        note?.let { Text(it, color = UniverseLabel, fontSize = 12.sp) }
    }
}

@Preview
@Composable
private fun InfoRowPreview() = UniverseTheme { InfoRow("Distância", "Cerca de 8,6 anos-luz") }
