package com.rakib.mda.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favorite_movies")
data class FavoriteMovieEntity(
    @PrimaryKey
    val id: Int,
    val title: String,
    val originalTitle: String,
    val overview: String,
    val posterUrl: String?,
    val backdropUrl: String?,
    val rating: Double,
    val voteCount: Int,
    val releaseDate: String,
    val genreIds: String,
    val popularity: Double,
    val originalLanguage: String,
    val isAdult: Boolean,
    val hasVideo: Boolean,
    val addedAt: Long = System.currentTimeMillis()
)