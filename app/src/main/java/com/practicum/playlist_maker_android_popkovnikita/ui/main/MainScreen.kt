package com.practicum.playlist_maker_android_popkovnikita

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.practicum.playlist_maker_android_popkovnikita.ui.theme.yandexSansFamily

data class MenuItem(
    val icon: ImageVector?,
    val title: String,
    val onClick: () -> Unit
)

@Composable
fun MainScreen(
    onSearchClick: () -> Unit,
    onMediaClick: () -> Unit,
    onSettingsClick: () -> Unit,
    onAgreementClick: () -> Unit
) {
    val menuItems = listOf(
        MenuItem(
            icon = Icons.Default.Search,
            title = "Поиск",
            onClick = onSearchClick
        ),
        MenuItem(
            icon = Icons.Default.List,
            title = "Медиатека",
            onClick = onMediaClick
        ),
        MenuItem(
            icon = Icons.Default.Settings,
            title = "Настройки",
            onClick = onSettingsClick
        ),
        MenuItem(
            icon = Icons.Default.Info,
            title = "Пользовательское соглашение",
            onClick = onAgreementClick
        )
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF3729E7))
    ) {
        // Фирменная шапка
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            contentAlignment = Alignment.CenterStart
        ) {
            Text(
                text = "Playlist Maker",
                fontFamily = yandexSansFamily,
                fontWeight = FontWeight.Medium,
                fontSize = 22.sp,
                color = Color.White,
                modifier = Modifier.padding(start = 16.dp)
            )
        }

        // Скруглённая область с пунктами меню
        Surface(
            modifier = Modifier.fillMaxSize(),
            shape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp),
            color = MaterialTheme.colorScheme.background
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(vertical = 8.dp)
            ) {
                for (item in menuItems) {
                    MenuItemRow(item = item)
                }
            }
        }
    }
}

@Composable
fun MenuItemRow(item: MenuItem) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { item.onClick() }
            .padding(horizontal = 16.dp, vertical = 20.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (item.icon != null) {
            Icon(
                imageVector = item.icon,
                contentDescription = item.title,
                tint = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.size(24.dp)
            )
            Spacer(modifier = Modifier.width(16.dp))
        }
        Text(
            text = item.title,
            fontFamily = yandexSansFamily,
            fontWeight = FontWeight.Medium,
            fontSize = 18.sp,
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier.weight(1f)
        )
        Icon(
            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
            contentDescription = null,
            tint = Color.Gray,
            modifier = Modifier.size(24.dp)
        )
    }
}