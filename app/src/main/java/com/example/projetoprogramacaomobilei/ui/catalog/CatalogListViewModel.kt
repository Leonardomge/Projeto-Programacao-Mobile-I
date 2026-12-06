package com.example.projetoprogramacaomobilei.ui.catalog

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.projetoprogramacaomobilei.data.model.Categoria
import com.example.projetoprogramacaomobilei.data.model.CorpoCeleste
import com.example.projetoprogramacaomobilei.data.repository.CatalogRepository
import java.io.IOException
import java.text.Normalizer
import java.util.Locale
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.serialization.SerializationException

class CatalogListViewModel(
    private val categoria: Categoria,
    private val repository: CatalogRepository,
    private val savedState: SavedStateHandle,
) : ViewModel() {
    private val _uiState = MutableStateFlow<CatalogUiState>(CatalogUiState.Loading)
    val uiState: StateFlow<CatalogUiState> = _uiState.asStateFlow()
    val busca: StateFlow<String> = savedState.getStateFlow("busca", "")
    private var todos: List<CorpoCeleste> = emptyList()
    private var carregamento: Job? = null

    init { carregar() }

    fun carregar() {
        carregamento?.cancel()
        _uiState.value = CatalogUiState.Loading
        carregamento = viewModelScope.launch {
            try {
                todos = repository.listar(categoria)
                aplicarFiltro()
            } catch (_: IOException) {
                _uiState.value = CatalogUiState.Error
            } catch (_: SerializationException) {
                _uiState.value = CatalogUiState.Error
            }
        }
    }

    fun onBuscaAlterada(texto: String) {
        savedState["busca"] = texto
        // Digitar durante uma leitura ou falha não deve esconder Loading/Error.
        if (_uiState.value is CatalogUiState.Success || _uiState.value is CatalogUiState.Empty) aplicarFiltro()
    }

    private fun aplicarFiltro() {
        val query = normalizarBusca(busca.value.trim())
        val itens = todos.filter { normalizarBusca(it.nome).contains(query) }
        _uiState.value = if (itens.isEmpty()) CatalogUiState.Empty(busca.value) else CatalogUiState.Success(itens)
    }
}

internal fun normalizarBusca(texto: String): String =
    Normalizer.normalize(texto, Normalizer.Form.NFD).replace(Regex("\\p{M}+"), "").lowercase(Locale.ROOT)
