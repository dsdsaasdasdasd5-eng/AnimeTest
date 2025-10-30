package com.example.animetest.calculator.domain.usecase

import com.example.animetest.calculator.domain.repository.CalculatorRepository

class CalculateUseCase(
    private val repository: CalculatorRepository
) {
    operator fun invoke(expression: String): Double {
        return repository.calculate(expression)
    }
}