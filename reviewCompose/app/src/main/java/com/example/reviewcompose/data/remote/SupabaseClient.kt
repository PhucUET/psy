package com.example.reviewcompose.data.remote

import io.github.jan.supabase.auth.Auth

import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest

object SupabaseClient {
    val Client = createSupabaseClient(
        supabaseUrl = "https://tnfmedqfdhiextildkef.supabase.co",
        supabaseKey = "sb_publishable_mPVnOAG_UHHBwG7fXNzK5A_-WxFyjbt"
    ) {
        install(Postgrest)
        install(Auth)
    }
}