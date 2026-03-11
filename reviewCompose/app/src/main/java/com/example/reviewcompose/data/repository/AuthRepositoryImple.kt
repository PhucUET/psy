package com.example.reviewcompose.data.repository

import android.util.Log
import com.example.reviewcompose.domain.model.Profiles
import com.example.reviewcompose.domain.model.Resource
import com.example.reviewcompose.domain.repository.AuthRepository
import io.github.jan.supabase.auth.Auth
import io.github.jan.supabase.auth.providers.builtin.Email
import io.github.jan.supabase.auth.user.UserInfo

class AuthRepositoryImple (private val supabaseAuth: Auth) : AuthRepository {
    override suspend fun login(email: String, password: String): Resource<Unit> {
        try {
            supabaseAuth.signInWith(Email) {
                this.email = email
                this.password = password
            }
             return Resource.Success(Unit)
        } catch (e : Exception) {
            return Resource.Error(e.message ?: "Lỗi đăng nhập")
        }
    }

    override suspend fun register(email: String, password: String): Resource<String> {
        try {
            val userInfo =  supabaseAuth.signUpWith(Email) {
                this.email = email
                this.password = password
            }
            var userId = userInfo?.id
            Log.d("SupabaseAuth", "Kết quả trả về từ signUp: $userInfo")
            if (userId != null) {
                return Resource.Success(userId)
            } else {
                supabaseAuth.signInWith(Email) {
                    this.email = email
                    this.password = password
                }
                userId = supabaseAuth.currentUserOrNull()?.id
                if(userId != null) {
                    return Resource.Success(userId)
                } else {
                    return Resource.Error("Không trả ve id")
                }

            }
        } catch (e : Exception) {
            return Resource.Error(e.message ?: "Lỗi đăng ký tài khoản")
        }
    }

    override fun getUser(): Profiles? {
        val supabaseProfiles = supabaseAuth.currentUserOrNull()
        return supabaseProfiles?.let {
            Profiles(id = supabaseProfiles.id, email = supabaseProfiles.email ?:"", role = "", status = ""  ?: "")
        }
    }

}