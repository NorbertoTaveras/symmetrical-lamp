package com.norbertotaveras.rm_android.data.remote.character.paging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.norbertotaveras.rm_android.data.remote.character.CharactersRemoteDataSource
import com.norbertotaveras.rm_android.domain.character.model.CharacterDataModel
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.withContext
import retrofit2.HttpException

class CharactersPagingSource(
    private val remoteDataSource: CharactersRemoteDataSource,
    private val name: String,
    private val ioDispatcher: CoroutineDispatcher,
) : PagingSource<Int, CharacterDataModel>() {
    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, CharacterDataModel> {
        return withContext(ioDispatcher) {
            try {
                val page = params.key ?: CHARACTERS_FIRST_PAGE
                val response = remoteDataSource.searchCharacters(name = name, page = page)
                LoadResult.Page(
                    data = response.results.map { it.toCharacterDataModel() },
                    prevKey = if (page == CHARACTERS_FIRST_PAGE) null else page - 1,
                    nextKey = if (response.info.next == null) null else page + 1,
                )
            } catch (cancelled: CancellationException) {
                throw cancelled
            } catch (error: HttpException) {
                if (error.code() == 404) {
                    LoadResult.Page(data = emptyList(), prevKey = null, nextKey = null)
                } else {
                    LoadResult.Error(error)
                }
            } catch (error: Exception) {
                LoadResult.Error(error)
            }
        }
    }

    override fun getRefreshKey(state: PagingState<Int, CharacterDataModel>): Int? {
        val anchorPosition = state.anchorPosition ?: return null
        val anchorPage = state.closestPageToPosition(anchorPosition)
        return anchorPage?.prevKey?.plus(1) ?: anchorPage?.nextKey?.minus(1)
    }
}
