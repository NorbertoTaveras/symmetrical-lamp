package com.norbertotaveras.rm_android.presentation.features.characters.details

import android.content.ActivityNotFoundException
import android.content.Intent
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.norbertotaveras.rm_android.R
import kotlinx.coroutines.launch

@Composable
fun CharacterDetailsRoute(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: CharacterDetailsViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val shareErrorMessage = stringResource(R.string.error_share)
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    fun showShareError() {
        scope.launch {
            snackbarHostState.showSnackbar(shareErrorMessage)
        }
    }
    LaunchedEffect(viewModel, context, shareErrorMessage) {
        viewModel.effect.collect { effect ->
            when (effect) {
                CharacterDetailsEffect.NavigateBack -> onBackClick()
                is CharacterDetailsEffect.ShareCharacter -> {
                    try {
                        context.startActivity(Intent.createChooser(effect.content.toIntent(), null))
                    } catch (_: ActivityNotFoundException) {
                        showShareError()
                    } catch (_: SecurityException) {
                        showShareError()
                    }
                }
                CharacterDetailsEffect.ShowShareError -> showShareError()
            }
        }
    }
    CharacterDetailsScreen(
        modifier = modifier,
        state = state,
        onEvent = viewModel::onEvent,
        snackbarHost = { SnackbarHost(snackbarHostState) },
    )
}
