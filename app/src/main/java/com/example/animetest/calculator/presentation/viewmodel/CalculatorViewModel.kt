package com.example.animetest.calculator.presentation.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.animetest.calculator.domain.usecase.CalculateUseCase

class CalculatorViewModel(
    private val calculateUseCase: CalculateUseCase
) : ViewModel() {

    private val _result = MutableLiveData<String>()
    val result: LiveData<String> = _result

    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error

    fun calculate(expression: String) {
        _error.value = null
        try {
            val calculatedResult = calculateUseCase(expression)
            _result.value = calculatedResult.toString()
        } catch (e: Exception) {
            _error.value = e.message ?: "Ошибка вычисления"
        }
    }

    fun clearError() {
        _error.value = null
    }
}