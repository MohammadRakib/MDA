package com.rakib.mda

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.rakib.mda.presentation.details.DetailsViewModel
import com.rakib.mda.presentation.discovery.DiscoveryViewModel
import com.rakib.mda.presentation.search.SearchViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    private val viewModel: DiscoveryViewModel by viewModels()
    private val viewModel2: DetailsViewModel by viewModels()
    private val viewModel3: SearchViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        println("api calling")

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

        viewModel3.searchMovies("last")
        lifecycleScope.launch {
            viewModel3.searchMovies.collect { movies ->
                if (movies.isNotEmpty()) {
                    println("Found ${movies.size} searching movies:")
                    movies.forEachIndexed { index, movie ->
                        println("${index + 1}. ${movie.title} - Rating: ${movie.rating}")
                    }
                }
            }
        }

            lifecycleScope.launch {
                viewModel3.error.collect { error ->
                    error?.let {
                        println("Error: $it")
                    }
                }
            }
        }
    }