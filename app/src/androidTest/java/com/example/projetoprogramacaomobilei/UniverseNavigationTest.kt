package com.example.projetoprogramacaomobilei

import android.content.pm.ActivityInfo
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.test.espresso.Espresso.pressBack
import org.junit.Rule
import org.junit.Test

class UniverseNavigationTest {
    @get:Rule val compose = createAndroidComposeRule<MainActivity>()

    private fun waitFor(matcher: SemanticsMatcher) {
        compose.waitUntil(10_000) { compose.onAllNodes(matcher).fetchSemanticsNodes().isNotEmpty() }
    }
    private fun openHome(label: String) {
        compose.onNodeWithTag("home_list").performScrollToNode(hasText(label) and hasClickAction())
        compose.onNode(hasText(label) and hasClickAction()).performClick()
        compose.waitForIdle()
    }
    private fun findItem(name: String) {
        waitFor(hasTestTag("catalog_list"))
        compose.onNodeWithTag("catalog_list").performScrollToNode(hasTestTag("catalog_search"))
        compose.onNodeWithTag("catalog_search").performTextReplacement(name)
        val button = hasText(name) and hasClickAction() and !hasSetTextAction()
        compose.waitForIdle()
        compose.onNodeWithTag("catalog_list").performScrollToNode(button)
        compose.onNode(button).performClick()
        waitFor(hasTestTag("detail_list"))
    }

    @Test fun buscaIgnoraAcentosMostraVazioELimpa() {
        openHome("Estrelas")
        compose.onNodeWithTag("catalog_search").performTextReplacement("POLUX")
        waitFor(hasText("Pólux") and hasClickAction())
        compose.onNodeWithTag("catalog_search").performTextReplacement("zzzzzz")
        waitFor(hasText("Nenhum resultado para \"zzzzzz\""))
        compose.onNodeWithTag("catalog_list").performScrollToNode(hasText("Limpar busca"))
        compose.onNodeWithText("Limpar busca").performClick()
        waitFor(hasText("Sirius") and hasClickAction())
    }

    @Test fun detalheBuscaECuriosidadeSobrevivemARotacaoERecriacao() {
        openHome("Estrelas")
        findItem("Pólux")
        compose.onNodeWithTag("detail_list").performScrollToNode(hasText("Próxima"))
        compose.onNodeWithText("Anterior").assertIsNotEnabled()
        compose.onNodeWithText("Próxima").performClick()
        compose.onNodeWithText("Curiosidade 2 de 4").assertExists()
        compose.activityRule.scenario.onActivity { it.requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE }
        compose.waitForIdle()
        compose.activityRule.scenario.recreate()
        waitFor(hasTestTag("detail_list"))
        compose.onNodeWithTag("detail_list").performScrollToNode(hasText("Curiosidade 2 de 4"))
        compose.onNodeWithText("Curiosidade 2 de 4").assertExists()
        compose.activityRule.scenario.onActivity { it.requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_PORTRAIT }
        compose.waitForIdle()
        compose.onNodeWithContentDescription("Voltar").performClick()
        waitFor(hasTestTag("catalog_search"))
        compose.onNodeWithTag("catalog_list").performScrollToNode(hasTestTag("catalog_search"))
        compose.onNodeWithTag("catalog_search").assertTextContains("Pólux")
        pressBack()
        waitFor(hasTestTag("home_list"))
    }

    @Test fun sistemaSolarMostraTerraEPlanetasAnoes() {
        openHome("Sistema Solar")
        findItem("Terra")
        compose.onNodeWithTag("detail_list").performScrollToNode(hasText("Você está aqui! A Terra é o nosso ponto de referência."))
        compose.onNodeWithText("Você está aqui! A Terra é o nosso ponto de referência.").assertExists()
        compose.onNodeWithContentDescription("Voltar").performClick()
        findItem("Planetas Anões")
        compose.onNodeWithTag("detail_list").performScrollToNode(hasText("Makemake"))
        compose.onNodeWithText("Makemake").assertExists()
    }

    @Test fun constelacoesMostramSecoesEValoresOpcionais() {
        openHome("Constelações")
        waitFor(hasText("Áries") and hasClickAction())
        compose.onNodeWithTag("catalog_list").performScrollToNode(hasText("Zodíaco"))
        compose.onNodeWithText("Zodíaco").assertExists()
        compose.onNodeWithTag("catalog_list").performScrollToNode(hasText("Destaques"))
        compose.onNodeWithText("Destaques").assertExists()
        compose.onNodeWithTag("catalog_list").performScrollToNode(hasText("Demais constelações"))
        findItem("Altar")
        compose.onNodeWithTag("detail_list").performScrollToNode(hasText("Origem"))
        compose.onNodeWithText("Curiosidades").assertDoesNotExist()
        compose.onNodeWithText("Estrela mais brilhante").assertDoesNotExist()
    }

    @Test fun viaLacteaECaixaDeJoiasExibemFotoECredito() {
        openHome("Céu Profundo")
        val examples = listOf(
            Triple("Galáxias", "Via Láctea", "Panorama fotográfico da Via Láctea visto da Terra."),
            Triple("Aglomerados", "Caixa de Joias", "Foto de Caixa de Joias"),
        )
        examples.forEach { (category, name, description) ->
            compose.onNodeWithTag("deep_sky_list").performScrollToNode(hasText(category) and hasClickAction())
            compose.onNode(hasText(category) and hasClickAction()).performClick()
            findItem(name)
            compose.onNodeWithTag("detail_list").performScrollToNode(hasContentDescription(description))
            compose.onNodeWithContentDescription(description).assertIsDisplayed()
            compose.onNodeWithTag("detail_list").performScrollToNode(hasText("Fonte da imagem", substring = true))
            compose.onNodeWithText("CC BY 4.0", substring = true).assertIsDisplayed()
            pressBack()
            waitFor(hasTestTag("catalog_list"))
            pressBack()
            waitFor(hasTestTag("deep_sky_list"))
        }
    }

    @Test fun cincoTiposDeCeuProfundoAbremDetalhes() {
        openHome("Céu Profundo")
        val examples = listOf("Nebulosas" to "Nebulosa de Carina", "Nebulosas Planetárias" to "Nebulosa do Anel",
            "Aglomerados" to "Plêiades", "Galáxias" to "Galáxia de Andrômeda", "Buracos Negros" to "Sagitário A*")
        examples.forEach { (category, item) ->
            compose.onNodeWithTag("deep_sky_list").performScrollToNode(hasText(category) and hasClickAction())
            compose.onNode(hasText(category) and hasClickAction()).performClick()
            findItem(item)
            compose.onNodeWithTag("detail_list").performScrollToNode(hasText("Descrição"))
            compose.onNodeWithText("Descrição").assertExists()
            pressBack()
            waitFor(hasTestTag("catalog_list"))
            pressBack()
            waitFor(hasTestTag("deep_sky_list"))
        }
    }
}
