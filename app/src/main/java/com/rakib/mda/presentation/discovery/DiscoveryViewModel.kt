package com.rakib.mda.presentation.discovery

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rakib.mda.domain.model.Genre
import com.rakib.mda.domain.model.GenreWithMovies
import com.rakib.mda.domain.model.Movie
import com.rakib.mda.domain.usecase.GetGenresUseCase
import com.rakib.mda.domain.usecase.GetTrendingMoviesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DiscoveryViewModel @Inject constructor(
    private val getTrendingMoviesUseCase: GetTrendingMoviesUseCase,
    private val getGenresUseCase: GetGenresUseCase
) : ViewModel() {

    private val _trendingMovies = MutableStateFlow<List<Movie>>(emptyList())
    val trendingMovies: StateFlow<List<Movie>> = _trendingMovies.asStateFlow()

    private val _genres = MutableStateFlow<List<Genre>>(emptyList())
    val genres: StateFlow<List<Genre>> = _genres.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    private val _genreSections = MutableStateFlow<List<GenreWithMovies>>(emptyList())
    val genreSections: StateFlow<List<GenreWithMovies>> = _genreSections.asStateFlow()

    init {
        loadGenre()
        loadTrendingMovies()

        viewModelScope.launch {
            combine(genres, trendingMovies) { genresList, moviesList ->
                createGenreSections(genresList, moviesList)
            }.collect { sections ->
                _genreSections.value = sections
            }
        }
    }

    private fun createGenreSections(genres: List<Genre>, movies: List<Movie>): List<GenreWithMovies> {
        return genres.map { genre ->

            val genreMovies = movies.filter { movie ->
                movie.genreIds.contains(genre.id)
            }
            GenreWithMovies(genre, genreMovies)
        }.filter { it.movies.isNotEmpty() }
    }

    fun loadTrendingMovies() {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null

            getTrendingMoviesUseCase()
                .onSuccess { movies ->
                    _trendingMovies.value = movies
                }
                .onFailure { exception ->
                    _error.value = exception.message ?: "Unknown error occurred"
                }

            _isLoading.value = false
        }
    }

    fun loadGenre(){
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null

            getGenresUseCase()
                .onSuccess { genres ->
                    _genres.value = genres

                }
                .onFailure { exception ->
                    _error.value = exception.message ?: "Unknown error occurred"
                }

            _isLoading.value = false
         }
    }

    fun refreshTrendingMovies() {
        loadTrendingMovies()
    }

    fun clearError() {
        _error.value = null
    }
}
