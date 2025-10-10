package com.rakib.mda.domain.model

data class Movie(
    val id: Int,
    val title: String,
    val originalTitle: String,
    val overview: String,
    val posterUrl: String?,
    val backdropUrl: String?,
    val rating: Double,
    val voteCount: Int,
    val releaseDate: String,
    val genreIds: List<Int>,
    val popularity: Double,
    val originalLanguage: String,
    val isAdult: Boolean,
    val hasVideo: Boolean
)