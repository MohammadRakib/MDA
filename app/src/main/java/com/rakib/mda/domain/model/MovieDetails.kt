package com.rakib.mda.domain.model

data class MovieDetails(
    val id: Int,
    val title: String,
    val originalTitle: String,
    val overview: String,
    val tagline: String?,
    val releaseDate: String,
    val runtime: Int?,
    val voteAverage: Double,
    val voteCount: Int,
    val popularity: Double,
    val adult: Boolean,
    val video: Boolean,
    val originalLanguage: String,
    val status: String,
    val budget: Long,
    val revenue: Long,
    val homepage: String?,
    val imdbId: String?,
    val posterUrl: String?,
    val backdropUrl: String?,
    val genres: List<Genre>,
    val productionCompanies: List<ProductionCompany>,
    val productionCountries: List<ProductionCountry>,
    val spokenLanguages: List<SpokenLanguage>,
    val belongsToCollection: BelongsToCollection?
)

data class BelongsToCollection(
    val id: Int,
    val name: String,
    val posterUrl: String?,
    val backdropUrl: String?
)

data class ProductionCompany(
    val id: Int,
    val name: String,
    val logoUrl: String?,
    val originCountry: String
)

data class ProductionCountry(
    val iso31661: String,
    val name: String
)

data class SpokenLanguage(
    val englishName: String,
    val iso6391: String,
    val name: String
)