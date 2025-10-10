package com.rakib.mda.data.remote.API

import com.rakib.mda.data.remote.dto.GenreResponseDto
import com.rakib.mda.data.remote.dto.MovieDetailsDto
import com.rakib.mda.data.remote.dto.MovieDto
import com.rakib.mda.data.remote.dto.TrendingMoviesResponseDto
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface TMDbApi {
    @GET("genre/movie/list")
    suspend fun getMovieGenres(
        @Query("language") language: String = "en"
    ): Response<GenreResponseDto>

    @GET("trending/movie/day")
    suspend fun getTrendingMovies(
        @Query("language") language: String = "en-US",
    ): Response<TrendingMoviesResponseDto>

    @GET("search/movie")
    suspend fun searchMovies(
        @Query("query") query: String,
        @Query("language") language: String = "en-US",
        @Query("page") page: Int = 1
    ): Response<TrendingMoviesResponseDto>

    @GET("movie/{movie_id}")
    suspend fun getMovieDetails(
        @Path("movie_id") movieId: Int,
        @Query("language") language: String = "en-US"
    ): Response<MovieDetailsDto>

}