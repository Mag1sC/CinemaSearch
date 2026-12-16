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
        Logger.debug("onCreateViewHolder")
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
        Logger.debug("onBindViewHolder")
        holder.onBind(items[position])
    }

    override fun getItemCount() = items.size

    /**
     * Возвращает объект Movie по индексу. Если индекс выходит на пределы dataset, возвращает
     * null
     * */
    fun getItem(index: Int): Movie? {
        if (index !in items.indices) return null

        return items[index]
    }

    /**
     * Добавляет новый фильм в конец списка
     * */
    fun addItem(movie: Movie) {
        items.add(movie)
        notifyItemInserted(items.size - 1)
    }

    /**
     * Добавляет новый фильм в произвольную позицию списка
     * */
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