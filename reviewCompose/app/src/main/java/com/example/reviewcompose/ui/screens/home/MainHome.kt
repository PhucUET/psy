package com.example.reviewcompose.ui.screens.home

import BottomNavigationBar
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Divider
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.reviewcompose.ui.nav.Destination
import com.example.reviewcompose.ui.screens.CourseScreen
import com.example.reviewcompose.ui.screens.ExamScreen
import com.example.reviewcompose.ui.screens.HomeScreen.HomeScreen
import com.example.reviewcompose.ui.screens.ProfileScreen
import com.example.reviewcompose.ui.screens.TestPage.TestScreen
import kotlinx.coroutines.launch

enum class MainRoute{
    Home, Test, Course, Profile, Exam
}

@Composable
fun MainHome(
    startDest: String
) {
    val innerNavController = rememberNavController()

    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "Menu chính",
                    modifier = Modifier.padding(16.dp),
                    style = MaterialTheme.typography.titleLarge
                )
                Divider()


                NavigationDrawerItem(
                    label = { Text(text = "Hồ sơ cá nhân") },
                    selected = false,
                    onClick = {  }
                )
                NavigationDrawerItem(
                    label = { Text(text = "Cài đặt") },
                    selected = false,
                    onClick = { }
                )
                NavigationDrawerItem(
                    label = { Text(text = "Đăng xuất") },
                    selected = false,
                    onClick = {  }
                )
            }
        }
    ) {
        Scaffold(
            topBar = {
                CustomTopAppBar(
                    childName = "Trai Xuan Mo",
                    onMenuClick = {
                        scope.launch { drawerState.open() }
                    }
                )
            },
            bottomBar = {
                BottomNavigationBar(
                    innerNavController
                )
            }
        ) { paddingValues ->
            NavHost(
                navController = innerNavController,
                startDestination = startDest,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(top = paddingValues.calculateTopPadding())
            ) {

                composable(BottomNavItem.Exam.route) {
                    ExamScreen()
                }


                composable(BottomNavItem.Test.route) {
                    TestScreen(
                        onNavigateHome = {
                            innerNavController.navigate("home") {
                                popUpTo("home") { inclusive = true }
                            }
                        }
                    )
                }
                composable(BottomNavItem.Home.route) {
                    HomeScreen()
                }

                composable(BottomNavItem.Course.route) {
                    CourseScreen()
                }

                composable(BottomNavItem.Profile.route) {
                    ProfileScreen()
                }
            }
        }
    }

}

@Preview(showBackground = true)
@Composable
fun test() {
    MainHome(startDest = "home")
}