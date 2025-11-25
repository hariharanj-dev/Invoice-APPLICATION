package hari.invoice_application.ui.navigation

sealed class Screen(val route: String, val label: String, val icon: String) {

    object Dashboard : Screen("dashboard", "Home", "home")
    object Invoices : Screen("invoices", "Invoices", "description")
    object Customers : Screen("customers", "Customers", "person")
    object Reports : Screen("reports", "Reports", "bar_chart")

    companion object {
        val bottomNavScreens = listOf(
            Dashboard, Invoices, Customers, Reports
        )
    }
}
