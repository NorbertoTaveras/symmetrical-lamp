package com.norbertotaveras.rm_android.presentation.features.characters.details

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun CharacterDetailsScreen(
    state: CharacterDetailsUiState,
    onEvent: (CharacterDetailsEvent) -> Unit,
    modifier: Modifier = Modifier,
    snackbarHost: @Composable () -> Unit = {},
) {
    CharacterDetailsContent(
        state = state,
        onEvent = onEvent,
        modifier = modifier,
        snackbarHost = snackbarHost,
    )
}
