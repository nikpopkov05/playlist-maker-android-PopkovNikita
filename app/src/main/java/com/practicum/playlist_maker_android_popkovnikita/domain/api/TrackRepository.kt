package com.practicum.playlist_maker_android_popkovnikita.domain.api

import com.practicum.playlist_maker_android_popkovnikita.domain.model.Track

interface TracksRepository {
    fun searchTracks(expression: String): List<Track>
    suspend fun loadSomeData(): List<Track>
    suspend fun loadTrackDetail(trackId: Long): Track  // новый метод
    suspend fun searchTracksContains(expression: String): List<Track>
}