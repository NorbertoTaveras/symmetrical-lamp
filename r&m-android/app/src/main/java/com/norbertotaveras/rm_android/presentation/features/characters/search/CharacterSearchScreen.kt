package com.norbertotaveras.rm_android.presentation.features.characters.search

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.paging.compose.LazyPagingItems
import com.norbertotaveras.rm_android.domain.character.model.CharacterDataModel

@Composable
fun CharacterSearchScreen(
    state: CharacterSearchUiState,
    characters: LazyPagingItems<CharacterDataModel>,
    onEvent: (CharacterSearchEvent) -> Unit,
    modifier: Modifier = Modifier,
) {
    CharacterSearchContent(
        state = state,
        characters = characters,
        onEvent = onEvent,
        modifier = modifier,
    )
}
