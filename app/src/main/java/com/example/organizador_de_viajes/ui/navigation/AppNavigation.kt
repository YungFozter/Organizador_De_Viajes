package com.example.organizador_de_viajes.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.organizador_de_viajes.data.models.Lugar
import com.example.organizador_de_viajes.data.models.Viaje
import com.example.organizador_de_viajes.data.repository.ViajesRepository
import com.example.organizador_de_viajes.ui.screens.detalle.DetalleLugarScreen
import com.example.organizador_de_viajes.ui.screens.detalle.DetalleViajeScreen
import com.example.organizador_de_viajes.ui.screens.splash.SplashLoginScreen
import com.example.organizador_de_viajes.ui.screens.viajes.AgregarLugarScreen
import com.example.organizador_de_viajes.ui.screens.viajes.ListaViajesScreen
import com.example.organizador_de_viajes.ui.screens.viajes.MisViajesScreen
import com.example.organizador_de_viajes.ui.screens.crear.CrearViajeScreen
import com.example.organizador_de_viajes.ui.viewmodels.CrearViajeViewModel
import com.example.organizador_de_viajes.ui.viewmodels.ListaViajesViewModel
import kotlinx.coroutines.launch

enum class AppScreen {
    SPLASH_LOGIN,
    LISTA_VIAJES,
    MIS_VIAJES,
    CREAR_VIAJE,
    AGREGAR_LUGAR,
    DETALLE_VIAJE,
    DETALLE_LUGAR
}

@Composable
fun AppNavigation(modifier: Modifier = Modifier) {
    val currentScreen = remember { mutableStateOf(AppScreen.SPLASH_LOGIN) }
    val currentUser = remember { mutableStateOf("") }
    val selectedViaje = remember { mutableStateOf<Viaje?>(null) }
    val selectedLugar = remember { mutableStateOf<Lugar?>(null) }
    val repository = ViajesRepository()
    val coroutineScope = rememberCoroutineScope()
    val listaViajesViewModel: ListaViajesViewModel = viewModel()

    when (currentScreen.value) {
        AppScreen.SPLASH_LOGIN -> {
            SplashLoginScreen(
                modifier = modifier,
                onLoginSuccess = { usuario ->
                    currentUser.value = usuario
                    currentScreen.value = AppScreen.LISTA_VIAJES
                }
            )
        }
        AppScreen.LISTA_VIAJES -> {
            ListaViajesScreen(
                modifier = modifier,
                usuarioActual = currentUser.value,
                onVolverLogin = {
                    currentScreen.value = AppScreen.SPLASH_LOGIN
                    currentUser.value = ""
                },
                onViajeClick = { viaje ->
                    selectedViaje.value = viaje
                    currentScreen.value = AppScreen.DETALLE_VIAJE
                },
                onMisViajesClick = {
                    currentScreen.value = AppScreen.MIS_VIAJES
                },
                onCrearViajeClick = {
                    currentScreen.value = AppScreen.CREAR_VIAJE
                },
                viewModel = listaViajesViewModel
            )
        }
        AppScreen.MIS_VIAJES -> {
            MisViajesScreen(
                modifier = modifier,
                usuarioActual = currentUser.value,
                onBackClick = {
                    currentScreen.value = AppScreen.LISTA_VIAJES
                },
                onViajeClick = { viaje ->
                    selectedViaje.value = viaje
                    currentScreen.value = AppScreen.DETALLE_VIAJE
                },
                onCrearViajeClick = {
                    currentScreen.value = AppScreen.CREAR_VIAJE
                }
            )
        }
        AppScreen.CREAR_VIAJE -> {
            val viewModel = remember { CrearViajeViewModel() }
            CrearViajeScreen(
                viewModel = viewModel,
                usuarioActual = currentUser.value,
                onNavigateBack = {
                    currentScreen.value = AppScreen.MIS_VIAJES
                }
            )
        }
        AppScreen.AGREGAR_LUGAR -> {
            AgregarLugarScreen(
                modifier = modifier,
                viajeId = selectedViaje.value?.id ?: 0,
                nombreViaje = selectedViaje.value?.nombreViaje ?: "",
                onBackClick = {
                    currentScreen.value = AppScreen.DETALLE_VIAJE
                },
                onLugarAgregado = {
                    coroutineScope.launch {
                        repository.agregarLugarAViaje(
                            viajeId = selectedViaje.value?.id ?: 0,
                            nombre = "Nuevo Lugar",
                            ciudad = "Ciudad",
                            descripcion = "",
                            indicaciones = "",
                            tiempoRecomendado = "",
                            precio = ""
                        )
                        currentScreen.value = AppScreen.DETALLE_VIAJE
                    }
                }
            )
        }
        AppScreen.DETALLE_VIAJE -> {
            DetalleViajeScreen(
                modifier = modifier,
                viaje = selectedViaje.value ?: Viaje(0, "", "", ""),
                onBackClick = {
                    if (currentScreen.value == AppScreen.MIS_VIAJES) {
                        currentScreen.value = AppScreen.MIS_VIAJES
                    } else {
                        currentScreen.value = AppScreen.LISTA_VIAJES
                    }
                },
                onLugarClick = { lugar ->
                    selectedLugar.value = lugar
                    currentScreen.value = AppScreen.DETALLE_LUGAR
                },
                onAgregarLugarClick = {
                    currentScreen.value = AppScreen.AGREGAR_LUGAR
                }
            )
        }
        AppScreen.DETALLE_LUGAR -> {
            DetalleLugarScreen(
                modifier = modifier,
                lugar = selectedLugar.value ?: Lugar(
                    id = 0,
                    viajeId = 0,
                    nombre = "",
                    ciudad = "",
                    descripcion = "",
                    indicaciones = "",
                    tiempoRecomendado = "",
                    precio = "",
                    imagenRes = android.R.drawable.ic_menu_camera
                ),
                onBackClick = {
                    currentScreen.value = AppScreen.DETALLE_VIAJE
                }
            )
        }
    }
}
