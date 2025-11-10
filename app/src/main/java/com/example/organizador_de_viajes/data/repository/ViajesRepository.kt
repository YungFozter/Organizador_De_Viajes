package com.example.organizador_de_viajes.data.repository

import com.example.organizador_de_viajes.data.api.RetrofitInstance
import com.example.organizador_de_viajes.data.models.ApiLugar
import com.example.organizador_de_viajes.data.models.ApiResponse
import com.example.organizador_de_viajes.data.models.ApiViaje
import com.example.organizador_de_viajes.data.models.Lugar
import com.example.organizador_de_viajes.data.models.Viaje

class ViajesRepository {
    private val api = RetrofitInstance.apiService

    // Conversión de modelos
    private fun Viaje.toApiViaje() = ApiViaje(
        id = if (id != 0) id else null,
        name = nombreViaje,
        username = usuario,
        country = pais,
        description = descripcion
    )

    private fun ApiViaje.toViaje(): Viaje {
        return Viaje(
            id = this.id ?: 0,
            usuario = this.username,
            nombreViaje = this.name,
            pais = this.country,
            descripcion = this.description ?: ""
        )
    }

    private fun Lugar.toApiLugar() = ApiLugar(
        id = if (id != 0) id else null,
        name = nombre,
        city = ciudad,
        tripId = viajeId,
        description = descripcion,
        directions = indicaciones,
        timeToSpend = tiempoRecomendado,
        price = precio,
        imageUrl = imagenUrl
    )

    private fun ApiLugar.toLugar(): Lugar {
        return Lugar(
            id = this.id ?: 0,
            viajeId = this.tripId,
            nombre = this.name,
            ciudad = this.city,
            descripcion = this.description ?: "",
            indicaciones = this.directions ?: "",
            tiempoRecomendado = this.timeToSpend ?: "",
            precio = this.price ?: "",
            imagenRes = android.R.drawable.ic_menu_camera,
            imagenUrl = this.imageUrl
        )
    }

    // Métodos para Viajes
    suspend fun obtenerTodosLosViajes(): List<Viaje> {
        val response = api.getTodosLosViajes()
        if (!response.isSuccessful) {
            throw Exception("Error al obtener viajes: ${response.code()}")
        }
        return response.body()?.map { it.toViaje() } ?: emptyList()
    }

    suspend fun obtenerViajesPorUsuario(usuario: String): List<Viaje> {
        val response = api.getViajesPorUsuario(usuario)
        if (!response.isSuccessful) {
            throw Exception("Error al obtener viajes del usuario: ${response.code()}")
        }
        return response.body()?.map { it.toViaje() } ?: emptyList()
    }

    suspend fun crearViaje(viaje: Viaje): Viaje {
        val response = api.crearViaje(viaje.toApiViaje())
        if (!response.isSuccessful || response.body()?.success != true) {
            throw Exception("Error al crear viaje: ${response.body()?.message ?: response.code()}")
        }
        return response.body()?.data?.toViaje()
            ?: throw Exception("Error: No se recibieron datos del viaje creado")
    }

    suspend fun actualizarViaje(viaje: Viaje): Viaje {
        val response = api.actualizarViaje(viaje.id, viaje.toApiViaje())
        if (!response.isSuccessful || response.body()?.success != true) {
            throw Exception("Error al actualizar viaje: ${response.body()?.message ?: response.code()}")
        }
        return response.body()?.data?.toViaje()
            ?: throw Exception("Error: No se recibieron datos del viaje actualizado")
    }

    suspend fun eliminarViaje(id: Int) {
        val response = api.eliminarViaje(id)
        if (!response.isSuccessful || response.body()?.success != true) {
            throw Exception("Error al eliminar viaje: ${response.body()?.message ?: response.code()}")
        }
    }

    // Métodos para Lugares
    suspend fun obtenerTodosLosLugares(): List<Lugar> {
        val response = api.getTodosLosLugares()
        if (!response.isSuccessful) {
            throw Exception("Error al obtener lugares: ${response.code()}")
        }
        return response.body()?.map { it.toLugar() } ?: emptyList()
    }

    suspend fun obtenerLugaresPorViaje(viajeId: Int): List<Lugar> {
        val response = api.getLugaresPorViaje(viajeId)
        if (!response.isSuccessful) {
            throw Exception("Error al obtener lugares del viaje: ${response.code()}")
        }
        return response.body()?.map { it.toLugar() } ?: emptyList()
    }

    suspend fun crearLugar(lugar: Lugar): Lugar {
        val response = api.crearLugar(lugar.toApiLugar())
        if (!response.isSuccessful || response.body()?.success != true) {
            throw Exception("Error al crear lugar: ${response.body()?.message ?: response.code()}")
        }
        return response.body()?.data?.toLugar()
            ?: throw Exception("Error: No se recibieron datos del lugar creado")
    }

    suspend fun actualizarLugar(lugar: Lugar): Lugar {
        val response = api.actualizarLugar(lugar.id, lugar.toApiLugar())
        if (!response.isSuccessful || response.body()?.success != true) {
            throw Exception("Error al actualizar lugar: ${response.body()?.message ?: response.code()}")
        }
        return response.body()?.data?.toLugar()
            ?: throw Exception("Error: No se recibieron datos del lugar actualizado")
    }

    suspend fun eliminarLugar(id: Int) {
        val response = api.eliminarLugar(id)
        if (!response.isSuccessful || response.body()?.success != true) {
            throw Exception("Error al eliminar lugar: ${response.body()?.message ?: response.code()}")
        }
    }

    // Método temporal para agregar lugares a un viaje (será reemplazado por la versión de API)
    suspend fun agregarLugarAViaje(
        viajeId: Int,
        nombre: String,
        ciudad: String,
        descripcion: String = "",
        indicaciones: String = "",
        tiempoRecomendado: String = "",
        precio: String = ""
    ): Lugar {
        val nuevoLugar = Lugar(
            id = 0,
            viajeId = viajeId,
            nombre = nombre,
            ciudad = ciudad,
            descripcion = descripcion,
            indicaciones = indicaciones,
            tiempoRecomendado = tiempoRecomendado,
            precio = precio,
            imagenRes = android.R.drawable.ic_menu_camera
        )
        return crearLugar(nuevoLugar)
    }
}
