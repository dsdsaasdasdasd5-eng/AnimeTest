package com.example.animetest.di

import com.example.animetest.calculator.data.repository.CalculatorRepositoryImpl
import com.example.animetest.calculator.domain.repository.CalculatorRepository
import com.example.animetest.calculator.domain.usecase.CalculateUseCase
import com.example.animetest.calculator.presentation.viewmodel.CalculatorViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val appModule = module {
    // Calculator
    single<CalculatorRepository> { CalculatorRepositoryImpl() }
    factory { CalculateUseCase(get()) }
    viewModel { CalculatorViewModel(get()) }
}