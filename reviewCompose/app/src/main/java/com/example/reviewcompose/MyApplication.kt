package com.example.reviewcompose // Đổi theo package của bạn

import android.app.Application
import com.example.reviewcompose.di.appModule // Import module của bạn
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin

class MyApplication : Application() {
    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidLogger() // Log lỗi Koin (tuỳ chọn)
            androidContext(this@MyApplication) // Cung cấp Context cho Koin
            modules(appModule) // Nạp danh sách module (Xem Bước 3)
        }
    }
}