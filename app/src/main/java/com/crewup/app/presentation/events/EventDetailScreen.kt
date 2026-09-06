package com.crewup.app.presentation.screens.events

import androidx.compose.foundation.background
import androidx.navigation.NavController
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.crewup.app.presentation.components.BottomNavBar
import com.crewup.app.presentation.theme.Black
import com.crewup.app.presentation.theme.Gray100
import com.crewup.app.presentation.theme.Gray200
import com.crewup.app.presentation.theme.Gray400
import com.crewup.app.presentation.theme.Gray600

@Composable
fun EventDetailScreen(navController: NavController) { // Добавили параметр
    Scaffold(
        bottomBar = {
            BottomNavBar(
                currentRoute = "events",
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
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            item {
                EventHeroHeader()
            }
            item {
                Column(modifier = Modifier.padding(20.dp)) {
                    EventInfoRow()

                    Spacer(modifier = Modifier.height(32.dp))

                    Text(
                        text = "О мероприятии",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Black
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "Присоединяйтесь к местному дизайнерскому сообществу для глубокого погружения в минималистичные UI-паттерны и будущее интерактивного дизайна. Мы проводим уютный вечер коротких докладов и нетворкинга для опытных креативщиков. Количество мест ограничено для поддержания высокого качества общения.",
                        fontSize = 16.sp,
                        color = Gray600,
                        lineHeight = 24.sp
                    )

                    Spacer(modifier = Modifier.height(24.dp))
                    OrganizerCard()

                    Spacer(modifier = Modifier.height(32.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Bottom
                    ) {
                        Text(text = "Кто идет", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Black)
                        Text(text = "42 участников", fontSize = 14.sp, color = Gray600)
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                    AttendeesRow()

                    Spacer(modifier = Modifier.height(24.dp))
                    FeaturesGrid()

                    Spacer(modifier = Modifier.height(32.dp))
                }
            }
        }
    }
}

@Composable
fun EventHeroHeader() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(280.dp)
            .background(Black) // В будущем здесь будет загружаться фото через Coil
    ) {
        // Темный градиент снизу, чтобы текст читался лучше
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(Color.Transparent, Black.copy(alpha = 0.8f)),
                        startY = 300f
                    )
                )
        )

        // Верхние кнопки (Назад, Поделиться, Уведомления)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 48.dp, start = 16.dp, end = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            IconButton(onClick = { /* TODO */ }) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Назад", tint = Color.White)
            }
            Row {
                IconButton(onClick = { /* TODO */ }) {
                    Icon(Icons.Outlined.Share, contentDescription = "Поделиться", tint = Color.White)
                }
                IconButton(onClick = { /* TODO */ }) {
                    Icon(Icons.Outlined.Notifications, contentDescription = "Уведомления", tint = Color.White)
                }
            }
        }

        // Текстовый блок поверх фото
        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(20.dp)
        ) {
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(6.dp))
                    .background(Color.White.copy(alpha = 0.2f))
                    .border(1.dp, Color.White.copy(alpha = 0.3f), RoundedCornerShape(6.dp))
                    .padding(horizontal = 8.dp, vertical = 4.dp)
            ) {
                Text(
                    text = "DESIGNER MEETUP",
                    color = Color.White,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 0.5.sp
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Ночной креативный\nсинк",
                color = Color.White,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                lineHeight = 34.sp
            )
        }
    }
}

@Composable
fun EventInfoRow() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        InfoItem(icon = Icons.Outlined.CalendarToday, topText = "24 окт", bottomText = "2024")
        InfoItem(icon = Icons.Outlined.Schedule, topText = "20:00 -", bottomText = "23:00")
        InfoItem(icon = Icons.Outlined.LocationOn, topText = "The Loft,", bottomText = "NY")
    }
}

@Composable
fun InfoItem(icon: ImageVector, topText: String, bottomText: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(icon, contentDescription = null, tint = Gray600, modifier = Modifier.size(24.dp))
        Spacer(modifier = Modifier.width(8.dp))
        Column {
            Text(text = topText, fontSize = 14.sp, fontWeight = FontWeight.Medium, color = Black)
            Text(text = bottomText, fontSize = 14.sp, fontWeight = FontWeight.Medium, color = Black)
        }
    }
}

@Composable
fun OrganizerCard() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, Gray200, RoundedCornerShape(24.dp))
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(48.dp)
                .clip(CircleShape)
                .background(Gray200)
        )
        Spacer(modifier = Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(text = "Маркус Торн", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Black)
            Text(text = "Креативный директор\n@CrewUp", fontSize = 12.sp, color = Gray600, lineHeight = 16.sp)
        }
        OutlinedButton(
            onClick = { /* TODO */ },
            shape = RoundedCornerShape(20.dp),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 0.dp),
            modifier = Modifier.height(36.dp)
        ) {
            Text("Подписаться", color = Black, fontSize = 14.sp)
        }
    }
}

@Composable
fun AttendeesRow() {
    Row(verticalAlignment = Alignment.CenterVertically) {
        // Перекрывающиеся аватары
        val overlapOffset = (-12).dp
        Row {
            for (i in 0..3) {
                Box(
                    modifier = Modifier
                        .offset(x = overlapOffset * i)
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(if (i % 2 == 0) Gray400 else Gray600)
                        .border(2.dp, Color.White, CircleShape)
                )
            }
            // Кружок с остатком
            Box(
                modifier = Modifier
                    .offset(x = overlapOffset * 4)
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(Gray100)
                    .border(2.dp, Color.White, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(text = "+38", fontSize = 12.sp, fontWeight = FontWeight.Medium, color = Black)
            }
        }
    }
}

@Composable
fun FeaturesGrid() {
    Column {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            FeatureCard(
                modifier = Modifier.weight(1f),
                icon = Icons.Outlined.Restaurant,
                title = "Кейтеринг",
                subtitle = "Веганское меню и\nкрафтовые напитки"
            )
            FeatureCard(
                modifier = Modifier.weight(1f),
                icon = Icons.Outlined.Wifi,
                title = "Бесплатный вход",
                subtitle = "Скоростной Wi-Fi\nдля гостей"
            )
        }
        Spacer(modifier = Modifier.height(12.dp))

        // Широкая карточка с картой
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
                .background(Gray100)
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Icon(Icons.Outlined.Map, contentDescription = null, tint = Black, modifier = Modifier.size(24.dp))
                Spacer(modifier = Modifier.height(8.dp))
                Text(text = "Как добраться", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = Black)
                Spacer(modifier = Modifier.height(2.dp))
                Text(text = "5 мин пешком от вокзала", fontSize = 12.sp, color = Gray600)
            }

            // Заглушка под мини-карту
            Box(
                modifier = Modifier
                    .size(width = 80.dp, height = 60.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(Gray200)
            )
        }
    }
}

@Composable
fun FeatureCard(modifier: Modifier = Modifier, icon: ImageVector, title: String, subtitle: String) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(20.dp))
            .background(Gray100)
            .padding(16.dp)
    ) {
        Icon(icon, contentDescription = null, tint = Black, modifier = Modifier.size(24.dp))
        Spacer(modifier = Modifier.height(12.dp))
        Text(text = title, fontWeight = FontWeight.Bold, fontSize = 14.sp, color = Black)
        Spacer(modifier = Modifier.height(4.dp))
        Text(text = subtitle, fontSize = 12.sp, color = Gray600, lineHeight = 16.sp)
    }
}