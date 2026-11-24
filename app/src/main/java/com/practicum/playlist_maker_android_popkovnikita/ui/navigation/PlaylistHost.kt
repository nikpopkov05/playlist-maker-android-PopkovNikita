package com.practicum.playlist_maker_android_popkovnikita
import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.google.gson.Gson
import com.practicum.playlist_maker_android_popkovnikita.domain.model.Track
import com.practicum.playlist_maker_android_popkovnikita.ui.view_model.SearchViewModel

enum class Screen(val route: String) {
    MAIN("main"),
    SEARCH("search"),
    SETTINGS("settings"),

    DETAILS(route = "details/{trackJson}")
}

@Composable
fun PlaylistHost(
    modifier: Modifier = Modifier,
    startDestination: String = "main",
    navController: NavHostController,
    gson: Gson,
    searchViewModel: SearchViewModel
) {

    NavHost(
        navController = navController,
        startDestination = Screen.MAIN.route
    ) {
        composable(Screen.MAIN.route) {
            val context = LocalContext.current
            MainScreen(
                onSearchClick = {
                    navController.navigate(Screen.SEARCH.route)
                },
                onMediaClick = {
                    // Переход на Медиатеку (заглушка)
                },
                onSettingsClick = {
                    navController.navigate(Screen.SETTINGS.route)
                },
                onAgreementClick = {
                    val agreementIntent = Intent(
                        Intent.ACTION_VIEW,
                        Uri.parse("https://yandex.ru/legal/practicum_offer/")
                    )
                    context.startActivity(agreementIntent)
                }
            )
        }
        composable(route = Screen.SEARCH.route) {
            SearchScreen(
                searchViewModel = searchViewModel,
                navigateToDetailScreen = { track ->
                    val trackJson = gson.toJson(track)
                    navController.navigate("details/$trackJson")
                },
                navigateBack = { navController.popBackStack() }
            )
        }
        composable(route = "details/{trackJson}") { backStackEntry ->
            val trackJson = backStackEntry.arguments?.getString("trackJson")
            if (trackJson != null) {
                val track = gson.fromJson(trackJson, Track::class.java)
                DetailsScreen(track = track)
            }
        }
    }
}
@Composable
fun DetailsScreen(track: Track) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(text = "${track.trackName} — ${track.artistName}")
    }
}
