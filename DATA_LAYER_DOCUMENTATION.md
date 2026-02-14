# Data Layer Architecture - Funny Joke App

## Структура Data-слоя

### 📡 Network Layer (`data/network/`)
- **HumorApiService.kt** - Retrofit interface для получения шуток с Humor API
  - Метод: `getRandomJoke(apiKey: String)` - требует параметр `api-key` в query
  
- **DuckApiService.kt** - Retrofit interface для получения случайных изображений утки
  - Метод: `getRandomDuckImage()` - возвращает DuckImageResponse с URL

- **RetrofitClient.kt** - Singleton для создания и конфигурирования Retrofit клиентов
  - Использует Moshi для десериализации JSON
  - Два отдельных Retrofit instance для Humor API и Duck API

- **NetworkUrlUtil.kt** - Утилита для преобразования URL утки
  - Функция `convertDuckImageUrlToHttps()` - преобразует http:// в https://

### 💾 Storage Layer (`data/storage/`)
- **FunnyJokeDatabase.kt** - Room Database класс
  - Entity: FunnyJokeEntity (таблица "funny_jokes")
  - Version: 2 (обновлена для синхронизации со схемой)

- **FunnyJokeDao.kt** - Data Access Object для работы с БД
  - `insertJoke(joke: FunnyJokeEntity)` - сохранение шутки
  - `getRandomJoke()` - получение случайной шутки
  - `getJokesCount()` - подсчет количества шуток в БД

- **FunnyJokeRoomEntity.kt** - Устаревший файл (не используется, для удаления)

### 📦 Data Models (`models/data/`)
- **FunnyJokeEntity.kt** - Domain Entity класс с Room аннотациями
  - `id` - Primary Key (auto-generated)
  - `joke_text` - текст шутки
  - `duck_image` - URL изображения утки
  - Функция-расширение `ToUI()` для конвертации в FunnyJokeUI

- **FunnyJokeDTO.kt** - Data Transfer Object для сетевых ответов
  - `currentJoke` - текст шутки
  - `currentDuckImage` - URL изображения утки

- **HumorJokeResponse.kt** - Response класс для Humor API
  - Использует Moshi @field:Json аннотации для десериализации

- **DuckImageResponse.kt** - Response класс для Duck API
  - `url` - URL изображения утки

- **ErrorResponse.kt** - Error Response с кодом и описанием ошибки
  - `errorNumber` - код ошибки (6000 для "нет сохраненных шуток")
  - `errorMessage` - сообщение об ошибке
  - `errorCause` - причина ошибки

### 🏗️ Repository Pattern
- **FunnyJokeRepository.kt** - Interface репозитория
- **FunnyJokeRepositoryImpl.kt** - Имплементация с использованием Hilt @Inject
  - `GetNewJoke()` - получить шутку из интернета + изображение утки
  - `GetSavedJoke()` - получить случайную сохраненную шутку
  - `SaveJoke()` - сохранить шутку в БД

### 🔗 Dependency Injection (`di/`)
- **DataModule.kt** - Hilt модуль для инъекции зависимостей
  - Provides: HumorApiService, DuckApiService, FunnyJokeDatabase, FunnyJokeDao, FunnyJokeRepository

## Key Features

✅ **Преобразование URL:** Все URL изображений утки автоматически преобразуются с http на https
✅ **Error Handling:** Все операции возвращают Either<ErrorResponse, T> для типобезопасной обработки ошибок
✅ **Dependency Injection:** Полная интеграция с Hilt для управления зависимостями
✅ **Clean Architecture:** Четкое разделение на сетевой слой, слой хранилища и слой бизнес-логики
✅ **Type Safety:** Использование sealed class Either для типобезопасной работы с результатами

## API Endpoints

- **Humor API:** https://api.humorapi.com/jokes/random?api-key={API_KEY}
- **Duck API:** https://random-d.uk/api/random

## Database Schema

```
Table: funny_jokes
├── id (PRIMARY KEY, auto-generated)
├── joke_text (TEXT)
└── duck_image (TEXT)
```

## Error Codes

| Code | Description |
|------|-------------|
| 700 | Network error (failure to fetch joke) |
| 6000 | No saved jokes found |
| 600 | Database error |
| 500 | Save operation error |

