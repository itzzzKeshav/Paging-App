package com.example.moviepagingapp.domain.usecase

import com.example.moviepagingapp.domain.model.Movie
import com.example.moviepagingapp.domain.repository.MovieRepository
import javax.inject.Inject

class GetMovieDetailUseCase @Inject constructor(
    private val repository: MovieRepository
) {
    suspend operator fun invoke(movieId: Int): Result<Movie> {
        return repository.getMovieById(movieId)
    }
}