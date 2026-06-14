package com.example.lista

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MaterialTheme.typography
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
import androidx.compose.ui.res.painterResource

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            //ListaVertical()
            //ListaHorizontal()
            Agendaview()

        }
    }
}
@Composable
//@Preview(showSystemUi = true)
fun ListaVertical(){
    val listaFrutas=listOf("tomate","pina","papaya","tomate","papa","platano","kiwi","frutilla","sandia","pomelo","naranja","limon")
    LazyColumn(modifier = Modifier.height(100.dp)) {
        items(listaFrutas){fruta->
            Text(text=fruta)
        }
    }
}
@Composable
//@Preview(showSystemUi = true)
fun ListaHorizontal(){
    val listaFrutas=listOf("tomate","pina","papaya","tomate","papa","platano","kiwi","frutilla","sandia","pomelo","naranja","limon")
    LazyRow(modifier = Modifier.height(100.dp).padding(top=50.dp)) {
        items(listaFrutas){fruta->
            Text(text="$fruta  ")
        }
    }
}

/************************************************************
 * AGENDA DE CONTACTOS – JETPACK COMPOSE
 * ----------------------------------------------------------
 *  Usa LazyColumn con items
 *  Usa objetos INMUTABLES
 *  Actualiza la lista reemplazando elementos
 *  Editar y eliminar funcionan correctamente
 *
 * REGLA CLAVE:
 * Compose detecta cambios por REFERENCIA, no por mutación.*/

/************************************************************
 * MODELO DE DATOS (INMUTABLE)
 ************************************************************/
data class Contacto(
    val nombre: String,
    val numero: Int
)

/************************************************************
 * VISTA PRINCIPAL
 ************************************************************/
@Composable
@Preview(showSystemUi = true)
fun Agendaview() {

    /*************** ESTADO DEL FORMULARIO ***************/
    var nombre by remember { mutableStateOf("") }
    var numero by remember { mutableStateOf("") }

    /*************** ESTADO DE LA LISTA ***************/
    val listaContactos = remember { mutableStateListOf<Contacto>() }

    /*************** CONTACTO EN EDICIÓN ***************/
    var contactoEditar by remember { mutableStateOf<Contacto?>(null) }

    /*************** LAYOUT PRINCIPAL ***************/
    Column(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxSize()
    ) {

        /*************** CAMPO NOMBRE ***************/
        OutlinedTextField(
            value = nombre,
            onValueChange = { nombre = it },
            label = { Text("Nombre") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        /*************** CAMPO NÚMERO ***************/
        OutlinedTextField(
            value = numero,
            onValueChange = { numero = it },
            label = { Text("Número") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        /*************** BOTÓN GUARDAR / ACTUALIZAR ***************/
        OutlinedButton(
            modifier = Modifier.fillMaxWidth(),
            onClick = {
                val num = numero.toIntOrNull()

                if (nombre.isNotBlank() && num != null) {

                    // MODO AGREGAR
                    if (contactoEditar == null) {
                        listaContactos.add(
                            Contacto(nombre, num)
                        )
                    }
                    // MODO EDITAR
                    else {
                        val index = listaContactos.indexOf(contactoEditar!!)
                        if (index != -1) {
                            //  Se reemplaza el objeto completo
                            listaContactos[index] =
                                Contacto(nombre, num)
                        }
                        contactoEditar = null
                    }

                    // Limpiar formulario
                    nombre = ""
                    numero = ""
                }
            }
        ) {
            Text(
                if (contactoEditar == null)
                    "Guardar contacto"
                else
                    "Actualizar contacto"
            )
        }

        Spacer(modifier = Modifier.height(16.dp))
        HorizontalDivider()

        /*************** LISTA DE CONTACTOS ***************/
        LazyColumn(
            modifier = Modifier.fillMaxSize()
        ) {

            // items trabaja directamente con los objetos
            items(listaContactos) { contacto ->

                ContactoView(
                    contacto = contacto,

                    // EDITAR
                    onEditar = {
                        nombre = contacto.nombre
                        numero = contacto.numero.toString()
                        contactoEditar = contacto
                    },

                    // ELIMINAR
                    onEliminar = {
                        listaContactos.remove(contacto)

                        if (contactoEditar == contacto) {
                            contactoEditar = null
                            nombre = ""
                            numero = ""
                        }
                    }
                )
            }
        }
    }
}

/************************************************************
 * COMPONENTE CONTACTO
 ************************************************************/
@Composable
fun ContactoView(
    contacto: Contacto,
    onEditar: () -> Unit,
    onEliminar: () -> Unit
) {

    Card(
        modifier = Modifier
            .padding(vertical = 6.dp)
            .fillMaxWidth(),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {

        Row(
            modifier = Modifier
                .padding(12.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            // Datos del contacto
            Column {
                Text(
                    text = contacto.nombre,
                    style = MaterialTheme.typography.titleMedium
                )
                Text(text = contacto.numero.toString())
            }

            // Acciones
            Row {
                IconButton(onClick = onEditar) {
                    Icon(painter =painterResource(R.drawable.outline_border_color_24), contentDescription = "Editar")
                }
                IconButton(onClick = onEliminar) {
                    Icon(painter = painterResource(R.drawable.baseline_delete_24), contentDescription = "Eliminar")
                }
            }
        }
    }
}

