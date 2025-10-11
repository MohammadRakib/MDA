package com.rakib.mda.domain.model

data class GenreWithMovies(
    val genre: Genre,
    val movies: List<Movie>
)