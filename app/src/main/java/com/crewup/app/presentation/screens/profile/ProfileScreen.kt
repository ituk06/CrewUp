package com.crewup.app.presentation.screens.profile

import androidx.compose.ui.draw.drawBehind
import androidx.navigation.NavController
import com.crewup.app.presentation.theme.Gray800
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.ChatBubbleOutline
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.crewup.app.presentation.components.BottomNavBar
import com.crewup.app.presentation.theme.Black
import com.crewup.app.presentation.theme.Gray100
import com.crewup.app.presentation.theme.Gray200
import com.crewup.app.presentation.theme.Gray400
import com.crewup.app.presentation.theme.Gray600

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun ProfileScreen(navController: NavController) { // Добавили параметр
    Scaffold(
        topBar = {
            // ... (TopAppBar оставляем без изменений)
        },
        bottomBar = {
            BottomNavBar(
                currentRoute = "profile",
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
                .padding(horizontal = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            item {
                Spacer(modifier = Modifier.height(16.dp))
                ProfileHeader()
                Spacer(modifier = Modifier.height(24.dp))
                InterestsTags()
                Spacer(modifier = Modifier.height(32.dp))
            }

            item {
                SectionHeader(title = "Мои события", subtitle = "3 активно")
                Spacer(modifier = Modifier.height(16.dp))
                MyEventCard(
                    icon = Icons.Default.Palette,
                    title = "Вечерний скетчинг в парке",
                    date = "14 Октября, 18:30"
                )
                Spacer(modifier = Modifier.height(16.dp))
                MyEventCard(
                    icon = Icons.Default.DirectionsRun,
                    title = "Утренняя пробежка (Лужники)",
                    date = "16 Октября, 08:00"
                )
                Spacer(modifier = Modifier.height(32.dp))
            }

            item {
                SectionHeader(title = "Достижения", subtitle = null)
                Spacer(modifier = Modifier.height(16.dp))
                AchievementsStats()
                Spacer(modifier = Modifier.height(16.dp))
                ActiveOrganizerBanner()
                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    }
}

@Composable
fun ProfileHeader() {
    Box(contentAlignment = Alignment.BottomEnd) {
        // Заглушка для фото профиля
        Box(
            modifier = Modifier
                .size(120.dp)
                .clip(CircleShape)
                .background(Gray200)
        )

        // Кнопка редактирования (карандаш)
        Box(
            modifier = Modifier
                .offset(x = (-8).dp, y = (-8).dp)
                .size(32.dp)
                .clip(CircleShape)
                .background(Black)
                .border(2.dp, Color.White, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.Edit,
                contentDescription = "Редактировать",
                tint = Color.White,
                modifier = Modifier.size(16.dp)
            )
        }
    }

    Spacer(modifier = Modifier.height(16.dp))
    Text(text = "Артур, 20", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Black)

    Spacer(modifier = Modifier.height(4.dp))
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(Icons.Default.LocationOn, contentDescription = null, tint = Gray400, modifier = Modifier.size(16.dp))
        Spacer(modifier = Modifier.width(4.dp))
        Text(text = "Астана", color = Gray600, fontSize = 14.sp)
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun InterestsTags() {
    val tags = listOf("Дизайн", "Технологии", "Бег", "Кофе")

    FlowRow(
        horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        tags.forEach { tag ->
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(20.dp))
                    .background(Gray100)
                    .padding(horizontal = 20.dp, vertical = 10.dp)
            ) {
                Text(text = tag, color = Gray800, fontSize = 14.sp)
            }
        }
    }
}

@Composable
fun SectionHeader(title: String, subtitle: String?) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Bottom
    ) {
        Text(text = title, fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Black)
        if (subtitle != null) {
            Text(text = subtitle, fontSize = 14.sp, color = Gray400)
        }
    }
}

@Composable
fun MyEventCard(icon: androidx.compose.ui.graphics.vector.ImageVector, title: String, date: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(Gray100),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(icon, contentDescription = null, tint = Black)
                }
                Spacer(modifier = Modifier.width(16.dp))
                Column {
                    Text(text = title, fontWeight = FontWeight.SemiBold, fontSize = 16.sp, color = Black)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(text = date, fontSize = 14.sp, color = Gray600)
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Button(
                    onClick = { },
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Black),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("Открыть встречу", color = Color.White, fontSize = 14.sp)
                }

                OutlinedIconButton(
                    onClick = { },
                    modifier = Modifier.size(48.dp),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Icon(Icons.Outlined.ChatBubbleOutline, contentDescription = "Чат", tint = Black)
                }
            }
        }
    }
}

@Composable
fun AchievementsStats() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        StatCard(modifier = Modifier.weight(1f), number = "24", label = "посетил", isDark = false)
        StatCard(modifier = Modifier.weight(1f), number = "8", label = "создал", isDark = false)
        StatCard(modifier = Modifier.weight(1f), number = "4.9", label = "РЕЙТИНГ", isDark = true)
    }
}

@Composable
fun StatCard(modifier: Modifier = Modifier, number: String, label: String, isDark: Boolean) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(20.dp))
            .background(if (isDark) Black else Gray100)
            .padding(vertical = 16.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = number,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = if (isDark) Color.White else Black
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = label.uppercase(),
                fontSize = 10.sp,
                fontWeight = FontWeight.Medium,
                color = if (isDark) Gray400 else Gray600
            )
        }
    }
}

@Composable
fun ActiveOrganizerBanner() {
    val stroke = Stroke(
        width = 2f,
        pathEffect = PathEffect.dashPathEffect(floatArrayOf(15f, 15f), 0f)
    )

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .drawBehind {
                drawRoundRect(
                    color = Gray200,
                    style = stroke,
                    cornerRadius = androidx.compose.ui.geometry.CornerRadius(20.dp.toPx())
                )
            }
            .padding(20.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.EmojiEvents, contentDescription = "Награда", tint = Gray400, modifier = Modifier.size(32.dp))
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(text = "Активный организатор", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Black)
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Создайте еще 2 встречи для нового уровня",
                    fontSize = 14.sp,
                    color = Gray600,
                    lineHeight = 20.sp
                )
            }
        }
    }
}