package com.norbertotaveras.rm_android.presentation.features.characters.details

import com.norbertotaveras.rm_android.domain.character.model.CharacterDataModel
import com.norbertotaveras.rm_android.presentation.ui.model.UiError

data class CharacterDetailsUiState(
    val characterId: Int = 0,
    val previewImageUrl: String = "",
    val character: CharacterDataModel? = null,
    val isLoading: Boolean = true,
    val error: UiError? = null,
    val isSharing: Boolean = false,
)
