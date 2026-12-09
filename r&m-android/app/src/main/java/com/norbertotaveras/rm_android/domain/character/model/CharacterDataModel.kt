package com.norbertotaveras.rm_android.domain.character.model

data class CharacterDataModel(
    val id: Int,
    val name: String,
    val status: String,
    val species: String,
    val type: String,
    val gender: String,
    val origin: LocationDataModel,
    val location: LocationDataModel,
    val image: String,
    val created: String,
)
