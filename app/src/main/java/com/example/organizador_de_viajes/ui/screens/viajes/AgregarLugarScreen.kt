package com.example.organizador_de_viajes.ui.screens.viajes

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AgregarLugarScreen(
    modifier: Modifier = Modifier,
    viajeId: Int = 0,
    nombreViaje: String = "",
    onBackClick: () -> Unit = {},
    onLugarAgregado: () -> Unit = {}
) {
    val nombreLugar = remember { mutableStateOf("") }
    val ciudad = remember { mutableStateOf("") }
    val descripcion = remember { mutableStateOf("") }
    val indicaciones = remember { mutableStateOf("") }
    val tiempoRecomendado = remember { mutableStateOf("") }
    val precio = remember { mutableStateOf("") }
    val scrollState = rememberScrollState()

    val camposValidos = nombreLugar.value.isNotBlank() && ciudad.value.isNotBlank()

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
    ) {
        // Header con botón de regreso
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(
                onClick = onBackClick,
                modifier = Modifier.width(120.dp)
            ) {
                Text("Cancelar")
            }

            Spacer(modifier = Modifier.weight(1f))

            Text(
                text = "Agregar Lugar",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = MaterialTheme.typography.headlineSmall.fontWeight
            )
        }

        // Información del viaje
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Text(
                    text = "Viaje: $nombreViaje",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text(
                    text = "Información del Lugar",
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.primary
                )

                // Campo: Nombre del lugar
                OutlinedTextField(
                    value = nombreLugar.value,
                    onValueChange = { nombreLugar.value = it },
                    label = { Text("Nombre del lugar *") },
                    placeholder = { Text("Ej: Monte Fuji") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    isError = nombreLugar.value.isBlank()
                )

                // Campo: Ciudad
                OutlinedTextField(
                    value = ciudad.value,
                    onValueChange = { ciudad.value = it },
                    label = { Text("Ciudad *") },
                    placeholder = { Text("Ej: Tokio") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    isError = ciudad.value.isBlank()
                )

                // Campo: Descripción
                OutlinedTextField(
                    value = descripcion.value,
                    onValueChange = { descripcion.value = it },
                    label = { Text("Descripción") },
                    placeholder = { Text("Describe este lugar...") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(80.dp)
                )

                // Campo: Indicaciones
                OutlinedTextField(
                    value = indicaciones.value,
                    onValueChange = { indicaciones.value = it },
                    label = { Text("Cómo llegar") },
                    placeholder = { Text("Indicaciones para llegar...") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(80.dp)
                )

                // Campo: Tiempo recomendado
                OutlinedTextField(
                    value = tiempoRecomendado.value,
                    onValueChange = { tiempoRecomendado.value = it },
                    label = { Text("Tiempo recomendado") },
                    placeholder = { Text("Ej: 2-3 horas") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )

                // Campo: Precio
                OutlinedTextField(
                    value = precio.value,
                    onValueChange = { precio.value = it },
                    label = { Text("Precio estimado") },
                    placeholder = { Text("Ej: €20 entrada") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Botones
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Button(
                        onClick = onBackClick,
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Cancelar")
                    }

                    Button(
                        onClick = {
                            // La creación real se manejará en el ViewModel o navigation
                            onLugarAgregado()
                        },
                        modifier = Modifier.weight(1f),
                        enabled = camposValidos
                    ) {
                        Text("Agregar Lugar")
                    }
                }

                // Información de campos requeridos
                if (!camposValidos) {
                    Text(
                        text = "* Campos obligatorios",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AgregarLugarPreview() {
    MaterialTheme {
        Surface(modifier = Modifier.fillMaxSize()) {
            AgregarLugarScreen(
                viajeId = 1,
                nombreViaje = "Aventura en Japón"
            )
        }
    }
}