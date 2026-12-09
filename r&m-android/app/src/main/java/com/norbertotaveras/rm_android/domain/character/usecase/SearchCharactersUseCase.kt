package com.norbertotaveras.rm_android.domain.character.usecase

import androidx.paging.PagingData
import com.norbertotaveras.rm_android.domain.character.model.CharacterDataModel
import com.norbertotaveras.rm_android.domain.character.repository.CharactersRepository
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow

class SearchCharactersUseCase @Inject constructor(
    private val repository: CharactersRepository
) {
    operator fun invoke(name: String): Flow<PagingData<CharacterDataModel>> {
        return repository.searchCharacters(name = name)
    }
}
