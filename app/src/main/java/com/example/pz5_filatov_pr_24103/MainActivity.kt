package com.example.pz5_filatov_pr_24103

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pz5_filatov_pr_24103.ui.theme.Pz5_Filatov_PR24103Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Pz5_Filatov_PR24103Theme { // ← ИМЯ ТЕМЫ ИСПРАВЛЕНО
                TrainerHelpScreen()
            }
        }
    }
}

@Composable
fun SplashScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "FIT LIFE",
            fontSize = 36.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )
        Spacer(modifier = Modifier.height(32.dp))
        Image(
            painter = painterResource(id = R.drawable.logo), // ← ТВОЯ КАРТИНКА LOGO
            contentDescription = "Логотип",
            modifier = Modifier.size(150.dp)
        )
        Spacer(modifier = Modifier.height(32.dp))
        Text(
            text = "Тренируйся. Развивайся",
            fontSize = 18.sp,
            fontWeight = FontWeight.Medium,
            color = MaterialTheme.colorScheme.onBackground
        )
    }
}

@Composable
fun LoginScreen() {
    val isDarkTheme = MaterialTheme.colorScheme.background == Color(0xFF121212)
    val borderColor = if (isDarkTheme) Color.White else Color.Gray

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(40.dp))
        Image(
            painter = painterResource(id = R.drawable.logo), // ← ТВОЯ КАРТИНКА LOGO
            contentDescription = "Логотип",
            modifier = Modifier.size(80.dp)
        )
        Text(
            text = "FIT LIFE",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )
        Spacer(modifier = Modifier.height(32.dp))
        Text(
            text = "Вход в аккаунт",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )
        Spacer(modifier = Modifier.height(24.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, borderColor, RoundedCornerShape(8.dp))
        ) {
            OutlinedTextField(
                value = "",
                onValueChange = {},
                placeholder = { Text("Логин", color = Color.Gray) },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(8.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    unfocusedContainerColor = if (isDarkTheme) Color.Transparent else Color(0xFFD9D9D9),
                    focusedContainerColor = if (isDarkTheme) Color.Transparent else Color(0xFFD9D9D9),
                    unfocusedBorderColor = Color.Transparent,
                    focusedBorderColor = Color.Transparent
                )
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, borderColor, RoundedCornerShape(8.dp))
        ) {
            OutlinedTextField(
                value = "",
                onValueChange = {},
                placeholder = { Text("Пароль", color = Color.Gray) },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(8.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    unfocusedContainerColor = if (isDarkTheme) Color.Transparent else Color(0xFFD9D9D9),
                    focusedContainerColor = if (isDarkTheme) Color.Transparent else Color(0xFFD9D9D9),
                    unfocusedBorderColor = Color.Transparent,
                    focusedBorderColor = Color.Transparent
                )
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = { },
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            shape = RoundedCornerShape(8.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = if (isDarkTheme) Color(0xFFD9D9D9) else MaterialTheme.colorScheme.secondary
            )
        ) {
            Text(
                "Войти",
                color = Color.Black,
                fontSize = 18.sp
            )
        }
    }
}

@Composable
fun TrainerHelpScreen() {
    val menuItems = listOf(
        Pair("Управление расписанием", "Настройте дни и время ваших тренировок."),
        Pair("Планы тренировок", "Просмотрите готовые программы от тренера."),
        Pair("Контроль прогресса", "Следите за своими результатами и весом."),
        Pair("Задать вопрос тренеру", "Напишите сообщение и получите ответ.")
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = R.drawable.logo), // ← ТВОЯ КАРТИНКА LOGO
                contentDescription = "Логотип",
                modifier = Modifier.size(50.dp)
            )
            Spacer(modifier = Modifier.width(16.dp))
            Text("FIT LIFE", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onBackground)
        }

        Spacer(modifier = Modifier.height(24.dp))
        Text("Помощь тренера", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onBackground)
        Spacer(modifier = Modifier.height(24.dp))

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(menuItems) { item ->
                var isExpanded by remember { mutableStateOf(false) }

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { isExpanded = !isExpanded }
                        .animateContentSize(),
                    shape = RoundedCornerShape(8.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFFD9D9D9)
                    )
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = item.first,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.Black
                        )
                        if (isExpanded) {
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = item.second,
                                fontSize = 14.sp,
                                color = Color.DarkGray
                            )
                        }
                    }
                }
            }
        }
    }
}

@Preview(name = "Splash - Light", showBackground = true)
@Composable
fun SplashScreenLightPreview() {
    Pz5_Filatov_PR24103Theme(darkTheme = false) {
        SplashScreen()
    }
}

@Preview(name = "Login - Light", showBackground = true)
@Composable
fun LoginScreenLightPreview() {
    Pz5_Filatov_PR24103Theme(darkTheme = false) {
        LoginScreen()
    }
}

@Preview(name = "Login - Dark", showBackground = true, uiMode = android.content.res.Configuration.UI_MODE_NIGHT_YES)
@Composable
fun LoginScreenDarkPreview() {
    Pz5_Filatov_PR24103Theme(darkTheme = true) {
        LoginScreen()
    }
}

@Preview(name = "Trainer - Light", showBackground = true)
@Composable
fun TrainerHelpLightPreview() {
    Pz5_Filatov_PR24103Theme(darkTheme = false) {
        TrainerHelpScreen()
    }
}