package com.example.organizador_de_viajes.data.models

data class Viaje(
    val id: Int,
    val usuario: String,
    val nombreViaje: String,
    val pais: String,
    val descripcion: String = ""
)
