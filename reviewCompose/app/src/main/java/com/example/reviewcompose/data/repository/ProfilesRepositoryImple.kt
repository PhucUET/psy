package com.example.reviewcompose.data.repository

import com.example.reviewcompose.domain.model.Profiles
import com.example.reviewcompose.domain.model.Resource
import com.example.reviewcompose.domain.repository.ProfilesRepository
import io.github.jan.supabase.postgrest.Postgrest

class ProfilesRepositoryImple(
    private val postgrest: Postgrest
) : ProfilesRepository {
    override suspend fun insertProfile(profiles: Profiles): Resource<Unit> {
        return try {
            postgrest["profiles"].insert(profiles)
            Resource.Success(Unit)
        } catch (e : Exception) {
            e.printStackTrace()
            Resource.Error(e.message ?: "Lỗi khi lưu thông tin người dùng mới")
        }
    }
}