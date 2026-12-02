package com.practicum.playlist_maker_android_popkovnikita.data

import com.practicum.playlist_maker_android_popkovnikita.data.dto.TracksSearchRequest
import com.practicum.playlist_maker_android_popkovnikita.data.dto.TrackSearchResponse
import com.practicum.playlist_maker_android_popkovnikita.data.network.RetrofitNetworkClient
import com.practicum.playlist_maker_android_popkovnikita.domain.api.TracksRepository
import com.practicum.playlist_maker_android_popkovnikita.domain.model.Track
import kotlinx.coroutines.delay

class TracksRepositoryImpl(
    private val networkClient: NetworkClient
) : TracksRepository {

    override fun searchTracks(expression: String): List<Track> {
        val response = networkClient.doRequest(TracksSearchRequest(expression))
        if (response.resultCode == 200) { // успешный запрос
            return (response as TrackSearchResponse).results.map {
                val seconds = it.trackTimeMillis / 1000
                val minutes = seconds / 60
                val trackTime = "%02d".format(minutes) + ":" + "%02d".format(seconds - minutes * 60)
                Track(it.id, it.trackName, it.artistName, trackTime) }
        } else {
            return emptyList()
        }
    }

    override suspend fun searchTracksContains(expression: String): List<Track> {
        delay(3000)

        val tracks = listOf(
            Track(1L, "Yesterday (Remastered 2009)", "The Beatles", "02:05"),
            Track(2L, "Here Comes The Sun", "The Beatles", "03:07"),
            Track(3L, "No Reply", "The Beatles", "02:32"),
            Track(4L, "Let It Be", "The Beatles", "04:03"),
            Track(5L, "Girl", "The Beatles", "02:18"),
            Track(6L, "Michelle", "The Beatles", "02:47"),
            Track(7L, "Eleanor Rigby", "The Beatles", "03:18"),
            Track(8L, "Come Together", "The Beatles", "04:19")
        )

        return tracks.filter { track ->
            track.trackName.contains(expression, ignoreCase = true) ||
                    track.artistName.contains(expression, ignoreCase = true)
        }
    }

    override suspend fun loadSomeData(): List<Track> {
        delay(5000L)
        return emptyList()
    }

    override suspend fun loadTrackDetail(trackId: Long): Track {
        delay(3000L)  // симулируем задержку сети
        // Пока возвращаем тестовый трек
        return Track(
            id = trackId,
            trackName = "Test Track",
            artistName = "Test Artist",
            trackTime = "3:45"
        )
    }
}