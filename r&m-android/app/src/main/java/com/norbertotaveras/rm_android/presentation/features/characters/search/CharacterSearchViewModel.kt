package com.norbertotaveras.rm_android.presentation.features.characters.search

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.cachedIn
import com.norbertotaveras.rm_android.domain.character.usecase.SearchCharactersUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
@OptIn(ExperimentalCoroutinesApi::class)
class CharacterSearchViewModel @Inject constructor(
    private val searchCharactersUseCase: SearchCharactersUseCase,
    private val savedStateHandle: SavedStateHandle,
) : ViewModel() {
    private val _state = MutableStateFlow(CharacterSearchUiState(query = savedStateHandle[QUERY_KEY] ?: ""))
    val state: StateFlow<CharacterSearchUiState> = _state.asStateFlow()

    private val _effect = MutableSharedFlow<CharacterSearchEffect>()
    val effect: SharedFlow<CharacterSearchEffect> = _effect.asSharedFlow()

    val characters = state
            .map { it.query }
            .distinctUntilChanged()
            .flatMapLatest { query -> searchCharactersUseCase(name = query) }
            .cachedIn(viewModelScope)

    fun onEvent(event: CharacterSearchEvent) {
        when (event) {
            is CharacterSearchEvent.QueryChanged -> onQueryChanged(event.query)
            is CharacterSearchEvent.CharacterSelected -> onCharacterSelected(event.id, event.imageUrl)
        }
    }

    private fun onQueryChanged(query: String) {
        savedStateHandle[QUERY_KEY] = query
        _state.update { it.copy(query = query) }
    }

    private fun onCharacterSelected(characterId: Int, imageUrl: String) {
        if (characterId <= 0) return
        viewModelScope.launch {
            _effect.emit(CharacterSearchEffect.OpenCharacter(characterId, imageUrl))
        }
    }

    companion object {
        const val QUERY_KEY = "character_query"
    }
}
