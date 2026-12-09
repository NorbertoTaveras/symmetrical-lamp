package com.norbertotaveras.rm_android.data.remote.character.dto

import com.google.gson.annotations.SerializedName
import com.norbertotaveras.rm_android.domain.character.model.CharactersResponseDataModel

data class CharactersResponseDto(
    @SerializedName("info")
    val info: PageInfoDto,
    @SerializedName("results")
    val results: List<CharacterDto>,
) {
    fun toCharactersResponseDataModel(): CharactersResponseDataModel {
        return CharactersResponseDataModel(
            info = info.toPageInfoDataModel(),
            results = results.map { character -> character.toCharacterDataModel() },
        )
    }
}