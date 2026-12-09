package com.norbertotaveras.rm_android.data.remote.character

import com.norbertotaveras.rm_android.data.remote.character.dto.CharacterDto
import com.norbertotaveras.rm_android.data.remote.character.dto.CharactersResponseDto

interface CharactersRemoteDataSource {
    suspend fun searchCharacters(
        name: String,
        page: Int = 1
    ): CharactersResponseDto
    suspend fun getCharacter(
        id: Int
    ): CharacterDto
}
