package com.example.reviewcompose.ui.nav

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.reviewcompose.ui.screens.Intro2
import com.example.reviewcompose.ui.screens.Intro
import com.example.reviewcompose.ui.screens.firstMeet
import com.example.reviewcompose.ui.screens.home.MainHome
import com.example.reviewcompose.ui.screens.login.LoginScreen
import com.example.reviewcompose.ui.screens.register.RegisterStudentScreen
import com.example.reviewcompose.ui.screens.register.profile.RegisterScreen


@Composable
fun AppNavHost(
    navHostController: NavHostController,   // bộ điều chỉnh
    startDestination: Destination = Destination.Intro   // điểm bắt đầu
) {
    NavHost(navController = navHostController
        , startDestination = startDestination) {
        composable<Destination.Intro> {
            Intro(
                nxtPageIntro = {
                    navHostController.navigate(Destination.Intro2) {
                        popUpTo(Destination.Intro){
                            inclusive = false
                        }
                    }
                }
            )
        }
        composable <Destination.Intro2> {
            Intro2(
                nxtLoginPage = {
                    navHostController.navigate(Destination.Login) {
                        popUpTo(Destination.Intro2) {
                            inclusive = false
                        }
                    }
                }
            )
        }
        composable < Destination.Login > {
            LoginScreen(
               navController = navHostController
            )
        }
        composable < Destination.Register> {
            RegisterScreen(
                navController = navHostController
            )
        }
        composable <Destination.FirstMeet> {
            firstMeet(
                doTestSangLoc = {
                    navHostController.navigate((Destination.Test)) {
                        popUpTo(Destination.FirstMeet) {
                            inclusive = false
                        }
                    }
                },
                toHome = {
                    navHostController.navigate((Destination.Main)) {
                        popUpTo(Destination.FirstMeet) {
                            inclusive = false
                        }
                    }
                }
            )
        }

        composable <Destination.RegisterStudent> {
            RegisterStudentScreen(navHostController)
        }

        composable < Destination.Main >{
            MainHome(
                startDest = "home"
            )
        }
        composable <Destination.Test> {
             MainHome(
                 startDest = "test"
             )
        }
    }
}