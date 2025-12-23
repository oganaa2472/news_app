# 📰 NewsApp - Android MVVM Implementation

A professional Android application built with **Kotlin** that fetches real-time headlines using the News API. This project demonstrates modern Android development practices, focusing on **MVVM architecture**, structured concurrency with **Coroutines**, and reactive UI updates.

## ScreenShots

## <img src="./screen.png" width="250"/>

## 🏗 Architecture Components

The project is structured following the **Google Recommended Architecture** to ensure scalability and maintainability:

- **Model**: Data classes (POJOs) that represent the API responses.
- **View**: Activities/Fragments that handle the UI and user interactions.
- **ViewModel**: Handles UI logic and maintains state using observable data holders.
- **Repository**: The "Single Source of Truth" that abstracts data sources from the rest of the app.

---

## 🔄 Data Flow

1.  **UI** requests data from the **ViewModel**.
2.  **ViewModel** calls the **Repository** layer.
3.  **Repository** fetches data from the network via **Retrofit**.
4.  The JSON response is parsed into data models using **Gson**.
5.  **ViewModel** exposes the result to the UI via **LiveData** or **StateFlow**.
6.  **UI** observes the data and updates automatically.

---

## 🛠 Tech Stack & Libraries

- **Language:** Kotlin
- **Architecture:** MVVM
- **Networking:** Retrofit
- **JSON Parsing:** Gson
- **Async:** Kotlin Coroutines
- **UI Components:** RecyclerView, CardView
- **Lifecycle:** ViewModel, LiveData / StateFlow

---

## 📦 Dependencies

Include the following in your `build.gradle` (Module: app) file:

```gradle
dependencies {
    // Networking & Parsing
    implementation("com.squareup.retrofit2:retrofit:2.13.1")
    implementation("com.squareup.retrofit2:converter-gson:2.13.1")

    // Lifecycle (ViewModel & LiveData)
    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.8.4")
    implementation("androidx.lifecycle:lifecycle-livedata-ktx:2.8.4")

    // Coroutines
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.8.1")

    // UI
    implementation("androidx.recyclerview:recyclerview:1.3.2")
}


```

```
interface NewsApiService {
    @GET("top-headlines")
    suspend fun getTopHeadlines(
        @Query("country") country: String,
        @Query("apiKey") apiKey: String
    ): NewsResponse
}
object RetrofitInstance {

    private const val BASE_URL = "https://newsapi.org/v2/"

    val api: NewsApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(NewsApiService::class.java)
    }
}
class NewsViewModel(private val repository: NewsRepository) : ViewModel() {

    private val _news = MutableLiveData<NewsResponse>()
    val news: LiveData<NewsResponse> = _news

    fun getNews(country: String, apiKey: String) {
        viewModelScope.launch {
            val response = repository.getTopHeadlines(country, apiKey)
            _news.postValue(response)
        }
    }
}

com.example.newsapp
│
├── data
│   ├── model          # Data classes for API responses (NewsResponse, Article)
│   ├── remote         # Retrofit API interface & Network client (RetrofitInstance)
│   └── repository     # Repository implementation for data abstraction
│
├── ui
│   ├── newslist       # News list screen (Fragment, Adapter, ViewHolder)
│   └── newsdetail     # Detailed article view screen
│
├── viewmodel          # ViewModels for managing UI state and business logic
│
└── utils              # Constants (API_KEY, BASE_URL) and helper functions


git clone [https://github.com/oganaa2472/news-app.git](https://github.com/oganaa2472/news-app.git)

```

## 👤 Author

- Gana Android Developer Focus: MVVM | Retrofit | Kotlin
# news_app
