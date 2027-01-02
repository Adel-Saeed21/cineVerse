# CinaVerse

An Android app for discovering movies, built with Kotlin and Jetpack Compose. It uses the [TMDB API](https://developer.themoviedb.org/docs/getting-started) for movie data and keeps working with saved data when the connection drops.

I built it to turn what I learned about Jetpack Compose into practical experience.

## Screenshots

| Home | Movie details | Explore |
| :---: | :---: | :---: |
| <img src="docs/screenshots/home.jpg" width="240" alt="Home screen with a featured movie and trending list"> | <img src="docs/screenshots/details.jpg" width="240" alt="Movie details screen with rating, runtime and overview"> | <img src="docs/screenshots/explore.jpg" width="240" alt="Explore screen with trending movies and genres"> |

| Search | Watchlist | Favorites |
| :---: | :---: | :---: |
| <img src="docs/screenshots/search.jpg" width="240" alt="Search results for Avengers"> | <img src="docs/screenshots/watchlist.jpg" width="240" alt="Watchlist with two saved movies"> | <img src="docs/screenshots/favorites.jpg" width="240" alt="Favorites with two movies"> |

## Features

- **Home:** a featured movie, plus trending, popular, top rated, upcoming and now playing lists
- **Explore:** trending movies for today or this week, top rated and popular movies
- **Movie details:** overview, rating, runtime, cast, trailers, similar movies and recommendations
- **Search:** matches while you type, results that load page by page, and recent searches
- **Watchlist and favorites:** saved on the device
- **Loading, empty and error states** across the app

## Tech stack

| Area | Library |
| --- | --- |
| UI | Jetpack Compose, Material 3 |
| Navigation | Navigation Compose |
| Async work and state | Kotlin Coroutines, Flow |
| Dependency injection | Hilt |
| Networking | Retrofit, OkHttp, Gson |
| Local storage | Room, SharedPreferences |
| Images | Coil |

## Architecture

The project follows Clean Architecture with MVVM and is organized by feature. A feature that has its own data is split into these layers:

- **presentation:** Compose screens and a ViewModel that exposes UI state
- **domain:** models, repository interfaces and use cases
- **data:** repository implementations, API services, DTOs and database access
- **di:** Hilt modules

```
com.example.cinaverse
├── core
│   ├── data          App preferences
│   ├── database      Room database and response cache
│   ├── di            Network and database modules
│   ├── navigation    Routes and navigation host
│   ├── networking    API setup and safe calls
│   └── ui            Shared components and section states
├── features
│   ├── splash
│   ├── welcome
│   ├── main          Bottom navigation
│   ├── home
│   ├── explore
│   ├── search
│   ├── movieDetails
│   ├── watchlist
│   └── favorites
└── ui/theme
```

### Caching

API responses are saved in Room. Each repository picks a strategy for its requests, using the Strategy pattern:

| Strategy | Behavior | Used for |
| --- | --- | --- |
| `NetworkFirst` | Always downloads, and uses the saved response only when there is no connection | Trending movies |
| `CacheFirst` | Uses the saved response until it reaches a maximum age, then downloads again | Other movie lists and search (1 hour), movie details (1 day) |

With both strategies, a saved response is still used when a download fails because there is no connection. Responses older than 30 days are deleted.

### Search

Search waits for a 300 ms pause in typing before it sends a request, so it does not call the API for every letter.

## Getting started

### Requirements

- A recent version of Android Studio that supports Android Gradle Plugin 9.5
- A device or emulator running Android 7.0 (API 24) or later
- A free TMDB account

### Setup

1. Clone the repository:

   ```bash
   git clone https://github.com/Adel-Saeed21/cineVerse.git
   ```

2. Copy your **API Read Access Token** from your [TMDB API settings](https://www.themoviedb.org/settings/api).

3. Add it to `local.properties` in the project root. Git ignores this file, so your token stays private.

   ```properties
   TMDB_ACCESS_TOKEN=your_token_here
   ```

4. Open the project in Android Studio and run the `app` configuration.

## Tests

```bash
./gradlew testDebugUnitTest
```

The unit tests cover the cache strategies, the search repository and the highlighting of search matches.

## Planned

- Movie lists for each genre
- Full lists for the "See all" buttons

## Credits

Movie data and images come from [TMDB](https://www.themoviedb.org/).

This product uses the TMDB API but is not endorsed or certified by TMDB.
