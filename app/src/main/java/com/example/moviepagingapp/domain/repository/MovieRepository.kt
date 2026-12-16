package com.example.moviepagingapp.domain.repository

import androidx.paging.PagingData
import com.example.moviepagingapp.domain.model.Movie
import kotlinx.coroutines.flow.Flow

interface MovieRepository {
    fun getMoviesStream(query: String): Flow<PagingData<Movie>>
    suspend fun getMovieById(movieId: Int): Result<Movie>
}