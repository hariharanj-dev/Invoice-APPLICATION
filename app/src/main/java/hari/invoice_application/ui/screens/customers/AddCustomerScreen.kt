package hari.invoice_application.ui.screens.customers

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import hari.invoice_application.ui.theme.BluePrimary

@Composable
fun AddCustomerScreen(
    onSave: (String, String, String, String) -> Unit = {}
) {
    var name by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var address by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(20.dp)
    ) {

        Text(
            text = "Add Customer",
            fontSize = 26.sp,
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier.padding(bottom = 20.dp)
        )

        // Name Field
        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            leadingIcon = { Icon(Icons.Default.Person, contentDescription = null) },
            label = { Text("Customer Name") },
            modifier = Modifier.fillMaxWidth(),
            colors = textFieldColors()
        )

        Spacer(Modifier.height(16.dp))

        // Phone Field
        OutlinedTextField(
            value = phone,
            onValueChange = { phone = it },
            leadingIcon = { Icon(Icons.Default.Phone, contentDescription = null) },
            label = { Text("Phone") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
            modifier = Modifier.fillMaxWidth(),
            colors = textFieldColors()
        )

        Spacer(Modifier.height(16.dp))

        // Email Field
        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            leadingIcon = { Icon(Icons.Default.Email, contentDescription = null) },
            label = { Text("Email") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            modifier = Modifier.fillMaxWidth(),
            colors = textFieldColors()
        )

        Spacer(Modifier.height(16.dp))

        // Address Field
        OutlinedTextField(
            value = address,
            onValueChange = { address = it },
            leadingIcon = { Icon(Icons.Default.Home, contentDescription = null) },
            label = { Text("Address") },
            modifier = Modifier.fillMaxWidth(),
            colors = textFieldColors(),
            minLines = 2
        )

        Spacer(Modifier.height(30.dp))

        // Save Button
        Button(
            onClick = { onSave(name, phone, email, address) },
            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp),
            colors = ButtonDefaults.buttonColors(containerColor = BluePrimary),
            shape = MaterialTheme.shapes.medium
        ) {
            Text("Save Customer", color = MaterialTheme.colorScheme.onPrimary, fontSize = 18.sp)
        }
    }
}

@Composable
private fun textFieldColors() = TextFieldDefaults.colors(
    focusedContainerColor = MaterialTheme.colorScheme.surface,
    unfocusedContainerColor = MaterialTheme.colorScheme.surface,
    focusedIndicatorColor = BluePrimary,
    unfocusedIndicatorColor = MaterialTheme.colorScheme.onSurface,
    focusedLabelColor = BluePrimary,
    cursorColor = BluePrimary,
    focusedLeadingIconColor = BluePrimary,
    unfocusedLeadingIconColor = MaterialTheme.colorScheme.onSurface
)
