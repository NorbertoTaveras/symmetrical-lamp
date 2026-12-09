package com.norbertotaveras.rm_android.presentation.features.characters.details

sealed interface CharacterDetailsEvent {
    data object Retry : CharacterDetailsEvent
    data object Back : CharacterDetailsEvent
    data object Share : CharacterDetailsEvent
}
