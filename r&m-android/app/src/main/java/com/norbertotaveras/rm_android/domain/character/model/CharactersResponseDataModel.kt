package com.norbertotaveras.rm_android.domain.character.model

data class CharactersResponseDataModel(
    val info: PageInfoDataModel,
    val results: List<CharacterDataModel>,
)
