package com.practicum.playlist_maker_android_popkovnikita

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.google.gson.Gson
import com.practicum.playlist_maker_android_popkovnikita.ui.theme.PlaylistmakerandroidPopkovNikitaTheme
import com.practicum.playlist_maker_android_popkovnikita.ui.view_model.SearchViewModel

class MainActivity : ComponentActivity() {
    private val searchViewModel by viewModels<SearchViewModel> {
        SearchViewModel.getViewModelFactory(this)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PlaylistmakerandroidPopkovNikitaTheme {
                val navController = rememberNavController()
                val gson = remember { Gson() }

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    PlaylistHost(
                        modifier = Modifier.padding(innerPadding),
                        startDestination = Screen.MAIN.route,
                        navController = navController,
                        gson = gson,
                        searchViewModel = searchViewModel
                    )
                }
            }
        }
    }
}

class SearchActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // Временный текст для проверки экрана
            Text(text = "Поиск")
        }
    }
}

class SettingsActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // Временный текст для проверки экрана
            Text(text = "Настройки")
        }
    }
}