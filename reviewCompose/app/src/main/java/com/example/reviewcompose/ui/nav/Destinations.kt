package com.example.reviewcompose.ui.nav

import kotlinx.serialization.Serializable

sealed interface Destination{
    @Serializable
    data object Intro : Destination

    @Serializable
    data object Intro2 : Destination

    @Serializable
    data object Login : Destination

    @Serializable
    data object Register : Destination

    @Serializable
    data object Main: Destination

    @Serializable
    data object Test: Destination

    @Serializable
    data object FirstMeet: Destination

    @Serializable
    data object RegisterStudent: Destination

    @Serializable
    data class Settings(val mode: String? = null) : Destination
}