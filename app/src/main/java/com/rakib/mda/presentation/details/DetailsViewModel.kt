package com.rakib.mda.presentation.details

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rakib.mda.domain.model.MovieDetails
import com.rakib.mda.domain.usecase.AddToFavoritesUseCase
import com.rakib.mda.domain.usecase.GetMovieDetailsUseCase
import com.rakib.mda.domain.usecase.IsMovieFavoriteUseCase
import com.rakib.mda.domain.usecase.RemoveFromFavoritesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject
import com.rakib.mda.domain.model.Movie

@HiltViewModel
class DetailsViewModel @Inject constructor(
    private val detailsUseCase: GetMovieDetailsUseCase,
    private val addToFavoritesUseCase: AddToFavoritesUseCase,
    private val removeFromFavoritesUseCase: RemoveFromFavoritesUseCase,
    private val isMovieFavoriteUseCase: IsMovieFavoriteUseCase
) : ViewModel(){

    private val _movieDetails = MutableStateFlow<MovieDetails?>(null)
    val movieDetails: StateFlow<MovieDetails?> = _movieDetails

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    fun loadMovieDetails(movieId: Int) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null

            detailsUseCase(movieId)
                .onSuccess { movies ->
                    _movieDetails.value = movies

                }
                .onFailure { exception ->
                    _error.value = exception.message ?: "Unknown error occurred"
                }

            _isLoading.value = false
        }
    }

    suspend fun isMovieFavorite(movieId: Int): Boolean {
        return isMovieFavoriteUseCase(movieId)
    }

    suspend fun addToFavorites(movie: Movie) {
        addToFavoritesUseCase(movie)
    }

    suspend fun removeFromFavorites(movieId: Int) {
        removeFromFavoritesUseCase(movieId)
    }
}