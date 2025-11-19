package com.example.clima

import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
object NetworkClient {
    private const val BASE_URL = "https://api.openweathermap.org/" // URL base da API
    private val retrofit: Retrofit by lazy {
        val http = OkHttpClient.Builder()

        Retrofit.Builder()
            .baseUrl(BASE_URL) // Define a URL base
            .client(http.build()) // Define o cliente HTTP
            .addConverterFactory(GsonConverterFactory.create()) // Usa o GSON para converter o JSON
            .build()
    }

    // Cria e expõem o serviço para o resto da aplicação
    val apiService: ApiService by lazy {
        retrofit.create(ApiService::class.java)
    }
}