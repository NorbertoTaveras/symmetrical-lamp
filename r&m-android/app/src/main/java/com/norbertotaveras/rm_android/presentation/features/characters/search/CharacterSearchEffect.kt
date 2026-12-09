package com.norbertotaveras.rm_android.presentation.features.characters.search

sealed interface CharacterSearchEffect {
    data class OpenCharacter(val id: Int, val imageUrl: String) : CharacterSearchEffect
}
