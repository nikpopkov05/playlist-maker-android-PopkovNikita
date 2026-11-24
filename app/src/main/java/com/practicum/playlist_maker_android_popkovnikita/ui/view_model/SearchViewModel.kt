package com.practicum.playlist_maker_android_popkovnikita.ui.view_model

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.practicum.playlist_maker_android_popkovnikita.MyApplication
import androidx.lifecycle.viewmodel.CreationExtras
import com.practicum.playlist_maker_android_popkovnikita.domain.api.TracksRepository
import com.practicum.playlist_maker_android_popkovnikita.domain.model.Track
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class SearchViewModel(
    private val trackRepository: TracksRepository
) : ViewModel() {
    private val _searchScreenState = MutableStateFlow<SearchState>(SearchState.Initial)
    val searchScreenState = _searchScreenState.asStateFlow()

    fun searchTracks(query: String) {
        viewModelScope.launch {
            _searchScreenState.value = SearchState.Searching
            try {
                val result = trackRepository.searchTracksContains(query)
                if (result.isNotEmpty()) {
                    _searchScreenState.value = SearchState.Success(result)
                } else {
                    _searchScreenState.value = SearchState.Fail("Ничего не найдено")
                }
            } catch (e: Exception) {
                _searchScreenState.value = SearchState.Fail("Ошибка при поиске: ${e.message}")
            }
        }
    }

    fun clearSearch() {
        _searchScreenState.value = SearchState.Initial
    }

}
sealed class SearchState {
    object Initial: SearchState() // Состояние экрана при первой загрузке
    object Searching: SearchState() // Состояние экрана при начале поиска
    data class Success(val foundList: List<Track>) : SearchState() // Состояние экрана при успешном завершении поиска
    data class Fail(val error: String): SearchState() // Состояние экрана, если при запросе к серверу произошла ошибка
}