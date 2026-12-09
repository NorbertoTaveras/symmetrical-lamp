package com.norbertotaveras.rm_android.presentation.features.characters.search

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.paging.compose.collectAsLazyPagingItems

@Composable
fun CharacterSearchRoute(
    onOpenCharacter: (Int, String) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: CharacterSearchViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val characters = viewModel.characters.collectAsLazyPagingItems()
    LaunchedEffect(viewModel) {
        viewModel.effect.collect { effect ->
            when (effect) {
                is CharacterSearchEffect.OpenCharacter -> onOpenCharacter(effect.id, effect.imageUrl)
            }
        }
    }
    CharacterSearchScreen(
        modifier = modifier,
        state = state,
        characters = characters,
        onEvent = viewModel::onEvent,
    )
}
