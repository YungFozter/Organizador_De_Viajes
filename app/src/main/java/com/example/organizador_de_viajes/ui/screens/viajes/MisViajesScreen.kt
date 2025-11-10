package com.example.organizador_de_viajes.ui.screens.viajes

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
import com.example.organizador_de_viajes.data.models.Viaje
import com.example.organizador_de_viajes.ui.viewmodels.MisViajesViewModel

@Composable
fun MisViajesScreen(
    modifier: Modifier = Modifier,
    usuarioActual: String = "",
    onBackClick: () -> Unit = {},
    onViajeClick: (Viaje) -> Unit = {},
    onCrearViajeClick: () -> Unit = {}
) {
    val viewModel = remember { MisViajesViewModel() }
    val misViajes by viewModel.viajesUsuario.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val error by viewModel.error.collectAsState()

    // Efecto para cargar los viajes cuando cambia el usuario
    LaunchedEffect(usuarioActual) {
        viewModel.cargarViajesUsuario(usuarioActual)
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
                text = "Mis Viajes",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )
        }

        // Información del usuario
        Text(
            text = "Viajes de @$usuarioActual",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        if (misViajes.isEmpty()) {
            // Mensaje cuando no hay viajes
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .weight(1f),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "No tienes viajes creados",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Presiona 'Crear Nuevo Viaje' para agregar tu primer viaje",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        } else {
            // Lista de viajes del usuario
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(misViajes) { viaje ->
                    ViajeItem(
                        viaje = viaje,
                        onViajeClick = { onViajeClick(viaje) }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Botón para crear nuevo viaje
        Button(
            onClick = onCrearViajeClick,  // Ahora usa el nuevo parámetro
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Crear Nuevo Viaje", style = MaterialTheme.typography.bodyLarge)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MisViajesPreview() {
    MaterialTheme {
        Surface(modifier = Modifier.fillMaxSize()) {
            MisViajesScreen(usuarioActual = "viajero123")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MisViajesEmptyPreview() {
    MaterialTheme {
        Surface(modifier = Modifier.fillMaxSize()) {
            MisViajesScreen(usuarioActual = "usuario_sin_viajes")
        }
    }
}