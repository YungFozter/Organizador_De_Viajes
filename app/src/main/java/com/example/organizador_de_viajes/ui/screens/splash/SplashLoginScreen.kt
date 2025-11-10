package com.example.organizador_de_viajes.ui.screens.splash

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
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
fun SplashLoginScreen(
    modifier: Modifier = Modifier,
    onLoginSuccess: (String) -> Unit = {}
) {
    val usuario = remember { mutableStateOf("") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Título de bienvenida (Splash)
        Text(
            text = "Bienvenido al Organizador de Viajes",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        Spacer(modifier = Modifier.height(48.dp))

        // Instrucción
        Text(
            text = "Ingrese su Usuario",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Campo de texto para el usuario
        TextField(
            value = usuario.value,
            onValueChange = { usuario.value = it },
            label = { Text("Nombre de usuario") },
            placeholder = { Text("Ej: viajero123") },
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 400.dp),
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text)
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Botón de Ingresar
        Button(
            onClick = {
                if (usuario.value.isNotBlank()) {
                    onLoginSuccess(usuario.value)
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 200.dp),
            enabled = usuario.value.isNotBlank()
        ) {
            Text("Ingresar", style = MaterialTheme.typography.bodyLarge)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SplashLoginPreview() {
    MaterialTheme {
        Surface(modifier = Modifier.fillMaxSize()) {
            SplashLoginScreen()
        }
    }
}