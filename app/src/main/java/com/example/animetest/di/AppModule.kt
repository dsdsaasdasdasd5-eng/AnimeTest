package com.example.animetest.di

import androidx.room.Room
import com.example.animetest.auth.data.AppDatabase
import com.example.animetest.auth.domain.SessionManager
import com.example.animetest.auth.domain.UserRepository
import com.example.animetest.calculator.data.repository.CalculatorRepositoryImpl
import com.example.animetest.calculator.domain.repository.CalculatorRepository
import com.example.animetest.calculator.domain.usecase.CalculateUseCase
import com.example.animetest.calculator.presentation.viewmodel.CalculatorViewModel
import com.example.animetest.auth.presentation.AuthViewModel
import com.example.animetest.profile.presentation.ProfileViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val appModule = module {
    // Calculator
    single<CalculatorRepository> { CalculatorRepositoryImpl() }
    factory { CalculateUseCase(get()) }
    viewModel { CalculatorViewModel(get()) }

    // Room DB
    single {
        Room.databaseBuilder(get(), AppDatabase::class.java, "app_db")
            .fallbackToDestructiveMigration()
            .build()
    }
    single { get<AppDatabase>().userDao() }

    // Auth
    single { SessionManager(get()) }
    single { UserRepository(get(), get()) }
    viewModel { AuthViewModel(get()) }
    viewModel { ProfileViewModel(get()) }
}