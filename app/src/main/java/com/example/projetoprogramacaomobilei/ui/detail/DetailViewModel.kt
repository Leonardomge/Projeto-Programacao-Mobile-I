package com.example.projetoprogramacaomobilei.ui.detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.projetoprogramacaomobilei.data.model.Categoria
import com.example.projetoprogramacaomobilei.data.repository.CatalogRepository
import java.io.IOException
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.serialization.SerializationException

class DetailViewModel(
    private val categoria: Categoria,
    private val itemId: String,
    private val repository: CatalogRepository,
    private val savedState: SavedStateHandle,
) : ViewModel() {
    private val _uiState = MutableStateFlow<DetailUiState>(DetailUiState.Loading)
    val uiState = _uiState.asStateFlow()
    private var carregamento: Job? = null

    init { carregar() }

    fun carregar() {
        carregamento?.cancel()
        _uiState.value = DetailUiState.Loading
        carregamento = viewModelScope.launch {
            try {
                val item = repository.buscarPorId(categoria, itemId)
                _uiState.value = if (item == null) DetailUiState.NotFound else {
                    val indice = (savedState.get<Int>("curiosidade") ?: 0)
                        .coerceIn(0, item.curiosidades.lastIndex.coerceAtLeast(0))
                    DetailUiState.Success(item, indice)
                }
            } catch (_: IOException) {
                _uiState.value = DetailUiState.Error
            } catch (_: SerializationException) {
                _uiState.value = DetailUiState.Error
            }
        }
    }

    fun onProximaCuriosidade() = mudarCuriosidade(1)
    fun onCuriosidadeAnterior() = mudarCuriosidade(-1)

    private fun mudarCuriosidade(delta: Int) {
        val atual = _uiState.value as? DetailUiState.Success ?: return
        val indice = (atual.indiceCuriosidade + delta).coerceIn(0, atual.item.curiosidades.lastIndex.coerceAtLeast(0))
        savedState["curiosidade"] = indice
        _uiState.value = atual.copy(indiceCuriosidade = indice)
    }
}
