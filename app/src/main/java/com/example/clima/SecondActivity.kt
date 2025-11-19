package com.example.clima

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import coil.load
import com.example.clima.databinding.ActivitySecondBinding
class SecondActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySecondBinding
    private lateinit var viewModel: SecondViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivitySecondBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel = ViewModelProvider(this).get(SecondViewModel::class.java)

        setSupportActionBar(binding.toolbarReport)
        supportActionBar?.setDisplayHomeAsUpEnabled(true) // Mostra o botão "voltar"

        val cityName = intent.getStringExtra("CITY_NAME") // Pega o nome da cidade da Intent

        if (cityName.isNullOrEmpty()) {
            Toast.makeText(this, "Erro: Nome da cidade não informado.", Toast.LENGTH_SHORT).show() // Se o nome não vier, fecha a tela
            finish()
        } else {
            setupObservers()
            viewModel.fetchWeatherData(cityName)
        }
    }

    // Configuração de todos os observadores do LiveData
    private fun setupObservers() {

        // Observador de Loading

        viewModel.isLoading.observe(this) { isLoading -> // Mostra/Esconde o ProgressBar
        }

        // Observador de Erros (Toast)

        viewModel.toastMessage.observe(this) { message ->
            message?.let {
                Toast.makeText(this, it, Toast.LENGTH_LONG).show()
                viewModel.onToastShown()
            }
        }

        // Observador para fechar a tela (em caso de erro)

        viewModel.closeActivity.observe(this) { shouldClose ->
            if (shouldClose == true) {
                finish()
            }
        }

        // Observadores de dados

        viewModel.cityName.observe(this) { binding.textCityName.text = it }
        viewModel.tempDescription.observe(this) { binding.textTempDescription.text = it }
        viewModel.tempMax.observe(this) { binding.textTempMax.text = it }
        viewModel.tempMin.observe(this) { binding.textTempMin.text = it }
        viewModel.sensacao.observe(this) { binding.textSensacao.text = it }
        viewModel.vento.observe(this) { binding.textVento.text = it }
        viewModel.umidade.observe(this) { binding.textUmidade.text = it }

        // Observador do Ícone

        viewModel.iconUrl.observe(this) { url ->
            binding.imageWeatherState.load(url) {
                crossfade(true)
                placeholder(R.drawable.weather)
                error(R.drawable.weather)
            }
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        finish() // Fecha esta activity
        return true
    }
}
