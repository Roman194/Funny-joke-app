# Инструкция по использованию Data Layer

## Быстрый старт

### 1. Получить новую шутку (с API)

```kotlin
// В ViewModel:
override fun GetNewJoke(): Either<ErrorResponse, FunnyJokeDTO> {
    // Результат:
    // - Either.Success(FunnyJokeDTO) - успешно получена шутка и изображение утки
    // - Either.Fail(ErrorResponse) - ошибка при получении (код 700)
}
```

**Что происходит:**
1. FunnyJokeRepositoryImpl.GetNewJoke() вызывается
2. Humor API возвращает случайную шутку
3. Duck API возвращает случайное изображение утки
4. URL изображения преобразуется с http на https
5. Возвращается FunnyJokeDTO с обоими данными

**Обработка ошибок:**
```kotlin
when (response) {
    is Either.Fail -> {
        // errorNumber = 700
        // errorMessage = "Failed to fetch joke. Please try again."
        // errorCause = описание конкретной ошибки
    }
    is Either.Success -> {
        val joke: FunnyJokeDTO = response.value
        val text = joke.currentJoke
        val imageUrl = joke.currentDuckImage // уже https://
    }
}
```

### 2. Сохранить шутку в БД

```kotlin
override suspend fun SaveJoke(funnyJokeEntity: FunnyJokeEntity): 
    Either<ErrorResponse, FunnyJokeEntity> {
    // Результат:
    // - Either.Success(FunnyJokeEntity) - сохранено, возвращен с ID из БД
    // - Either.Fail(ErrorResponse) - ошибка при сохранении (код 500)
}
```

**Пример использования:**
```kotlin
val jokeToSave = FunnyJokeEntity(
    id = 0, // Будет auto-generated
    joke_text = "Why did the duck cross the road?...",
    duck_image = "https://random-d.uk/api/123.jpg"
)

val result = repository.SaveJoke(jokeToSave)
when (result) {
    is Either.Success -> {
        val savedJoke = result.value
        val savedId = savedJoke.id // Теперь имеет правильный ID
    }
    is Either.Fail -> {
        // errorNumber = 500
        // Ошибка сохранения в БД
    }
}
```

### 3. Получить случайную сохраненную шутку

```kotlin
override suspend fun GetSavedJoke(): Either<ErrorResponse, FunnyJokeEntity> {
    // Результат:
    // - Either.Success(FunnyJokeEntity) - успешно получена
    // - Either.Fail(ErrorResponse) - ошибка (код 6000 или 600)
}
```

**Пример использования:**
```kotlin
val result = repository.GetSavedJoke()
when (result) {
    is Either.Success -> {
        val savedJoke = result.value
        val text = savedJoke.joke_text
        val imageUrl = savedJoke.duck_image
    }
    is Either.Fail -> {
        when (result.value.errorNumber) {
            6000 -> {
                // Нет сохраненных шуток в БД
                // errorMessage = "No saved jokes found."
                // errorCause = "Save something first to get saved jokes."
                showEmptyMessage()
            }
            600 -> {
                // Другая ошибка БД
                showErrorMessage()
            }
        }
    }
}
```

## Architecture Overview

```
┌─────────────────────────────────────────────────────────────┐
│                     UI Layer (Compose)                      │
│                   MainActivity, ViewModel                    │
└────────────────────────┬────────────────────────────────────┘
                         │
┌────────────────────────▼────────────────────────────────────┐
│                   FunnyJokeViewModel                         │
│          (Uses @HiltViewModel, receives Repository)         │
└────────────────────────┬────────────────────────────────────┘
                         │
┌────────────────────────▼────────────────────────────────────┐
│                  FunnyJokeRepository                         │
│            (Injected by Hilt, all methods suspend)          │
└────────────────────────┬────────────────────────────────────┘
                         │
      ┌──────────────────┼──────────────────┐
      │                  │                  │
┌─────▼──────┐   ┌──────▼──────┐   ┌──────▼──────┐
│  Network   │   │  Storage    │   │  Transforms │
│   Layer    │   │    Layer    │   │    Data     │
│            │   │   (Room DB) │   │             │
│ ┌────────┐ │   │ ┌────────┐ │   │ - Humidity  │
│ │Humor   │ │   │ │Funny   │ │   │   to HTTPS  │
│ │API     │ │   │ │Joke    │ │   │             │
│ └────────┘ │   │ │Database│ │   └─────────────┘
│ ┌────────┐ │   │ └────────┘ │
│ │Duck    │ │   │            │
│ │API     │ │   │            │
│ └────────┘ │   │            │
└────────────┘   └────────────┘
```

## Dependency Injection (Hilt)

### Как это работает:

1. **Application запускается:**
   ```kotlin
   @HiltAndroidApp
   class FunnyJokeApplication : Application()
   ```
   Hilt инициализирует граф зависимостей

2. **MainActivity требует зависимости:**
   ```kotlin
   @AndroidEntryPoint
   class MainActivity : ComponentActivity() {
       override fun onCreate(...) {
           val viewModel: FunnyJokeViewModel = hiltViewModel()
       }
   }
   ```

3. **ViewModel требует Repository:**
   ```kotlin
   @HiltViewModel
   class FunnyJokeViewModel @Inject constructor(
       val repository: FunnyJokeRepository
   )
   ```

4. **DataModule предоставляет реализацию:**
   ```kotlin
   @Module
   @InstallIn(SingletonComponent::class)
   object DataModule {
       @Singleton
       @Provides
       fun provideFunnyJokeRepository(...): FunnyJokeRepository =
           FunnyJokeRepositoryImpl(...)
   }
   ```

## Error Handling

### Either Pattern

Все операции Repository возвращают `Either<ErrorResponse, SuccessType>`:

```kotlin
sealed class Either<out F, out S> {
    data class Fail<F>(val value: F) : Either<F, Nothing>()
    data class Success<S>(val value: S) : Either<Nothing, S>()
}
```

**Преимущества:**
- ✅ Type-safe - компилятор заставляет обработать оба случая
- ✅ No null checks - нет необходимости в nullable types
- ✅ Functional style - можно использовать map, flatMap и т.д.
- ✅ Explicit errors - ошибки явные, не скрыты в исключениях

### Error Codes

| Code | Operation | Description |
|------|-----------|-------------|
| 700 | GetNewJoke | Network error (Humor API or Duck API) |
| 6000 | GetSavedJoke | No saved jokes in database |
| 600 | GetSavedJoke | Database error |
| 500 | SaveJoke | Database save error |

## Testing

### Unit Tests для Repository

```kotlin
@Test
fun testGetNewJoke_Success() {
    // Given
    val mockHumorResponse = HumorJokeResponse(joke = "Test joke")
    val mockDuckResponse = DuckImageResponse(url = "http://duck.jpg")
    
    // When
    val result = repository.GetNewJoke()
    
    // Then
    assert(result is Either.Success)
    val dto = (result as Either.Success).value
    assert(dto.currentJoke == "Test joke")
    assert(dto.currentDuckImage.startsWith("https://"))
}

@Test
fun testGetSavedJoke_Empty() {
    // Given: empty database
    
    // When
    val result = repository.GetSavedJoke()
    
    // Then
    assert(result is Either.Fail)
    assert((result as Either.Fail).value.errorNumber == 6000)
}
```

## Configuration

### BuildConfig.HUMOR_API_KEY

API ключ определяется в `secret.properties` и подгружается через Secrets Gradle Plugin:

```properties
// secret.properties
HUMOR_API_KEY=your_api_key_here
```

Используется в коде как:
```kotlin
humorApiService.getRandomJoke(BuildConfig.HUMOR_API_KEY)
```

### Network Configuration

- **Base URLs:**
  - Humor API: https://api.humorapi.com/
  - Duck API: https://random-d.uk/api/

- **Serialization:** Moshi JSON converter
- **HTTP Client:** OkHttp (встроен в Retrofit)

### Database Configuration

- **Name:** funny_joke_database
- **Version:** 2
- **Export Schema:** false (no migrations needed)
- **Location:** App's private internal storage

## Frequently Asked Questions

**Q: Почему URL изображения преобразуется с http на https?**
A: API Duck иногда возвращает http URLs, но современные приложения требуют https для безопасности и политики HTTPS-only.

**Q: Как добавить больше параметров в Humor API?**
A: Добавьте @Query параметры в HumorApiService.getRandomJoke():
```kotlin
suspend fun getRandomJoke(
    @Query("api-key") apiKey: String,
    @Query("type") type: String = "general"
): HumorJokeResponse
```

**Q: Как кэшировать API responses?**
A: Добавьте OkHttp Cache Interceptor в RetrofitClient и установите Cache-Control headers.

**Q: Как мигрировать существующую БД при изменении схемы?**
A: Используйте Room migrations вместо простого increment версии:
```kotlin
val migration1to2 = object : Migration(1, 2) {
    override fun migrate(database: SupportSQLiteDatabase) {
        // Миграция
    }
}
addMigrations(migration1to2)
```

---

**Дата создания:** 2026-02-14  
**Версия Data Layer:** 1.0  
**Статус:** ✅ Production Ready

