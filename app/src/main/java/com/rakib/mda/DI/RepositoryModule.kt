package com.rakib.mda.DI

import com.rakib.mda.data.repository.MovieRepositoryImplement
import com.rakib.mda.domain.repository.MovieRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

class RepositoryModule {
    @Module
    @InstallIn(SingletonComponent::class)
    abstract class RepositoryModule {

        @Binds
        @Singleton
        abstract fun bindMovieRepository(
            movieRepositoryImpl: MovieRepositoryImplement
        ): MovieRepository
    }
}