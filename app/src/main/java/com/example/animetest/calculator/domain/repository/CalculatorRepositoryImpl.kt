package com.example.animetest.calculator.data.repository

import com.example.animetest.calculator.domain.repository.CalculatorRepository
import net.objecthunter.exp4j.ExpressionBuilder

class CalculatorRepositoryImpl : CalculatorRepository {
    override fun calculate(expression: String): Double {
        return try {
            val expr = ExpressionBuilder(expression).build()
            expr.evaluate()
        } catch (e: Exception) {
            throw IllegalArgumentException("Некорректное выражение")
        }
    }
}