package com.example.organizador_de_viajes.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.organizador_de_viajes.data.models.Lugar
import com.example.organizador_de_viajes.data.repository.ViajesRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class DetalleViajeViewModel : ViewModel() {
    private val repository = ViajesRepository()
    private val _lugares = MutableStateFlow<List<Lugar>>(emptyList())
    val lugares: StateFlow<List<Lugar>> = _lugares.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    fun cargarLugares(viajeId: Int) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                _lugares.value = repository.obtenerLugaresPorViaje(viajeId)
                _error.value = null
            } catch (e: Exception) {
                _error.value = e.message ?: "Error al cargar los lugares"
            } finally {
                _isLoading.value = false
            }
        }
    }
}
