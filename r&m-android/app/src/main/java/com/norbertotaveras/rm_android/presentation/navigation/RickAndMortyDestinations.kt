package com.norbertotaveras.rm_android.presentation.navigation

import android.net.Uri

object RickAndMortyDestinations {
    const val CHARACTERS = "characters"
    const val CHARACTER_DETAILS = "characterDetails"
    const val CHARACTER_ID_ARG = "characterId"
    const val CHARACTER_IMAGE_ARG = "imageUrl"
    const val CHARACTER_DETAILS_ROUTE = "$CHARACTER_DETAILS/{$CHARACTER_ID_ARG}?$CHARACTER_IMAGE_ARG={$CHARACTER_IMAGE_ARG}"

    fun characterDetailsRoute(characterId: Int, imageUrl: String = ""): String {
        return "$CHARACTER_DETAILS/$characterId?$CHARACTER_IMAGE_ARG=${Uri.encode(imageUrl)}"
    }
}
