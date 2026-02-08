# ☀️ AurumSky - Weather App

> *Desafio de desenvolvimento Android Nativo: Interface moderna com Jetpack Compose e Arquitetura MVVM Testável.*

## 📱 Sobre o Projeto

O **AurumSky** é um aplicativo de previsão do tempo desenvolvido para demonstrar o domínio sobre o **Jetpack Compose** e boas práticas de arquitetura de software.

O app permite consultar o clima em tempo real de qualquer cidade do mundo, exibindo temperatura, condição climática e umidade com um design elegante e responsivo. O projeto foca na separação de responsabilidades, testabilidade e tratamento robusto de erros.

### 🔄 Adaptação Técnica (Migração de API)
Durante o desenvolvimento, houve uma decisão estratégica de migrar a fonte de dados da *OpenWeatherMap* para a **WeatherAPI.com**. Essa mudança foi realizada para garantir:
* Melhor estruturação dos dados JSON.
* Ícones de clima mais variados e visíveis.


Essa refatoração demonstrou a eficácia do padrão **Repository**, pois a mudança na camada de dados não impactou a lógica de UI, exigindo apenas ajustes nos modelos e no serviço de rede.

---

## 📸 Screenshots

| Busca & Sucesso | Tratamento de Erro |
|:---:|:---:|
| <img src="https://github.com/user-attachments/assets/2b575e01-2219-496c-b074-cbe4d442a7fb" width="260" /> <img src="https://github.com/user-attachments/assets/b4061689-79c7-4e5f-bff5-14a356106255" width="260" /> | <img src="https://github.com/user-attachments/assets/94ab8d7b-8f5c-4c4b-856f-4548a1c897a6" width="260" /> <img src="https://github.com/user-attachments/assets/b809f52d-c962-4dba-a2ee-b97691f8181d" width="260" /> |


---

## 🛠 Tecnologias e Bibliotecas

O projeto foi construído utilizando as ferramentas mais atuais do ecossistema Android:

* **Linguagem:** [Kotlin](https://kotlinlang.org/)
* **Interface (UI):** [Jetpack Compose](https://developer.android.com/jetbrains/compose) (Material Design 3)
* **Arquitetura:** MVVM (Model-View-ViewModel) + Repository Pattern
* **Consumo de API:** [Retrofit 2](https://square.github.io/retrofit/) + GSON
* **Assincronismo:** Coroutines + LiveData
* **Carregamento de Imagens:** [Coil](https://coil-kt.github.io/coil/compose/)
* **Injeção de Dependência:** ViewModel Factory (Manual DI)
* **Testes:** JUnit 4, Mockito & Compose Testing UI

---

## ✨ Funcionalidades

* ✅ **Busca Dinâmica:** Pesquisa de cidades em tempo real.
* ✅ **Feedback Visual:** Gerenciamento de estados de UI via Sealed Class (`Loading`, `Success`, `Error`, `Idle`).
* ✅ **Design Moderno:** Layout responsivo com componentes centralizados, bordas arredondadas e uso de `Surface` para destaque de informações.
* ✅ **Tratamento de Erros:** Exibição amigável de mensagens de falha (ex: "Cidade não encontrada") com botão de "Tentar Novamente".
* ✅ **Segurança:** A API Key não é exposta no versionamento, sendo injetada via `local.properties` e `BuildConfig`.

---

## 🚀 Como Executar o Projeto

Para rodar este projeto localmente, você precisará do Android Studio e de uma chave de API da WeatherAPI.

### Pré-requisitos
1.  Android Studio (Versão Iguana ou superior recomendada).
2.  Conta na [WeatherAPI.com](https://www.weatherapi.com/) para gerar sua Key (gratuita).

### Passo a Passo

1.  **Clone o repositório:**
    ```bash
    git clone [https://github.com/dierlisson/aurum-sky-weather.git](https://github.com/dierlisson/aurum-sky-weather.git)
    ```
2.  **Abra o projeto** no Android Studio e aguarde o Gradle sincronizar.
3.  **Configure a API Key:**
    * Crie um arquivo chamado `local.properties` na raiz do projeto (se não existir).
    * Adicione a seguinte linha (substitua pela sua chave):
    ```properties
    sdk.dir=/Seu/Caminho/Para/Android/Sdk
    WEATHER_API_KEY=sua_chave_da_api_aqui
    ```
4.  **Reconstrua o Projeto:**
    * Vá em `Build` > `Clean Project`.
    * Vá em `Build` > `Rebuild Project` (Isso gera o BuildConfig).
5.  **Execute** em um emulador ou dispositivo físico.

---

## 📂 Estrutura de Pastas

A organização segue o Clean Code, separando Dados, Lógica de Negócio e Interface:

```text
com.dierlisson.aurumsky
├── data
│   ├── api          # Configuração Retrofit e Interface da API
│   ├── model        # Data Classes (Location, Current, Condition)
│   └── repository   # Fonte única da verdade (Repository Pattern)
├── ui
│   ├── theme        # Definições de Cores e Temas (Aurum/Sky)
│   ├── view         # Telas Composable (WeatherScreen - Stateful/Stateless)
│   └── viewmodel    # Gerenciamento de Estado (WeatherViewModel + Factory)
└── AndroidManifest.xml
```
## ✅ Status dos Testes

O projeto mantém uma cobertura de testes robusta para garantir a estabilidade das funcionalidades e a qualidade do código:

* **Testes Unitários (`WeatherViewModelTest`):**
    * Utiliza **JUnit 4** e **Mockito** para isolar a camada de dados.
    * Valida a lógica de negócios na `ViewModel`, garantindo que o `uiState` transita corretamente entre `Loading`, `Success` e `Error`.
    * Inclui regras de teste para **Coroutines** (`MainDispatcherRule`) e **LiveData** (`InstantTaskExecutorRule`).

* **Testes de Interface (`WeatherScreenTest`):**
    * Testes instrumentados utilizando **Compose Testing API** (`createComposeRule`).
    * Validação visual dos componentes em cada estado da tela:
        * **Idle:** Verifica instrução inicial.
        * **Loading:** Verifica presença do `CircularProgressIndicator`.
        * **Success:** Verifica se o `SuccessCard` exibe os dados "fake" corretamente formatados.
        * **Error:** Verifica se o feedback visual e o botão de "Tentar Novamente" são exibidos.

---

## 👤 Autor

Desenvolvido por **Dierlisson Justiniano**.

Projeto criado como parte de um desafio técnico de desenvolvimento Android Nativo, focado em **Arquitetura Limpa**, **Jetpack Compose** e **Testes Automatizados**.

Entre em contato!
* [LinkedIn](https://www.linkedin.com/in/dierlissonjustiniano/)
* [GitHub](https://github.com/dierlisson)

---

## 📄 Licença

Este projeto foi desenvolvido para fins educacionais.
