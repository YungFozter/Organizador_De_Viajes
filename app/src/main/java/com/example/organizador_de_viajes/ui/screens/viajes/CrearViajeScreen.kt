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
fun CrearViajeScreen(
    modifier: Modifier = Modifier,
    usuarioActual: String = "",
    onBackClick: () -> Unit = {},
    onViajeCreado: (viajeId: Int) -> Unit = {} // Para navegar al detalle del viaje creado
) {
    val nombreViaje = remember { mutableStateOf("") }
    val paisDestino = remember { mutableStateOf("") }
    val descripcion = remember { mutableStateOf("") }
    val scrollState = rememberScrollState()

    val camposValidos = nombreViaje.value.isNotBlank() && paisDestino.value.isNotBlank()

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
                text = "Crear Nuevo Viaje",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = MaterialTheme.typography.headlineSmall.fontWeight
            )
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
                    text = "Información del Viaje",
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.primary
                )

                // Campo: Nombre del viaje
                OutlinedTextField(
                    value = nombreViaje.value,
                    onValueChange = { nombreViaje.value = it },
                    label = { Text("Nombre del viaje *") },
                    placeholder = { Text("Ej: Aventura en Japón") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    isError = nombreViaje.value.isBlank()
                )

                // Campo: País de destino
                OutlinedTextField(
                    value = paisDestino.value,
                    onValueChange = { paisDestino.value = it },
                    label = { Text("País de destino *") },
                    placeholder = { Text("Ej: Japón") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    isError = paisDestino.value.isBlank()
                )

                // Campo: Descripción (opcional)
                OutlinedTextField(
                    value = descripcion.value,
                    onValueChange = { descripcion.value = it },
                    label = { Text("Descripción (opcional)") },
                    placeholder = { Text("Describe tu viaje...") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(100.dp),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text)
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Botón crear viaje
                Button(
                    onClick = {
                        // La creación real se manejará en el ViewModel o en el navigation
                        onViajeCreado(-1) // Placeholder por ahora
                    },
                    modifier = Modifier.fillMaxWidth(),
                    enabled = camposValidos
                ) {
                    Text("Crear Viaje", style = MaterialTheme.typography.bodyLarge)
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

        // Información adicional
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
                    text = "¿Qué sigue?",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = MaterialTheme.typography.titleMedium.fontWeight,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
                Text(
                    text = "Después de crear el viaje, podrás agregar los lugares que visitarás y toda la información detallada de cada destino.",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CrearViajePreview() {
    MaterialTheme {
        Surface(modifier = Modifier.fillMaxSize()) {
            CrearViajeScreen(usuarioActual = "viajero123")
        }
    }
}