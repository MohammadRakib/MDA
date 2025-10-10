package com.rakib.mda.data.remote.dto

import com.rakib.mda.domain.model.Genre
import com.rakib.mda.domain.model.Movie

fun GenreDto.toDomain(): Genre {
    return Genre(
        id = id,
        name = name
    )
}

fun MovieDto.toDomain(): Movie {
    return Movie(
        id = id,
        title = title,
        originalTitle = originalTitle,
        overview = overview,
        posterUrl = posterPath?.let { "https://image.tmdb.org/t/p/w500$it" },
        backdropUrl = backdropPath?.let { "https://image.tmdb.org/t/p/w1280$it" },
        rating = voteAverage,
        voteCount = voteCount,
        releaseDate = releaseDate,
        genreIds = genreIds,
        popularity = popularity,
        originalLanguage = originalLanguage,
        isAdult = adult,
        hasVideo = video
    )
}