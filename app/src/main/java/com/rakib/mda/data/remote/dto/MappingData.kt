package com.rakib.mda.data.remote.dto

import com.rakib.mda.domain.model.BelongsToCollection
import com.rakib.mda.domain.model.Genre
import com.rakib.mda.domain.model.Movie
import com.rakib.mda.domain.model.MovieDetails
import com.rakib.mda.domain.model.ProductionCompany
import com.rakib.mda.domain.model.ProductionCountry
import com.rakib.mda.domain.model.SpokenLanguage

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

fun MovieDetailsDto.toDomain(): MovieDetails {
    return MovieDetails(
        id = id,
        title = title,
        originalTitle = originalTitle,
        overview = overview,
        tagline = tagline,
        releaseDate = releaseDate,
        runtime = runtime,
        voteAverage = voteAverage,
        voteCount = voteCount,
        popularity = popularity,
        adult = adult,
        video = video,
        originalLanguage = originalLanguage,
        status = status,
        budget = budget,
        revenue = revenue,
        homepage = homepage,
        imdbId = imdbId,
        posterUrl = posterPath?.let { "https://image.tmdb.org/t/p/w500$it" },
        backdropUrl = backdropPath?.let { "https://image.tmdb.org/t/p/w1280$it" },
        genres = genres.map { it.toDomain() },
        productionCompanies = productionCompanies.map { it.toDomain() },
        productionCountries = productionCountries.map { it.toDomain() },
        spokenLanguages = spokenLanguages.map { it.toDomain() },
        belongsToCollection = belongsToCollection?.toDomain()
    )
}

fun BelongsToCollectionDto.toDomain(): BelongsToCollection {
    return BelongsToCollection(
        id = id,
        name = name,
        posterUrl = posterPath?.let { "https://image.tmdb.org/t/p/w500$it" },
        backdropUrl = backdropPath?.let { "https://image.tmdb.org/t/p/w1280$it" }
    )
}

fun ProductionCompanyDto.toDomain(): ProductionCompany {
    return ProductionCompany(
        id = id,
        name = name,
        logoUrl = logoPath?.let { "https://image.tmdb.org/t/p/w500$it" },
        originCountry = originCountry
    )
}

fun ProductionCountryDto.toDomain(): ProductionCountry {
    return ProductionCountry(
        iso31661 = iso31661,
        name = name
    )
}

fun SpokenLanguageDto.toDomain(): SpokenLanguage {
    return SpokenLanguage(
        englishName = englishName,
        iso6391 = iso6391,
        name = name
    )
}