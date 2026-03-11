package com.example.reviewcompose.domain.usercase

import com.example.reviewcompose.domain.model.Resource
import com.example.reviewcompose.domain.model.Student
import com.example.reviewcompose.domain.repository.StudentRepository

class RegisterStudentCase(
    private val studentRepository: StudentRepository
)  {
    suspend operator fun invoke(parent_id : String,fullName: String, date_of_birth: String, gender: String, pregnancyWeeks: Int
                                ,diagnosis_status: String,screening_status: String  ) : Resource<Unit> {
        if (fullName.isBlank() || date_of_birth.isBlank() || gender.isBlank() || pregnancyWeeks == null
            || diagnosis_status.isBlank() || screening_status.isBlank() || parent_id.isBlank() ) {
            return Resource.Error("Vui lòng nhập đầy đủ thông tin")
        }

        val student = Student(fullName,parent_id,date_of_birth,gender,pregnancyWeeks,diagnosis_status,screening_status)
        val authResult = studentRepository.insertStudent(student)

        return when (authResult) {
            is Resource.Success -> {
                Resource.Success(Unit)
            }

            is Resource.Error -> {
                Resource.Error(authResult.message ?: "Lỗi đăng ký tài khoản")
            }

            is Resource.Loading -> {
                Resource.Loading()
            }
        }
    }
}