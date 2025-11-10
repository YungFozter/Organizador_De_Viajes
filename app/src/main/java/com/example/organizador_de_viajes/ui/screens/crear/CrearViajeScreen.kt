package com.example.organizador_de_viajes.ui.screens.crear

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import com.example.organizador_de_viajes.ui.viewmodels.CrearViajeViewModel

@Composable
fun CrearViajeScreen(
    viewModel: CrearViajeViewModel,
    usuarioActual: String,
    onNavigateBack: () -> Unit
) {
    var nombreViaje by remember { mutableStateOf(TextFieldValue()) }
    var pais by remember { mutableStateOf(TextFieldValue()) }
    var descripcion by remember { mutableStateOf(TextFieldValue()) }

    val isLoading by viewModel.isLoading.collectAsState()
    val error by viewModel.error.collectAsState()
    val viajeCreado by viewModel.viajeCreado.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Crear Nuevo Viaje",
            style = MaterialTheme.typography.headlineMedium
        )

        OutlinedTextField(
            value = nombreViaje,
            onValueChange = { nombreViaje = it },
            label = { Text("Nombre del viaje") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = pais,
            onValueChange = { pais = it },
            label = { Text("País") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = descripcion,
            onValueChange = { descripcion = it },
            label = { Text("Descripción (opcional)") },
            modifier = Modifier.fillMaxWidth(),
            minLines = 3
        )

        Button(
            onClick = {
                viewModel.crearNuevoViaje(
                    nombre = nombreViaje.text,
                    usuario = usuarioActual,
                    pais = pais.text,
                    descripcion = descripcion.text
                )
            },
            modifier = Modifier.fillMaxWidth(),
            enabled = !isLoading && nombreViaje.text.isNotBlank() && pais.text.isNotBlank()
        ) {
            Text("Crear Viaje")
        }

        if (isLoading) {
            CircularProgressIndicator(
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
        }

        error?.let { errorMessage ->
            Text(
                text = errorMessage,
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.padding(vertical = 8.dp)
            )
        }

        viajeCreado?.let { viaje ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "¡Viaje creado exitosamente!",
                        style = MaterialTheme.typography.titleMedium
                    )
                    Text("Nombre: ${viaje.nombreViaje}")
                    Text("País: ${viaje.pais}")
                    Text("ID: ${viaje.id}")
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = onNavigateBack,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Volver")
            }
        }
    }
}
