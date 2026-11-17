package com.practicum.playlist_maker_android_popkovnikita
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.Text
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
class SearchActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // Временный текст для проверки экрана[cite: 13]
            Text(text = "Поиск")
        }
    }
}

class SettingsActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // Временный текст для проверки экрана[cite: 13]
            Text(text = "Настройки")
        }
    }
}