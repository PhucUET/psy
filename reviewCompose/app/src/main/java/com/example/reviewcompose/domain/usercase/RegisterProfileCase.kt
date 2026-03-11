package com.example.reviewcompose.domain.usercase

import androidx.compose.ui.input.pointer.PointerEventPass
import com.example.reviewcompose.domain.model.Profiles
import com.example.reviewcompose.domain.model.Resource
import com.example.reviewcompose.domain.repository.AuthRepository
import com.example.reviewcompose.domain.repository.ProfilesRepository
import io.github.jan.supabase.auth.OtpType

class RegisterProfileCase (
    private val authrepository: AuthRepository,
    private val profilesRepository: ProfilesRepository
) {
    suspend operator fun invoke(
        email: String,
        password: String,
        repassword: String,
        gender: String,
        birthYear: String
    ): Resource<Profiles> {

        if (email.isBlank() || password.isBlank() || repassword.isBlank() || gender.isBlank() || birthYear.isBlank()) {
            return Resource.Error("Vui lòng nhập đầy đủ thông tin")
        }
        if (password != repassword) {
            return Resource.Error("Mật khẩu không khớp")
        }

        val authResult = authrepository.register(email, password)

        return when (authResult) {
            is Resource.Success -> {
                val newUserId = authResult.data
                val newProfile = Profiles(
                    id = newUserId,
                    email = email,
                    role = gender,
                    status = birthYear
                )

                val dbResult = profilesRepository.insertProfile(newProfile)

                Resource.Success(newProfile)
            }

            is Resource.Error -> {
                Resource.Error(authResult.message ?: "Lỗi đăng ký tài khoản")
            }

            is Resource.Loading -> {
                Resource.Loading()
            }
        }
    }
}