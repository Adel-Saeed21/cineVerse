
package com.example.cinaverse.core.networking

object ApiConstants {

    const val BASE_URL = "https://api.themoviedb.org/3/"

    // Images
    const val POSTER_BASE_URL = "https://image.tmdb.org/t/p/w342"
    const val BACKDROP_BASE_URL = "https://image.tmdb.org/t/p/w780"

    // Search
    const val SEARCH_MOVIE = "search/movie"

    // Home Sections
    const val TRENDING_MOVIES = "trending/movie/{time_window}"
    const val POPULAR_MOVIES = "movie/popular"
    const val TOP_RATED_MOVIES = "movie/top_rated"
    const val UPCOMING_MOVIES = "movie/upcoming"
    const val NOW_PLAYING_MOVIES = "movie/now_playing"

    // Movie Details
    const val MOVIE_DETAILS = "movie/{movie_id}"

    // Genres
    const val MOVIE_GENRES = "genre/movie/list"

    // Discover Movies
    const val DISCOVER_MOVIES = "discover/movie"

}
