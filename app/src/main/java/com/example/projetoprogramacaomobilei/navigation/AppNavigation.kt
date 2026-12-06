package com.example.projetoprogramacaomobilei.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.example.projetoprogramacaomobilei.data.repository.CatalogRepository
import com.example.projetoprogramacaomobilei.ui.catalog.CatalogListScreen
import com.example.projetoprogramacaomobilei.ui.catalog.CatalogListViewModel
import com.example.projetoprogramacaomobilei.ui.deepsky.DeepSkyScreen
import com.example.projetoprogramacaomobilei.ui.detail.DetailScreen
import com.example.projetoprogramacaomobilei.ui.detail.DetailViewModel
import com.example.projetoprogramacaomobilei.ui.home.HomeScreen

@Composable
fun AppNavigation(repository: CatalogRepository) {
    val backStack = rememberNavBackStack(HomeRoute)
    val onBack: () -> Unit = { if (backStack.size > 1) backStack.removeLastOrNull() }
    NavDisplay(
        backStack = backStack, onBack = onBack,
        entryDecorators = listOf(rememberSaveableStateHolderNavEntryDecorator(), rememberViewModelStoreNavEntryDecorator()),
        entryProvider = entryProvider {
            entry<HomeRoute> { HomeScreen({ backStack.add(CatalogRoute(it)) }, { backStack.add(DeepSkyRoute) }) }
            entry<DeepSkyRoute> { DeepSkyScreen(onBack) { backStack.add(CatalogRoute(it)) } }
            entry<CatalogRoute> { route ->
                val vm: CatalogListViewModel = viewModel(factory = viewModelFactory {
                    initializer { CatalogListViewModel(route.categoria, repository, createSavedStateHandle()) }
                })
                val state by vm.uiState.collectAsStateWithLifecycle()
                val query by vm.busca.collectAsStateWithLifecycle()
                CatalogListScreen(route.categoria, state, query, vm::onBuscaAlterada, vm::carregar,
                    { backStack.add(DetailRoute(route.categoria, it)) }, onBack)
            }
            entry<DetailRoute> { route ->
                val vm: DetailViewModel = viewModel(factory = viewModelFactory {
                    initializer { DetailViewModel(route.categoria, route.itemId, repository, createSavedStateHandle()) }
                })
                val state by vm.uiState.collectAsStateWithLifecycle()
                DetailScreen(route.categoria, state, vm::onCuriosidadeAnterior, vm::onProximaCuriosidade, vm::carregar, onBack)
            }
        },
    )
}
