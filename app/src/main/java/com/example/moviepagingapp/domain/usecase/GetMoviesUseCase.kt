package com.example.moviepagingapp.domain.usecase

import androidx.paging.PagingData
import com.example.moviepagingapp.domain.model.Movie
import com.example.moviepagingapp.domain.repository.MovieRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetMoviesUseCase @Inject constructor(
    private val repository: MovieRepository
) {
    operator fun invoke(query: String): Flow<PagingData<Movie>> {
        return repository.getMoviesStream(query.trim())
    }
}