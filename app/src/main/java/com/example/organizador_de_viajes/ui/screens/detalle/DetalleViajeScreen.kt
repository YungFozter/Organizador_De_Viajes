package com.example.organizador_de_viajes.ui.screens.detalle

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.organizador_de_viajes.data.models.Lugar
import com.example.organizador_de_viajes.data.models.Viaje
import com.example.organizador_de_viajes.ui.viewmodels.DetalleViajeViewModel

@Composable
fun DetalleViajeScreen(
    modifier: Modifier = Modifier,
    viaje: Viaje,
    onBackClick: () -> Unit = {},
    onLugarClick: (Lugar) -> Unit = {},
    onAgregarLugarClick: () -> Unit = {}
) {
    val viewModel = remember { DetalleViajeViewModel() }
    val lugares by viewModel.lugares.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val error by viewModel.error.collectAsState()

    // Efecto para cargar los lugares cuando cambia el viaje
    LaunchedEffect(viaje.id) {
        viewModel.cargarLugares(viaje.id)
    }

    // Mostrar indicador de carga
    if (isLoading) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator()
        }
    }

    // Mostrar error si existe
    error?.let { errorMessage ->
        Text(
            text = errorMessage,
            color = MaterialTheme.colorScheme.error,
            modifier = Modifier.padding(16.dp)
        )
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Header con botón de regreso
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(
                onClick = onBackClick,
                modifier = Modifier.width(120.dp)
            ) {
                Text("Volver")
            }

            Spacer(modifier = Modifier.weight(1f))

            Text(
                text = "Detalle del Viaje",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )
        }

        // Información del viaje
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Text(
                    text = viaje.nombreViaje,
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Por: @${viaje.usuario}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Text(
                    text = "País: ${viaje.pais}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = viaje.descripcion,
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }

        // Header de lugares con botón para agregar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Lugares del Viaje",
                style = MaterialTheme.typography.headlineSmall,
                modifier = Modifier.weight(1f)
            )

            Button(
                onClick = onAgregarLugarClick,
                modifier = Modifier.width(140.dp)
            ) {
                Text("Agregar Lugar")
            }
        }

        // Lista de lugares
        if (lugares.isEmpty()) {
            // Mensaje cuando no hay lugares
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 16.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(32.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = "No hay lugares agregados",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Presiona 'Agregar Lugar' para comenzar",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(lugares) { lugar ->
                    LugarItem(
                        lugar = lugar,
                        onLugarClick = { onLugarClick(lugar) }
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DetalleViajePreview() {
    MaterialTheme {
        Surface(modifier = Modifier.fillMaxSize()) {
            DetalleViajeScreen(
                viaje = Viaje(
                    4,
                    "viajero123",
                    "Escapada Romántica",
                    "Italia",
                    "Recorrido por Roma, Florencia y Venecia"
                )
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DetalleViajeEmptyPreview() {
    MaterialTheme {
        Surface(modifier = Modifier.fillMaxSize()) {
            DetalleViajeScreen(
                viaje = Viaje(
                    100,
                    "viajero123",
                    "Viaje Nuevo",
                    "Japón",
                    "Viaje recién creado sin lugares"
                )
            )
        }
    }
}