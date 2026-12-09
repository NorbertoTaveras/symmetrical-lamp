package com.norbertotaveras.rm_android.presentation.navigation

import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionLayout
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.norbertotaveras.rm_android.presentation.features.characters.details.CharacterDetailsRoute
import com.norbertotaveras.rm_android.presentation.features.characters.search.CharacterSearchRoute

@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun RickAndMortyNavHost(modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    SharedTransitionLayout {
        val sharedTransitionScope = this
        NavHost(
            navController = navController,
            startDestination = RickAndMortyDestinations.CHARACTERS,
            modifier = modifier,
        ) {
            composable(RickAndMortyDestinations.CHARACTERS) {
                CompositionLocalProvider(
                    LocalCharacterImageTransitionScopes provides CharacterImageTransitionScopes(
                        sharedTransitionScope,
                        this,
                    )
                ) {
                    CharacterSearchRoute(
                        onOpenCharacter = { characterId, imageUrl ->
                            navController.navigate(
                                RickAndMortyDestinations.characterDetailsRoute(characterId, imageUrl)
                            ) {
                                launchSingleTop = true
                            }
                        }
                    )
                }
            }
            composable(
                route = RickAndMortyDestinations.CHARACTER_DETAILS_ROUTE,
                arguments =
                    listOf(
                        navArgument(RickAndMortyDestinations.CHARACTER_ID_ARG) {
                            type = NavType.IntType
                        },
                        navArgument(RickAndMortyDestinations.CHARACTER_IMAGE_ARG) {
                            type = NavType.StringType
                            defaultValue = ""
                        }
                    ),
            ) {
                CompositionLocalProvider(
                    LocalCharacterImageTransitionScopes provides CharacterImageTransitionScopes(
                        sharedTransitionScope,
                        this,
                    )
                ) {
                    CharacterDetailsRoute(onBackClick = { navController.navigateUp() })
                }
            }
        }
    }
}
