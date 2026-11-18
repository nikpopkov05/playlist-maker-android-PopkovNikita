package com.practicum.playlist_maker_android_popkovnikita.data.network

import data.NetworkClient
import data.dto.BaseResponse
import data.dto.TrackSearchResponse

class RetrofitNetworkClient : NetworkClient {
    override fun doRequest(dto: Any): BaseResponse {
        return TrackSearchResponse(listOf())
    }
}