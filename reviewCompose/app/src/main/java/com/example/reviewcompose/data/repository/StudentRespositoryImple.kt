package com.example.reviewcompose.data.repository

import com.example.reviewcompose.domain.model.Resource
import com.example.reviewcompose.domain.model.Student
import com.example.reviewcompose.domain.repository.StudentRepository
import io.github.jan.supabase.postgrest.Postgrest

class StudentRespositoryImple(
    private val postgrest: Postgrest
) : StudentRepository {
    override suspend fun insertStudent(Student: Student): Resource<Unit> {
        return try {
            postgrest["students"].insert(Student)
            Resource.Success(Unit)
        } catch (e : Exception) {
            e.printStackTrace()
            Resource.Error(e.message ?: "Lỗi khi lưu thông tin học sinh mới")
        }
    }
}