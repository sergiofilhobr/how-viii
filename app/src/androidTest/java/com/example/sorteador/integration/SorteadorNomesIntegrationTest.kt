package com.example.sorteador.integration

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.sorteador.MainActivity
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class SorteadorNomesIntegrationTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun fluxoCompleto_SortearNomeComVirgula_DeveExibirResultado() {
        composeTestRule.onNodeWithText("Nomes")
            .performClick()
        
        val nomes = "João, Maria, Pedro, Ana, Carlos"
        
        composeTestRule.onAllNodesWithText("Lista de Nomes")
            .onFirst()
            .performTextInput(nomes)
        
        composeTestRule.onNodeWithText("Sortear Nome")
            .performClick()
        
        composeTestRule.onNodeWithText("Nome Sorteado")
            .assertIsDisplayed()
        
        val nomesLista = nomes.split(",").map { it.trim() }
        var nomeEncontrado = false
        nomesLista.forEach { nome ->
            try {
                composeTestRule.onNodeWithText(nome, substring = false)
                    .assertIsDisplayed()
                nomeEncontrado = true
            } catch (e: AssertionError) {
            }
        }
        org.junit.Assert.assertTrue("Resultado deve ser um dos nomes da lista", nomeEncontrado)
    }

    @Test
    fun fluxoCompleto_SortearNomeComQuebraDeLinha_DeveExibirResultado() {
        composeTestRule.onNodeWithText("Nomes")
            .performClick()
        
        val nomes = "João\nMaria\nPedro\nAna"
        
        composeTestRule.onAllNodesWithText("Lista de Nomes")
            .onFirst()
            .performTextInput(nomes)
        
        composeTestRule.onNodeWithText("Sortear Nome")
            .performClick()
        
        composeTestRule.onNodeWithText("Nome Sorteado")
            .assertIsDisplayed()
    }

    @Test
    fun fluxoCompleto_ValidarListaVazia_DeveExibirErro() {
        composeTestRule.onNodeWithText("Nomes")
            .performClick()
        
        composeTestRule.onAllNodesWithText("Lista de Nomes")
            .onFirst()
            .performTextInput("   ,  ,  ")
        
        composeTestRule.onNodeWithText("Sortear Nome")
            .performClick()
        
        composeTestRule.onAllNodesWithText(Regex(".*vazia.*|.*vazio.*", RegexOption.IGNORE_CASE))
            .onFirst()
            .assertIsDisplayed()
        
        composeTestRule.onAllNodesWithText("Nome Sorteado")
            .assertCountEquals(0)
    }

    @Test
    fun fluxoCompleto_MultiplosSorteios_DeveGerarResultadosDiferentes() {
        composeTestRule.onNodeWithText("Nomes")
            .performClick()
        
        val nomes = "João, Maria, Pedro, Ana, Carlos, Julia, Roberto, Fernanda, Lucas, Sofia"
        val resultados = mutableSetOf<String>()
        
        repeat(10) {
            composeTestRule.onAllNodesWithText("Lista de Nomes")
                .onFirst()
                .performTextReplacement(nomes)
            
            composeTestRule.onNodeWithText("Sortear Nome")
                .performClick()
            
            composeTestRule.onNodeWithText("Nome Sorteado")
                .assertIsDisplayed()
            
            val nomesLista = nomes.split(",").map { it.trim() }
            nomesLista.forEach { nome ->
                try {
                    composeTestRule.onNodeWithText(nome, substring = false)
                        .assertIsDisplayed()
                    resultados.add(nome)
                    return@repeat
                } catch (e: AssertionError) {
                }
            }
        }
        
        org.junit.Assert.assertTrue(
            "Deve gerar valores diferentes em múltiplos sorteios",
            resultados.size > 1
        )
    }

    @Test
    fun fluxoCompleto_ListaUnica_DeveRetornarMesmoNome() {
        composeTestRule.onNodeWithText("Nomes")
            .performClick()
        
        val nome = "João"
        
        composeTestRule.onAllNodesWithText("Lista de Nomes")
            .onFirst()
            .performTextInput(nome)
        
        composeTestRule.onNodeWithText("Sortear Nome")
            .performClick()
        
        composeTestRule.onNodeWithText(nome, substring = false)
            .assertIsDisplayed()
    }

    @Test
    fun fluxoCompleto_AlterarNomesAposResultado_DeveLimparResultado() {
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
    fun fluxoCompleto_NomesComEspacos_DeveRemoverEspacosExtras() {
        composeTestRule.onNodeWithText("Nomes")
            .performClick()
        
        val nomes = "  João  ,  Maria  ,  Pedro  "
        
        composeTestRule.onAllNodesWithText("Lista de Nomes")
            .onFirst()
            .performTextInput(nomes)
        
        composeTestRule.onNodeWithText("Sortear Nome")
            .performClick()
        
        composeTestRule.onNodeWithText("Nome Sorteado")
            .assertIsDisplayed()
        
        val nomesLimpos = listOf("João", "Maria", "Pedro")
        var nomeEncontrado = false
        nomesLimpos.forEach { nome ->
            try {
                composeTestRule.onNodeWithText(nome, substring = false)
                    .assertIsDisplayed()
                nomeEncontrado = true
            } catch (e: AssertionError) {
            }
        }
        org.junit.Assert.assertTrue("Resultado deve ser um dos nomes sem espaços extras", nomeEncontrado)
    }

    @Test
    fun fluxoCompleto_NavegarEntreAbas_DeveManterEstado() {
        composeTestRule.onAllNodesWithText("Mínimo")
            .onFirst()
            .performTextInput("1")
        
        composeTestRule.onAllNodesWithText("Máximo")
            .onFirst()
            .performTextInput("10")
        
        composeTestRule.onNodeWithText("Nomes")
            .performClick()
        
        composeTestRule.onNodeWithText("Sorteador de Nomes")
            .assertIsDisplayed()
        
        composeTestRule.onNodeWithText("Números")
            .performClick()
        
        composeTestRule.onNodeWithText("Sorteador de Números")
            .assertIsDisplayed()
    }
}

