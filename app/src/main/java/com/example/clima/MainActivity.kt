package com.example.clima

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.clima.databinding.ActivityMainBinding
class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var viewModel: MainViewModel
    private lateinit var myPreferences: MyPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setupLayout()

        myPreferences = MyPreferences(this)

        val nomeSalvo = myPreferences.getString(Constants.KEY_LAST_CITY) // Verifica se há uma cidade salva

        if (nomeSalvo.isNotEmpty()) {
            irParaSegundaTela(nomeSalvo)
        }
    }
    private fun setupLayout() {
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel = ViewModelProvider(this).get(MainViewModel::class.java)

        binding.buttonPrevisao.setOnClickListener {
            val cityName = binding.nomeCidade.text.toString().trim()
            viewModel.onSearchClicked(cityName)
        }

        setupObservers()
    }
    private fun irParaSegundaTela(cityName: String) {
        val intent = Intent(this, SecondActivity::class.java)

        intent.putExtra("CITY_NAME", cityName) // Passa o nome da cidade para a SecondActivity
        startActivity(intent)
    }
    private fun setupObservers() {

        // O observador de navegação

        viewModel.navigateToReport.observe(this) { cityName ->
            cityName?.let {
                irParaSegundaTela(it)
                viewModel.onReportNavigationDone()
            }
        }

        // O observador de toast

        viewModel.toastMessage.observe(this) { message ->
            message?.let {
                Toast.makeText(this, it, Toast.LENGTH_SHORT).show()
                viewModel.onToastShown()
            }
        }
    }
}