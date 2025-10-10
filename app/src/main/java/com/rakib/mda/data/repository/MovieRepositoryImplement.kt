package com.rakib.mda.data.repository

import com.rakib.mda.data.remote.API.TMDbApi
import com.rakib.mda.data.remote.dto.toDomain
import com.rakib.mda.domain.model.Genre
import com.rakib.mda.domain.model.Movie
import com.rakib.mda.domain.model.MovieDetails
import com.rakib.mda.domain.repository.MovieRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MovieRepositoryImplement @Inject constructor(
    private val api: TMDbApi
) : MovieRepository {

    override suspend fun getMovieGenres(): Result<List<Genre>> {
        return try {
            val response = api.getMovieGenres()
            if (response.isSuccessful) {
                val genres = response.body()?.genres?.map { it.toDomain() } ?: emptyList()
                Result.success(genres)
            } else {
                Result.failure(Exception("Failed to fetch genres: ${response.code()} - ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getTrendingMovies(): Result<List<Movie>> {
        return try {
            val response = api.getTrendingMovies()
            if (response.isSuccessful) {
                val movies = response.body()?.results?.map { it.toDomain() } ?: emptyList()
                Result.success(movies)
            } else {
                Result.failure(Exception("Failed to fetch trending movies: ${response.code()} - ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun searchMovies(query: String, page: Int): Result<List<Movie>> {
        return try {
            val response = api.searchMovies(query = query, page = page)
            if (response.isSuccessful) {
                val movies = response.body()?.results?.map { it.toDomain() } ?: emptyList()
                Result.success(movies)
            } else {
                Result.failure(Exception("Failed to search movies: ${response.code()} - ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getMovieDetails(movieId: Int): Result<MovieDetails> {
        return try {
            val response = api.getMovieDetails(movieId)
            if (response.isSuccessful) {
                val movie = response.body()?.toDomain()
                    ?: return Result.failure(Exception("Movie not found"))
                Result.success(movie)
            } else {
                Result.failure(Exception("Failed to fetch movie details: ${response.code()} - ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}