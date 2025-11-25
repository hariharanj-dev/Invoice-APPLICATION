package hari.invoice_application.ui.screens.invoice_list

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import hari.invoice_application.ui.theme.BluePrimary

data class InvoiceItem(
    val id: String,
    val customer: String,
    val amount: Double,
    val status: String,        // Paid, Pending, Overdue
    val date: String           // 2025-01-10
)

@Composable
fun InvoiceListScreen(
    invoices: List<InvoiceItem> = sampleInvoices(),
    onInvoiceSelected: (InvoiceItem) -> Unit = {}
) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedFilter by remember { mutableStateOf("All") }
    var sortOption by remember { mutableStateOf("Date") }

    val filteredList = invoices.filter {
        it.customer.contains(searchQuery, true) ||
                it.id.contains(searchQuery, true)
    }.filter {
        selectedFilter == "All" || it.status == selectedFilter
    }.sortedWith(
        when (sortOption) {
            "Amount" -> compareByDescending { it.amount }
            else -> compareByDescending { it.date }
        }
    )

    Column(
        Modifier
            .fillMaxSize()
            .background(Color.Black)
            .padding(14.dp)
    ) {

        Text(
            "Invoices",
            color = Color.White,
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        // SEARCH BAR
        SearchBar(searchQuery) { searchQuery = it }

        Spacer(Modifier.height(14.dp))

        // FILTERS
        FilterRow(selectedFilter) { selectedFilter = it }

        Spacer(Modifier.height(14.dp))

        // SORT DROPDOWN
        SortDropdown(sortOption) { sortOption = it }

        Spacer(Modifier.height(20.dp))

        // INVOICE LIST
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            filteredList.forEach { invoice ->
                InvoiceRow(invoice) { onInvoiceSelected(invoice) }
            }
        }
    }
}

@Composable
fun SearchBar(value: String, onChange: (String) -> Unit) {
    TextField(
        value = value,
        onValueChange = onChange,
        placeholder = { Text("Search invoices...", color = Color.Gray) },
        leadingIcon = {
            Icon(Icons.Default.Search, contentDescription = "", tint = BluePrimary)
        },
        colors = TextFieldDefaults.colors(
            focusedContainerColor = Color(0xFF1A1A1A),
            unfocusedContainerColor = Color(0xFF1A1A1A),
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
            cursorColor = BluePrimary
        ),
        modifier = Modifier
            .fillMaxWidth()
            .height(55.dp),
        shape = RoundedCornerShape(15.dp)
    )
}

@Composable
fun FilterRow(selected: String, onSelect: (String) -> Unit) {
    val filters = listOf("All", "Paid", "Pending", "Overdue")

    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        filters.forEach { filter ->
            val isSelected = filter == selected
            FilterChip(
                label = filter,
                selected = isSelected,
                onClick = { onSelect(filter) }
            )
        }
    }
}

@Composable
fun FilterChip(label: String, selected: Boolean, onClick: () -> Unit) {
    val color = when (label) {
        "Paid" -> Color(0xFF4CAF50)
        "Pending" -> Color(0xFFFBC02D)
        "Overdue" -> Color(0xFFE53935)
        else -> BluePrimary
    }

    Surface(
        shape = RoundedCornerShape(50),
        color = if (selected) color.copy(alpha = 0.35f) else Color(0xFF1A1A1A),
        modifier = Modifier
            .height(38.dp)
            .clickable { onClick() }
            .padding(horizontal = 12.dp),
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.padding(horizontal = 16.dp)
        ) {
            Text(label, color = Color.White, fontSize = 15.sp)
        }
    }
}

@Composable
fun SortDropdown(selected: String, onSelect: (String) -> Unit) {
    var expanded by remember { mutableStateOf(false) }
    val options = listOf("Date", "Amount")

    Box {
        Row(
            Modifier
                .clickable { expanded = true }
                .background(Color(0xFF1A1A1A), RoundedCornerShape(12.dp))
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Sort: $selected", color = Color.White)
            Spacer(Modifier.width(6.dp))
            Icon(Icons.Default.ArrowDropDown, contentDescription = "", tint = BluePrimary)
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            containerColor = Color(0xFF1A1A1A)
        ) {
            options.forEach {
                DropdownMenuItem(
                    text = { Text(it, color = Color.White) },
                    onClick = {
                        onSelect(it)
                        expanded = false
                    }
                )
            }
        }
    }
}

@Composable
fun InvoiceRow(invoice: InvoiceItem, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        colors = CardDefaults.cardColors(containerColor = Color(0xFF1D1D1D)),
        shape = RoundedCornerShape(18.dp)
    ) {
        Row(
            Modifier
                .padding(14.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(invoice.id, color = BluePrimary, fontSize = 18.sp)
                Text(invoice.customer, color = Color.White, fontSize = 16.sp)
            }

            Column(horizontalAlignment = Alignment.End) {
                Text("₹${invoice.amount}", color = Color.White, fontSize = 18.sp)

                val statusColor = when (invoice.status) {
                    "Paid" -> Color(0xFF4CAF50)
                    "Pending" -> Color(0xFFFBC02D)
                    "Overdue" -> Color(0xFFE53935)
                    else -> BluePrimary
                }

                Text(
                    invoice.status,
                    color = statusColor,
                    fontSize = 15.sp
                )
            }
        }
    }
}

fun sampleInvoices() = listOf(
    InvoiceItem("INV-1001", "Ajay Kumar", 1200.0, "Paid", "2025-01-21"),
    InvoiceItem("INV-1002", "Rahul Sharma", 450.0, "Pending", "2025-01-20"),
    InvoiceItem("INV-1003", "Sneha Arora", 780.0, "Overdue", "2025-01-19"),
    InvoiceItem("INV-1004", "Dev Singh", 1550.0, "Paid", "2025-01-18")
)
