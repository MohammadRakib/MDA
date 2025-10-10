package com.rakib.mda.domain.usecase

import com.rakib.mda.domain.model.Movie
import com.rakib.mda.domain.repository.MovieRepository
import javax.inject.Inject

class GetTrendingMoviesUseCase @Inject constructor(
    private val repository: MovieRepository
) {
    suspend operator fun invoke(): Result<List<Movie>> {
        return repository.getTrendingMovies()
    }
}