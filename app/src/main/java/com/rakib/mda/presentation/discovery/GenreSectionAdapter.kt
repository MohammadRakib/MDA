package com.rakib.mda.presentation.discovery

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.rakib.mda.databinding.GenreItemBinding
import com.rakib.mda.domain.model.GenreWithMovies

class GenreSectionAdapter(
    private val onMovieClick: (com.rakib.mda.domain.model.Movie) -> Unit
) : ListAdapter<GenreWithMovies, GenreSectionAdapter.GenreSectionViewHolder>(GenreSectionDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): GenreSectionViewHolder {
        val binding = GenreItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return GenreSectionViewHolder(binding, onMovieClick)
    }

    override fun onBindViewHolder(holder: GenreSectionViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class GenreSectionViewHolder(
        private val binding: GenreItemBinding,
        private val onMovieClick: (com.rakib.mda.domain.model.Movie) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {

        private val movieAdapter = MovieAdapter(onMovieClick)

        init {
            binding.rvMovies.apply {
                adapter = movieAdapter
                layoutManager = LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false)
            }
        }

        fun bind(genreWithMovies: GenreWithMovies) {
            binding.apply {
                genreTitle.text = genreWithMovies.genre.name
                movieAdapter.submitList(genreWithMovies.movies)
            }
        }
    }

    class GenreSectionDiffCallback : DiffUtil.ItemCallback<GenreWithMovies>() {
        override fun areItemsTheSame(oldItem: GenreWithMovies, newItem: GenreWithMovies): Boolean {
            return oldItem.genre.id == newItem.genre.id
        }

        override fun areContentsTheSame(oldItem: GenreWithMovies, newItem: GenreWithMovies): Boolean {
            return oldItem == newItem
        }
    }
}