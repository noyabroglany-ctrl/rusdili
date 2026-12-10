package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.*
import com.example.viewmodel.GameViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BossBattleScreen(
    viewModel: GameViewModel,
    caseId: Int,
    onBack: () -> Unit
) {
    val cases by viewModel.cases.collectAsState()
    val caseEntity = cases.find { caseId == it.caseId }

    var bossHp by remember { mutableStateOf(100) }
    var playerHp by remember { mutableStateOf(100) }
    var currentQuestionIndex by remember { mutableStateOf(0) }
    var selectedAnswer by remember { mutableStateOf<String?>(null) }
    var isAnswerSubmitted by remember { mutableStateOf(false) }
    var isBattleOver by remember { mutableStateOf(false) }
    var battleWon by remember { mutableStateOf(false) }

    // Boss questions dataset for this case
    val questions = remember(caseId) {
        listOf(
            Triple(
                "Gözleg: 'У меня нет ... (kitap)' sözünde dogry падеж nähili bolmaly?",
                listOf("книги", "книгу", "книга", "книге"),
                "книги"
            ),
            Triple(
                "Sözlem: 'Я помогаю ... (dost)' — dogry görnüşi:",
                listOf("другу", "друга", "друг", "другом"),
                "другу"
            ),
            Triple(
                "Sözlem: 'Мы говорим о ... (howa)' — dogry görnüşi:",
                listOf("погоде", "погода", "погоду", "погоды"),
                "погоде"
            )
        )
    }

    val currentQ = questions[currentQuestionIndex % questions.size]

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("BOSS SÖWEŞI: ${caseEntity?.bossName ?: "Boss"}", color = AccentRed, fontWeight = FontWeight.Bold) },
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
        if (isBattleOver) {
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
                    border = BorderStroke(2.dp, if (battleWon) AccentGreen else AccentRed)
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Icon(
                            imageVector = if (battleWon) Icons.Default.EmojiEvents else Icons.Default.SentimentVeryDissatisfied,
                            contentDescription = null,
                            tint = if (battleWon) PrimaryGold else AccentRed,
                            modifier = Modifier.size(64.dp)
                        )
                        Text(
                            text = if (battleWon) "ÝEŇIŞ! BOSS ÝEŇILDI!" else "SÖWEŞDE ÝENDIRILDIňiz!",
                            color = if (battleWon) AccentGreen else AccentRed,
                            fontWeight = FontWeight.Bold,
                            fontSize = 20.sp
                        )
                        Text(
                            text = if (battleWon) "Siz bu падеж boss-yny ýeňip, şöhrat we XP gazandyňyz!" else "Ýalňyşlyklaryňyzy düzedip, täzeden synanyşyň!",
                            color = DimText,
                            fontSize = 14.sp
                        )
                        Button(
                            onClick = {
                                if (battleWon) {
                                    viewModel.defeatBoss(caseId)
                                }
                                onBack()
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = PrimaryGold)
                        ) {
                            Text("Yzyna gaýt", color = DarkBackground, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // HP Bars Card
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = DarkSurfaceVariant),
                    shape = RoundedCornerShape(16.dp),
                    border = BorderStroke(1.dp, CardBorder)
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        // Boss HP
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("Boss HP: ${caseEntity?.bossName}", color = AccentRed, fontWeight = FontWeight.Bold)
                            Text("$bossHp / 100", color = AccentRed, fontWeight = FontWeight.Bold)
                        }
                        LinearProgressIndicator(
                            progress = { (bossHp / 100f).coerceIn(0f, 1f) },
                            modifier = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(4.dp)),
                            color = AccentRed,
                            trackColor = DarkBackground
                        )

                        Spacer(modifier = Modifier.height(4.dp))

                        // Player HP
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("Siziň Janlygyňyz (HP)", color = AccentGreen, fontWeight = FontWeight.Bold)
                            Text("$playerHp / 100", color = AccentGreen, fontWeight = FontWeight.Bold)
                        }
                        LinearProgressIndicator(
                            progress = { (playerHp / 100f).coerceIn(0f, 1f) },
                            modifier = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(4.dp)),
                            color = AccentGreen,
                            trackColor = DarkBackground
                        )
                    }
                }

                // Question Card
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = DarkSurface),
                    shape = RoundedCornerShape(16.dp),
                    border = BorderStroke(1.dp, PrimaryGold)
                ) {
                    Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                        Text(text = "Söweş Soragy #${currentQuestionIndex + 1}", color = PrimaryGold, fontWeight = FontWeight.Bold)
                        Text(text = currentQ.first, color = LightText, fontSize = 16.sp)

                        currentQ.second.forEach { option ->
                            val isSelected = selectedAnswer == option
                            val isCorrect = option == currentQ.third
                            val buttonColor = when {
                                !isAnswerSubmitted -> if (isSelected) MysticPurple else DarkSurfaceVariant
                                isCorrect -> AccentGreen
                                isSelected -> AccentRed
                                else -> DarkSurfaceVariant
                            }

                            Button(
                                onClick = { if (!isAnswerSubmitted) selectedAnswer = option },
                                modifier = Modifier.fillMaxWidth(),
                                colors = ButtonDefaults.buttonColors(containerColor = buttonColor),
                                shape = RoundedCornerShape(10.dp)
                            ) {
                                Text(text = option, color = LightText, fontWeight = FontWeight.SemiBold)
                            }
                        }

                        if (!isAnswerSubmitted) {
                            Button(
                                onClick = {
                                    if (selectedAnswer != null) {
                                        isAnswerSubmitted = true
                                        val correct = selectedAnswer == currentQ.third
                                        if (correct) {
                                            bossHp -= 35
                                            if (bossHp <= 0) {
                                                isBattleOver = true
                                                battleWon = true
                                            }
                                        } else {
                                            playerHp -= 30
                                            viewModel.recordMistake(caseId, currentQ.first, selectedAnswer ?: "", currentQ.third, "Boss söweşinde ýalňyşlyk.")
                                            if (playerHp <= 0) {
                                                isBattleOver = true
                                                battleWon = false
                                            }
                                        }
                                    }
                                },
                                modifier = Modifier.fillMaxWidth(),
                                enabled = selectedAnswer != null,
                                colors = ButtonDefaults.buttonColors(containerColor = PrimaryGold)
                            ) {
                                Text("Jogaby tassykla we Hujum et!", color = DarkBackground, fontWeight = FontWeight.Bold)
                            }
                        } else {
                            Button(
                                onClick = {
                                    if (!isBattleOver) {
                                        isAnswerSubmitted = false
                                        selectedAnswer = null
                                        currentQuestionIndex++
                                    }
                                },
                                modifier = Modifier.fillMaxWidth(),
                                colors = ButtonDefaults.buttonColors(containerColor = MysticPurple)
                            ) {
                                Text("Indiki Hujum / Sorag", color = LightText, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }
        }
    }
}
