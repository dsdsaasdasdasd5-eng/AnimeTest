package com.example.animetest.auth.presentation

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.animetest.auth.domain.UserRepository
import kotlinx.coroutines.launch

class AuthViewModel(private val userRepository: UserRepository) : ViewModel() {

    private val _authSuccess = MutableLiveData<Boolean>()
    val authSuccess: LiveData<Boolean> = _authSuccess

    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error

    private val _loading = MutableLiveData<Boolean>()
    val loading: LiveData<Boolean> = _loading

    fun checkAutoLogin() {
        _authSuccess.value = userRepository.getCurrentUserId() != null
    }

    fun login(email: String, password: String) {
        val validation = validateCredentials(email, password)
        if (validation != null) {
            _error.value = validation
            return
        }
        _loading.value = true
        viewModelScope.launch {
            val result = userRepository.authorize(email, password)
            if (result.isSuccess) {
                _authSuccess.value = true
                _error.value = null
            } else {
                _authSuccess.value = false
                _error.value = result.exceptionOrNull()?.message ?: "Ошибка"
            }
            _loading.value = false
        }
    }

    fun register(email: String, password: String, confirmPassword: String) {
        val validation = validateRegistration(email, password, confirmPassword)
        if (validation != null) {
            _error.value = validation
            return
        }
        _loading.value = true
        viewModelScope.launch {
            val result = userRepository.register(email, password)
            if (result.isSuccess) {
                _authSuccess.value = true
                _error.value = null
            } else {
                _authSuccess.value = false
                _error.value = result.exceptionOrNull()?.message ?: "Ошибка"
            }
            _loading.value = false
        }
    }

    fun clearError() {
        _error.value = null
    }

    private fun validateCredentials(email: String, password: String): String? {
        if (email.isBlank() || password.isBlank()) return "Заполните все поля"
        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) return "Некорректный email"
        if (password.length < 6) return "Пароль должен быть не меньше 6 символов"
        return null
    }

    private fun validateRegistration(email: String, password: String, confirmPassword: String): String? {
        val base = validateCredentials(email, password)
        if (base != null) return base
        if (password != confirmPassword) return "Пароли не совпадают"
        return null
    }
}


