package com.practicum.playlist_maker_android_popkovnikita.ui.view_model

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.practicum.playlist_maker_android_popkovnikita.MyApplication
import com.practicum.playlist_maker_android_popkovnikita.domain.api.TracksRepository
import com.practicum.playlist_maker_android_popkovnikita.domain.model.Track
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch


class TrackViewModel(
    private val repository: TracksRepository // Передаём репозиторий, а не интерактор
) : ViewModel() {

    // Состояния экрана
    sealed class TrackScreenState {
        object Initial : TrackScreenState()   // начальное состояние, ждём действия пользователя
        object Loading : TrackScreenState()   // идёт загрузка
        data class Content(val track: Track) : TrackScreenState()  // данные загружены
        data class Error(val message: String) : TrackScreenState()
    }
    private var _loadingStateFlow = MutableStateFlow(true)
    fun getLoadingStateFlow(): StateFlow<Boolean> = _loadingStateFlow.asStateFlow()

    init {
        viewModelScope.launch {
            // В будущем мы могли бы использовать реальные данные из data для отображения на экране
            _loadingStateFlow.value = false
        }
    }

    private val _screenState = MutableStateFlow<TrackScreenState>(TrackScreenState.Initial)
    val screenState: StateFlow<TrackScreenState> = _screenState.asStateFlow()

    fun loadTrack(trackId: Long) {
        viewModelScope.launch {
            try {
                val track = repository.loadTrackDetail(trackId)
                _screenState.value = TrackScreenState.Content(track)
            } catch (e: Exception) {
                _screenState.value = TrackScreenState.Error(message = "Не удалось загрузить трек")
            }
        }
    }
}