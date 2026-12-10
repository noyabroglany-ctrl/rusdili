package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.*
import com.example.viewmodel.GameViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SurvivalModeScreen(
    viewModel: GameViewModel,
    onBack: () -> Unit
) {
    var score by remember { mutableStateOf(0) }
    var lives by remember { mutableStateOf(3) }
    var currentQuestionIndex by remember { mutableStateOf(0) }
    var selectedOption by remember { mutableStateOf<String?>(null) }
    var isSubmitted by remember { mutableStateOf(false) }

    val survivalQuestions = listOf(
        Triple("Книга лежит на ... (stol)", listOf("столе", "стол", "стола"), "столе"),
        Triple("У меня нет ... (kitap)", listOf("книги", "книгу", "книга"), "книги"),
        Triple("Я помогаю ... (eje)", listOf("маме", "маму", "мамы"), "маме"),
        Triple("Мы идем в ... (mekdep)", listOf("школу", "школе", "школы"), "школу"),
        Triple("Пишу ... (ruçka)", listOf("ручкой", "ручку", "ручке"), "ручкой")
    )

    val currentQ = survivalQuestions[currentQuestionIndex % survivalQuestions.size]

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Çydamlylyk Rejimi (Survival)", color = PrimaryGold, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = PrimaryGold)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = DarkSurface)
            )
        },
        containerColor = DarkBackground
    ) { padding ->
        if (lives <= 0) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(24.dp),
                contentAlignment = Alignment.Center
            ) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = DarkSurface),
                    shape = RoundedCornerShape(20.dp),
                    border = BorderStroke(2.dp, AccentRed)
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Icon(Icons.Default.SentimentVeryDissatisfied, contentDescription = null, tint = AccentRed, modifier = Modifier.size(64.dp))
                        Text("Oýun Gutardy!", color = AccentRed, fontWeight = FontWeight.Bold, fontSize = 22.sp)
                        Text("Toplanan balyňyz: $score", color = LightText, fontSize = 16.sp)
                        Button(
                            onClick = {
                                viewModel.addRewards(score * 10, score * 5)
                                onBack()
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = PrimaryGold)
                        ) {
                            Text("Netijäni ýazdyr we çyk", color = DarkBackground, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Favorite, contentDescription = null, tint = AccentRed)
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Jan: $lives", color = AccentRed, fontWeight = FontWeight.Bold)
                    }
                    Text("Bal: $score", color = PrimaryGold, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                }

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = DarkSurface),
                    shape = RoundedCornerShape(16.dp),
                    border = BorderStroke(1.dp, CardBorder)
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Text(text = "Sorag: ${currentQ.first}", color = LightText, fontWeight = FontWeight.Bold, fontSize = 18.sp)

                        currentQ.second.forEach { option ->
                            val isSelected = selectedOption == option
                            val isCorrect = option == currentQ.third
                            val btnColor = when {
                                !isSubmitted -> if (isSelected) MysticPurple else DarkSurfaceVariant
                                isCorrect -> AccentGreen
                                isSelected -> AccentRed
                                else -> DarkSurfaceVariant
                            }

                            Button(
                                onClick = { if (!isSubmitted) selectedOption = option },
                                modifier = Modifier.fillMaxWidth(),
                                colors = ButtonDefaults.buttonColors(containerColor = btnColor),
                                shape = RoundedCornerShape(10.dp)
                            ) {
                                Text(text = option, color = LightText, fontWeight = FontWeight.SemiBold, fontSize = 16.sp)
                            }
                        }

                        if (!isSubmitted) {
                            Button(
                                onClick = {
                                    if (selectedOption != null) {
                                        isSubmitted = true
                                        if (selectedOption == currentQ.third) {
                                            score++
                                        } else {
                                            lives--
                                        }
                                    }
                                },
                                modifier = Modifier.fillMaxWidth(),
                                enabled = selectedOption != null,
                                colors = ButtonDefaults.buttonColors(containerColor = PrimaryGold)
                            ) {
                                Text("Tassykla", color = DarkBackground, fontWeight = FontWeight.Bold)
                            }
                        } else {
                            Button(
                                onClick = {
                                    if (lives > 0) {
                                        isSubmitted = false
                                        selectedOption = null
                                        currentQuestionIndex++
                                    }
                                },
                                modifier = Modifier.fillMaxWidth(),
                                colors = ButtonDefaults.buttonColors(containerColor = MysticPurple)
                            ) {
                                Text("Indiki Sorag", color = LightText, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }
        }
    }
}
