package com.example.moviepagingapp.utils

object Constants {
    const val BASE_URL = "https://api.themoviedb.org/3/"
    const val IMAGE_BASE_URL = "https://image.tmdb.org/t/p/w500"
    const val BACKDROP_BASE_URL = "https://image.tmdb.org/t/p/w780"

    const val STARTING_PAGE_INDEX = 1
    const val NETWORK_PAGE_SIZE = 20
    const val PREFETCH_DISTANCE = 4

    const val DATABASE_NAME = "movie_paging_db"
    const val SEARCH_DEBOUNCE_MILLIS = 400L
}