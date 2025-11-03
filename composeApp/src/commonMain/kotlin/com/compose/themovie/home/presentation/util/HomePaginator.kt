package com.compose.themovie.home.presentation.util

import com.compose.themovie.core.domain.model.ItemContainer
import com.compose.themovie.core.presentation.util.Paginator
import com.compose.themovie.home.domain.model.HomeEntity

fun interface HomeFunc : (Int) -> Unit

class HomePaginator(
    private val initializePage: Int,
    private val func: HomeFunc
) : Paginator<ItemContainer<*>> {

    private var page: Int = initializePage
    private var hasNextPage: Boolean = true

    override fun load() {
        if(hasNextPage)
            func(page)
    }

    override fun invalidate() {
       hasNextPage = true
        page = initializePage
    }

    override fun nextKey(item: ItemContainer<*>) {
        page = item.page + 1
        hasNextPage = page + 1 < item.totalPage
    }
}