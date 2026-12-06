package com.example.projetoprogramacaomobilei.ui.detail

import com.example.projetoprogramacaomobilei.data.model.CorpoCeleste

sealed interface DetailUiState {
    data object Loading : DetailUiState
    data class Success(val item: CorpoCeleste, val indiceCuriosidade: Int = 0) : DetailUiState
    data object NotFound : DetailUiState
    data object Error : DetailUiState
}
