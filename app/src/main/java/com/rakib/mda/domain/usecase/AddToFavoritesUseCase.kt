package com.rakib.mda.domain.usecase

import com.rakib.mda.domain.model.Movie
import com.rakib.mda.domain.repository.FavoriteRepository
import javax.inject.Inject

class AddToFavoritesUseCase @Inject constructor(
    private val favoriteRepository: FavoriteRepository
) {
    suspend operator fun invoke(movie: Movie) {
        favoriteRepository.addToFavorites(movie)
    }
}