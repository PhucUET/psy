package com.example.reviewcompose.data.dto.auth

import kotlinx.serialization.Serializable
import java.util.UUID

@Serializable
data class UserResponseDto(
    val id: String,
    val fullname: String,
    val status: String
)