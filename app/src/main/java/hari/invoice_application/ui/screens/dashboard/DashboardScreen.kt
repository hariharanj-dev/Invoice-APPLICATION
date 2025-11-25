package hari.invoice_application.ui.screens.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import hari.invoice_application.ui.theme.CardGray
import hari.invoice_application.ui.theme.BluePrimary

@Composable
fun DashboardScreen(
    onCreateInvoice: () -> Unit = {},
    onAddCustomer: () -> Unit = {},
    onAddItem: () -> Unit = {},
    onViewInvoices: () -> Unit = {},
    onReports: () -> Unit = {},
    onSettings: () -> Unit = {},
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp)
    ) {
        Text(
            text = "Dashboard",
            color = MaterialTheme.colorScheme.onBackground,
            fontSize = 26.sp,
            modifier = Modifier.padding(bottom = 24.dp)
        )

        // 3x2 GRID
        Column(Modifier.fillMaxWidth()) {

            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                DashboardCard("Create Invoice", Icons.Default.Add, onCreateInvoice)
                DashboardCard("Add Customer", Icons.Default.PersonAdd, onAddCustomer)
            }

            Spacer(modifier = Modifier.height(16.dp))

            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                DashboardCard("Add Item", Icons.Default.Inventory, onAddItem)
                DashboardCard("Invoices", Icons.Default.Description, onViewInvoices)
            }

            Spacer(modifier = Modifier.height(16.dp))

            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                DashboardCard("Reports", Icons.Default.BarChart, onReports)
                DashboardCard("Settings", Icons.Default.Settings, onSettings)
            }
        }
    }
}

@Composable
fun DashboardCard(
    title: String,
    icon: ImageVector,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .size(width = 160.dp, height = 140.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = CardGray),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Column(
            Modifier
                .fillMaxSize()
                .padding(14.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = title,
                tint = BluePrimary,
                modifier = Modifier.size(36.dp)
            )

            Spacer(Modifier.height(10.dp))

            Text(
                text = title,
                color = MaterialTheme.colorScheme.onSurface,
                fontSize = 16.sp
            )
        }
    }
}
