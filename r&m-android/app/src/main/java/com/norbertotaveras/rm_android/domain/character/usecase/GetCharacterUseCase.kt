package com.norbertotaveras.rm_android.domain.character.usecase

import com.norbertotaveras.rm_android.domain.character.model.CharacterDataModel
import com.norbertotaveras.rm_android.domain.character.repository.CharactersRepository
import javax.inject.Inject

class GetCharacterUseCase @Inject constructor(
    private val repository: CharactersRepository
) {
    suspend operator fun invoke(id: Int): Result<CharacterDataModel> {
        return repository.getCharacter(id = id)
    }
}
