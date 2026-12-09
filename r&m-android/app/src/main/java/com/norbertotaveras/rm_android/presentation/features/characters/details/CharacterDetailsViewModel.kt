package com.norbertotaveras.rm_android.presentation.features.characters.details

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.norbertotaveras.rm_android.domain.character.usecase.GetCharacterUseCase
import com.norbertotaveras.rm_android.presentation.navigation.RickAndMortyDestinations
import com.norbertotaveras.rm_android.presentation.sharing.CharacterShareManager
import com.norbertotaveras.rm_android.presentation.ui.extensions.toUiError
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.Job
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class CharacterDetailsViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val getCharacterUseCase: GetCharacterUseCase,
    private val shareManager: CharacterShareManager,
) : ViewModel() {
    private val characterId: Int = checkNotNull(savedStateHandle[RickAndMortyDestinations.CHARACTER_ID_ARG])
    private val _state = MutableStateFlow(CharacterDetailsUiState(
        characterId = characterId,
        previewImageUrl = savedStateHandle[RickAndMortyDestinations.CHARACTER_IMAGE_ARG] ?: "",
    ))
    val state: StateFlow<CharacterDetailsUiState> = _state.asStateFlow()
    private val _effect = MutableSharedFlow<CharacterDetailsEffect>()
    val effect: SharedFlow<CharacterDetailsEffect> = _effect.asSharedFlow()
    private var loadJob: Job? = null

    init {
        loadCharacter()
    }

    fun onEvent(event: CharacterDetailsEvent) {
        when (event) {
            CharacterDetailsEvent.Retry -> loadCharacter()
            CharacterDetailsEvent.Share -> shareCharacter()
            CharacterDetailsEvent.Back ->
                viewModelScope.launch {
                    _effect.emit(CharacterDetailsEffect.NavigateBack)
                }
        }
    }

    private fun shareCharacter() {
        val character = _state.value.character ?: return
        if (_state.value.isSharing) return
        _state.update { it.copy(isSharing = true) }
        viewModelScope.launch {
            try {
                _effect.emit(CharacterDetailsEffect.ShareCharacter(shareManager.prepare(character)))
            } catch (cancelled: CancellationException) {
                throw cancelled
            } catch (_: Exception) {
                _effect.emit(CharacterDetailsEffect.ShowShareError)
            } finally {
                _state.update { it.copy(isSharing = false) }
            }
        }
    }

    private fun loadCharacter() {
        if (loadJob?.isActive == true)
            return

        loadJob = viewModelScope.launch {
            _state.update {
                it.copy(isLoading = true, error = null)
            }
            val result = getCharacterUseCase(id = characterId)
            result.fold(
                onSuccess = { character ->
                    _state.update {
                        it.copy(
                            character = character,
                            isLoading = false
                        )
                    }
                },
                onFailure = { error ->
                    _state.update {
                        it.copy(isLoading = false, error = error.toUiError())
                    }
                },
            )
        }
    }
}
