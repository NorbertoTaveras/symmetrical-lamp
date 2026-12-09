package com.norbertotaveras.rm_android.data.remote.character

import com.norbertotaveras.rm_android.data.remote.character.dto.CharacterDto
import com.norbertotaveras.rm_android.data.remote.character.dto.CharactersResponseDto
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface RickAndMortyService {
    @GET("character/")
    suspend fun searchCharacters(
        @Query("name") name: String,
        @Query("page") page: Int,
    ): CharactersResponseDto

    @GET("character/{id}")
    suspend fun getCharacter(
        @Path("id") id: Int
    ): CharacterDto
}
