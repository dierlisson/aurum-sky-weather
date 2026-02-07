package com.dierlisson.aurumsky

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.ViewModelProvider
import com.dierlisson.aurumsky.data.api.RetrofitClient
import com.dierlisson.aurumsky.data.repository.WeatherRepository
import com.dierlisson.aurumsky.ui.theme.AurumSkyTheme
import com.dierlisson.aurumsky.ui.view.WeatherScreen
import com.dierlisson.aurumsky.ui.viewmodel.WeatherViewModel
import com.dierlisson.aurumsky.ui.viewmodel.WeatherViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Injeção Manual de Dependência
        val repository = WeatherRepository(RetrofitClient.instance)

        // Criação da Factory
        val factory = WeatherViewModelFactory(repository)

        // Obtenção da ViewModel
        val viewModel = ViewModelProvider(this, factory)[WeatherViewModel::class.java]

        setContent {
            AurumSkyTheme {
                // Passando a ViewModel para a tela
                WeatherScreen(viewModel = viewModel)
            }
        }
    }
}