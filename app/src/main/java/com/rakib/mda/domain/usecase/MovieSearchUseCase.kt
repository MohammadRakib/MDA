package com.rakib.mda.domain.usecase

import com.rakib.mda.domain.model.Movie
import com.rakib.mda.domain.repository.MovieRepository
import javax.inject.Inject

class MovieSearchUseCase @Inject constructor(
    private val repository: MovieRepository
) {
    suspend operator fun invoke(query: String): Result<List<Movie>> {
        return repository.searchMovies(query)
    }
}