package com.rakib.mda.presentation.details

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.bumptech.glide.Glide
import com.rakib.mda.R
import com.rakib.mda.databinding.ActivityDetailsBinding
import com.rakib.mda.domain.model.MovieDetails
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class DetailsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailsBinding
    private val viewModel: DetailsViewModel by viewModels()
    private var movieId: Int? = null
    private var isFavorite = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        setupClickListeners()
        observeViewModel()

        movieId = intent.getIntExtra("movie_id", -1)
        if (movieId != -1) {
            viewModel.loadMovieDetails(movieId!!)
            checkFavoriteStatus()
        }
    }

    private fun checkFavoriteStatus() {
        movieId?.let { id ->
            lifecycleScope.launch {
                isFavorite = viewModel.isMovieFavorite(id)
                updateFavoriteButton()
            }
        }
    }

    private fun setupToolbar(movieDetails: MovieDetails) {

        setSupportActionBar(binding.toolbar)

        supportActionBar?.apply {
            setDisplayHomeAsUpEnabled(true)
            setDisplayShowHomeEnabled(true)
            title = movieDetails.title
        }

    }

    private fun setupClickListeners() {
        binding.btnAddToFavorites.setOnClickListener {
            toggleFavorite()
        }
    }

    private fun observeViewModel() {
        lifecycleScope.launch {
            viewModel.movieDetails.collect { movieDetails ->
                movieDetails?.let {
                    updateUI(it)
                }
            }
        }

        lifecycleScope.launch {
            viewModel.isLoading.collect { isLoading ->
                binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
                binding.contentLayout.visibility = if (isLoading) View.GONE else View.VISIBLE
            }
        }

        lifecycleScope.launch {
            viewModel.error.collect { error ->
                error?.let {
                    binding.errorText.text = it
                    binding.errorText.visibility = View.VISIBLE
                    binding.contentLayout.visibility = View.GONE
                }
            }
        }
    }

    private fun updateUI(movieDetails: MovieDetails) {

        setupToolbar(movieDetails)
        // Load backdrop image
        Glide.with(binding.ivBackdrop.context)
            .load(movieDetails.backdropUrl)
            .placeholder(R.drawable.ic_launcher_foreground)
            .error(R.drawable.ic_launcher_foreground)
            .into(binding.ivBackdrop)

        // Load poster image
        Glide.with(binding.ivPoster.context)
            .load(movieDetails.posterUrl)
            .placeholder(R.drawable.ic_launcher_foreground)
            .error(R.drawable.ic_launcher_foreground)
            .into(binding.ivPoster)

        // Set movie information
        binding.tvTitle.text = movieDetails.title
        binding.tvOriginalTitle.text = movieDetails.originalTitle
        binding.tvReleaseDate.text = movieDetails.releaseDate
        binding.tvRating.text = "★ ${movieDetails.voteAverage}/10"
        binding.tvVoteCount.text = "(${movieDetails.voteCount} votes)"
        binding.tvOverview.text = movieDetails.overview
        binding.tvTagline.text = "\"${movieDetails.tagline}\""

        // Set runtime
        movieDetails.runtime?.let { runtime ->
            val hours = runtime / 60
            val minutes = runtime % 60
            binding.tvRuntime.text = if (hours > 0) {
                "${hours}h ${minutes}m"
            } else {
                "${minutes}m"
            }
        }

        // Set genres
        val genresText = movieDetails.genres.joinToString(", ") { it.name }
        binding.tvGenres.text = genresText

        // Set production companies
        val companiesText = movieDetails.productionCompanies.joinToString(", ") { it.name }
        binding.tvProductionCompanies.text = companiesText

        // Set status
        binding.tvStatus.text = movieDetails.status

        // Set budget and revenue
        binding.tvBudget.text = formatCurrency(movieDetails.budget)
        binding.tvRevenue.text = formatCurrency(movieDetails.revenue)

        // Set homepage
        movieDetails.homepage?.let { homepage ->
            binding.tvHomepage.text = homepage
            binding.tvHomepage.visibility = View.VISIBLE
        } ?: run {
            binding.tvHomepage.visibility = View.GONE
        }

        // Set IMDB ID
        movieDetails.imdbId?.let { imdbId ->
            binding.tvImdbId.text = imdbId
            binding.tvImdbId.visibility = View.VISIBLE
        } ?: run {
            binding.tvImdbId.visibility = View.GONE
        }

        updateFavoriteButton()
    }

    private fun formatCurrency(amount: Long): String {
        return if (amount > 0) {
            "$${String.format("%,d", amount)}"
        } else {
            "N/A"
        }
    }

    private fun toggleFavorite() {
        lifecycleScope.launch {
            if (isFavorite) {
                movieId?.let { id ->
                    viewModel.removeFromFavorites(id)
                    isFavorite = false
                }
            } else {
                viewModel.movieDetails.value?.let { movieDetails ->
                    val movie = com.rakib.mda.domain.model.Movie(
                        id = movieDetails.id,
                        title = movieDetails.title,
                        originalTitle = movieDetails.originalTitle,
                        overview = movieDetails.overview,
                        posterUrl = movieDetails.posterUrl,
                        backdropUrl = movieDetails.backdropUrl,
                        rating = movieDetails.voteAverage,
                        voteCount = movieDetails.voteCount,
                        releaseDate = movieDetails.releaseDate,
                        genreIds = movieDetails.genres.map { it.id },
                        popularity = movieDetails.popularity,
                        originalLanguage = movieDetails.originalLanguage,
                        isAdult = movieDetails.adult,
                        hasVideo = movieDetails.video
                    )
                    viewModel.addToFavorites(movie)
                    isFavorite = true
                }
            }
            updateFavoriteButton()
        }
    }

    private fun updateFavoriteButton() {
        if (isFavorite) {
            binding.btnAddToFavorites.text = "Remove from Favorites"
            binding.btnAddToFavorites.setCompoundDrawablesWithIntrinsicBounds(
                0, 0, 0, 0
            )
        } else {
            binding.btnAddToFavorites.text = "Add to Favorites"
            binding.btnAddToFavorites.setCompoundDrawablesWithIntrinsicBounds(
                R.drawable.heart_white, 0, 0, 0
            )
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return true
    }
}