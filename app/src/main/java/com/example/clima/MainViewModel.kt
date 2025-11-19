package com.example.clima

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
class MainViewModel : ViewModel() {
    private val _navigateToReport = MutableLiveData<String?>()
    val navigateToReport: LiveData<String?> = _navigateToReport
    private val _toastMessage = MutableLiveData<String?>()
    val toastMessage: LiveData<String?> = _toastMessage
    fun onSearchClicked(cityName: String) {
        if (cityName.isEmpty()) {
            _toastMessage.value = "Por favor, digite o nome da cidade."
        } else {
            _navigateToReport.value = cityName
        }
    }
    fun onReportNavigationDone() {
        _navigateToReport.value = null
    }
    fun onToastShown() {
        _toastMessage.value = null
    }
}