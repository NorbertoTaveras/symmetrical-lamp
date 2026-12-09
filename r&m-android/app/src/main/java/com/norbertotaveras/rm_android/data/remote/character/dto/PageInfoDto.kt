package com.norbertotaveras.rm_android.data.remote.character.dto

import com.google.gson.annotations.SerializedName
import com.norbertotaveras.rm_android.domain.character.model.PageInfoDataModel

data class PageInfoDto(
    @SerializedName("count")
    val count: Int,
    @SerializedName("pages")
    val pages: Int,
    @SerializedName("next")
    val next: String?,
) {
    fun toPageInfoDataModel(): PageInfoDataModel {
        return PageInfoDataModel(
            count = count,
            pages = pages,
            next = next
        )
    }
}
