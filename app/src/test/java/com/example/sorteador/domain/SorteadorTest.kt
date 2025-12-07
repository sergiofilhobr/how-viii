package com.example.sorteador.domain

import org.junit.Test
import org.junit.Assert.*
import org.junit.Before

class SorteadorTest {

    private lateinit var sorteador: Sorteador

    @Before
    fun setUp() {
        sorteador = Sorteador()
    }

    @Test
    fun `funcaoSortear deve retornar um número dentro do intervalo válido`() {
        val min = 1
        val max = 10

        val resultado = sorteador.funcaoSortear(min, max)
        assertTrue("Resultado deve ser maior ou igual ao mínimo", resultado >= min)
        assertTrue("Resultado deve ser menor ou igual ao máximo", resultado <= max)
    }

    @Test
    fun `funcaoSortear deve retornar o mesmo número quando min e max são iguais`() {
        val valor = 5

        val resultado = sorteador.funcaoSortear(valor, valor)
        assertEquals("Quando min e max são iguais, deve retornar o mesmo valor", valor, resultado)
    }

    @Test
    fun `funcaoSortear deve lançar exceção quando min é maior que max`() {
        val min = 10
        val max = 5
        try {
            sorteador.funcaoSortear(min, max)
            fail("Deveria ter lançado IllegalArgumentException")
        } catch (e: IllegalArgumentException) {
            assertTrue("Exceção deve indicar que mínimo é maior que máximo", 
                e.message?.contains("mínimo") == true || e.message?.contains("máximo") == true)
        }
    }

    @Test
    fun `funcaoSortear deve funcionar com números negativos`() {
        val min = -10
        val max = -1

        val resultado = sorteador.funcaoSortear(min, max)
        assertTrue("Resultado deve ser maior ou igual ao mínimo negativo", resultado >= min)
        assertTrue("Resultado deve ser menor ou igual ao máximo negativo", resultado <= max)
    }

    @Test
    fun `funcaoSortear deve funcionar com intervalo que inclui zero`() {
        val min = -5
        val max = 5

        val resultado = sorteador.funcaoSortear(min, max)
        assertTrue("Resultado deve estar no intervalo [-5, 5]", resultado >= min && resultado <= max)
    }

    @Test
    fun `funcaoSortear deve retornar valores diferentes em múltiplas chamadas`() {
        val min = 1
        val max = 100
        val resultados = mutableSetOf<Int>()

        repeat(50) {
            resultados.add(sorteador.funcaoSortear(min, max))
        }
        assertTrue("Deve gerar valores diferentes em múltiplas chamadas", resultados.size > 1)
    }

    @Test
    fun `funcaoSortear deve funcionar com intervalo grande`() {
        val min = 1
        val max = 1000000

        val resultado = sorteador.funcaoSortear(min, max)
        assertTrue("Resultado deve estar no intervalo grande", resultado >= min && resultado <= max)
    }
}

