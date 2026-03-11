package com.example.reviewcompose.ui.screens.register.profile

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.reviewcompose.domain.model.Resource
import com.example.reviewcompose.domain.usercase.RegisterProfileCase
import com.example.reviewcompose.ui.nav.Destination
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch

class RegisterViewModel (
   private val registerProfileCase: RegisterProfileCase
) : ViewModel(){
    var email by mutableStateOf("")
    var gender by mutableStateOf("")
    var birthYear by mutableStateOf("")
    var password by mutableStateOf("")
    var repassword by mutableStateOf("")

    var isLoading by mutableStateOf(false)
    var RegisterError by mutableStateOf<String?>(null)

    private val _navigationEvent = Channel<Destination>()
    val navigationEvent = _navigationEvent.receiveAsFlow()

    fun Register() {
        viewModelScope.launch {
            isLoading = true
            RegisterError = null
            val result = registerProfileCase.invoke(email, password, repassword, gender, birthYear)
            when (result) {
                is Resource.Success<*> -> {
                    _navigationEvent.send(Destination.RegisterStudent)
                }

                is Resource.Loading<*> -> {

                }

                is Resource.Error<*> -> {
                    RegisterError = result.message ?: "Đăng ký thất bại"
                    password = ""
                    repassword = ""
                }
            }
        }
    }
}