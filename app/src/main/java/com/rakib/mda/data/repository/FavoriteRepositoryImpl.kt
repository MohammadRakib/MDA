package com.rakib.mda.data.repository

import com.rakib.mda.data.local.dao.FavoriteMovieDao
import com.rakib.mda.data.local.entity.FavoriteMovieEntity
import com.rakib.mda.data.local.mapper.toDomain
import com.rakib.mda.data.local.mapper.toEntity
import com.rakib.mda.domain.model.Movie
import com.rakib.mda.domain.repository.FavoriteRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FavoriteRepositoryImpl @Inject constructor(
    private val favoriteMovieDao: FavoriteMovieDao
) : FavoriteRepository {

    override fun getAllFavoriteMovies(): Flow<List<Movie>> {
        return favoriteMovieDao.getAllFavoriteMovies().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override suspend fun isMovieFavorite(movieId: Int): Boolean {
        return favoriteMovieDao.isMovieFavorite(movieId)
    }

    override suspend fun addToFavorites(movie: Movie) {
        favoriteMovieDao.insertFavoriteMovie(movie.toEntity())
    }

    override suspend fun removeFromFavorites(movieId: Int) {
        favoriteMovieDao.deleteFavoriteMovieById(movieId)
    }
}