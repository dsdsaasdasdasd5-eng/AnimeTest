package com.example.animetest.calculator.domain.repository

interface CalculatorRepository {
    fun calculate(expression: String): Double
}