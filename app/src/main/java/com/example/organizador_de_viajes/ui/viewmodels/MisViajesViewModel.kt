 package com.example.organizador_de_viajes.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.organizador_de_viajes.data.models.Viaje
import com.example.organizador_de_viajes.data.repository.ViajesRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MisViajesViewModel : ViewModel() {
    private val repository = ViajesRepository()
    private val _viajesUsuario = MutableStateFlow<List<Viaje>>(emptyList())
    val viajesUsuario: StateFlow<List<Viaje>> = _viajesUsuario.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    fun cargarViajesUsuario(usuario: String) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                _viajesUsuario.value = repository.obtenerViajesPorUsuario(usuario)
                _error.value = null
            } catch (e: Exception) {
                _error.value = e.message ?: "Error al cargar tus viajes"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun crearNuevoViaje(usuario: String, nombreViaje: String, pais: String, descripcion: String = "") {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val nuevoViaje = Viaje(
                    id = 0, // El ID será asignado por el servidor
                    usuario = usuario,
                    nombreViaje = nombreViaje,
                    pais = pais,
                    descripcion = descripcion
                )
                val viajeCreado = repository.crearViaje(nuevoViaje)
                val viajesActualizados = _viajesUsuario.value.toMutableList()
                viajesActualizados.add(viajeCreado)
                _viajesUsuario.value = viajesActualizados
                _error.value = null
            } catch (e: Exception) {
                _error.value = e.message ?: "Error al crear el viaje"
            } finally {
                _isLoading.value = false
            }
        }
    }
}
