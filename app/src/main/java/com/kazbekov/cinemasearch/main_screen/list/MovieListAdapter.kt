package com.kazbekov.cinemasearch.main_screen.list

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import com.kazbekov.cinemasearch.data.Movie
import com.kazbekov.cinemasearch.databinding.ItemMovieBinding
import com.kazbekov.cinemasearch.util.Logger

class MovieListAdapter(
    private val onClick: (index: Int) -> Unit
) : RecyclerView.Adapter<MovieViewHolder>() {

    private var items = mutableListOf<Movie>()

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): MovieViewHolder {
        val itemBinding = ItemMovieBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )

        return MovieViewHolder(itemBinding, onClick)
    }

    override fun onBindViewHolder(
        holder: MovieViewHolder,
        position: Int
    ) {
        holder.onBind(items[position])
    }

    override fun getItemCount() = items.size

    fun getItems(): List<Movie> {
        return items.toList()
    }

    fun getItem(index: Int): Movie? {
        if (index !in items.indices) return null

        return items[index]
    }

    fun addItem(movie: Movie) {
        items.add(movie)
        notifyItemInserted(items.size - 1)
    }

    fun addItem(movie: Movie, index: Int) {
        items.add(index, movie)
        notifyItemInserted(index)
    }

    /**
     * Обновляет весь dataset. Реализует DiffUtil
     * */
    fun setItems(items: List<Movie>) {
        val differ = MovieDiffer(this.items, items)
        val diff = DiffUtil.calculateDiff(differ)

        this.items = items.toMutableList()
        diff.dispatchUpdatesTo(this)
    }

    private class MovieDiffer(
        val oldList: List<Movie>,
        val newList: List<Movie>
    ) : DiffUtil.Callback() {
        override fun getOldListSize() = oldList.size

        override fun getNewListSize() = newList.size

        override fun areItemsTheSame(
            oldItemPosition: Int,
            newItemPosition: Int
        ) = oldList[oldItemPosition].id == newList[newItemPosition]

        override fun areContentsTheSame(
            oldItemPosition: Int,
            newItemPosition: Int
        ) = oldList[oldItemPosition] == newList[newItemPosition]

    }
}