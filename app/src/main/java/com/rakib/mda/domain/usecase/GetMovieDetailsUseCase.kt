package com.rakib.mda.domain.usecase

import com.rakib.mda.domain.model.Movie
import com.rakib.mda.domain.model.MovieDetails
import com.rakib.mda.domain.repository.MovieRepository
import javax.inject.Inject

class GetMovieDetailsUseCase @Inject constructor(
    private val repository: MovieRepository
){
    suspend operator fun invoke(movieId: Int): Result<MovieDetails> {
        return repository.getMovieDetails(movieId)
    }
}