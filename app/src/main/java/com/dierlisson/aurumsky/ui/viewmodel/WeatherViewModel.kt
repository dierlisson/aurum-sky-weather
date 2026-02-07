package com.dierlisson.aurumsky.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dierlisson.aurumsky.BuildConfig
import com.dierlisson.aurumsky.data.repository.WeatherRepository
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException

class WeatherViewModel(private val repository: WeatherRepository) : ViewModel() {

    // Backing property para controlar o acesso e a modificação do estado da UI. Aspecto fundamental do encapsulamento.
    private val _uiState = MutableLiveData<WeatherUiState>(WeatherUiState.Idle)
    val uiState: LiveData<WeatherUiState> = _uiState

    fun fetchWeather(city: String) {
        if (city.isBlank()) return

        _uiState.value = WeatherUiState.Loading

        viewModelScope.launch {
            try {
                // Recuperando a Key da API no BuildConfig
                val response = repository.getWeather(city, BuildConfig.WEATHER_API_KEY)
                _uiState.value = WeatherUiState.Success(response)
            } catch (e: HttpException) {
                val errorMsg = when (e.code()) {
                    404 -> "Cidade não encontrada."
                    401 -> "Erro de autenticação (API Key)."
                    else -> "Erro no servidor: ${e.code()}"
                }
                _uiState.value = WeatherUiState.Error(errorMsg)
            } catch (e: IOException) {
                _uiState.value = WeatherUiState.Error("Verifique sua conexão com a internet.")
            } catch (e: Exception) {
                _uiState.value = WeatherUiState.Error("Erro desconhecido: ${e.message}")
            }
        }
    }

    // Reset do estado da UI para o estado inicial.
    fun resetState() {
        _uiState.value = WeatherUiState.Idle
    }
}