package com.rakib.mda.domain.usecase

import com.rakib.mda.domain.model.Movie
import com.rakib.mda.domain.repository.FavoriteRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetFavoriteMoviesUseCase @Inject constructor(
    private val favoriteRepository: FavoriteRepository
) {
    operator fun invoke(): Flow<List<Movie>> {
        return favoriteRepository.getAllFavoriteMovies()
    }
}