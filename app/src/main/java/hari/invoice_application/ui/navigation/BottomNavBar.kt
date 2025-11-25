package hari.invoice_application.ui.navigation

import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavHostController
import com.google.android.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*

@Composable
fun BottomNavBar(navController: NavHostController) {
    NavigationBar(
        containerColor = MaterialTheme.colorScheme.surface
    ) {
        val navBackStackEntry = navController.currentBackStackEntryAsState()
        val currentDest = navBackStackEntry.value?.destination

        Screen.bottomNavScreens.forEach { screen ->

            NavigationBarItem(
                selected = currentDest.isCurrent(screen.route),
                onClick = { navController.navigate(screen.route) },
                icon = {
                    Icon(
                        imageVector = getIcon(screen.icon),
                        contentDescription = screen.label
                    )
                },
                label = {
                    Text(screen.label)
                }
            )
        }
    }
}

private fun getIcon(name: String) = when (name) {
    "home" -> Icons.Filled.Home
    "description" -> Icons.Filled.Description
    "person" -> Icons.Filled.Person
    "bar_chart" -> Icons.Filled.BarChart
    else -> Icons.Outlined.Home
}

private fun NavDestination?.isCurrent(route: String): Boolean {
    return this?.hierarchy?.any { it.route == route } == true
}
