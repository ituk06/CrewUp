package com.crewup.app.presentation.screens.create

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.outlined.AddPhotoAlternate
import androidx.compose.material.icons.outlined.CalendarToday
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.Schedule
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
import com.crewup.app.presentation.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreateEventScreen(navController: NavController) {
    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var location by remember { mutableStateOf("") }
    var date by remember { mutableStateOf("") }
    var time by remember { mutableStateOf("") }

    val categories = listOf("Технологии", "Дизайн", "Спорт", "Искусство", "Музыка", "Еда")
    var selectedCategory by remember { mutableStateOf(categories[0]) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Новое событие", fontWeight = FontWeight.Bold, fontSize = 20.sp, color = Black) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Назад", tint = Black)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        },
        containerColor = Color.White
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 24.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            item { Spacer(modifier = Modifier.height(4.dp)) }

            // Фото обложки (заглушка для загрузки)
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(180.dp)
                        .clip(RoundedCornerShape(20.dp))
                        .background(Gray100)
                        .clickable { /* TODO: Открыть галерею (Image Picker) */ },
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(
                            imageVector = Icons.Outlined.AddPhotoAlternate,
                            contentDescription = null,
                            tint = Gray400,
                            modifier = Modifier.size(48.dp)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("Добавить обложку", color = Gray600, fontSize = 14.sp)
                    }
                }
            }

            // Название
            item {
                Text("Название", fontSize = 14.sp, color = Gray600)
                Spacer(modifier = Modifier.height(8.dp))
                CrewUpTextField(value = title, onValueChange = { title = it }, placeholder = "Коротко и ясно")
            }

            // Категория (горизонтальный скролл чипов)
            item {
                Text("Категория", fontSize = 14.sp, color = Gray600)
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    modifier = Modifier.horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    categories.forEach { category ->
                        val isSelected = category == selectedCategory
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(20.dp))
                                .background(if (isSelected) Black else Gray100)
                                .clickable { selectedCategory = category }
                                .padding(horizontal = 16.dp, vertical = 10.dp)
                        ) {
                            Text(
                                text = category,
                                color = if (isSelected) Color.White else Gray600,
                                fontSize = 14.sp,
                                fontWeight = if (isSelected) FontWeight.Medium else FontWeight.Normal
                            )
                        }
                    }
                }
            }

            // Дата и Время
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Дата", fontSize = 14.sp, color = Gray600)
                        Spacer(modifier = Modifier.height(8.dp))
                        CrewUpTextField(
                            value = date,
                            onValueChange = { date = it },
                            placeholder = "24 Окт",
                            trailingIcon = { Icon(Icons.Outlined.CalendarToday, null, tint = Gray400) }
                        )
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Время", fontSize = 14.sp, color = Gray600)
                        Spacer(modifier = Modifier.height(8.dp))
                        CrewUpTextField(
                            value = time,
                            onValueChange = { time = it },
                            placeholder = "19:00",
                            trailingIcon = { Icon(Icons.Outlined.Schedule, null, tint = Gray400) }
                        )
                    }
                }
            }

            // Место проведения
            item {
                Text("Место проведения", fontSize = 14.sp, color = Gray600)
                Spacer(modifier = Modifier.height(8.dp))
                CrewUpTextField(
                    value = location,
                    onValueChange = { location = it },
                    placeholder = "Название места или адрес",
                    trailingIcon = { Icon(Icons.Outlined.LocationOn, null, tint = Gray400) }
                )
            }

            // Описание
            item {
                Text("Описание", fontSize = 14.sp, color = Gray600)
                Spacer(modifier = Modifier.height(8.dp))
                TextField(
                    value = description,
                    onValueChange = { description = it },
                    placeholder = { Text("Расскажите, что будет на событии...", color = Gray400) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(140.dp),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Gray100,
                        unfocusedContainerColor = Gray100,
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent
                    ),
                    shape = RoundedCornerShape(12.dp)
                )
            }

            item {
                Spacer(modifier = Modifier.height(16.dp))
                Button(
                    onClick = { navController.popBackStack() }, // Пока просто закрываем форму и возвращаемся
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Black),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("Создать событие", color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                }
                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    }
}

// Вспомогательный компонент для одинаковых полей ввода
@Composable
fun CrewUpTextField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    trailingIcon: @Composable (() -> Unit)? = null
) {
    TextField(
        value = value,
        onValueChange = onValueChange,
        placeholder = { Text(placeholder, color = Gray400) },
        trailingIcon = trailingIcon,
        modifier = Modifier.fillMaxWidth(),
        colors = TextFieldDefaults.colors(
            focusedContainerColor = Gray100,
            unfocusedContainerColor = Gray100,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent
        ),
        shape = RoundedCornerShape(12.dp),
        singleLine = true
    )
}