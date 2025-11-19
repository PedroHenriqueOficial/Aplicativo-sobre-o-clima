package com.example.clima

import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Query
interface ApiService {

     // Define a chamada para o endpoint de clima atual ("current weather").
    @GET("data/2.5/weather")

     fun getCurrentWeather(

        @Query("q") cityName: String,               // O nome da cidade que o usuário digitou
        @Query("appid") apiKey: String,             // Chave da API
        @Query("units") units: String = "metric",   // Pede os resultados em Celsius
        @Query("lang") lang: String = "pt"          // Pede os resultados em português
    ): Call<WeatherResponse>
}