package com.norbertotaveras.rm_android.data.repository.character

import androidx.paging.Pager
import androidx.paging.PagingData
import com.norbertotaveras.rm_android.data.remote.character.CharactersRemoteDataSource
import com.norbertotaveras.rm_android.data.remote.character.paging.CharactersPagingSource
import com.norbertotaveras.rm_android.data.remote.character.paging.charactersPagingConfig
import com.norbertotaveras.rm_android.data.repository.repositoryResult
import com.norbertotaveras.rm_android.di.qualifiers.IoDispatcher
import com.norbertotaveras.rm_android.domain.character.model.CharacterDataModel
import com.norbertotaveras.rm_android.domain.character.repository.CharactersRepository
import javax.inject.Inject
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow

class CharactersRepositoryImpl @Inject constructor(
    private val remoteDataSource: CharactersRemoteDataSource,
    @param:IoDispatcher private val ioDispatcher: CoroutineDispatcher,
) : CharactersRepository {
    override fun searchCharacters(name: String): Flow<PagingData<CharacterDataModel>> {
        return Pager(
                config = charactersPagingConfig(),
                pagingSourceFactory = {
                    CharactersPagingSource(
                        remoteDataSource = remoteDataSource,
                        name = name,
                        ioDispatcher = ioDispatcher,
                    )
                },
            ).flow
    }

    override suspend fun getCharacter(id: Int): Result<CharacterDataModel> {
        return repositoryResult(dispatcher = ioDispatcher) {
            remoteDataSource.getCharacter(id = id).toCharacterDataModel()
        }
    }
}
