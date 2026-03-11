package com.example.reviewcompose.ui.screens.register // Điều chỉnh lại package theo dự án của bạn

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.reviewcompose.data.remote.SupabaseClient
import com.example.reviewcompose.domain.model.Resource
import com.example.reviewcompose.domain.usercase.RegisterStudentCase
import com.example.reviewcompose.ui.nav.Destination
import io.github.jan.supabase.auth.Auth
import io.github.jan.supabase.auth.auth
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch



class RegisterChildViewModel(
    private val registerStudentCase: RegisterStudentCase,
    private val supabase: Auth
) : ViewModel() {

    var fullName by mutableStateOf("")
    var date_of_birth by mutableStateOf("")
    var gender by mutableStateOf("")
    var pregnancyWeeks by mutableStateOf("")

    var parent_id: String? by mutableStateOf("")

    var isDiagnosed by mutableStateOf("")
    var isScreened by mutableStateOf("")

    var isLoading by mutableStateOf(false)
    var addChildError by mutableStateOf<String?>(null)

    private val _navigationEvent = Channel<Destination>()
    val navigationEvent = _navigationEvent.receiveAsFlow()

    fun registerChild() {

        viewModelScope.launch {
            isLoading = true
            addChildError = null

            parent_id = supabase.currentUserOrNull()?.id

            if (parent_id == null) {
                println("Lỗi: Không tìm thấy ID, vui lòng đăng nhập lại!")
                return@launch
            }

            val result = registerStudentCase.invoke(
                fullName = fullName,
                date_of_birth = date_of_birth,
                gender = gender,
                parent_id = parent_id!!,
                pregnancyWeeks = pregnancyWeeks.toIntOrNull() ?: 0,
                diagnosis_status = isDiagnosed ?: "false",
                screening_status = isScreened ?: "false"
            )


            when (result) {
                is Resource.Success<*> -> {
                    _navigationEvent.send(Destination.FirstMeet)
                }

                is Resource.Loading<*> -> {

                }

                is Resource.Error<*> -> {
                    addChildError = result.message ?: "Đăng kí trẻ thất bại"
                }
            }


            kotlinx.coroutines.delay(1000)
            _navigationEvent.send(Destination.FirstMeet)

            isLoading = false
        }
    }
}