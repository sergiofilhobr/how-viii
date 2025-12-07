package com.example.sorteador.integration

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.sorteador.MainActivity
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class SorteadorIntegrationTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun fluxoCompleto_SortearNumeroValido_DeveExibirResultado() {
        val min = "1"
        val max = "100"
        
        composeTestRule.onAllNodesWithText("Mínimo")
            .onFirst()
            .performTextInput(min)
        
        composeTestRule.onAllNodesWithText("Máximo")
            .onFirst()
            .performTextInput(max)
        
        composeTestRule.onNodeWithText("Sortear")
            .performClick()
        
        composeTestRule.onNodeWithText("Número Sorteado")
            .assertIsDisplayed()
        
        composeTestRule.onAllNodesWithText(Regex("^\\d+$"))
            .filter { 
                val texto = it.getText()
                val numero = texto.toIntOrNull()
                numero != null && numero >= min.toInt() && numero <= max.toInt()
            }
            .onFirst()
            .assertIsDisplayed()
    }

    @Test
    fun fluxoCompleto_ValidarEntradaInvalida_DeveExibirErro() {
        val min = "100"
        val max = "1"
        
        composeTestRule.onAllNodesWithText("Mínimo")
            .onFirst()
            .performTextInput(min)
        
        composeTestRule.onAllNodesWithText("Máximo")
            .onFirst()
            .performTextInput(max)
        
        composeTestRule.onNodeWithText("Sortear")
            .performClick()
        
        composeTestRule.onAllNodesWithText(Regex(".*mínimo.*máximo.*|.*máximo.*mínimo.*", RegexOption.IGNORE_CASE))
            .onFirst()
            .assertIsDisplayed()
        
        composeTestRule.onAllNodesWithText("Número Sorteado")
            .assertCountEquals(0)
    }

    @Test
    fun fluxoCompleto_MultiplosSorteios_DeveGerarResultadosDiferentes() {
        val min = "1"
        val max = "1000"
        val resultados = mutableSetOf<String>()
        
        repeat(5) {
            composeTestRule.onAllNodesWithText("Mínimo")
                .onFirst()
                .performTextReplacement(min)
            
            composeTestRule.onAllNodesWithText("Máximo")
                .onFirst()
                .performTextReplacement(max)
            
            composeTestRule.onNodeWithText("Sortear")
                .performClick()
            
            val resultadoNode = composeTestRule.onAllNodesWithText(Regex("^\\d+$"))
                .filter { 
                    val texto = it.getText()
                    val numero = texto.toIntOrNull()
                    numero != null && numero >= min.toInt() && numero <= max.toInt()
                }
                .onFirst()
            
            resultadoNode.assertIsDisplayed()
            resultados.add(resultadoNode.getText())
        }
        
        org.junit.Assert.assertTrue(
            "Deve gerar valores diferentes em múltiplos sorteios",
            resultados.size > 1
        )
    }

    @Test
    fun fluxoCompleto_IntervaloComZero_DeveFuncionar() {
        val min = "-10"
        val max = "10"
        
        composeTestRule.onAllNodesWithText("Mínimo")
            .onFirst()
            .performTextInput(min)
        
        composeTestRule.onAllNodesWithText("Máximo")
            .onFirst()
            .performTextInput(max)
        
        composeTestRule.onNodeWithText("Sortear")
            .performClick()
        
        composeTestRule.onNodeWithText("Número Sorteado")
            .assertIsDisplayed()
        
        composeTestRule.onAllNodesWithText(Regex("^-?\\d+$"))
            .filter { 
                val texto = it.getText()
                val numero = texto.toIntOrNull()
                numero != null && numero >= min.toInt() && numero <= max.toInt()
            }
            .onFirst()
            .assertIsDisplayed()
    }

    @Test
    fun fluxoCompleto_IntervaloUnico_DeveRetornarMesmoNumero() {
        val valor = "42"
        
        composeTestRule.onAllNodesWithText("Mínimo")
            .onFirst()
            .performTextInput(valor)
        
        composeTestRule.onAllNodesWithText("Máximo")
            .onFirst()
            .performTextInput(valor)
        
        composeTestRule.onNodeWithText("Sortear")
            .performClick()
        
        composeTestRule.onNodeWithText(valor)
            .assertIsDisplayed()
    }

    @Test
    fun fluxoCompleto_AlterarValoresAposResultado_DeveLimparResultado() {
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
        
        composeTestRule.onAllNodesWithText("Mínimo")
            .onFirst()
            .performTextReplacement("20")
        
        composeTestRule.onAllNodesWithText("Número Sorteado")
            .assertCountEquals(0)
    }
}

