package com.crewup.app.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.crewup.app.presentation.theme.Black

@Composable
fun BottomNavBar(
    currentRoute: String?,
    onNavigate: (String) -> Unit
) {
    NavigationBar(
        containerColor = Color.White,
        tonalElevation = 8.dp
    ) {
        NavigationBarItem(
            selected = currentRoute == "home",
            onClick = { onNavigate("home") },
            icon = { Icon(Icons.Default.Home, contentDescription = "Главная") },
            label = { Text("Главная") },
            colors = NavigationBarItemDefaults.colors(selectedIconColor = Black, indicatorColor = Color.Transparent)
        )
        NavigationBarItem(
            selected = currentRoute == "search",
            onClick = { onNavigate("search") },
            icon = { Icon(Icons.Default.Search, contentDescription = "Поиск") },
            label = { Text("Поиск") },
            colors = NavigationBarItemDefaults.colors(selectedIconColor = Black, indicatorColor = Color.Transparent)
        )

        // Центральная кнопка добавления
        NavigationBarItem(
            selected = false,
            onClick = { onNavigate("create") },
            icon = {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Создать",
                    tint = Color.White,
                    modifier = Modifier
                        .size(48.dp)
                        .background(color = Black, shape = CircleShape)
                        .padding(12.dp)
                )
            }
        )

        NavigationBarItem(
            selected = currentRoute == "events",
            onClick = { onNavigate("events") },
            icon = { Icon(Icons.Default.DateRange, contentDescription = "События") },
            label = { Text("События") },
            colors = NavigationBarItemDefaults.colors(selectedIconColor = Black, indicatorColor = Color.Transparent)
        )
        NavigationBarItem(
            selected = currentRoute == "profile",
            onClick = { onNavigate("profile") },
            icon = { Icon(Icons.Default.Person, contentDescription = "Профиль") },
            label = { Text("Профиль") },
            colors = NavigationBarItemDefaults.colors(selectedIconColor = Black, indicatorColor = Color.Transparent)
        )
    }
}