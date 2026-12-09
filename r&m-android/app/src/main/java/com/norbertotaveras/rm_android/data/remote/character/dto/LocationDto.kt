package com.norbertotaveras.rm_android.data.remote.character.dto

import com.google.gson.annotations.SerializedName
import com.norbertotaveras.rm_android.domain.character.model.LocationDataModel

data class LocationDto(
    @SerializedName("name")
    val name: String,
    @SerializedName("url")
    val url: String,
) {
    fun toLocationDataModel(): LocationDataModel {
        return LocationDataModel(
            name = name,
            url = url
        )
    }
}
