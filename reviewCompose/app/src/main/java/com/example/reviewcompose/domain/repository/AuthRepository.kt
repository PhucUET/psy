package com.example.reviewcompose.domain.repository

import com.example.reviewcompose.domain.model.Profiles
import com.example.reviewcompose.domain.model.Resource

interface AuthRepository {
    suspend fun login(email: String, password: String): Resource<Unit>

    suspend fun register(email: String, password: String): Resource<String>
    fun getUser(): Profiles?
}