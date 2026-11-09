package com.practicum.playlist_maker_android_popkovnikita

import Track
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.QueueMusic
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.gson.Gson

val yandexSansFamily = FontFamily(
    Font(R.font.yandexsanstextregular, FontWeight.Normal),
    Font(R.font.yandexsanstextmedium, FontWeight.Medium)
)

val YandexTypography = Typography(
    bodyLarge = TextStyle(
        fontFamily = yandexSansFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp
    ),
    titleLarge = TextStyle(
        fontFamily = yandexSansFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 22.sp
    ),
    labelLarge = TextStyle(
        fontFamily = yandexSansFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 14.sp
    )
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val gson = Gson()
        val tracks = listOf(
            Track(1, trackName = "Звезда по имени Солнце", artistName = "группа Кино"),
            Track(2, trackName = "Плачу на техно", artistName = "CREAM SODA, XORR"),
            Track(3, trackName = "Astronaut In The Ocean", artistName = "Masked Wolf"),
        )
        setContent {
            MainScreen(gson = gson, tracks = tracks)
        }
    }
}

data class MenuItem(
    val title: String,
    val activityClass: Class<*>? = null,
    val imageVector: ImageVector,
    val navigate: () -> Unit
) {
    constructor(title: ImageVector, activityClass: Class<SearchActivity>, p2: Any, p3: Any) : this()
}

@Composable
fun MainScreen(gson: Gson, tracks: List<Track>) {
    val context = LocalContext.current

    val menuItems = listOf(
        MenuItem(Icons.Default.Search, activityClass = SearchActivity::class.java,,,),
        MenuItem(Icons.AutoMirrored.Filled.QueueMusic, title = "Плейлисты",), // Пока без экрана, вызовет Toast
        MenuItem(Icons.Default.FavoriteBorder, title = "Избранное",),
        MenuItem(
            Icons.Default.Settings,
            activityClass = SettingsActivity::class.java,,,
        )
    )

    // Главный контейнер на весь экран с белым/светлым фоном
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F5F5))
    ) {
        // 1. Синяя шапка приложения сверху
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
                .background(Color(0xFF3729E7)), // Фирменный синий цвет из макета (или твой оттенок)
            contentAlignment = Alignment.CenterStart
        ) {
            Text(
                text = "Playlist maker",
                fontFamily = yandexSansFamily, // <-- подставляем наш шрифт
                fontWeight = FontWeight.Medium,
                fontSize = 20.sp,
                color = Color.White
            )
        }

        // 2. Основное содержимое (список меню)
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            menuItems.forEachIndexed { index, item ->
                MenuItemRow(
                    item = item,
                    onClick = {
                        if (item.activityClass != null) {
                            val intent = Intent(context, item.activityClass)
                            context.startActivity(intent)
                        } else {
                            Toast.makeText(
                                context,
                                "Нажата кнопка \"${item.title}\"",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    }
                )
            }
        }
    }
}

@Composable
fun MenuItemRow(item: MenuItem, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = item.icon,
            contentDescription = item.title,
            tint = Color.Black,
            modifier = Modifier.size(24.dp)
        )
        Spacer(modifier = Modifier.width(16.dp))
        Text(
            text = item.title,
            fontSize = 16.sp,
            color = Color.Black,
            modifier = Modifier.weight(1f)
        )
        Icon(
            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
            contentDescription = null,
            tint = Color.Gray,
            modifier = Modifier.size(24.dp)
        )
    }
}