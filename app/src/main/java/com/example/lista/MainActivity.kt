package com.example.lista

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlin.collections.mutableListOf

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Agendaview()
        }
    }
}

/* ================== MODELOS ================== */

data class Contacto(var nombre: String, var numero: Int)

class Agenda(var contactos: MutableList<Contacto>) {
    fun agregarContacto(nombre: String, numero: Int) {
        contactos.add(Contacto(nombre, numero))
    }
    fun eliminarContacto(contacto: Contacto){
        contactos.remove(contacto)
    }
    fun editarContacto(contacto: Contacto){
    }
}

/* ================== UI ================== */

@Composable
@Preview(showSystemUi = true)
fun Agendaview() {

    var nombre by remember { mutableStateOf("") }
    var numero by remember { mutableStateOf("") }

    val listaContactos = remember { mutableStateListOf<Contacto>() }
    val agenda = remember { Agenda(listaContactos) }

    Column(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxSize()
    ) {

        OutlinedTextField(
            value = nombre,
            onValueChange = { nombre = it },
            label = { Text("Nombre") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = numero,
            onValueChange = { numero = it },
            label = { Text("Número") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedButton(
            onClick = {
                val num = numero.toIntOrNull()
                if (nombre.isNotBlank() && num != null) {
                    agenda.agregarContacto(nombre, num)
                    nombre = ""
                    numero = ""
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Guardar contacto")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Divider()

        LazyColumn(
            modifier = Modifier.fillMaxSize()
        ) {
            items(listaContactos) { contacto ->
                ContactoView(contacto)
            }
        }
    }
}

/* ================== ITEM CONTACTO ================== */

@Composable
fun ContactoView(contacto: Contacto) {
    Card(
        modifier = Modifier
            .padding(vertical = 6.dp)
            .fillMaxWidth(),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(text = "Nombre: ${contacto.nombre}")
            Text(text = "Número: ${contacto.numero}")
        }
    }
}