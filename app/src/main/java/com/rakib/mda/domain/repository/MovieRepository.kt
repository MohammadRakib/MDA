package com.rakib.mda.domain.repository

import com.rakib.mda.domain.model.Genre
import com.rakib.mda.domain.model.Movie
import com.rakib.mda.domain.model.MovieDetails

interface MovieRepository {
    suspend fun getMovieGenres(): Result<List<Genre>>
    suspend fun getTrendingMovies(): Result<List<Movie>>
    suspend fun searchMovies(query: String, page: Int = 1): Result<List<Movie>>
    suspend fun getMovieDetails(movieId: Int): Result<MovieDetails>
}