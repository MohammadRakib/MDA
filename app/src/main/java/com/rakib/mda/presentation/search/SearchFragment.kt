package com.rakib.mda.presentation.search

import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.rakib.mda.R
import com.rakib.mda.databinding.FragmentMoviesBinding
import com.rakib.mda.databinding.FragmentSearchBinding
import com.rakib.mda.domain.model.Movie
import com.rakib.mda.presentation.details.DetailsActivity
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class SearchFragment : Fragment() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            _searchQuery = it.getString("search_query")
        }
    }

    private var _binding: FragmentSearchBinding? = null
    private val binding get() = _binding!!

    private val viewModel: SearchViewModel by viewModels()
    private lateinit var movieAdapter: MovieAdapter2
    private var _searchQuery: String? = null
    private val searchQuery get() = _searchQuery!!


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        _binding = FragmentSearchBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
        searchQuery.let { query ->
            viewModel.searchMovies(query)
        }
        observeViewModel()
        setupToolbar()
    }

    private fun setupToolbar() {
        (requireActivity() as androidx.appcompat.app.AppCompatActivity).supportActionBar?.apply {
            setDisplayHomeAsUpEnabled(true)
            setDisplayShowHomeEnabled(true)
            title = "Search Results"
        }
    }

    private fun setupRecyclerView() {
        movieAdapter = MovieAdapter2 { movie ->
            onMovieClick(movie)
        }

        binding.rvSearchResults.apply {
            adapter = movieAdapter
            layoutManager = LinearLayoutManager(context)
        }
    }

    private fun observeViewModel() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.searchMovies.collect { movies ->
                movieAdapter.submitList(movies)
                updateEmptyState(movies.isEmpty())
            }
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.isLoading.collect { isLoading ->
                binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
                if (isLoading) {
                    binding.emptyState.visibility = View.GONE
                }
            }
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.error.collect { error ->
                error?.let {
                    updateEmptyState(true, "Error: $it")
                }
            }
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.currentQuery.collect { query ->
                if (query.isEmpty()) {
                    updateEmptyState(true, "Start typing to search movies...")
                }
            }
        }
    }

    private fun updateEmptyState(isEmpty: Boolean, message: String = "No movies found") {
        if (isEmpty) {
            binding.emptyState.apply {
                text = message
                visibility = View.VISIBLE
            }
            binding.rvSearchResults.visibility = View.GONE
        } else {
            binding.emptyState.visibility = View.GONE
            binding.rvSearchResults.visibility = View.VISIBLE
        }
    }

    private fun onMovieClick(movie: Movie) {
        val intent = Intent(requireContext(), DetailsActivity::class.java).apply {
            putExtra("movie_id", movie.id)
        }
        startActivity(intent)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        (requireActivity() as androidx.appcompat.app.AppCompatActivity).supportActionBar?.apply {
            setDisplayHomeAsUpEnabled(false)
            setDisplayShowHomeEnabled(false)
            title = null
        }
        _binding = null
    }

}