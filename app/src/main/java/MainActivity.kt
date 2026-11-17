package com.practicum.playlist_maker_android_popkovnikita
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.practicum.playlist_maker_android_popkovnikita.ui.theme.PlaylistmakerandroidPopkovNikitaTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PlaylistmakerandroidPopkovNikitaTheme() {
                PlaylistHost()
            }
        }
    }
}