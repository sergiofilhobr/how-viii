package com.example.sorteador.domain

import kotlin.random.Random

class SorteadorNomes {

    fun funcaoSortearNome(nomes: String): String {
        if (nomes.isBlank()) {
            throw IllegalArgumentException("A lista de nomes não pode estar vazia")
        }

        val nomesProcessados = nomes
            .replace("\n", ",")
            .split(",")
            .map { it.trim() }
            .filter { it.isNotBlank() }

        if (nomesProcessados.isEmpty()) {
            throw IllegalArgumentException("A lista de nomes está vazia após processamento")
        }
        return nomesProcessados[Random.nextInt(0, nomesProcessados.size)]
    }
}

