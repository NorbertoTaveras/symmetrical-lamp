package com.norbertotaveras.rm_android.domain.character.repository

import androidx.paging.PagingData
import com.norbertotaveras.rm_android.domain.character.model.CharacterDataModel
import kotlinx.coroutines.flow.Flow

interface CharactersRepository {
    fun searchCharacters(name: String): Flow<PagingData<CharacterDataModel>>
    suspend fun getCharacter(id: Int): Result<CharacterDataModel>
}
