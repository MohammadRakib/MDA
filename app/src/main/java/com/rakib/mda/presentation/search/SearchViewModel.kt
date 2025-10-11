package com.rakib.mda.presentation.search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rakib.mda.domain.model.Movie
import com.rakib.mda.domain.model.MovieDetails
import com.rakib.mda.domain.usecase.GetMovieDetailsUseCase
import com.rakib.mda.domain.usecase.MovieSearchUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SearchViewModel @Inject constructor(
    private val movieSearchUseCase: MovieSearchUseCase
) : ViewModel(
){

    private val _searchMovies = MutableStateFlow<List<Movie>>(emptyList())
    val searchMovies: StateFlow<List<Movie>> = _searchMovies.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    private val _currentQuery = MutableStateFlow<String>("")
    val currentQuery: StateFlow<String> = _currentQuery.asStateFlow()

    fun searchMovies(query: String) {

        if (query == _currentQuery.value) return

        _currentQuery.value = query

        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null

            movieSearchUseCase(query)
                .onSuccess { movies ->
                    _searchMovies.value = movies
                }
                .onFailure { exception ->
                    _error.value = exception.message ?: "Unknown error occurred"
                }

            _isLoading.value = false
        }
    }

    fun clearSearchResults() {
        _searchMovies.value = emptyList()
        _currentQuery.value = ""
        _error.value = null
    }


}