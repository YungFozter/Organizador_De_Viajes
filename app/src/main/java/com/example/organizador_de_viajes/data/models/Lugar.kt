package com.example.organizador_de_viajes.data.models

data class Lugar(
    val id: Int,
    val viajeId: Int,
    val nombre: String,
    val ciudad: String,
    val descripcion: String = "",
    val indicaciones: String = "",
    val tiempoRecomendado: String = "",
    val precio: String = "",
    val imagenRes: Int,
    val imagenUrl: String? = null
)
