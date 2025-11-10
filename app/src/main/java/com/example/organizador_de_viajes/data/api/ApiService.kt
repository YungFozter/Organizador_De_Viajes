package com.example.organizador_de_viajes.data.api

import com.example.organizador_de_viajes.data.models.ApiLugar
import com.example.organizador_de_viajes.data.models.ApiResponse
import com.example.organizador_de_viajes.data.models.ApiViaje
import retrofit2.Response
import retrofit2.http.*

interface ApiService {
    // Endpoints de Viajes
    @GET("trips")
    suspend fun getTodosLosViajes(): Response<List<ApiViaje>>

    @POST("trips")
    suspend fun crearViaje(@Body viaje: ApiViaje): Response<ApiResponse<ApiViaje>>

    @PUT("trips/{id}")
    suspend fun actualizarViaje(
        @Path("id") id: Int,
        @Body viaje: ApiViaje
    ): Response<ApiResponse<ApiViaje>>

    @DELETE("trips/{id}")
    suspend fun eliminarViaje(@Path("id") id: Int): Response<ApiResponse<Unit>>

    @GET("trips/{username}")
    suspend fun getViajesPorUsuario(@Path("username") username: String): Response<List<ApiViaje>>

    // Endpoints de Lugares
    @GET("places")
    suspend fun getTodosLosLugares(): Response<List<ApiLugar>>

    @GET("trips/{tripId}/places")
    suspend fun getLugaresPorViaje(@Path("tripId") tripId: Int): Response<List<ApiLugar>>

    @POST("places")
    suspend fun crearLugar(@Body lugar: ApiLugar): Response<ApiResponse<ApiLugar>>

    @PUT("places/{id}")
    suspend fun actualizarLugar(
        @Path("id") id: Int,
        @Body lugar: ApiLugar
    ): Response<ApiResponse<ApiLugar>>

    @DELETE("places/{id}")
    suspend fun eliminarLugar(@Path("id") id: Int): Response<ApiResponse<Unit>>
}
