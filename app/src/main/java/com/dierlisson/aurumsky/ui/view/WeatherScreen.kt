package com.dierlisson.aurumsky.ui.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
import com.dierlisson.aurumsky.data.model.WeatherResponse
import com.dierlisson.aurumsky.ui.viewmodel.WeatherUiState
import com.dierlisson.aurumsky.ui.viewmodel.WeatherViewModel

// 1. COMPONENTE STATEFUL
@Composable
fun WeatherScreen(viewModel: WeatherViewModel) {
    val uiState by viewModel.uiState.observeAsState(initial = WeatherUiState.Idle)


    WeatherContent(
        uiState = uiState,
        onSearch = { city -> viewModel.fetchWeather(city) }
    )
}

// 2. COMPONENTE STATELESS
@OptIn(ExperimentalComposeUiApi::class)
@Composable
fun WeatherContent(
    uiState: WeatherUiState,
    onSearch: (String) -> Unit
) {
    var cityText by remember { mutableStateOf("") }
    val keyboardController = LocalSoftwareKeyboardController.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Título / Header
        Text(
            text = "AurumSky",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(vertical = 24.dp)
        )

        // Campo de Busca
        OutlinedTextField(
            value = cityText,
            onValueChange = { cityText = it },
            label = { Text("Digite a cidade") },
            singleLine = true,
            modifier = Modifier
                .fillMaxWidth()
                .testTag("SearchField"), // Tag para teste de UI
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
            keyboardActions = KeyboardActions(
                onSearch = {
                    onSearch(cityText)
                    keyboardController?.hide()
                }
            ),
            trailingIcon = {
                IconButton(
                    onClick = {
                        onSearch(cityText)
                        keyboardController?.hide()
                    },
                    modifier = Modifier.testTag("SearchButton") // Tag para teste de UI
                ) {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "Buscar",
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
            }
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Gerenciamento de Estados
        when (uiState) {
            is WeatherUiState.Idle -> {
                Text(
                    text = "Digite uma cidade para começar.",
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                    modifier = Modifier.testTag("IdleText")
                )
            }
            is WeatherUiState.Loading -> {
                CircularProgressIndicator(
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.testTag("LoadingIndicator")
                )
            }
            is WeatherUiState.Error -> {
                ErrorCard(message = uiState.message, onRetry = { onSearch(cityText) })
            }
            is WeatherUiState.Success -> {
                WeatherSuccessCard(uiState.data)
            }
        }
    }
}

@Composable
fun ErrorCard(message: String, onRetry: () -> Unit) {
    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("ErrorCard")
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Ops!",
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onErrorContainer
            )
            Text(
                text = message,
                color = MaterialTheme.colorScheme.onErrorContainer
            )
            Spacer(modifier = Modifier.height(8.dp))
            Button(onClick = onRetry) { Text("Tentar Novamente") }
        }
    }
}

@Composable
fun WeatherSuccessCard(data: WeatherResponse) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("SuccessCard"),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(
            modifier = Modifier.padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Nome da Cidade e País
            Text(
                text = "${data.location.name}, ${data.location.country}",
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onSurface,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Temperatura
            Text(
                text = "${data.current.tempC.toInt()}°C",
                style = MaterialTheme.typography.displayLarge,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.ExtraBold
            )

            // Ícone do Clima
            val iconUrl = "https:${data.current.condition.icon}"

            Image(
                painter = rememberAsyncImagePainter(iconUrl),
                contentDescription = null,
                modifier = Modifier.size(120.dp),
                contentScale = ContentScale.Fit
            )

            // Descrição
            Text(
                text = data.current.condition.text,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.secondary
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Umidade
            Text(
                text = "Umidade: ${data.current.humidity}%",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
            )
        }
    }
}