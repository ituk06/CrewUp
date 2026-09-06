package com.crewup.app.presentation.screens.home

import androidx.compose.foundation.Image
import androidx.navigation.NavController
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.crewup.app.presentation.components.BottomNavBar
import com.crewup.app.presentation.theme.Black
import com.crewup.app.presentation.theme.BlueAccent
import com.crewup.app.presentation.theme.Gray100
import com.crewup.app.presentation.theme.Gray200
import com.crewup.app.presentation.theme.Gray600

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavController) { // Добавили параметр
    Scaffold(
        topBar = { HomeTopBar() },
        bottomBar = {
            BottomNavBar(
                currentRoute = "home",
                onNavigate = { route ->
                    // Умный переход, который не плодит копии экранов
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
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            item {
                FilterChipsRow()
            }

            item {
                FeaturedEventCard()
            }

            items(dummyEvents) { event ->
                RegularEventCard(event)
            }

            item {
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeTopBar() {
    TopAppBar(
        title = {
            Text(
                text = "CrewUp",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Black
            )
        },
        navigationIcon = {
            IconButton(onClick = { }) {
                Icon(Icons.Default.Menu, contentDescription = "Меню", tint = Black)
            }
        },
        actions = {
            IconButton(onClick = { }) {
                Icon(Icons.Outlined.Notifications, contentDescription = "Уведомления", tint = Black)
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
    )
}

@Composable
fun FilterChipsRow() {
    val chips = listOf("Все события", "Концерты", "Разговорные", "Спорт", "Выставки")
    var selectedChip by remember { mutableStateOf(chips[0]) }

    Row(
        modifier = Modifier.horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        chips.forEach { chip ->
            val isSelected = chip == selectedChip
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(20.dp))
                    .background(if (isSelected) Black else Gray100)
                    .padding(horizontal = 16.dp, vertical = 8.dp)
            ) {
                Text(
                    text = chip,
                    color = if (isSelected) Color.White else Gray600,
                    fontSize = 14.sp,
                    fontWeight = if (isSelected) FontWeight.Medium else FontWeight.Normal
                )
            }
        }
    }
}

@Composable
fun FeaturedEventCard() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(200.dp)
            .clip(RoundedCornerShape(24.dp))
            .background(Black) // В будущем здесь будет AsyncImage от Coil
            .padding(20.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(8.dp))
                    .background(BlueAccent)
                    .padding(horizontal = 8.dp, vertical = 4.dp)
            ) {
                Text(
                    text = "РЕКОМЕНДОВАНО",
                    color = Color.White,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Column {
                Text(
                    text = "Глобальный\nтехнологический саммит\n2024",
                    color = Color.White,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    lineHeight = 28.sp
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Завтра, 10:00 • 458 идут",
                    color = Gray200,
                    fontSize = 14.sp
                )
            }
        }
    }
}

@Composable
fun RegularEventCard(event: EventDummy) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Gray100),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
                    .background(Gray200) // Заглушка под картинку
            ) {
                Box(
                    modifier = Modifier
                        .padding(16.dp)
                        .align(Alignment.TopEnd)
                        .clip(RoundedCornerShape(12.dp))
                        .background(Color.White)
                        .padding(horizontal = 12.dp, vertical = 6.dp)
                ) {
                    Text(text = event.dateTag, fontWeight = FontWeight.Medium, fontSize = 14.sp)
                }
            }

            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = event.title,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Black
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "${event.location} • ${event.time}",
                    fontSize = 14.sp,
                    color = Gray600
                )

                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        // Заглушки для аватарок
                        Box(modifier = Modifier
                            .size(28.dp)
                            .clip(CircleShape)
                            .background(Color.Gray))
                        Box(modifier = Modifier
                            .size(28.dp)
                            .offset(x = (-8).dp)
                            .clip(CircleShape)
                            .background(Color.DarkGray))
                        Text(
                            text = "+${event.extraAttendees}  ${event.totalAttendees} идут",
                            color = Gray600,
                            fontSize = 12.sp,
                            modifier = Modifier.offset(x = (-4).dp)
                        )
                    }

                    Button(
                        onClick = { },
                        colors = ButtonDefaults.buttonColors(containerColor = Black),
                        shape = RoundedCornerShape(12.dp),
                        contentPadding = PaddingValues(horizontal = 24.dp, vertical = 0.dp),
                        modifier = Modifier.height(40.dp)
                    ) {
                        Text("Присоединиться", fontSize = 14.sp)
                    }
                }
            }
        }
    }
}

// Временная модель данных для верстки
data class EventDummy(
    val title: String,
    val dateTag: String,
    val location: String,
    val time: String,
    val extraAttendees: Int,
    val totalAttendees: Int
)

val dummyEvents = listOf(
    EventDummy("Джаз на крыше", "15 июля", "Grand Hotel Rooftop", "19:00", 10, 12),
    EventDummy("Философский кофе", "18 июля", "The Loft Studio", "10:30", 6, 8),
    EventDummy("Турнир по падел-теннису", "20 июля", "Urban Sports Arena", "09:00", 22, 24)
)