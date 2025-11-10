package com.example.organizador_de_viajes.ui.screens.viajes

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.organizador_de_viajes.data.models.Viaje
import com.example.organizador_de_viajes.ui.viewmodels.ListaViajesViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListaViajesScreen(
    modifier: Modifier = Modifier,
    usuarioActual: String,
    onVolverLogin: () -> Unit,
    onViajeClick: (Viaje) -> Unit,
    onMisViajesClick: () -> Unit,
    onCrearViajeClick: () -> Unit,
    viewModel: ListaViajesViewModel
) {
    val viajes by viewModel.viajes.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val error by viewModel.error.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.cargarTodosLosViajes()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Todos los Viajes") },
                actions = {
                    IconButton(onClick = onMisViajesClick) {
                        Icon(Icons.Filled.Person, contentDescription = "Mis Viajes")
                    }
                    IconButton(onClick = onVolverLogin) {
                        Icon(Icons.AutoMirrored.Filled.ExitToApp, contentDescription = "Cerrar Sesión")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onCrearViajeClick) {
                Icon(Icons.Filled.Add, contentDescription = "Crear Viaje")
            }
        }
    ) { paddingValues ->
        if (isLoading) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = androidx.compose.ui.Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        } else if (error != null) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = androidx.compose.ui.Alignment.Center
            ) {
                Text(text = error ?: "Error desconocido")
            }
        } else {
            LazyColumn(
                modifier = modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentPadding = PaddingValues(16.dp)
            ) {
                items(viajes) { viaje ->
                    ViajeItemCard(
                        viaje = viaje,
                        onViajeClick = { onViajeClick(viaje) }
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ViajeItemCard(
    viaje: Viaje,
    onViajeClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onViajeClick),
    ) {
        Column(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth()
        ) {
            Text(
                text = viaje.nombreViaje,
                style = MaterialTheme.typography.headlineSmall
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Usuario: ${viaje.usuario}",
                style = MaterialTheme.typography.bodyMedium
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "País: ${viaje.pais}",
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}
