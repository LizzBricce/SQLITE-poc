package com.example.pocsqlite

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val context = LocalContext.current
            val dbHelper = remember { DatabaseHelper(context) }

            var contacts by remember { mutableStateOf(dbHelper.getAllContacts()) }

            ContactFormScreen(
                contacts = contacts,
                onSaveContact = { name, phone ->
                    if (name.isNotEmpty() && phone.isNotEmpty()) {
                        dbHelper.addContact(Contact(name = name, phone = phone))
                        contacts = dbHelper.getAllContacts()
                        Toast.makeText(context, "contato salvo com sucesso!!!", Toast.LENGTH_SHORT).show()
                    } else {
                        Toast.makeText(context, "verifique os campos vazios!!", Toast.LENGTH_SHORT).show()
                    }
                }
            )
        }
    }
}

@Composable
fun ContactFormScreen(
    contacts: List<Contact>,
    onSaveContact: (String, String) -> Unit
) {
    var name by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Nome") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = phone,
            onValueChange = { phone = it },
            label = { Text("Numero") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                onSaveContact(name, phone)
                name = ""
                phone = ""
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Salvar")
        }

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(
            modifier = Modifier.fillMaxWidth()
        ) {
            items(contacts) { contact ->
                ContactItem(name = contact.name, phone = contact.phone)
            }
        }
    }
}

@Composable
fun ContactItem(name: String, phone: String) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
    ) {
        Text(text = "- $name")
        Text(text = "- $phone")
    }
}
