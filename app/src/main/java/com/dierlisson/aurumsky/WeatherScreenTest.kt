package com.dierlisson.aurumsky

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import com.dierlisson.aurumsky.data.model.Condition
import com.dierlisson.aurumsky.data.model.Current
import com.dierlisson.aurumsky.data.model.Location
import com.dierlisson.aurumsky.data.model.WeatherResponse
import com.dierlisson.aurumsky.ui.view.WeatherContent
import com.dierlisson.aurumsky.ui.viewmodel.WeatherUiState
import org.junit.Rule
import org.junit.Test

class WeatherScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun whenScreenLoads_showsTitleAndSearchField() {
        composeTestRule.setContent {
            WeatherContent(uiState = WeatherUiState.Idle, onSearch = {})
        }

        // Verifica se o título do App está visível
        composeTestRule.onNodeWithText("AurumSky").assertIsDisplayed()

        // Verifica se o campo de busca está visível
        composeTestRule.onNodeWithTag("SearchField").assertIsDisplayed()
    }

    @Test
    fun whenIdle_showsInstructionText() {
        composeTestRule.setContent {
            WeatherContent(uiState = WeatherUiState.Idle, onSearch = {})
        }

        // Verifica o novo texto de instrução (atualizado conforme o novo layout)
        composeTestRule.onNodeWithText("Busque por uma cidade").assertIsDisplayed()
    }

    @Test
    fun whenLoading_showsProgressIndicator() {
        composeTestRule.setContent {
            WeatherContent(uiState = WeatherUiState.Loading, onSearch = {})
        }

        composeTestRule.onNodeWithTag("LoadingIndicator").assertIsDisplayed()
    }

    @Test
    fun whenSuccess_showsWeatherData() {
        // Mock de dados da WeatherAPI
        val fakeData = WeatherResponse(
            location = Location(name = "Vitória", country = "Brazil"),
            current = Current(
                tempC = 30.0,
                humidity = 55,
                condition = Condition(
                    text = "Ensolarado",
                    icon = "//cdn.weatherapi.com/weather/64x64/day/113.png"
                )
            )
        )

        composeTestRule.setContent {
            WeatherContent(uiState = WeatherUiState.Success(fakeData), onSearch = {})
        }

        // Verifica se o Card apareceu
        composeTestRule.onNodeWithTag("SuccessCard").assertIsDisplayed()

        // Verifica os dados formatados
        composeTestRule.onNodeWithText("Vitória, Brazil").assertIsDisplayed()
        composeTestRule.onNodeWithText("30°C").assertIsDisplayed()
        composeTestRule.onNodeWithText("Ensolarado").assertIsDisplayed()
        composeTestRule.onNodeWithText("Umidade: 55%").assertIsDisplayed()
    }

    @Test
    fun whenError_showsErrorMessageAndRetryButton() {
        val errorMessage = "Cidade não encontrada"

        composeTestRule.setContent {
            WeatherContent(uiState = WeatherUiState.Error(errorMessage), onSearch = {})
        }

        // Verifica o Card de erro
        composeTestRule.onNodeWithTag("ErrorCard").assertIsDisplayed()

        // Verifica o título "Ops!" e a mensagem
        composeTestRule.onNodeWithText("Ops!").assertIsDisplayed()
        composeTestRule.onNodeWithText(errorMessage).assertIsDisplayed()

        // Verifica se o botão de tentar novamente existe
        composeTestRule.onNodeWithText("Tentar Novamente").assertIsDisplayed()
    }
}