package com.practicum.playlist_maker_android_popkovnikita
import android.content.Intent
import android.net.Uri
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

enum class Screen(val route: String) {
    MAIN("main"),
    SEARCH("search"),
    SETTINGS("settings")
}

@Composable
fun PlaylistHost() {
    val navController = rememberNavController()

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
        composable(Screen.SEARCH.route) {
            SearchScreen(
                onBackClick = { navController.popBackStack() }
            )
        }
        composable(Screen.SETTINGS.route) {
            SettingsScreen(
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}
