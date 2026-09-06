package com.crewup.app.presentation.screens.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.crewup.app.presentation.theme.Black
import com.crewup.app.presentation.theme.Gray100
import com.crewup.app.presentation.theme.Gray400
import com.crewup.app.presentation.theme.Gray600

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginScreen(
    onLoginSuccess: () -> Unit
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(24.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = "CrewUp", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Black)
            Text(text = "Помощь", color = Gray600, fontSize = 14.sp)
        }

        Spacer(modifier = Modifier.height(48.dp))

        Text(
            text = "С\nвозвращением",
            style = MaterialTheme.typography.displayLarge,
            lineHeight = 40.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth(),
            color = Black
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Присоединяйся к сообществу современных креаторов.",
            color = Gray600,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = { /* TODO Apple Sign In */ },
            modifier = Modifier.fillMaxWidth().height(56.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Black),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text("Продолжить через Apple", color = Color.White)
        }

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedButton(
            onClick = { /* TODO Google Sign In */ },
            modifier = Modifier.fillMaxWidth().height(56.dp),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text("Продолжить через Google", color = Black)
        }

        Spacer(modifier = Modifier.height(24.dp))

        Row(verticalAlignment = Alignment.CenterVertically) {
            HorizontalDivider(modifier = Modifier.weight(1f), color = Gray100)
            Text(" ИЛИ ПОЧТА ", color = Gray400, fontSize = 12.sp)
            HorizontalDivider(modifier = Modifier.weight(1f), color = Gray100)
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text("Электронная почта", fontSize = 14.sp, color = Gray600)
        Spacer(modifier = Modifier.height(8.dp))
        TextField(
            value = email,
            onValueChange = { email = it },
            placeholder = { Text("name@example.com", color = Gray400) },
            modifier = Modifier.fillMaxWidth(),
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Gray100,
                unfocusedContainerColor = Gray100,
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent
            ),
            shape = RoundedCornerShape(12.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Пароль", fontSize = 14.sp, color = Gray600)
            Text("Забыли?", fontSize = 14.sp, fontWeight = FontWeight.Medium, color = Black)
        }
        Spacer(modifier = Modifier.height(8.dp))
        TextField(
            value = password,
            onValueChange = { password = it },
            placeholder = { Text("••••••••", color = Gray400) },
            modifier = Modifier.fillMaxWidth(),
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Gray100,
                unfocusedContainerColor = Gray100,
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent
            ),
            shape = RoundedCornerShape(12.dp)
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = onLoginSuccess,
            modifier = Modifier.fillMaxWidth().height(56.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Black),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text("Войти в CrewUp", color = Color.White)
        }

        Spacer(modifier = Modifier.weight(1f))

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
            Text("Нет аккаунта? ", color = Gray600)
            Text("Зарегистрироваться", fontWeight = FontWeight.Bold, color = Black)
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Продолжая, вы соглашаетесь с Условиями использования и Политикой конфиденциальности.",
            fontSize = 12.sp,
            color = Gray400,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )
    }
}