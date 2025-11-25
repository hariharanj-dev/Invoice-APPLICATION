package hari.invoice_application.ui.screens.invoice

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import hari.invoice_application.ui.theme.BluePrimary
import hari.invoice_application.ui.theme.CardGray

data class InvoiceItem(
    val name: String,
    val price: Double,
    var qty: Int
)

@Composable
fun CreateInvoiceScreen(
    onChooseCustomer: () -> Unit = {},
    onChooseItem: () -> Unit = {},
    onSave: () -> Unit = {}
) {
    var selectedCustomer by remember { mutableStateOf<String?>(null) }
    var items by remember { mutableStateOf(mutableListOf<InvoiceItem>()) }
    var tax by remember { mutableStateOf(0.0) }
    var discount by remember { mutableStateOf(0.0) }

    val subtotal = items.sumOf { it.price * it.qty }
    val grandTotal = subtotal + tax - discount

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp)
    ) {

        Text(
            text = "Create Invoice",
            fontSize = 26.sp,
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        LazyColumn(modifier = Modifier.weight(1f)) {

            // Customer Section
            item { SectionTitle("Customer") }
            item {
                CustomerSelector(
                    selectedCustomer,
                    onChoose = { onChooseCustomer() }
                )
            }
            item { Spacer(Modifier.height(20.dp)) }

            // Items Section
            item { SectionTitle("Items") }
            item {
                AddItemButton { onChooseItem() }
            }
            items(items) { item ->
                InvoiceItemCard(
                    item = item,
                    onQtyChange = { newQty ->
                        item.qty = newQty
                    },
                    onDelete = {
                        items.remove(item)
                    }
                )
            }

            item { Spacer(Modifier.height(20.dp)) }

            // Summary Section
            item { SectionTitle("Summary") }
            item { SummaryRow("Subtotal", subtotal) }
            item { SummaryRow("Tax", tax) }
            item { SummaryRow("Discount", discount) }
            item { SummaryRow("Grand Total", grandTotal, highlight = true) }
        }

        // Save Button
        Button(
            onClick = { onSave() },
            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp),
            colors = ButtonDefaults.buttonColors(containerColor = BluePrimary),
            shape = MaterialTheme.shapes.medium
        ) {
            Text("Save Invoice", color = MaterialTheme.colorScheme.onPrimary, fontSize = 18.sp)
        }
    }
}

@Composable
fun SectionTitle(text: String) {
    Text(
        text = text,
        fontSize = 18.sp,
        color = MaterialTheme.colorScheme.onBackground,
        modifier = Modifier.padding(bottom = 8.dp)
    )
}

@Composable
fun CustomerSelector(selected: String?, onChoose: () -> Unit) {
    Card(
        colors = CardDefaults.cardColors(containerColor = CardGray),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onChoose() }
            .padding(bottom = 8.dp)
    ) {
        Row(
            Modifier
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row {
                Icon(Icons.Default.Person, contentDescription = null, tint = BluePrimary)
                Spacer(Modifier.width(10.dp))
                Text(
                    text = selected ?: "Select Customer",
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }
    }
}

@Composable
fun AddItemButton(onClick: () -> Unit) {
    OutlinedButton(
        onClick = onClick,
        border = ButtonDefaults.outlinedButtonBorder.copy(width = 1.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Icon(Icons.Default.Add, contentDescription = null)
        Spacer(Modifier.width(8.dp))
        Text("Add Item")
    }
}

@Composable
fun InvoiceItemCard(item: InvoiceItem, onQtyChange: (Int) -> Unit, onDelete: () -> Unit) {
    Card(
        colors = CardDefaults.cardColors(containerColor = CardGray),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
    ) {
        Row(
            Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row {
                Icon(Icons.Default.ShoppingCart, contentDescription = null, tint = BluePrimary)
                Spacer(Modifier.width(10.dp))
                Column {
                    Text(item.name, color = MaterialTheme.colorScheme.onSurface)
                    Text("₹${item.price}", color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f))
                }
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                TextButton(onClick = {
                    if (item.qty > 1) onQtyChange(item.qty - 1)
                }) { Text("-") }

                Text("${item.qty}", color = MaterialTheme.colorScheme.onSurface)

                TextButton(onClick = { onQtyChange(item.qty + 1) }) { Text("+") }

                IconButton(onClick = { onDelete() }) {
                    Icon(Icons.Default.Delete, contentDescription = null, tint = BluePrimary)
                }
            }
        }
    }
}

@Composable
fun SummaryRow(title: String, value: Double, highlight: Boolean = false) {
    Row(
        Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(title, color = MaterialTheme.colorScheme.onSurface)
        Text(
            "₹$value",
            color = if (highlight) BluePrimary else MaterialTheme.colorScheme.onSurface,
            fontSize = if (highlight) 20.sp else 16.sp
        )
    }
}
