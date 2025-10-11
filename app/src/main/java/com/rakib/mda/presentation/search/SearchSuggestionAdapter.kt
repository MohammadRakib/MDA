package com.rakib.mda.presentation.search

import android.util.Log
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.rakib.mda.R
import com.rakib.mda.databinding.SuggestionItemBinding
import com.rakib.mda.domain.model.Movie

class SearchSuggestionAdapter(
    private val onSuggestionClick: (Movie) -> Unit
) : ListAdapter<Movie, SearchSuggestionAdapter.SuggestionViewHolder>(SuggestionDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SuggestionViewHolder {
        val binding = SuggestionItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return SuggestionViewHolder(binding)
    }

    override fun onBindViewHolder(holder: SuggestionViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    override fun submitList(list: List<Movie>?) {
        super.submitList(list)
    }

    inner class SuggestionViewHolder(
        private val binding: SuggestionItemBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(movie: Movie) {
            binding.apply {
                tvMovieTitle.text = movie.title
                tvMovieYear.text = movie.releaseDate.take(4)

                Glide.with(ivMoviePoster.context)
                    .load(movie.posterUrl)
                    .placeholder(R.drawable.ic_launcher_foreground)
                    .error(R.drawable.ic_launcher_foreground)
                    .into(ivMoviePoster)

                root.setOnClickListener {
                    onSuggestionClick(movie)
                }
            }
        }
    }

    class SuggestionDiffCallback : DiffUtil.ItemCallback<Movie>() {
        override fun areItemsTheSame(oldItem: Movie, newItem: Movie): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Movie, newItem: Movie): Boolean {
            return oldItem == newItem
        }
    }
}