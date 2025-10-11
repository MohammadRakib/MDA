package com.rakib.mda

import android.os.Bundle
import android.util.Log
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.view.ViewGroup
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SearchView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.rakib.mda.databinding.ActivityMainBinding
import com.rakib.mda.databinding.SearchSuggestionBinding
import com.rakib.mda.presentation.details.DetailsViewModel
import com.rakib.mda.presentation.discovery.DiscoveryViewModel
import com.rakib.mda.presentation.search.SearchSuggestionAdapter
import com.rakib.mda.presentation.search.SearchViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    private val viewModel: DiscoveryViewModel by viewModels()
    private val viewModel2: DetailsViewModel by viewModels()
    private val searchViewModel: SearchViewModel by viewModels()

    private lateinit var binding: ActivityMainBinding
    private lateinit var navController: NavController

    private var searchJob: Job? = null
    private lateinit var suggestionAdapter: SearchSuggestionAdapter
    private var suggestionView: View? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayShowTitleEnabled(false)

        val navHostFragment = supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        navController = navHostFragment.navController

        setupSearchSuggestions()
        observeSearchResults()

//        lifecycleScope.launch {
//            viewModel.trendingMovies.collect { movies ->
//                if (movies.isNotEmpty()) {
//                    println("Found ${movies.size} trending movies:")
//                    movies.forEachIndexed { index, movie ->
//                        println("${index + 1}. ${movie.title} - Rating: ${movie.rating}")
//                    }
//                }
//            }
//        }

//        lifecycleScope.launch {
//            viewModel.genres.collect { genres ->
//                if (genres.isNotEmpty()) {
//                    println("Found ${genres.size} genres:")
//                    genres.forEachIndexed { index, genre ->
//                        println("${index + 1}. ${genre.name}")
//                    }
//                }
//            }
//        }

//        viewModel2.loadMovieDetails(934433)
//        lifecycleScope.launch {
//            viewModel2.movieDetails.collect { details ->
//                if(details != null){
//                    println("Title: ${details.title} overview: ${details.overview}")
//                }
//            }
//        }

//        viewModel3.searchMovies("last")
//        lifecycleScope.launch {
//            viewModel3.searchMovies.collect { movies ->
//                if (movies.isNotEmpty()) {
//                    println("Found ${movies.size} searching movies:")
//                    movies.forEachIndexed { index, movie ->
//                        println("${index + 1}. ${movie.title} - Rating: ${movie.rating}")
//                    }
//                }
//            }
//        }
//
//        lifecycleScope.launch {
//            viewModel3.error.collect { error ->
//                error?.let {
//                    println("Error: $it")
//                }
//            }
//        }

        binding.discoverCard.setOnClickListener { view ->
            binding.discoverCard.setCardBackgroundColor(getColorStateList(R.color.primary))
            binding.discoverImageId.setImageResource(R.drawable.tv_icon_white)
            binding.favouriteCard.setCardBackgroundColor(getColorStateList(R.color.white))
            binding.heartImageId.setImageResource(R.drawable.heart_grey)
            navController.navigate(R.id.moviesFragment)
        }

        binding.favouriteCard.setOnClickListener { view ->
            binding.favouriteCard.setCardBackgroundColor(getColorStateList(R.color.primary))
            binding.heartImageId.setImageResource(R.drawable.heart_white)
            binding.discoverCard.setCardBackgroundColor(getColorStateList(R.color.white))
            binding.discoverImageId.setImageResource(R.drawable.tv_icon_grey)
            navController.navigate(R.id.favouriteFragment)
        }

    }

    override fun onSupportNavigateUp(): Boolean {

        if (navController.currentDestination?.id == R.id.searchFragment) {
            navController.navigateUp()
            return true
        }
        return super.onSupportNavigateUp()
    }

    private fun setupSearchSuggestions() {
        suggestionAdapter = SearchSuggestionAdapter { movie ->

            navigateToSearchResults(movie.title)
            hideSuggestions()
        }
    }

    private fun observeSearchResults() {
        lifecycleScope.launch {
            searchViewModel.searchMovies.collect { movies ->
                if (movies.isNotEmpty()) {
                    suggestionAdapter.submitList(movies.take(5))
                    showSuggestions()
                } else {
                    hideSuggestions()
                }
            }
        }
    }

    private fun showSuggestions() {
        if (suggestionView == null) {
            val suggestionBinding = SearchSuggestionBinding.inflate(layoutInflater)
            suggestionView = suggestionBinding.root

            suggestionBinding.rvSearchSuggestions.apply {
                adapter = suggestionAdapter
                layoutManager = LinearLayoutManager(this@MainActivity)
            }

            val layoutParams = ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
            suggestionView?.layoutParams = layoutParams

            (binding.root as ViewGroup).addView(suggestionView)

            suggestionView?.y = binding.toolbar.height.toFloat()
        }

        suggestionView?.visibility = View.VISIBLE
    }

    private fun hideSuggestions() {
        suggestionView?.visibility = View.GONE
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.search_menu, menu)
        val searchItem = menu?.findItem(R.id.action_search)
        val searchView = searchItem?.actionView as SearchView

        searchView.queryHint = "Search movies..."
        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {

                query?.let {
                    navigateToSearchResults(it)
                    searchView.clearFocus()
                    hideSuggestions()
                }
                return true
            }

            override fun onQueryTextChange(newText: String?): Boolean {

                newText?.let { query ->
                    if (query.isNotEmpty()) {
                        performRealtimeSearch(query)
                    } else {
                        searchViewModel.clearSearchResults()
                        hideSuggestions()
                    }
                }
                return true
            }
        })

        searchView.setOnQueryTextFocusChangeListener { _, hasFocus ->
            if (!hasFocus) {
                hideSuggestions()
            }
        }

        return true
    }

    private fun performRealtimeSearch(query: String) {

        searchJob?.cancel()

        searchJob = lifecycleScope.launch {
            delay(500)
            searchViewModel.searchMovies(query)
        }
    }

    private fun navigateToSearchResults(query: String) {

        val bundle = Bundle().apply {
            putString("search_query", query)
        }
        navController.navigate(R.id.searchFragment, bundle)
    }


    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_search -> {
                true // Handled by SearchView
            }

            else -> super.onOptionsItemSelected(item)
        }
    }
}