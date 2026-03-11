package com.example.reviewcompose.domain.repository

import com.example.reviewcompose.domain.model.Profiles
import com.example.reviewcompose.domain.model.Resource

interface ProfilesRepository {
    suspend fun insertProfile(profiles: Profiles): Resource<Unit>
}