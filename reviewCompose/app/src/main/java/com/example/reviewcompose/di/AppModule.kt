package com.example.reviewcompose.di

import com.example.reviewcompose.data.repository.AuthRepositoryImple
import com.example.reviewcompose.data.repository.ProfilesRepositoryImple
import com.example.reviewcompose.data.repository.StudentRespositoryImple
import com.example.reviewcompose.domain.repository.AuthRepository
import com.example.reviewcompose.domain.repository.ProfilesRepository
import com.example.reviewcompose.domain.repository.StudentRepository
import com.example.reviewcompose.domain.usercase.LoginProfileCase
import com.example.reviewcompose.domain.usercase.RegisterProfileCase
import com.example.reviewcompose.domain.usercase.RegisterStudentCase
import com.example.reviewcompose.ui.screens.login.LoginViewModel
import com.example.reviewcompose.ui.screens.register.RegisterChildViewModel
import com.example.reviewcompose.ui.screens.register.profile.RegisterViewModel
// Đừng quên import các thư viện của Supabase
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.auth.Auth
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.postgrest.postgrest
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

// Khai báo URL và KEY của Supabase (Tốt nhất nên để trong file Constants/BuildConfig)
private const val SUPABASE_URL = "https://tnfmedqfdhiextildkef.supabase.co"
private const val SUPABASE_KEY = "sb_publishable_mPVnOAG_UHHBwG7fXNzK5A_-WxFyjbt"

val appModule = module {

    // --- 1. Tạo Supabase Client (Singleton) ---
    single {
        createSupabaseClient(
            supabaseUrl = SUPABASE_URL,
            supabaseKey = SUPABASE_KEY
        ) {
            install(Auth)
            install(io.github.jan.supabase.postgrest.Postgrest)
        }
    }

    single {
        get<io.github.jan.supabase.SupabaseClient>().auth
    }
    single {
        get<io.github.jan.supabase.SupabaseClient>().postgrest
    }

    single<AuthRepository> { AuthRepositoryImple(get()) }
    single<ProfilesRepository> { ProfilesRepositoryImple(get ()) }
    single <StudentRepository> { StudentRespositoryImple(get ()) }

    factory { LoginProfileCase(get()) }
    factory { RegisterProfileCase(get(), get()) }
    factory { RegisterStudentCase(get ()) }


    viewModel { LoginViewModel(get()) }
    viewModel { RegisterViewModel(get()) }
    viewModel { RegisterChildViewModel(get(),get()) }
}