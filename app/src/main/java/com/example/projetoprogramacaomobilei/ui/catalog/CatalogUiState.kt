package com.example.projetoprogramacaomobilei.ui.catalog

import com.example.projetoprogramacaomobilei.data.model.CorpoCeleste

sealed interface CatalogUiState {
    data object Loading : CatalogUiState
    data class Success(val itens: List<CorpoCeleste>) : CatalogUiState
    data class Empty(val busca: String) : CatalogUiState
    data object Error : CatalogUiState
}
