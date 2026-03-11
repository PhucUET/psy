package com.example.reviewcompose.domain.model

import androidx.compose.ui.semantics.Role
import kotlinx.serialization.Serializable

@Serializable
data class Profiles (
    val id : String?,
    val email: String,
    val role: String,
    val status: String,
)