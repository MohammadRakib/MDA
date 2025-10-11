package com.rakib.mda.DI

import com.rakib.mda.data.repository.FavoriteRepositoryImpl
import com.rakib.mda.data.repository.MovieRepositoryImplement
import com.rakib.mda.domain.repository.FavoriteRepository
import com.rakib.mda.domain.repository.MovieRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindMovieRepository(
        movieRepositoryImpl: MovieRepositoryImplement
    ): MovieRepository

    @Binds
    @Singleton
    abstract fun bindFavoriteRepository(
        favoriteRepositoryImpl: FavoriteRepositoryImpl
    ): FavoriteRepository
}