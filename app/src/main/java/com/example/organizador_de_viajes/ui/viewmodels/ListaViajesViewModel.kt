package com.example.organizador_de_viajes.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.organizador_de_viajes.data.models.Viaje
import com.example.organizador_de_viajes.data.repository.ViajesRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ListaViajesViewModel : ViewModel() {
    private val repository = ViajesRepository()
    private val _viajes = MutableStateFlow<List<Viaje>>(emptyList())
    val viajes: StateFlow<List<Viaje>> = _viajes.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    fun cargarTodosLosViajes() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                _viajes.value = repository.obtenerTodosLosViajes()
                _error.value = null
            } catch (e: Exception) {
                _error.value = "Error al cargar los viajes: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }
}
