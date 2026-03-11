import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.reviewcompose.R

sealed class BottomNavItem(
    val icon: Int,
    val route: String
) {
    object Test : BottomNavItem(R.drawable.ic_test, "test")
    object Exam : BottomNavItem(R.drawable.ic_exam, "exam")
    object Home : BottomNavItem(R.drawable.ic_home, "home")
    object Course : BottomNavItem(R.drawable.ic_course, "course")
    object Profile : BottomNavItem(R.drawable.ic_profile, "profile")
}

@Composable
fun BottomNavigationBar(navController: NavController) {
    val containerColor = Color(0xFFFDE4EE)
    val selectedIconColor = Color(0xFFFF69B4)
    val unselectedIconColor = Color(0xFF666666)

    val items = listOf(
        BottomNavItem.Test,
        BottomNavItem.Exam,
        BottomNavItem.Home,
        BottomNavItem.Course,
        BottomNavItem.Profile
    )

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 16.dp)
    ) {
        Surface(
            color = containerColor,
            shape = RoundedCornerShape(30.dp),
            shadowElevation = 8.dp,
            modifier = Modifier.fillMaxWidth()

        ) {
            NavigationBar(
                containerColor = Color.Transparent,
                modifier = Modifier.height(65.dp).padding(0.dp),
                windowInsets = WindowInsets(0.dp),

            ) {
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentRoute = navBackStackEntry?.destination?.route

                items.forEach { item ->
                    val isSelected = currentRoute == item.route

                    NavigationBarItem(
                        selected = isSelected,
                        onClick = {
                            navController.navigate(item.route) {
                                popUpTo(navController.graph.startDestinationId)
                                launchSingleTop = true
                            }
                        },
                        icon = {
                            Icon(
                                painter = painterResource(id = item.icon),
                                contentDescription = null,
                                tint = if (isSelected) selectedIconColor else unselectedIconColor,
                                modifier = Modifier
                                    .size(28.dp)
                                    .graphicsLayer {
                                        scaleX = if (isSelected) 1.1f else 1f
                                        scaleY = if (isSelected) 1.1f else 1f
                                    }
                            )
                        },
                        alwaysShowLabel = false,
                        colors = NavigationBarItemDefaults.colors(
                            indicatorColor = Color(0xFFFFD5E5)
                        )
                    )
                }
            }
        }
    }
}