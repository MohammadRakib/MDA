package com.rakib.mda.domain.usecase

import com.rakib.mda.domain.repository.FavoriteRepository
import javax.inject.Inject

class IsMovieFavoriteUseCase @Inject constructor(
    private val favoriteRepository: FavoriteRepository
) {
    suspend operator fun invoke(movieId: Int): Boolean {
        return favoriteRepository.isMovieFavorite(movieId)
    }
}