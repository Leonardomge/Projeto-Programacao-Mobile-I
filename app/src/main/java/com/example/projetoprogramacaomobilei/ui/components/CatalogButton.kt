package com.example.projetoprogramacaomobilei.ui.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.projetoprogramacaomobilei.ui.theme.CatalogPurple
import com.example.projetoprogramacaomobilei.ui.theme.SolarRed
import com.example.projetoprogramacaomobilei.ui.theme.UniverseTheme

@Composable
fun CatalogButton(text: String, onClick: () -> Unit, modifier: Modifier = Modifier, solar: Boolean = false) {
    Button(
        onClick = onClick, modifier = modifier.fillMaxWidth().heightIn(min = 64.dp),
        shape = RoundedCornerShape(4.dp),
        colors = ButtonDefaults.buttonColors(containerColor = if (solar) SolarRed else CatalogPurple, contentColor = Color.White),
    ) { Text(text, fontSize = 20.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center) }
}

@Preview
@Composable
private fun CatalogButtonPreview() = UniverseTheme { CatalogButton("Sistema Solar", {}) }
