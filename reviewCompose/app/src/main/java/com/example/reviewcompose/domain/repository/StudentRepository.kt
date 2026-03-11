package com.example.reviewcompose.domain.repository

import com.example.reviewcompose.domain.model.Resource
import com.example.reviewcompose.domain.model.Student

interface StudentRepository {
    suspend fun insertStudent(Student: Student) : Resource<Unit>
}