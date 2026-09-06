package com.crewup.app.presentation.screens.onboarding

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.crewup.app.presentation.theme.Black
import com.crewup.app.presentation.theme.Gray400
import com.crewup.app.presentation.theme.Gray600

@Composable
fun OnboardingScreen(
    onGetStarted: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "CrewUp",
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold,
            color = Black
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Заглушка для главного фото из макета
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(1f)
                .clip(RoundedCornerShape(24.dp))
                .background(Gray400)
        )

        Spacer(modifier = Modifier.height(32.dp))

        Text(
            text = "ОПЫТ",
            color = Gray600,
            fontSize = 12.sp,
            letterSpacing = 1.5.sp
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Найди событие",
            style = MaterialTheme.typography.displayLarge,
            textAlign = TextAlign.Center,
            color = Black
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Найди новых\nзнакомых",
            style = MaterialTheme.typography.headlineLarge,
            color = Gray400,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Собери свою компанию",
            style = MaterialTheme.typography.titleLarge,
            color = Gray400,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.weight(1f))

        Button(
            onClick = onGetStarted,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Black),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text(text = "Начать", color = Color.White, fontSize = 16.sp)
        }

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.clickable { onGetStarted() },
            horizontalArrangement = Arrangement.Center
        ) {
            Text(text = "Уже есть аккаунт? ", color = Gray600)
            Text(text = "Войти", fontWeight = FontWeight.Bold, color = Black)
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}