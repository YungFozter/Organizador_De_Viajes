package com.example.organizador_de_viajes.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.organizador_de_viajes.data.models.Lugar
import com.example.organizador_de_viajes.data.models.Viaje
import com.example.organizador_de_viajes.data.repository.ViajesRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class CrearViajeViewModel : ViewModel() {
    private val repository = ViajesRepository()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    private val _viajeCreado = MutableStateFlow<Viaje?>(null)
    val viajeCreado: StateFlow<Viaje?> = _viajeCreado.asStateFlow()

    private val _lugaresDelViaje = MutableStateFlow<List<Lugar>>(emptyList())
    val lugaresDelViaje: StateFlow<List<Lugar>> = _lugaresDelViaje.asStateFlow()

    fun crearNuevoViaje(nombre: String, usuario: String, pais: String, descripcion: String = "") {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val nuevoViaje = Viaje(
                    id = 0, // El ID será asignado por el servidor
                    nombreViaje = nombre,
                    usuario = usuario,
                    pais = pais,
                    descripcion = descripcion
                )
                val viajeCreado = repository.crearViaje(nuevoViaje)
                _viajeCreado.value = viajeCreado
                _error.value = null
            } catch (e: Exception) {
                _error.value = "Error al crear el viaje: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun agregarLugarAlViaje(
        nombre: String,
        ciudad: String,
        descripcion: String = "",
        tiempoRecomendado: String = "",
        precio: String = "",
        indicaciones: String = ""
    ) {
        val viajeActual = _viajeCreado.value ?: return

        viewModelScope.launch {
            _isLoading.value = true
            try {
                val nuevoLugar = Lugar(
                    id = 0, // El ID será asignado por el servidor
                    viajeId = viajeActual.id,
                    nombre = nombre,
                    ciudad = ciudad,
                    descripcion = descripcion,
                    tiempoRecomendado = tiempoRecomendado,
                    precio = precio,
                    indicaciones = indicaciones,
                    imagenRes = android.R.drawable.ic_menu_camera // Imagen por defecto
                )
                val lugarCreado = repository.crearLugar(nuevoLugar)
                val lugaresActualizados = _lugaresDelViaje.value.toMutableList()
                lugaresActualizados.add(lugarCreado)
                _lugaresDelViaje.value = lugaresActualizados
                _error.value = null
            } catch (e: Exception) {
                _error.value = "Error al agregar el lugar: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun cargarLugaresDelViaje() {
        val viajeActual = _viajeCreado.value ?: return

        viewModelScope.launch {
            _isLoading.value = true
            try {
                _lugaresDelViaje.value = repository.obtenerLugaresPorViaje(viajeActual.id)
                _error.value = null
            } catch (e: Exception) {
                _error.value = "Error al cargar los lugares: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }
}
