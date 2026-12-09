package com.norbertotaveras.rm_android.data.remote.character.paging

import androidx.paging.PagingConfig

internal const val CHARACTERS_FIRST_PAGE = 1
private const val CHARACTERS_PAGE_SIZE = 20

internal fun charactersPagingConfig(): PagingConfig {
    return PagingConfig(
        pageSize = CHARACTERS_PAGE_SIZE,
        initialLoadSize = CHARACTERS_PAGE_SIZE,
        prefetchDistance = 5,
        enablePlaceholders = false,
    )
}
