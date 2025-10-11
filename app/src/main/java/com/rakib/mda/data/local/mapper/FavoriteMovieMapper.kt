package com.rakib.mda.data.local.mapper

import com.rakib.mda.data.local.entity.FavoriteMovieEntity
import com.rakib.mda.domain.model.Movie

fun FavoriteMovieEntity.toDomain(): Movie {
    return Movie(
        id = id,
        title = title,
        originalTitle = originalTitle,
        overview = overview,
        posterUrl = posterUrl,
        backdropUrl = backdropUrl,
        rating = rating,
        voteCount = voteCount,
        releaseDate = releaseDate,
        genreIds = genreIds.split(",").mapNotNull { it.toIntOrNull() },
        popularity = popularity,
        originalLanguage = originalLanguage,
        isAdult = isAdult,
        hasVideo = hasVideo
    )
}

fun Movie.toEntity(): FavoriteMovieEntity {
    return FavoriteMovieEntity(
        id = id,
        title = title,
        originalTitle = originalTitle,
        overview = overview,
        posterUrl = posterUrl,
        backdropUrl = backdropUrl,
        rating = rating,
        voteCount = voteCount,
        releaseDate = releaseDate,
        genreIds = genreIds.joinToString(","),
        popularity = popularity,
        originalLanguage = originalLanguage,
        isAdult = isAdult,
        hasVideo = hasVideo
    )
}