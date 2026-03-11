package com.example.reviewcompose.domain.usercase


import com.example.reviewcompose.domain.repository.AuthRepository
import com.example.reviewcompose.domain.model.Profiles
import com.example.reviewcompose.domain.model.Resource
import io.github.jan.supabase.auth.OtpType

class LoginProfileCase(private val authrepository : AuthRepository ){
    suspend operator fun invoke(email: String, password: String) : Resource<Profiles> {
        if(email.isBlank() == true || password.isBlank()) {
            return Resource.Error("Không được để trống")
        }
        if (password.length < 6) {
            return Resource.Error("Mật khẩu phải có ít nhất 6 ký tự")
        }
         val unit = authrepository.login(email,password)

        return when (unit) {
            is Resource.Success -> {
                val profile = authrepository.getUser()
                if (profile != null) {
                    Resource.Success(profile)
                } else {
                    Resource.Error("Không tìm thấy thông tin hồ sơ")
                }
            }
            is Resource.Error -> {
                Resource.Error(unit.message ?: "Không thấy lỗi")
            }
            is Resource.Loading -> {
                Resource.Loading()
            }
        }
    }
}