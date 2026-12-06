package com.example.projetoprogramacaomobilei

import androidx.compose.runtime.getValue
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.projetoprogramacaomobilei.data.model.Categoria
import com.example.projetoprogramacaomobilei.data.model.CorpoCeleste
import com.example.projetoprogramacaomobilei.data.repository.CatalogRepository
import com.example.projetoprogramacaomobilei.ui.catalog.CatalogListScreen
import com.example.projetoprogramacaomobilei.ui.catalog.CatalogListViewModel
import com.example.projetoprogramacaomobilei.ui.detail.DetailScreen
import com.example.projetoprogramacaomobilei.ui.detail.DetailUiState
import com.example.projetoprogramacaomobilei.ui.theme.UniverseTheme
import java.io.IOException
import kotlinx.coroutines.CompletableDeferred
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

class FeedbackTest {
    @get:Rule val compose = createComposeRule()

    @Test fun falhaRealDeLeituraExibeErroERetryCarrega() {
        val pending = CompletableDeferred<Unit>()
        var attempts = 0
        val repository = object : CatalogRepository {
            override suspend fun listar(categoria: Categoria): List<CorpoCeleste> {
                pending.await()
                if (attempts++ == 0) throw IOException("arquivo indisponível")
                return listOf(CorpoCeleste("sirius", "Sirius", "Uma estrela."))
            }
        }
        lateinit var vm: CatalogListViewModel
        compose.setContent {
            vm = androidx.lifecycle.viewmodel.compose.viewModel { CatalogListViewModel(Categoria.ESTRELA, repository, SavedStateHandle()) }
            val state by vm.uiState.collectAsStateWithLifecycle()
            val query by vm.busca.collectAsStateWithLifecycle()
            UniverseTheme { CatalogListScreen(Categoria.ESTRELA, state, query, vm::onBuscaAlterada, vm::carregar, {}, {}) }
        }
        compose.onNodeWithTag("catalog_list").performScrollToNode(hasText("Carregando catálogo..."))
        compose.onNodeWithText("Carregando catálogo...").assertExists()
        pending.complete(Unit)
        compose.waitUntil(10_000) { compose.onAllNodesWithText("Tentar novamente").fetchSemanticsNodes().isNotEmpty() }
        compose.onNodeWithText("Não foi possível carregar o catálogo.").assertExists()
        compose.onNodeWithText("Tentar novamente").performClick()
        compose.waitUntil(10_000) { compose.onAllNodes(hasText("Sirius") and hasClickAction()).fetchSemanticsNodes().isNotEmpty() }
    }

    @Test fun idAusenteMostraMensagemEPermiteVoltar() {
        var returned = false
        compose.setContent { UniverseTheme { DetailScreen(Categoria.ESTRELA, DetailUiState.NotFound, {}, {}, {}, { returned = true }) } }
        compose.onNodeWithText("Corpo celeste não encontrado.").assertExists()
        compose.onNodeWithText("Voltar").performClick()
        assertTrue(returned)
    }
}
