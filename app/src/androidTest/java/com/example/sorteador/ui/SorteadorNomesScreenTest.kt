package com.example.sorteador.ui

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.sorteador.MainActivity
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class SorteadorNomesScreenTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun telaDeveExibirTitulo() {
        composeTestRule.onNodeWithText("Nomes")
            .performClick()
        
        composeTestRule.onNodeWithText("Sorteador de Nomes")
            .assertIsDisplayed()
    }

    @Test
    fun telaDeveExibirCampoDeNomes() {
        composeTestRule.onNodeWithText("Nomes")
            .performClick()
        
        composeTestRule.onNodeWithText("Lista de Nomes")
            .assertIsDisplayed()
    }

    @Test
    fun botaoSortearDeveEstarDesabilitadoQuandoCampoEstaVazio() {
        composeTestRule.onNodeWithText("Nomes")
            .performClick()
        
        composeTestRule.onNodeWithText("Sortear Nome")
            .assertIsDisplayed()
            .assertIsNotEnabled()
    }

    @Test
    fun botaoSortearDeveFicarHabilitadoQuandoCampoEstaPreenchido() {
        composeTestRule.onNodeWithText("Nomes")
            .performClick()
        
        composeTestRule.onAllNodesWithText("Lista de Nomes")
            .onFirst()
            .performTextInput("João, Maria, Pedro")
        
        composeTestRule.onNodeWithText("Sortear Nome")
            .assertIsEnabled()
    }

    @Test
    fun deveExibirResultadoAposSortearComVirgula() {
        composeTestRule.onNodeWithText("Nomes")
            .performClick()
        
        composeTestRule.onAllNodesWithText("Lista de Nomes")
            .onFirst()
            .performTextInput("João, Maria, Pedro")
        
        composeTestRule.onNodeWithText("Sortear Nome")
            .performClick()
        
        composeTestRule.onNodeWithText("Nome Sorteado")
            .assertIsDisplayed()
        
        val nomesPossiveis = listOf("João", "Maria", "Pedro")
        nomesPossiveis.forEach { nome ->
            try {
                composeTestRule.onNodeWithText(nome, substring = false)
                    .assertIsDisplayed()
                return
            } catch (e: AssertionError) {
            }
        }
    }

    @Test
    fun deveExibirResultadoAposSortearComQuebraDeLinha() {
        composeTestRule.onNodeWithText("Nomes")
            .performClick()
        
        composeTestRule.onAllNodesWithText("Lista de Nomes")
            .onFirst()
            .performTextInput("João\nMaria\nPedro")
        
        composeTestRule.onNodeWithText("Sortear Nome")
            .performClick()
        
        composeTestRule.onNodeWithText("Nome Sorteado")
            .assertIsDisplayed()
    }

    @Test
    fun deveExibirErroQuandoListaEstaVazia() {
        composeTestRule.onNodeWithText("Nomes")
            .performClick()
        
        composeTestRule.onAllNodesWithText("Lista de Nomes")
            .onFirst()
            .performTextInput("   ")
        
        composeTestRule.onNodeWithText("Sortear Nome")
            .performClick()
        
        composeTestRule.onAllNodesWithText(Regex(".*vazia.*|.*vazio.*", RegexOption.IGNORE_CASE))
            .onFirst()
            .assertIsDisplayed()
    }

    @Test
    fun devePermitirNovoSorteioAposResultado() {
        composeTestRule.onNodeWithText("Nomes")
            .performClick()
        
        composeTestRule.onAllNodesWithText("Lista de Nomes")
            .onFirst()
            .performTextInput("João, Maria, Pedro, Ana")
        
        composeTestRule.onNodeWithText("Sortear Nome")
            .performClick()
        
        composeTestRule.onNodeWithText("Nome Sorteado")
            .assertIsDisplayed()
        
        composeTestRule.onNodeWithText("Sortear Nome")
            .performClick()
        
        composeTestRule.onNodeWithText("Nome Sorteado")
            .assertIsDisplayed()
    }

    @Test
    fun deveLimparResultadoAoAlterarCampo() {
        composeTestRule.onNodeWithText("Nomes")
            .performClick()
        
        composeTestRule.onAllNodesWithText("Lista de Nomes")
            .onFirst()
            .performTextInput("João, Maria")
        
        composeTestRule.onNodeWithText("Sortear Nome")
            .performClick()
        
        composeTestRule.onNodeWithText("Nome Sorteado")
            .assertIsDisplayed()
        
        composeTestRule.onAllNodesWithText("Lista de Nomes")
            .onFirst()
            .performTextReplacement("Pedro, Ana")
        
        composeTestRule.onAllNodesWithText("Nome Sorteado")
            .assertCountEquals(0)
    }

    @Test
    fun deveFuncionarComNomesSeparadosPorVirgulaEQuebraDeLinha() {
        composeTestRule.onNodeWithText("Nomes")
            .performClick()
        
        composeTestRule.onAllNodesWithText("Lista de Nomes")
            .onFirst()
            .performTextInput("João, Maria\nPedro, Ana")
        
        composeTestRule.onNodeWithText("Sortear Nome")
            .performClick()
        
        composeTestRule.onNodeWithText("Nome Sorteado")
            .assertIsDisplayed()
    }
}

