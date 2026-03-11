plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.jetbrains.kotlin.android)
    alias(libs.plugins.compose.compiler)
    alias(libs.plugins.kotlin.serialization)
}

android {
    namespace = "com.example.reviewcompose"
    compileSdk = 35 // Nên để 35 (Android 15) cho ổn định, 36 là bản Preview

    lint {
        disable.add("NullSafeMutableLiveData")
    }

    defaultConfig {
        applicationId = "com.example.reviewcompose"
        minSdk = 26
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        vectorDrawables {
            useSupportLibrary = true
        }
    }

    // --- PHẦN SỬA LỖI TRÙNG LẶP FILE RESOURCE ---
    packaging {
        resources {
            // Dùng cú pháp += để thêm vào danh sách
            pickFirsts += "messages/JavaOptionBundle.properties"
            pickFirsts += "kotlin/reflect/reflect.kotlin_builtins"
            pickFirsts += "kotlin/coroutines/coroutines.kotlin_builtins"

            // Loại bỏ các file META-INF thừa
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }

    buildFeatures {
        compose = true
    }
}

// --- PHẦN SỬA LỖI TRÙNG LẶP CLASS (AutoValue) ---
// QUAN TRỌNG: Phải để khối này NẰM NGOÀI khối android { }
configurations {
    all {
        exclude(group = "com.google.auto.value", module = "auto-value")
    }
}

dependencies {
    implementation(libs.androidx.compose.foundation)
    // Testing
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)

    // 1. Compose BOM (Giữ lại cái này ok)
    val composeBom = platform(libs.androidx.compose.bom)
    implementation(composeBom)
    androidTestImplementation(composeBom)

    // 2. Android Core
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)

    // 3. Compose UI
    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.ui.tooling.preview)
    implementation(libs.androidx.material3)

    // Tools
    debugImplementation(libs.androidx.ui.tooling)


    // 4. NAVIGATION & SERIALIZATION
    implementation(libs.androidx.navigation.compose)
    implementation(libs.kotlinx.serialization.json)

    // 5. MATERIAL ICON (Nếu cần)
    implementation(libs.material)

    // 6. DI (Koin)
    implementation("io.insert-koin:koin-androidx-compose:3.5.3")

    // --- 7. SUPABASE ---

    // ❌ ĐÃ TẮT BOM: Để tránh lỗi "Cycle in supertypes"
    // implementation(platform(libs.supabase.bom))

    // Các thư viện con (Nhớ đảm bảo file libs.versions.toml có version cho bọn này)
    implementation(libs.supabase.postgrest)
    implementation(libs.supabase.auth)
    implementation("io.github.jan-tennert.supabase:auth-kt:VERSION")
    // implementation(libs.supabase.storage) // Mở ra nếu dùng
    // implementation(libs.supabase.realtime) // Mở ra nếu dùng

    // Engine mạng (Bắt buộc)
    implementation(libs.ktor.client.okhttp)
}