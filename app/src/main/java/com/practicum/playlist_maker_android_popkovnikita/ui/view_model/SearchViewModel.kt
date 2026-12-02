package com.practicum.playlist_maker_android_popkovnikita.ui.view_model

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.practicum.playlist_maker_android_popkovnikita.Creator
import com.practicum.playlist_maker_android_popkovnikita.MainActivity
import com.practicum.playlist_maker_android_popkovnikita.domain.api.TracksRepository
import com.practicum.playlist_maker_android_popkovnikita.domain.model.Track
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.io.IOException


class SearchViewModel(
    private val tracksRepository: TracksRepository
) : ViewModel() {
    private val _searchScreenState = MutableStateFlow<SearchState>(SearchState.Initial)
    val searchScreenState  = _searchScreenState.asStateFlow()

    fun search(whatSearch: String) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                _searchScreenState.update { SearchState.Searching }
                val list = tracksRepository.searchTracksContains(expression = whatSearch)
                _searchScreenState.update { SearchState.Success(list) }
            } catch (e: Exception) {
                _searchScreenState.update { SearchState.Fail(e.message ?: "Ошибка поиска") }
            }
        }
    }

    fun clearSearch() {
        _searchScreenState.value = SearchState.Initial
    }


    companion object {
        fun getViewModelFactory(activity: MainActivity): ViewModelProvider.Factory =
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return SearchViewModel(Creator.getTracksRepository()) as T
                }
            }
        }
    }



sealed class SearchState {
    object Initial: SearchState() // Первоначальное состояние экрана
    object Searching: SearchState() // Состояние экрана при начале поиска
    data class Success(val list: List<Track>): SearchState() // Состояние экрана при успешном завершении поиска
    data class Fail(val error: String): SearchState() // Состояние экрана, если при запросе к серверу произошла ошибка
}