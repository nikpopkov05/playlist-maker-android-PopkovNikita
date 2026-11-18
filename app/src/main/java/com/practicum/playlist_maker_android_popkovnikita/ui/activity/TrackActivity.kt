package com.practicum.playlist_maker_android_popkovnikita.ui.activity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import com.practicum.playlist_maker_android_popkovnikita.ui.theme.PlaylistmakerandroidPopkovNikitaTheme
import com.practicum.playlist_maker_android_popkovnikita.ui.view_model.TrackViewModel

class TrackActivity : ComponentActivity() {
    private val viewModel: TrackViewModel by viewModels() // 1
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PlaylistmakerandroidPopkovNikitaTheme {
                viewModel // обращаемся к TrackViewModel, и в этот момент by viewModels() создаст экземпляр класса
            }
        }
    }
}