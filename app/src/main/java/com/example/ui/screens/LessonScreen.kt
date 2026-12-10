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

data class LessonQuestion(
    val type: String, // "ending", "translation", "preposition", "mistake"
    val promptTkm: String,
    val sentenceRu: String,
    val options: List<String>,
    val correctAnswer: String,
    val explanationTkm: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LessonScreen(
    viewModel: GameViewModel,
    caseId: Int,
    onBack: () -> Unit
) {
    var currentIndex by remember { mutableStateOf(0) }
    var selectedOption by remember { mutableStateOf<String?>(null) }
    var isSubmitted by remember { mutableStateOf(false) }
    var score by remember { mutableStateOf(0) }
    var isFinished by remember { mutableStateOf(false) }

    val questions = remember(caseId) {
        listOf(
            LessonQuestion(
                type = "ending",
                promptTkm = "Dogry ahyry saýlaň (İminitelniý / Nominative):",
                sentenceRu = "Это красив___ стол.",
                options = listOf("ый", "ая", "ое", "ые"),
                correctAnswer = "ый",
                explanationTkm = "'Стол' erkek at bolany üçin 'красивый' diýlip ýazylýar."
            ),
            LessonQuestion(
                type = "preposition",
                promptTkm = "Dogry predlogy saýlaň (Roditelniý / Genitive):",
                sentenceRu = "Мы идем ... школы.",
                options = listOf("из", "в", "на", "к"),
                correctAnswer = "из",
                explanationTkm = "Mekdepden gelmek üçin 'из' predlogy ulanylýar."
            ),
            LessonQuestion(
                type = "translation",
                promptTkm = "Türkmen dilinden rus diline terjime ediň: 'Men dostuma hat ýazýaryn.'",
                sentenceRu = "Я пишу письмо ...",
                options = listOf("другу", "друг", "друга", "другом"),
                correctAnswer = "другу",
                explanationTkm = "Datelniý падеж (kime?) - 'другу'."
            ),
            LessonQuestion(
                type = "mistake",
                promptTkm = "Gramer ýalňyşlygyny tapyň we düzediň:",
                sentenceRu = "Книга лежит на стол.",
                options = listOf("на столе", "на стол", "на стола", "на столом"),
                correctAnswer = "на столе",
                explanationTkm = "Predložnyý падеж (nirede?) predlog 'на' bilen 'на столе' bolmaly."
            )
        )
    }

    val currentQ = questions[currentIndex % questions.size]

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Gramer Sapagy & Test", color = PrimaryGold, fontWeight = FontWeight.Bold) },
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
        if (isFinished) {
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
                    border = BorderStroke(2.dp, PrimaryGold)
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Icon(Icons.Default.EmojiEvents, contentDescription = null, tint = PrimaryGold, modifier = Modifier.size(64.dp))
                        Text("Sapak Tamamlandy!", color = PrimaryGold, fontWeight = FontWeight.Bold, fontSize = 22.sp)
                        Text("Dogry jogaplar: $score / ${questions.size}", color = LightText, fontSize = 16.sp)
                        Button(
                            onClick = {
                                viewModel.addRewards(score * 25, score * 10)
                                onBack()
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = PrimaryGold)
                        ) {
                            Text("Naýbaşylary alyň we gaýdyň", color = DarkBackground, fontWeight = FontWeight.Bold)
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
                // Progress
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("Sorag ${currentIndex + 1} / ${questions.size}", color = DimText, fontWeight = FontWeight.Bold)
                    Text("Toplanan bal: $score", color = PrimaryGold, fontWeight = FontWeight.Bold)
                }

                LinearProgressIndicator(
                    progress = { (currentIndex + 1).toFloat() / questions.size.toFloat() },
                    modifier = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(4.dp)),
                    color = PrimaryGold,
                    trackColor = DarkSurfaceVariant
                )

                // Question Card
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = DarkSurface),
                    shape = RoundedCornerShape(16.dp),
                    border = BorderStroke(1.dp, CardBorder)
                ) {
                    Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                        Text(text = currentQ.promptTkm, color = PrimaryGold, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                        Text(text = currentQ.sentenceRu, color = LightText, fontWeight = FontWeight.Bold, fontSize = 18.sp)

                        currentQ.options.forEach { option ->
                            val isSelected = selectedOption == option
                            val isCorrect = option == currentQ.correctAnswer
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

                        if (isSubmitted) {
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                colors = CardDefaults.cardColors(
                                    containerColor = if (selectedOption == currentQ.correctAnswer) AccentGreen.copy(alpha = 0.2f) else AccentRed.copy(alpha = 0.2f)
                                ),
                                shape = RoundedCornerShape(10.dp)
                            ) {
                                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                    Text(
                                        text = if (selectedOption == currentQ.correctAnswer) "Dogry!" else "Ýalňyş!",
                                        color = if (selectedOption == currentQ.correctAnswer) AccentGreen else AccentRed,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(text = currentQ.explanationTkm, color = LightText, fontSize = 13.sp)
                                }
                            }
                        }

                        if (!isSubmitted) {
                            Button(
                                onClick = {
                                    if (selectedOption != null) {
                                        isSubmitted = true
                                        if (selectedOption == currentQ.correctAnswer) {
                                            score++
                                        } else {
                                            viewModel.recordMistake(caseId, currentQ.sentenceRu, selectedOption ?: "", currentQ.correctAnswer, currentQ.explanationTkm)
                                        }
                                    }
                                },
                                modifier = Modifier.fillMaxWidth(),
                                enabled = selectedOption != null,
                                colors = ButtonDefaults.buttonColors(containerColor = PrimaryGold)
                            ) {
                                Text("Jogaby Barlap Gör", color = DarkBackground, fontWeight = FontWeight.Bold)
                            }
                        } else {
                            Button(
                                onClick = {
                                    if (currentIndex < questions.size - 1) {
                                        currentIndex++
                                        selectedOption = null
                                        isSubmitted = false
                                    } else {
                                        isFinished = true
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
