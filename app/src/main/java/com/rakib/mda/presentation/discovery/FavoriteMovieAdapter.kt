package com.rakib.mda.presentation.discovery

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.rakib.mda.R
import com.rakib.mda.databinding.MovieItem3Binding
import com.rakib.mda.domain.model.Movie

class FavoriteMovieAdapter(
    private val onMovieClick: (Movie) -> Unit
) : ListAdapter<Movie, FavoriteMovieAdapter.FavoriteMovieViewHolder>(FavoriteMovieDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FavoriteMovieViewHolder {
        val binding = MovieItem3Binding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return FavoriteMovieViewHolder(binding)
    }

    override fun onBindViewHolder(holder: FavoriteMovieViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class FavoriteMovieViewHolder(
        private val binding: MovieItem3Binding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(movie: Movie) {
            binding.apply {
                movieTitle.text = movie.title
                movieRating.text = "★ ${movie.rating}"

                Glide.with(moviePoster.context)
                    .load(movie.posterUrl)
                    .placeholder(R.drawable.ic_launcher_foreground)
                    .error(R.drawable.ic_launcher_foreground)
                    .into(moviePoster)

                root.setOnClickListener {
                    onMovieClick(movie)
                }
            }
        }
    }

    class FavoriteMovieDiffCallback : DiffUtil.ItemCallback<Movie>() {
        override fun areItemsTheSame(oldItem: Movie, newItem: Movie): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Movie, newItem: Movie): Boolean {
            return oldItem == newItem
        }
    }
}