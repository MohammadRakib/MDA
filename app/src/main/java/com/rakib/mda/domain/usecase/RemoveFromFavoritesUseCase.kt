package com.rakib.mda.domain.usecase

import com.rakib.mda.domain.repository.FavoriteRepository
import javax.inject.Inject

class RemoveFromFavoritesUseCase @Inject constructor(
    private val favoriteRepository: FavoriteRepository
) {
    suspend operator fun invoke(movieId: Int) {
        favoriteRepository.removeFromFavorites(movieId)
    }
}