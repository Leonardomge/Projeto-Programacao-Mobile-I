@file:OptIn(kotlinx.coroutines.ExperimentalCoroutinesApi::class)

package com.example.projetoprogramacaomobilei

import androidx.lifecycle.SavedStateHandle
import com.example.projetoprogramacaomobilei.data.model.Categoria
import com.example.projetoprogramacaomobilei.data.model.CorpoCeleste
import com.example.projetoprogramacaomobilei.data.repository.AssetCatalogRepository
import com.example.projetoprogramacaomobilei.data.repository.CatalogRepository
import com.example.projetoprogramacaomobilei.ui.catalog.CatalogListViewModel
import com.example.projetoprogramacaomobilei.ui.catalog.CatalogUiState
import com.example.projetoprogramacaomobilei.ui.detail.DetailUiState
import com.example.projetoprogramacaomobilei.ui.detail.DetailViewModel
import java.io.IOException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.delay
import kotlinx.coroutines.test.*
import kotlinx.serialization.SerializationException
import org.junit.After
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

class CatalogBehaviorTest {
    private val dispatcher = StandardTestDispatcher()
    private val estrela = CorpoCeleste("polux", "Pólux", "Gigante laranja", listOf("Primeira", "Segunda", "Terceira"))
    private class FakeRepository(var items: List<CorpoCeleste>) : CatalogRepository {
        var error: Exception? = null
        override suspend fun listar(categoria: Categoria): List<CorpoCeleste> {
            delay(400)
            error?.let { throw it }
            return items
        }
    }
    @Before fun prepare() { Dispatchers.setMain(dispatcher) }
    @After fun finish() { Dispatchers.resetMain() }

    @Test fun loadingBuscaSemAcentosVazioELimpar() = runTest(dispatcher) {
        val vm = CatalogListViewModel(Categoria.ESTRELA, FakeRepository(listOf(estrela)), SavedStateHandle())
        assertEquals(CatalogUiState.Loading, vm.uiState.value)
        vm.onBuscaAlterada("POLUX")
        assertEquals(CatalogUiState.Loading, vm.uiState.value)
        advanceUntilIdle()
        assertEquals(listOf(estrela), (vm.uiState.value as CatalogUiState.Success).itens)
        vm.onBuscaAlterada("não existe")
        assertEquals(CatalogUiState.Empty("não existe"), vm.uiState.value)
        vm.onBuscaAlterada("")
        assertTrue(vm.uiState.value is CatalogUiState.Success)
    }

    @Test fun erroDeLeituraPersisteDuranteBuscaETentarNovamenteRecupera() = runTest(dispatcher) {
        val repository = FakeRepository(listOf(estrela)).apply { error = IOException() }
        val vm = CatalogListViewModel(Categoria.ESTRELA, repository, SavedStateHandle())
        advanceUntilIdle()
        assertEquals(CatalogUiState.Error, vm.uiState.value)
        vm.onBuscaAlterada("Pólux")
        assertEquals(CatalogUiState.Error, vm.uiState.value)
        repository.error = null
        vm.carregar()
        assertEquals(CatalogUiState.Loading, vm.uiState.value)
        advanceUntilIdle()
        assertTrue(vm.uiState.value is CatalogUiState.Success)
    }

    @Test fun jsonInvalidoViraErrorEArquivoVazioViraEmpty() = runTest(dispatcher) {
        val repository = FakeRepository(emptyList()).apply { error = SerializationException("inválido") }
        val vm = CatalogListViewModel(Categoria.ESTRELA, repository, SavedStateHandle())
        advanceUntilIdle()
        assertEquals(CatalogUiState.Error, vm.uiState.value)
        repository.error = null
        vm.carregar(); advanceUntilIdle()
        assertEquals(CatalogUiState.Empty(""), vm.uiState.value)
    }

    @Test fun buscaRestauradaDoSavedStateHandle() = runTest(dispatcher) {
        val saved = SavedStateHandle(mapOf("busca" to "POLUX"))
        val vm = CatalogListViewModel(Categoria.ESTRELA, FakeRepository(listOf(estrela)), saved)
        advanceUntilIdle()
        assertEquals("POLUX", vm.busca.value)
        assertTrue(vm.uiState.value is CatalogUiState.Success)
        vm.onBuscaAlterada("nova busca")
        assertEquals("nova busca", saved.get<String>("busca"))
    }

    @Test fun curiosidadesRespeitamLimitesERestauramIndice() = runTest(dispatcher) {
        val saved = SavedStateHandle(mapOf("curiosidade" to 1))
        val vm = DetailViewModel(Categoria.ESTRELA, estrela.id, FakeRepository(listOf(estrela)), saved)
        advanceUntilIdle()
        assertEquals(1, (vm.uiState.value as DetailUiState.Success).indiceCuriosidade)
        repeat(5) { vm.onProximaCuriosidade() }
        assertEquals(2, (vm.uiState.value as DetailUiState.Success).indiceCuriosidade)
        repeat(5) { vm.onCuriosidadeAnterior() }
        assertEquals(0, (vm.uiState.value as DetailUiState.Success).indiceCuriosidade)
        assertEquals(0, saved.get<Int>("curiosidade"))
    }

    @Test fun detalheAusenteErroEListaSemCuriosidades() = runTest(dispatcher) {
        val repository = FakeRepository(emptyList())
        val vm = DetailViewModel(Categoria.ESTRELA, estrela.id, repository, SavedStateHandle())
        advanceUntilIdle()
        assertEquals(DetailUiState.NotFound, vm.uiState.value)
        repository.error = IOException()
        vm.carregar(); advanceUntilIdle()
        assertEquals(DetailUiState.Error, vm.uiState.value)
        repository.error = null
        repository.items = listOf(estrela.copy(curiosidades = emptyList()))
        vm.carregar(); advanceUntilIdle(); vm.onProximaCuriosidade()
        assertEquals(0, (vm.uiState.value as DetailUiState.Success).indiceCuriosidade)
    }

    @Test fun repositoryLeEmIoCacheiaECompartilhaLeiturasConcorrentes() = runTest(dispatcher) {
        var reads = 0
        val repo = AssetCatalogRepository({ reads++; "[]" }, dispatcher)
        val first = async { repo.listar(Categoria.ESTRELA) }
        val second = async { repo.listar(Categoria.ESTRELA) }
        advanceUntilIdle()
        assertTrue(first.await().isEmpty() && second.await().isEmpty())
        repo.listar(Categoria.ESTRELA)
        assertEquals(1, reads)
        assertEquals(400L, testScheduler.currentTime)
    }

    @Test fun repositoryNaoCacheiaFalhasPermiteNovaLeituraETrataIdAusente() = runTest(dispatcher) {
        var fail = true
        val repo = AssetCatalogRepository({ if (fail) throw IOException() else "[]" }, dispatcher, 0)
        try { repo.listar(Categoria.ESTRELA); org.junit.Assert.fail("Deveria lançar IOException") } catch (_: IOException) { /* esperado */ }
        fail = false
        assertNull(repo.buscarPorId(Categoria.ESTRELA, "inexistente"))
    }
}
