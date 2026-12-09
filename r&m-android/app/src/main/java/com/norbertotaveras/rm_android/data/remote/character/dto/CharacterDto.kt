package com.norbertotaveras.rm_android.data.remote.character.dto

import com.google.gson.annotations.SerializedName
import com.norbertotaveras.rm_android.domain.character.model.CharacterDataModel

data class CharacterDto(
    @SerializedName("id")
    val id: Int,
    @SerializedName("name")
    val name: String,
    @SerializedName("status")
    val status: String,
    @SerializedName("species")
    val species: String,
    @SerializedName("type")
    val type: String,
    @SerializedName("gender")
    val gender: String,
    @SerializedName("origin")
    val origin: LocationDto,
    @SerializedName("location")
    val location: LocationDto,
    @SerializedName("image")
    val image: String,
    @SerializedName("created")
    val created: String,
) {
    fun toCharacterDataModel(): CharacterDataModel {
        return CharacterDataModel(
            id = id,
            name = name,
            status = status,
            species = species,
            type = type,
            gender = gender,
            origin = origin.toLocationDataModel(),
            location = location.toLocationDataModel(),
            image = image,
            created = created,
        )
    }
}
