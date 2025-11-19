package com.example.clima

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
class SecondViewModel(application: Application) : AndroidViewModel(application) {
    private val myPreferences = MyPreferences(application)
    private val _isLoading = MutableLiveData<Boolean>(false)
    val isLoading: LiveData<Boolean> = _isLoading
    private val _toastMessage = MutableLiveData<String?>()
    val toastMessage: LiveData<String?> = _toastMessage
    private val _closeActivity = MutableLiveData<Boolean>(false)
    val closeActivity: LiveData<Boolean> = _closeActivity
    val cityName = MutableLiveData<String>()
    val tempDescription = MutableLiveData<String>()
    val tempMax = MutableLiveData<String>()
    val tempMin = MutableLiveData<String>()
    val sensacao = MutableLiveData<String>()
    val vento = MutableLiveData<String>()
    val umidade = MutableLiveData<String>()
    val iconUrl = MutableLiveData<String>()

    // Função para iniciar a busca (chama a API)
    fun fetchWeatherData(city: String) {
        _isLoading.value = true // Mostra o ProgressBar

        NetworkClient.apiService.getCurrentWeather(
            cityName = city,
            apiKey = Constants.API_KEY
                ).enqueue(object : Callback<WeatherResponse> {

            override fun onResponse(call: Call<WeatherResponse>, response: Response<WeatherResponse>) {
                _isLoading.value = false // Esconde o ProgressBar

                if (response.isSuccessful) {
                    response.body()?.let { data ->
                        myPreferences.setString(Constants.KEY_LAST_CITY, data.name) // Salva a cidade no SharedPreferences
                        formatAndPostData(data) // Formata e atualiza os LiveData
                    }

                } else {
                    _toastMessage.value = "Cidade não encontrada. Tente novamente." // Se a API retornou um erro
                    _closeActivity.value = true // Avisa a Activity para fechar
                }
            }

            override fun onFailure(call: Call<WeatherResponse>, t: Throwable) {
                _isLoading.value = false // Esconde o ProgressBar
                _toastMessage.value = "Falha na conexão. Verifique sua internet."
                _closeActivity.value = true // Avisa a Activity para fechar
            }
        })
    }
    private fun formatAndPostData(data: WeatherResponse) {
        cityName.value = data.name
        val description = data.weather.firstOrNull()?.description?.replaceFirstChar { it.uppercase() } ?: ""
        tempDescription.value = "${data.main.temp.toInt()}°C, $description"

        tempMax.value = "Temp. máx: ${data.main.tempMax.toInt()}°C"
        tempMin.value = "Temp. mín: ${data.main.tempMin.toInt()}°C"
        sensacao.value = "Sensação térmica: ${data.main.feelsLike.toInt()}°C"

        // Constrói a URL do ícone

        val iconCode = data.weather.firstOrNull()?.icon
        iconUrl.value = "https://openweathermap.org/img/wn/$iconCode@4x.png"

        // Converte m/s para km/h (multiplica por 3.6)

        val windSpeedKmH = (data.wind.speed * 3.6).toInt()
        vento.value = "Velocidade do vento: ${windSpeedKmH}km/h"

        umidade.value = "Umidade do ar: ${data.main.humidity}%"
    }

    // Funções de reset
    fun onToastShown() {
        _toastMessage.value = null
    }
}