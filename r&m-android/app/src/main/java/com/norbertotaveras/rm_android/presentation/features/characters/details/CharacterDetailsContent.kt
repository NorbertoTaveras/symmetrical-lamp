package com.norbertotaveras.rm_android.presentation.features.characters.details

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.norbertotaveras.rm_android.R
import com.norbertotaveras.rm_android.presentation.ui.components.CharacterImage
import com.norbertotaveras.rm_android.presentation.ui.components.ErrorState
import com.norbertotaveras.rm_android.presentation.ui.components.LoadingState
import com.norbertotaveras.rm_android.presentation.ui.extensions.toDisplayCreatedDate

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun CharacterDetailsContent(
    state: CharacterDetailsUiState,
    onEvent: (CharacterDetailsEvent) -> Unit,
    modifier: Modifier = Modifier,
    snackbarHost: @Composable () -> Unit = {},
) {
    val character = state.character
    val imageUrl = character?.image ?: state.previewImageUrl
    val error = state.error
    val shareDescription = stringResource(R.string.share_character)
    Scaffold(
        modifier = modifier,
        contentWindowInsets = WindowInsets.safeDrawing,
        snackbarHost = snackbarHost,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        character?.name ?: stringResource(R.string.character_details)
                    )
                },
                navigationIcon = {
                    IconButton(onClick = { onEvent(CharacterDetailsEvent.Back) }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = stringResource(R.string.back)
                        )
                    }
                },
                actions = {
                    if (character != null) {
                        IconButton(
                            onClick = { onEvent(CharacterDetailsEvent.Share) },
                            enabled = !state.isSharing,
                            modifier = Modifier.semantics { contentDescription = shareDescription },
                        ) {
                            if (state.isSharing) {
                                CircularProgressIndicator(Modifier.size(24.dp))
                            } else {
                                Icon(Icons.Default.Share, contentDescription = null)
                            }
                        }
                    }
                },
            )
        },
    ) { insets ->
        when {
            state.isLoading && imageUrl.isBlank() -> {
                LoadingState(Modifier.padding(insets))
            }
            error != null && imageUrl.isBlank() -> {
                ErrorState(
                    error,
                    onRetry = {
                        onEvent(CharacterDetailsEvent.Retry)
                    },
                    modifier = Modifier
                        .padding(insets),
                )
            }
            character != null || imageUrl.isNotBlank() -> {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .consumeWindowInsets(insets),
                    contentPadding = PaddingValues(
                            top = insets.calculateTopPadding(),
                            bottom = insets.calculateBottomPadding() + 24.dp,
                        ),
                    verticalArrangement = Arrangement.spacedBy(20.dp),
                ) {
                    item(key = "image") {
                        CharacterImage(
                            imageUrl,
                            if (character != null) stringResource(R.string.character_portrait, character.name)
                            else stringResource(R.string.character_image),
                            Modifier
                                .fillMaxWidth()
                                .aspectRatio(1f),
                            characterId = character?.id ?: state.characterId,
                        )
                    }
                    if (state.isLoading) {
                        item(key = "loading") {
                            Box(
                                Modifier.fillMaxWidth().padding(24.dp),
                                contentAlignment = Alignment.Center,
                            ) {
                                CircularProgressIndicator()
                            }
                        }
                    }
                    if (error != null) {
                        item(key = "error") {
                            ErrorState(
                                error = error,
                                onRetry = { onEvent(CharacterDetailsEvent.Retry) },
                                modifier = Modifier.fillMaxWidth().padding(24.dp),
                            )
                        }
                    }
                    if (character != null) {
                        item(key = "name") {
                            Text(
                                character.name,
                                style = MaterialTheme
                                    .typography.headlineMedium,
                                modifier = Modifier
                                    .padding(horizontal = 20.dp)
                                    .semantics { heading() },
                            )
                        }
                        item(key = "species") {
                            DetailField(
                                stringResource(R.string.species),
                                character.species
                            )
                        }
                        item(key = "status") {
                            DetailField(
                                stringResource(R.string.status),
                                character.status
                            )
                        }
                        item(key = "origin") {
                            DetailField(
                                stringResource(R.string.origin),
                                character.origin.name
                            )
                        }
                        if (character.type.isNotBlank()) {
                            item(key = "type") {
                                DetailField(
                                    stringResource(R.string.type),
                                    character.type
                                )
                            }
                        }
                        item(key = "created") {
                            DetailField(
                                stringResource(R.string.created),
                                character.created.toDisplayCreatedDate()
                                    ?: stringResource(R.string.unknown_date),
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun DetailField(label: String, value: String) {
    Column(
        Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
            .semantics(mergeDescendants = true) {},
        verticalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        Text(
            label,
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.primary,
        )
        Text(
            value,
            style = MaterialTheme.typography.bodyLarge
        )
        HorizontalDivider(
            Modifier
                .padding(top = 10.dp)
        )
    }
}
