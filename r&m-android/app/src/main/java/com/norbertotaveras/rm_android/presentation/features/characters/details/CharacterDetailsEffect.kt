package com.norbertotaveras.rm_android.presentation.features.characters.details

import com.norbertotaveras.rm_android.presentation.sharing.CharacterShareContent

sealed interface CharacterDetailsEffect {
    data object NavigateBack : CharacterDetailsEffect
    data class ShareCharacter(val content: CharacterShareContent) : CharacterDetailsEffect
    data object ShowShareError : CharacterDetailsEffect
}
