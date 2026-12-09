package com.norbertotaveras.rm_android.presentation.navigation

import androidx.compose.animation.AnimatedVisibilityScope
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionScope
import androidx.compose.runtime.Composable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier

@OptIn(ExperimentalSharedTransitionApi::class)
internal data class CharacterImageTransitionScopes(
    val sharedTransitionScope: SharedTransitionScope,
    val animatedVisibilityScope: AnimatedVisibilityScope,
)

internal val LocalCharacterImageTransitionScopes =
    staticCompositionLocalOf<CharacterImageTransitionScopes?> { null }

@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
internal fun Modifier.characterImageTransition(characterId: Int): Modifier {
    val scopes = LocalCharacterImageTransitionScopes.current ?: return this
    return with(scopes.sharedTransitionScope) {
        sharedElement(
            sharedContentState = rememberSharedContentState("character-image-$characterId"),
            animatedVisibilityScope = scopes.animatedVisibilityScope,
        )
    }
}
