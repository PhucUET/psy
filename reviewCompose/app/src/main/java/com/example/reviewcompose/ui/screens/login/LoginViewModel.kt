package com.example.reviewcompose.ui.screens.login

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.navOptions
import com.example.reviewcompose.domain.model.Resource
import com.example.reviewcompose.domain.repository.AuthRepository
import com.example.reviewcompose.domain.usercase.LoginProfileCase
import io.github.jan.supabase.auth.providers.builtin.Phone
import kotlinx.coroutines.launch
import com.example.reviewcompose.ui.nav.Destination
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow

class LoginViewModel (
    private val loginProfileCase: LoginProfileCase
) : ViewModel() {
    var email by mutableStateOf("")
    var password by mutableStateOf("")
    var checkBox by mutableStateOf(false)

    var isLoading by mutableStateOf(false)
    var loginError by mutableStateOf<String?>(null)

    private val _navigationEvent = Channel<Destination>()
    val navigationEvent = _navigationEvent.receiveAsFlow()

    fun onLoginClick() {
        viewModelScope.launch {
            isLoading = true
            loginError = null
            val result = loginProfileCase.invoke(email,password)
            isLoading = false
            when(result){
                is Resource.Success<*> -> {
                    _navigationEvent.send(Destination.Main)
                }
                is Resource.Error<*> -> {
                    loginError = result.message ?: "Đăng nhập thất bại"
                    password = ""
                }
                is Resource.Loading<*> -> {

                }
            }

        }
    }

    fun onRegisterClick() {
        viewModelScope.launch {
            _navigationEvent.send(Destination.Register)
        }
    }

    fun onHehe() {
        viewModelScope.launch {
            _navigationEvent.send(Destination.Main)
        }
    }
}