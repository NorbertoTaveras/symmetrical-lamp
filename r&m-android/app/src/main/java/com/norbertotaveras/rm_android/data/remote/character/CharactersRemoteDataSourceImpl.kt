package com.norbertotaveras.rm_android.data.remote.character

import com.norbertotaveras.rm_android.data.remote.character.dto.CharacterDto
import com.norbertotaveras.rm_android.data.remote.character.dto.CharactersResponseDto
import javax.inject.Inject

class CharactersRemoteDataSourceImpl @Inject constructor(
    private val service: RickAndMortyService
) : CharactersRemoteDataSource {
    override suspend fun searchCharacters(name: String, page: Int): CharactersResponseDto {
        return service.searchCharacters(name = name, page = page)
    }

    override suspend fun getCharacter(id: Int): CharacterDto {
        return service.getCharacter(id = id)
    }
}
