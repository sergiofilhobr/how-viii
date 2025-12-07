package com.example.sorteador.ui

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.sorteador.MainActivity
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class SorteadorScreenTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun telaDeveExibirTitulo() {
        composeTestRule.onNodeWithText("Sorteador de Números")
            .assertIsDisplayed()
    }

    @Test
    fun telaDeveExibirCamposMinimoEMaximo() {
        composeTestRule.onNodeWithText("Mínimo")
            .assertIsDisplayed()
        
        composeTestRule.onNodeWithText("Máximo")
            .assertIsDisplayed()
    }

    @Test
    fun botaoSortearDeveEstarDesabilitadoQuandoCamposEstaoVazios() {
        composeTestRule.onNodeWithText("Sortear")
            .assertIsDisplayed()
            .assertIsNotEnabled()
    }

    @Test
    fun botaoSortearDeveFicarHabilitadoQuandoCamposEstaoPreenchidos() {
        composeTestRule.onAllNodesWithText("Mínimo")
            .onFirst()
            .performTextInput("1")
        
        composeTestRule.onAllNodesWithText("Máximo")
            .onFirst()
            .performTextInput("10")
        
        composeTestRule.onNodeWithText("Sortear")
            .assertIsEnabled()
    }

    @Test
    fun deveExibirResultadoAposSortear() {
        composeTestRule.onAllNodesWithText("Mínimo")
            .onFirst()
            .performTextInput("1")
        
        composeTestRule.onAllNodesWithText("Máximo")
            .onFirst()
            .performTextInput("10")
        
        composeTestRule.onNodeWithText("Sortear")
            .performClick()
        
        composeTestRule.onNodeWithText("Número Sorteado")
            .assertIsDisplayed()
        
        composeTestRule.onAllNodesWithText(Regex("^\\d+$"))
            .filter { 
                val texto = it.getText()
                val numero = texto.toIntOrNull()
                numero != null && numero >= 1 && numero <= 10
            }
            .onFirst()
            .assertIsDisplayed()
    }

    @Test
    fun deveExibirErroQuandoMinimoEhMaiorQueMaximo() {
        composeTestRule.onAllNodesWithText("Mínimo")
            .onFirst()
            .performTextInput("10")
        
        composeTestRule.onAllNodesWithText("Máximo")
            .onFirst()
            .performTextInput("1")
        
        composeTestRule.onNodeWithText("Sortear")
            .performClick()
        
        composeTestRule.onAllNodesWithText(Regex(".*mínimo.*máximo.*|.*máximo.*mínimo.*", RegexOption.IGNORE_CASE))
            .onFirst()
            .assertIsDisplayed()
    }

    @Test
    fun deveExibirErroQuandoValorNaoEhNumero() {
        composeTestRule.onAllNodesWithText("Mínimo")
            .onFirst()
            .performTextInput("abc")
        
        composeTestRule.onAllNodesWithText("Máximo")
            .onFirst()
            .performTextInput("10")
        
        composeTestRule.onNodeWithText("Sortear")
            .performClick()
        
        composeTestRule.onAllNodesWithText(Regex(".*válido.*", RegexOption.IGNORE_CASE))
            .onFirst()
            .assertIsDisplayed()
    }

    @Test
    fun resultadoDeveEstarNoIntervaloDefinido() {
        val min = 5
        val max = 15
        
        composeTestRule.onAllNodesWithText("Mínimo")
            .onFirst()
            .performTextInput(min.toString())
        
        composeTestRule.onAllNodesWithText("Máximo")
            .onFirst()
            .performTextInput(max.toString())
        
        composeTestRule.onNodeWithText("Sortear")
            .performClick()
        
        composeTestRule.onAllNodesWithText(Regex("^\\d+$"))
            .filter { 
                val texto = it.getText()
                val numero = texto.toIntOrNull()
                numero != null && numero >= min && numero <= max
            }
            .onFirst()
            .assertIsDisplayed()
    }

    @Test
    fun devePermitirNovoSorteioAposResultado() {
        composeTestRule.onAllNodesWithText("Mínimo")
            .onFirst()
            .performTextInput("1")
        
        composeTestRule.onAllNodesWithText("Máximo")
            .onFirst()
            .performTextInput("100")
        
        composeTestRule.onNodeWithText("Sortear")
            .performClick()
        
        composeTestRule.onNodeWithText("Número Sorteado")
            .assertIsDisplayed()
        
        composeTestRule.onNodeWithText("Sortear")
            .performClick()
        
        composeTestRule.onNodeWithText("Número Sorteado")
            .assertIsDisplayed()
    }
}

