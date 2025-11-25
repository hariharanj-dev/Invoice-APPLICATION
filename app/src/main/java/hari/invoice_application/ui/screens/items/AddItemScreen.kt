package hari.invoice_application.ui.screens.items

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Inventory
import androidx.compose.material.icons.filled.Tag
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import hari.invoice_application.ui.theme.BluePrimary

@Composable
fun AddItemScreen(
    onSave: (String, String, String, String) -> Unit = {}
) {
    var itemName by remember { mutableStateOf("") }
    var price by remember { mutableStateOf("") }
    var unit by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(20.dp)
    ) {

        Text(
            text = "Add Item",
            fontSize = 26.sp,
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier.padding(bottom = 20.dp)
        )

        // Item Name
        OutlinedTextField(
            value = itemName,
            onValueChange = { itemName = it },
            leadingIcon = { Icon(Icons.Default.Inventory, contentDescription = null) },
            label = { Text("Item Name") },
            modifier = Modifier.fillMaxWidth(),
            colors = textFieldColors()
        )
        Spacer(Modifier.height(16.dp))

        // Price
        OutlinedTextField(
            value = price,
            onValueChange = { price = it },
            leadingIcon = { Icon(Icons.Default.Tag, contentDescription = null) },
            label = { Text("Rate / Price") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth(),
            colors = textFieldColors()
        )
        Spacer(Modifier.height(16.dp))

        // Unit
        OutlinedTextField(
            value = unit,
            onValueChange = { unit = it },
            leadingIcon = { Icon(Icons.Default.Edit, contentDescription = null) },
            label = { Text("Unit (pcs, box, kg)") },
            modifier = Modifier.fillMaxWidth(),
            colors = textFieldColors()
        )
        Spacer(Modifier.height(16.dp))

        // Description
        OutlinedTextField(
            value = description,
            onValueChange = { description = it },
            leadingIcon = { Icon(Icons.Default.Description, contentDescription = null) },
            label = { Text("Description (Optional)") },
            minLines = 2,
            modifier = Modifier.fillMaxWidth(),
            colors = textFieldColors()
        )
        Spacer(Modifier.height(24.dp))

        // Save Button
        Button(
            onClick = { onSave(itemName, price, unit, description) },
            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp),
            colors = ButtonDefaults.buttonColors(containerColor = BluePrimary),
            shape = MaterialTheme.shapes.medium
        ) {
            Text("Save Item", color = MaterialTheme.colorScheme.onPrimary, fontSize = 18.sp)
        }
    }
}

@Composable
private fun textFieldColors() = TextFieldDefaults.colors(
    focusedContainerColor = MaterialTheme.colorScheme.surface,
    unfocusedContainerColor = MaterialTheme.colorScheme.surface,
    focusedIndicatorColor = BluePrimary,
    unfocusedIndicatorColor = MaterialTheme.colorScheme.onSurface,
    cursorColor = BluePrimary,
    focusedLabelColor = BluePrimary,
    focusedLeadingIconColor = BluePrimary,
    unfocusedLeadingIconColor = MaterialTheme.colorScheme.onSurface
)
