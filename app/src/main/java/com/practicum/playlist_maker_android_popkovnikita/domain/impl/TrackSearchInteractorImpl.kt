package com.practicum.playlist_maker_android_popkovnikita.domain.impl

import com.practicum.playlist_maker_android_popkovnikita.domain.model.Track
import com.practicum.playlist_maker_android_popkovnikita.domain.api.TrackSearchInteractor
import com.practicum.playlist_maker_android_popkovnikita.domain.api.TracksRepository

class TrackSearchInteractorImpl(private val repository: TracksRepository) : TrackSearchInteractor {

    override fun searchTracks(expression: String): List<Track> {
        return repository.searchTracks(expression)
    }

    suspend fun loadSomeData(): List<Track> {
        return repository.loadSomeData()
    }

}