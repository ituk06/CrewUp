package com.crewup.app.presentation.screens.search

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.crewup.app.presentation.components.BottomNavBar
import com.crewup.app.presentation.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchScreen(navController: NavController) {
    var searchQuery by remember { mutableStateOf("") }
    val filters = listOf("Все", "Сегодня", "Завтра", "На выходных", "Бесплатно")
    var selectedFilter by remember { mutableStateOf(filters[0]) }

    Scaffold(
        bottomBar = {
            BottomNavBar(
                currentRoute = "search", // Делаем иконку лупы активной
                onNavigate = { route ->
                    navController.navigate(route) {
                        popUpTo(navController.graph.startDestinationId) { saveState = true }
                        launchSingleTop = true
                        restoreState = true
                    }
                }
            )
        },
        containerColor = Color.White
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            Spacer(modifier = Modifier.height(24.dp))

            // Заголовок экрана
            Text(
                text = "Поиск",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = Black,
                modifier = Modifier.padding(horizontal = 24.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Строка поиска с кнопкой фильтров
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                TextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = { Text("Найти событие, людей...", color = Gray400) },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = Gray600) },
                    modifier = Modifier.weight(1f),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Gray100,
                        unfocusedContainerColor = Gray100,
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent
                    ),
                    shape = RoundedCornerShape(16.dp),
                    singleLine = true
                )

                // Кнопка детальных фильтров
                Box(
                    modifier = Modifier
                        .size(56.dp) // Высота совпадает с TextField
                        .clip(RoundedCornerShape(16.dp))
                        .background(Black)
                        .clickable { /* TODO: Открыть шторку фильтров */ },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.Tune, contentDescription = "Фильтры", tint = Color.White)
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Горизонтальные быстрые теги
            Row(
                modifier = Modifier
                    .horizontalScroll(rememberScrollState())
                    .padding(horizontal = 24.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                filters.forEach { filter ->
                    val isSelected = filter == selectedFilter
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(20.dp))
                            .background(if (isSelected) Black else Gray100)
                            .clickable { selectedFilter = filter }
                            .padding(horizontal = 20.dp, vertical = 10.dp)
                    ) {
                        Text(
                            text = filter,
                            color = if (isSelected) Color.White else Gray600,
                            fontSize = 14.sp,
                            fontWeight = if (isSelected) FontWeight.Medium else FontWeight.Normal
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Результаты поиска
            Text(
                text = "Популярное сейчас",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Black,
                modifier = Modifier.padding(horizontal = 24.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            LazyColumn(
                modifier = Modifier.fillMaxWidth(),
                contentPadding = PaddingValues(horizontal = 24.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                item {
                    SearchResultCard(
                        title = "Мастер-класс по мобильной фотографии",
                        date = "Сегодня, 18:00",
                        price = "Бесплатно"
                    )
                }
                item {
                    SearchResultCard(
                        title = "Открытый микрофон: Stand Up",
                        date = "Завтра, 20:00",
                        price = "500 ₽"
                    )
                }
                item {
                    SearchResultCard(
                        title = "Книжный клуб: Обсуждение антиутопий",
                        date = "Сб, 14:00",
                        price = "Бесплатно"
                    )
                }
            }
        }
    }
}

// Компонент компактной карточки для списка поиска
@Composable
fun SearchResultCard(title: String, date: String, price: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(Color.White)
            .border(1.dp, Gray200, RoundedCornerShape(16.dp))
            .clickable { /* TODO: Перейти к событию */ }
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Заглушка для мини-картинки
        Box(
            modifier = Modifier
                .size(72.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(Gray100)
        )

        Spacer(modifier = Modifier.width(16.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(text = title, fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Black, maxLines = 2)
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(text = date, fontSize = 12.sp, color = Gray600)
                Text(
                    text = price,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (price == "Бесплатно") Color(0xFF4CAF50) else Black // Зеленый цвет для бесплатных
                )
            }
        }
    }
}