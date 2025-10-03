package com.aait.coreui.util.scroll

import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

abstract class PaginationListener(
    private var layoutManager: LinearLayoutManager,
    private var defaultScrollDirection: Boolean = true
) :
    RecyclerView.OnScrollListener() {
    abstract fun isLastPage(): Boolean
    abstract fun isLoading(): Boolean
    override fun onScrolled(recyclerView: RecyclerView, dx: Int, dy: Int) {
        recyclerView.let { super.onScrolled(it, dx, dy) }
        val visibleItemCount = layoutManager.childCount
        val totalItemCount = layoutManager.itemCount
        val firstVisibleItemPosition = layoutManager.findFirstVisibleItemPosition()
        scrollPosition(firstVisibleItemPosition)
        if (if (defaultScrollDirection) dy > 0 else dy < 0)
            if (!isLoading() && !isLastPage()) {
                if (visibleItemCount + firstVisibleItemPosition >= totalItemCount)
                    if (visibleItemCount + firstVisibleItemPosition >= totalItemCount && firstVisibleItemPosition >= 0) {
                        loadMoreItems()
                    }
            }
    }

    abstract fun loadMoreItems()
    abstract fun scrollPosition(position: Int)
}