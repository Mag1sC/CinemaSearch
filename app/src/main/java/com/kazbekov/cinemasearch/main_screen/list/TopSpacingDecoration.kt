package com.kazbekov.cinemasearch.main_screen.list

import android.graphics.Rect
import android.view.View
import androidx.recyclerview.widget.RecyclerView
import com.kazbekov.cinemasearch.R

class TopSpacingDecoration :
    RecyclerView.ItemDecoration() {

    override fun getItemOffsets(
        outRect: Rect,
        view: View,
        parent: RecyclerView,
        state: RecyclerView.State
    ) {
        super.getItemOffsets(outRect, view, parent, state)
        val offset = parent.resources.getDimensionPixelOffset(R.dimen.movie_list_top_spacing)

        outRect.top = offset
    }
}