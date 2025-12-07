package com.example.sorteador.domain

import org.junit.Test
import org.junit.Assert.*
import org.junit.Before

class SorteadorNomesTest {

    private lateinit var sorteadorNomes: SorteadorNomes

    @Before
    fun setUp() {
        sorteadorNomes = SorteadorNomes()
    }

    @Test
    fun `funcaoSortearNome deve retornar um nome da lista quando separado por vírgula`() {
        val nomes = "João, Maria, Pedro, Ana"

        val resultado = sorteadorNomes.funcaoSortearNome(nomes)
        assertTrue("Resultado deve ser um dos nomes da lista", 
            resultado in listOf("João", "Maria", "Pedro", "Ana"))
    }

    @Test
    fun `funcaoSortearNome deve retornar um nome da lista quando separado por quebra de linha`() {
        val nomes = "João\nMaria\nPedro\nAna"

        val resultado = sorteadorNomes.funcaoSortearNome(nomes)
        assertTrue("Resultado deve ser um dos nomes da lista", 
            resultado in listOf("João", "Maria", "Pedro", "Ana"))
    }

    @Test
    fun `funcaoSortearNome deve retornar o mesmo nome quando há apenas um nome`() {
        val nome = "João"

        val resultado = sorteadorNomes.funcaoSortearNome(nome)
        assertEquals("Quando há apenas um nome, deve retornar o mesmo", nome, resultado)
    }

    @Test
    fun `funcaoSortearNome deve lançar exceção quando a lista está vazia`() {
        val nomes = ""
        try {
            sorteadorNomes.funcaoSortearNome(nomes)
            fail("Deveria ter lançado IllegalArgumentException")
        } catch (e: IllegalArgumentException) {
            assertTrue("Exceção deve indicar que a lista está vazia", 
                e.message?.contains("vazia") == true || e.message?.contains("vazio") == true)
        }
    }

    @Test
    fun `funcaoSortearNome deve lançar exceção quando a lista contém apenas espaços`() {
        val nomes = "   ,  ,  ,  "
        try {
            sorteadorNomes.funcaoSortearNome(nomes)
            fail("Deveria ter lançado IllegalArgumentException")
        } catch (e: IllegalArgumentException) {
            assertTrue("Exceção deve indicar que a lista está vazia", 
                e.message?.contains("vazia") == true || e.message?.contains("vazio") == true)
        }
    }

    @Test
    fun `funcaoSortearNome deve remover espaços em branco dos nomes`() {
        val nomes = "  João  ,  Maria  ,  Pedro  "

        val resultado = sorteadorNomes.funcaoSortearNome(nomes)
        assertTrue("Resultado deve ser um dos nomes sem espaços extras", 
            resultado in listOf("João", "Maria", "Pedro"))
        assertFalse("Resultado não deve conter espaços extras", resultado.contains("  "))
    }

    @Test
    fun `funcaoSortearNome deve funcionar com nomes separados por vírgula e quebra de linha`() {
        val nomes = "João, Maria\nPedro, Ana"

        val resultado = sorteadorNomes.funcaoSortearNome(nomes)
        assertTrue("Resultado deve ser um dos nomes da lista", 
            resultado in listOf("João", "Maria", "Pedro", "Ana"))
    }

    @Test
    fun `funcaoSortearNome deve retornar valores diferentes em múltiplas chamadas`() {
        val nomes = "João, Maria, Pedro, Ana, Carlos, Julia, Roberto, Fernanda"
        val resultados = mutableSetOf<String>()

        repeat(20) {
            resultados.add(sorteadorNomes.funcaoSortearNome(nomes))
        }
        assertTrue("Deve gerar valores diferentes em múltiplas chamadas", resultados.size > 1)
    }

    @Test
    fun `funcaoSortearNome deve ignorar linhas vazias`() {
        val nomes = "João\n\nMaria\n\nPedro"

        val resultado = sorteadorNomes.funcaoSortearNome(nomes)
        assertTrue("Resultado deve ser um dos nomes válidos", 
            resultado in listOf("João", "Maria", "Pedro"))
    }

    @Test
    fun `funcaoSortearNome deve ignorar vírgulas vazias`() {
        val nomes = "João,,Maria,,Pedro"

        val resultado = sorteadorNomes.funcaoSortearNome(nomes)
        assertTrue("Resultado deve ser um dos nomes válidos", 
            resultado in listOf("João", "Maria", "Pedro"))
    }

    @Test
    fun `funcaoSortearNome deve funcionar com nomes que contêm vírgulas`() {
        val nomes = "João Silva, Maria Santos, Pedro, Ana"

        val resultado = sorteadorNomes.funcaoSortearNome(nomes)
        assertTrue("Resultado deve ser um dos nomes completos", 
            resultado in listOf("João Silva", "Maria Santos", "Pedro", "Ana"))
    }

    @Test
    fun `funcaoSortearNome deve funcionar com lista grande`() {
        val nomes = (1..100).joinToString(",") { "Nome$it" }

        val resultado = sorteadorNomes.funcaoSortearNome(nomes)
        assertTrue("Resultado deve começar com 'Nome'", resultado.startsWith("Nome"))
        assertTrue("Resultado deve ser um dos nomes da lista", resultado in (1..100).map { "Nome$it" })
    }
}

