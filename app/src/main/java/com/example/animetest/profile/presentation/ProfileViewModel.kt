package com.example.animetest.profile.presentation

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.animetest.auth.domain.UserRepository
import kotlinx.coroutines.launch

class ProfileViewModel(private val userRepository: UserRepository) : ViewModel() {

    private val _email = MutableLiveData<String?>()
    val email: LiveData<String?> = _email

    fun load() {
        viewModelScope.launch {
            _email.value = userRepository.getCurrentUserEmail()
        }
    }

    fun logout() {
        userRepository.logout()
        _email.value = null
    }
}


