package com.dierlisson.aurumsky

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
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
    fun whenIdle_showsInstructionText() {
        // Arrange
        composeTestRule.setContent {
            WeatherContent(uiState = WeatherUiState.Idle, onSearch = {})
        }

        // Assert: Verifica se o texto inicial aparece
        composeTestRule.onNodeWithTag("IdleText").assertIsDisplayed()
    }

    @Test
    fun whenLoading_showsProgressIndicator() {
        // Arrange
        composeTestRule.setContent {
            WeatherContent(uiState = WeatherUiState.Loading, onSearch = {})
        }

        // Assert: Verifica se o loading aparece
        composeTestRule.onNodeWithTag("LoadingIndicator").assertIsDisplayed()
    }

    @Test
    fun whenSuccess_showsWeatherData() {
        // Arrange: Criando dados fake com a estrutura da WeatherAPI
        val fakeData = WeatherResponse(
            location = Location(
                name = "Vitória",
                country = "Brazil"
            ),
            current = Current(
                tempC = 30.0,
                humidity = 70,
                condition = Condition(
                    text = "Ensolarado",
                    icon = "//cdn.weatherapi.com/weather/64x64/day/113.png"
                )
            )
        )

        composeTestRule.setContent {
            WeatherContent(uiState = WeatherUiState.Success(fakeData), onSearch = {})
        }

        // Assert: Verifica se o Card de sucesso aparece
        composeTestRule.onNodeWithTag("SuccessCard").assertIsDisplayed()

        // Assert: Verifica se o nome da cidade e país estão na tela
        composeTestRule.onNodeWithText("Vitória, Brazil").assertIsDisplayed()

        // Assert: Verifica se a temperatura formatada aparece
        composeTestRule.onNodeWithText("30°C").assertIsDisplayed()
    }

    @Test
    fun whenError_showsErrorMessage() {
        // Arrange
        val errorMessage = "Cidade não encontrada"
        composeTestRule.setContent {
            WeatherContent(uiState = WeatherUiState.Error(errorMessage), onSearch = {})
        }

        // Assert: Verifica se o Card de erro e a mensagem aparecem
        composeTestRule.onNodeWithTag("ErrorCard").assertIsDisplayed()
        composeTestRule.onNodeWithText(errorMessage).assertIsDisplayed()
    }
}