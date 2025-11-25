package hari.invoice_application.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import hari.invoice_application.ui.screens.dashboard.DashboardScreen
import hari.invoice_application.ui.screens.invoices.InvoicesScreen
import hari.invoice_application.ui.screens.customers.CustomersScreen
import hari.invoice_application.ui.screens.reports.ReportsScreen

@Composable
fun NavGraph(navController: NavHostController) {

    NavHost(
        navController = navController,
        startDestination = Screen.Dashboard.route
    ) {

        composable(Screen.Dashboard.route) {
            DashboardScreen()
        }

        composable(Screen.Invoices.route) {
            InvoicesScreen()
        }

        composable(Screen.Customers.route) {
            CustomersScreen()
        }

        composable(Screen.Reports.route) {
            ReportsScreen()
        }
    }
}
