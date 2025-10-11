package com.rakib.mda.domain.repository

import com.rakib.mda.domain.model.Movie
import kotlinx.coroutines.flow.Flow

interface FavoriteRepository {
    fun getAllFavoriteMovies(): Flow<List<Movie>>
    suspend fun isMovieFavorite(movieId: Int): Boolean
    suspend fun addToFavorites(movie: Movie)
    suspend fun removeFromFavorites(movieId: Int)
}