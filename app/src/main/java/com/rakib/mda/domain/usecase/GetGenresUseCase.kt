package com.rakib.mda.domain.usecase

import com.rakib.mda.domain.model.Genre
import com.rakib.mda.domain.repository.MovieRepository
import javax.inject.Inject

class GetGenresUseCase @Inject constructor(
    private val repository: MovieRepository
) {
    suspend operator fun invoke(): Result<List<Genre>> {
        return repository.getMovieGenres()
    }
}