package com.example.reviewcompose.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class Student (
    val full_name: String,
    val parent_id: String,
    val date_of_birth: String,
    val gender: String,
    val gestational_age: Int,
    val diagnosis_status: String,
    val screening_status: String
)