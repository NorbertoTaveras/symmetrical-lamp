package com.norbertotaveras.rm_android.presentation.features.characters.search

sealed interface CharacterSearchEvent {
    data class QueryChanged(val query: String) : CharacterSearchEvent
    data class CharacterSelected(val id: Int, val imageUrl: String = "") : CharacterSearchEvent
}
