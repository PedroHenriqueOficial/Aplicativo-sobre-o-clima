package com.example.clima

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData

class SplashScreenViewModel(application: Application) : AndroidViewModel(application) {
    private val myPreferences = MyPreferences(application)

    // Evento para navegar para a tela principal (pesquisa)
    private val _navigateToMain = MutableLiveData<Boolean>()
    val navigateToMain: LiveData<Boolean> = _navigateToMain

    // Evento para navegar para a tela de relatório, levando o nome da cidade
    private val _navigateToReport = MutableLiveData<String?>()
    val navigateToReport: LiveData<String?> = _navigateToReport

    fun decideNextScreen() {
        val lastCity = myPreferences.getString(Constants.KEY_LAST_CITY) // Pega a última cidade salva

        if (lastCity.isEmpty()) {
            _navigateToMain.value = true // Se não há cidade salva, vá para a tela de pesquisa (MainActivity)
        } else {
            _navigateToReport.value = lastCity // Se HÁ uma cidade salva, vá para a tela de relatório (SecondActivity)
        }
    }

    // Funções para resetar os eventos após a navegação

    fun onMainNavigationDone() {
        _navigateToMain.value = false
    }

    fun onReportNavigationDone() {
        _navigateToReport.value = null
    }
}