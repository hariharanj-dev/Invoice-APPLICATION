package hari.invoice_application.ui.screens.reports

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.drawRoundRect
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import hari.invoice_application.ui.theme.BluePrimary

@Composable
fun ReportsScreen(
    totalRevenue: Double = 32500.00,
    totalInvoices: Int = 47,
    paid: Int = 30,
    pending: Int = 12,
    overdue: Int = 5
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .padding(18.dp)
    ) {

        Text(
            text = "Reports",
            color = Color.White,
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 20.dp)
        )

        // SUMMARY CARDS
        Row(
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            ReportCard("Total Revenue", "₹$totalRevenue")
            ReportCard("Total Invoices", "$totalInvoices")
        }

        Spacer(Modifier.height(24.dp))

        // STATUS BREAKDOWN
        Text(
            "Status Breakdown",
            color = Color.White,
            fontSize = 20.sp,
            modifier = Modifier.padding(bottom = 14.dp)
        )

        StatusRow("Paid", paid, Color(0xFF4CAF50))
        StatusRow("Pending", pending, Color(0xFFFBC02D))
        StatusRow("Overdue", overdue, Color(0xFFE53935))

        Spacer(Modifier.height(30.dp))

        // BASIC CHART
        Text(
            "Invoices Overview",
            color = Color.White,
            fontSize = 20.sp,
            modifier = Modifier.padding(bottom = 12.dp)
        )

        BasicBarChart(
            paid = paid,
            pending = pending,
            overdue = overdue
        )
    }
}

@Composable
fun ReportCard(label: String, value: String) {
    Card(
        modifier = Modifier
            .width(160.dp)
            .height(100.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF1C1C1C)),
        shape = RoundedCornerShape(20.dp)
    ) {
        Column(
            Modifier.padding(16.dp),
            verticalArrangement = Arrangement.Center
        ) {
            Text(label, color = Color.Gray, fontSize = 14.sp)
            Spacer(Modifier.height(6.dp))
            Text(value, color = BluePrimary, fontSize = 20.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun StatusRow(label: String, count: Int, color: Color) {
    Row(
        Modifier.fillMaxWidth().padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            Modifier
                .size(14.dp)
                .background(color, RoundedCornerShape(50))
        )
        Spacer(Modifier.width(10.dp))
        Text(label, color = Color.White, fontSize = 17.sp)
        Spacer(Modifier.weight(1f))
        Text("$count", color = Color.White, fontSize = 17.sp)
    }
}

@Composable
fun BasicBarChart(paid: Int, pending: Int, overdue: Int) {

    val maxValue = listOf(paid, pending, overdue).max()

    val barWidth = 70.dp

    Canvas(
        modifier = Modifier
            .fillMaxWidth()
            .height(200.dp)
            .background(Color(0xFF121212), RoundedCornerShape(18.dp))
            .padding(20.dp)
    ) {
        val barSpacing = 40f
        val barCorner = 20f

        // Paid bar (green)
        drawRoundRect(
            color = Color(0xFF4CAF50),
            topLeft = androidx.compose.ui.geometry.Offset(x = 60f, y = size.height - (paid / maxValue.toFloat()) * size.height),
            size = androidx.compose.ui.geometry.Size(barWidth.toPx(), (paid / maxValue.toFloat()) * size.height),
            cornerRadius = androidx.compose.ui.geometry.CornerRadius(barCorner, barCorner)
        )

        // Pending bar (yellow)
        drawRoundRect(
            color = Color(0xFFFBC02D),
            topLeft = androidx.compose.ui.geometry.Offset(x = 180f, y = size.height - (pending / maxValue.toFloat()) * size.height),
            size = androidx.compose.ui.geometry.Size(barWidth.toPx(), (pending / maxValue.toFloat()) * size.height),
            cornerRadius = androidx.compose.ui.geometry.CornerRadius(barCorner, barCorner)
        )

        // Overdue bar (red)
        drawRoundRect(
            color = Color(0xFFE53935),
            topLeft = androidx.compose.ui.geometry.Offset(x = 300f, y = size.height - (overdue / maxValue.toFloat()) * size.height),
            size = androidx.compose.ui.geometry.Size(barWidth.toPx(), (overdue / maxValue.toFloat()) * size.height),
            cornerRadius = androidx.compose.ui.geometry.CornerRadius(barCorner, barCorner)
        )
    }
}
