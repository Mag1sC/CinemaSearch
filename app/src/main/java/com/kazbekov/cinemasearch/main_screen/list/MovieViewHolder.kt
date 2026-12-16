package com.kazbekov.cinemasearch.main_screen.list

import androidx.recyclerview.widget.RecyclerView
import com.kazbekov.cinemasearch.data.Movie
import com.kazbekov.cinemasearch.databinding.ItemMovieBinding

class MovieViewHolder(private val itemBinding: ItemMovieBinding, onClick: (index: Int) -> Unit) :
    RecyclerView.ViewHolder(itemBinding.root) {

    init {
        itemView.setOnClickListener {
            onClick(bindingAdapterPosition)
        }
    }

    fun onBind(movie: Movie) {
        itemBinding.apply {
            tvMovieTitle.setText(movie.title)
            tvMovieDescription.setText(movie.description)
            ivMoviePoster.setImageResource(movie.poster)
            ivMoviePoster.contentDescription =
                itemView.context.resources.getString(movie.posterDescription)
        }
    }
}