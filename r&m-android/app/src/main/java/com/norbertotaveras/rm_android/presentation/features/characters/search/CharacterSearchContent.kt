package com.norbertotaveras.rm_android.presentation.features.characters.search

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.paging.LoadState
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.itemContentType
import androidx.paging.compose.itemKey
import com.norbertotaveras.rm_android.R
import com.norbertotaveras.rm_android.presentation.features.characters.search.components.CharacterGridItem
import com.norbertotaveras.rm_android.presentation.features.characters.search.components.CharacterSearchBar
import com.norbertotaveras.rm_android.domain.character.model.CharacterDataModel
import com.norbertotaveras.rm_android.presentation.ui.components.ErrorState
import com.norbertotaveras.rm_android.presentation.ui.extensions.toMessageResId
import com.norbertotaveras.rm_android.presentation.ui.extensions.toUiError

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun CharacterSearchContent(
    state: CharacterSearchUiState,
    characters: LazyPagingItems<CharacterDataModel>,
    onEvent: (CharacterSearchEvent) -> Unit,
    modifier: Modifier = Modifier,
) {
    val keyboard = LocalSoftwareKeyboardController.current
    val layoutDirection = LocalLayoutDirection.current
    val gridState = rememberLazyGridState()
    val refreshState = characters.loadState.refresh
    var previousQuery by rememberSaveable {
        mutableStateOf(state.query)
    }

    LaunchedEffect(state.query) {
        if (previousQuery != state.query) {
            gridState.scrollToItem(0)
            previousQuery = state.query
        }
    }
    Scaffold(
        modifier = modifier,
        contentWindowInsets = WindowInsets.safeDrawing,
        topBar = {
            TopAppBar(
                title = {
                    Text(stringResource(R.string.app_name), fontWeight = FontWeight.Bold)
                }
            )
        },
    ) { insets ->
        val headerInsets = PaddingValues(
                start = insets.calculateStartPadding(layoutDirection),
                end = insets.calculateEndPadding(layoutDirection),
                top = insets.calculateTopPadding(),
            )
        Column(
            Modifier
                .fillMaxSize()
                .padding(headerInsets)
                .consumeWindowInsets(headerInsets)
        ) {
            CharacterSearchBar(
                query = state.query,
                onQueryChanged = {
                    onEvent(CharacterSearchEvent.QueryChanged(it))
                },
                modifier = Modifier
                    .padding(horizontal = 16.dp, vertical = 8.dp),
            )
            Box(Modifier.fillMaxWidth().height(4.dp)) {
                if (refreshState is LoadState.Loading)
                    LinearProgressIndicator(Modifier.fillMaxWidth())
            }
            when {
                refreshState is LoadState.Error ->
                    ErrorState(
                        error = refreshState.error.toUiError(),
                        onRetry = characters::retry,
                        modifier =
                            Modifier.weight(1f)
                                .padding(bottom = insets.calculateBottomPadding()),
                    )
                refreshState is LoadState.Loading || characters.itemCount == 0 ->
                    Box(
                        Modifier.weight(1f)
                            .fillMaxWidth()
                            .padding(24.dp),
                        contentAlignment = Alignment.Center,
                    ) {
                        Text(
                            stringResource(
                                if (refreshState is LoadState.Loading) R.string.searching
                                else R.string.no_results
                            ),
                            textAlign = TextAlign.Center,
                            modifier =
                                if (refreshState is LoadState.Loading) Modifier
                                else Modifier.semantics {
                                    liveRegion = LiveRegionMode.Polite
                                },
                        )
                    }
                else ->
                    LazyVerticalGrid(
                        columns = GridCells.Adaptive(150.dp),
                        state = gridState,
                        modifier =
                            Modifier.weight(1f)
                                .fillMaxWidth()
                                .consumeWindowInsets(
                                    PaddingValues(bottom = insets.calculateBottomPadding())
                                ),
                        contentPadding =
                            PaddingValues(
                                start = 16.dp,
                                end = 16.dp,
                                top = 8.dp,
                                bottom = insets.calculateBottomPadding() + 16.dp,
                            ),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        item(
                            key = "result_count",
                            span = {
                                GridItemSpan(maxLineSpan) }
                        ) {
                            Text(
                                pluralStringResource(
                                    R.plurals.character_count,
                                    characters.itemCount,
                                    characters.itemCount,
                                ),
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier
                                    .padding(vertical = 4.dp),
                            )
                        }
                        items(
                            count = characters.itemCount,
                            key = characters.itemKey { it.id },
                            contentType = characters.itemContentType { "character" },
                        ) { index ->
                            val character = characters[index] ?: return@items
                            CharacterGridItem(
                                character = character,
                                onClick = {
                                    keyboard?.hide()
                                    onEvent(CharacterSearchEvent.CharacterSelected(character.id, character.image))
                                },
                            )
                        }
                        when (val appendState = characters.loadState.append) {
                            is LoadState.Loading ->
                                item(
                                    key = "append_loading",
                                    span = {
                                        GridItemSpan(maxLineSpan) }
                                ) {
                                    Box(
                                        Modifier
                                            .fillMaxWidth()
                                            .padding(16.dp),
                                        contentAlignment = Alignment.Center,
                                    ) {
                                        CircularProgressIndicator()
                                    }
                                }
                            is LoadState.Error ->
                                item(
                                    key = "append_error",
                                    span = {
                                        GridItemSpan(maxLineSpan)
                                    }
                                ) {
                                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                        Text(
                                            stringResource(appendState.error.toUiError().toMessageResId()),
                                            color = MaterialTheme.colorScheme.error,
                                            modifier =
                                                Modifier.
                                                padding(8.dp)
                                                    .semantics {
                                                    liveRegion = LiveRegionMode.Polite
                                                },
                                        )
                                        FilledTonalButton(
                                            onClick = characters::retry
                                        ) {
                                            Text(stringResource(R.string.retry))
                                        }
                                    }
                                }
                            is LoadState.NotLoading -> Unit
                        }
                    }
            }
        }
    }
}
