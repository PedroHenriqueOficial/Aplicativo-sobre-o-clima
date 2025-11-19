package com.example.clima

import com.google.gson.annotations.SerializedName

 // Classe principal que representa a resposta COMPLETA da API.

data class WeatherResponse(
    @SerializedName("weather")
    val weather: List<Weather>, // Uma lista contendo o estado (ex: "Clouds")

    @SerializedName("main")
    val main: Main, // Um objeto contendo as temperaturas

    @SerializedName("wind")
    val wind: Wind, // Um objeto contendo o vento

    @SerializedName("name")
    val name: String // O nome da cidade (ex: "Vitória")
)

 // Representa o objeto "weather" (que é uma lista)
data class Weather(
    @SerializedName("description")
    val description: String, // Ex: "céu limpo", "nublado"

    @SerializedName("icon")
    val icon: String // O código do ícone
)

 // Representa o objeto "main"
data class Main(
    @SerializedName("temp")
    val temp: Double, // Temperatura atual

    @SerializedName("feels_like")
    val feelsLike: Double, // Sensação térmica

    @SerializedName("temp_min")
    val tempMin: Double, // Temperatura mínima

    @SerializedName("temp_max")
    val tempMax: Double, // Temperatura máxima

    @SerializedName("humidity")
    val humidity: Int // Umidade
)

 // Representa o objeto "wind"
data class Wind(
    @SerializedName("speed")
    val speed: Double // Velocidade do vento
)