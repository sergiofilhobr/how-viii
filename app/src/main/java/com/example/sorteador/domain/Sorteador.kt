package com.example.sorteador.domain

import kotlin.random.Random

class Sorteador {

    fun funcaoSortear(min: Int, max: Int): Int {
        if (min > max) {
            throw IllegalArgumentException("O valor mínimo ($min) não pode ser maior que o máximo ($max)")
        }
        
        return Random.nextInt(min, max + 1)
    }
}

