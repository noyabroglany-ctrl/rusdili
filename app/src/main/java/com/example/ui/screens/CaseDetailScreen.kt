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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.GrammarCaseEntity
import com.example.ui.theme.*
import com.example.viewmodel.GameViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CaseDetailScreen(
    viewModel: GameViewModel,
    caseId: Int,
    onBack: () -> Unit,
    onStartLesson: (Int) -> Unit,
    onStartBossBattle: (Int) -> Unit
) {
    val cases by viewModel.cases.collectAsState()
    val caseEntity = cases.find { it.caseId == caseId }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(caseEntity?.nameTkm ?: "Падеж", color = PrimaryGold, fontWeight = FontWeight.Bold) },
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
        if (caseEntity == null) {
            Box(modifier = Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = PrimaryGold)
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
                // Header Card
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = DarkSurface),
                    shape = RoundedCornerShape(16.dp),
                    border = BorderStroke(1.dp, PrimaryGold)
                ) {
                    Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(text = caseEntity.nameRu, color = PrimaryGold, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                        Text(text = "Soraýyşlar: ${caseEntity.questionsTkm} (${caseEntity.questionsRu})", color = LightText, fontWeight = FontWeight.SemiBold, fontSize = 15.sp)
                        Text(text = "Predloglar: ${caseEntity.prepositions}", color = MysticPurple, fontSize = 14.sp)
                    }
                }

                // Detailed Explanation Card
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = DarkSurfaceVariant),
                    shape = RoundedCornerShape(16.dp),
                    border = BorderStroke(1.dp, CardBorder)
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.MenuBook, contentDescription = null, tint = PrimaryGold)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Giňişleýin Dۈşündiriş", color = LightText, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                        }
                        Text(text = caseEntity.detailedExplanationTkm, color = DimText, fontSize = 14.sp)
                    }
                }

                // Endings Info Card
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = DarkSurfaceVariant),
                    shape = RoundedCornerShape(16.dp),
                    border = BorderStroke(1.dp, CardBorder)
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Category, contentDescription = null, tint = PrimaryGold)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Ahyrlary (Öňümcilikler)", color = LightText, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                        }
                        Text(text = caseEntity.endingsInfoJson, color = DimText, fontSize = 14.sp)
                    }
                }

                // Boss Arena Card
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = DarkSurface),
                    shape = RoundedCornerShape(16.dp),
                    border = BorderStroke(2.dp, if (caseEntity.isBossDefeated) AccentGreen else AccentRed)
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = if (caseEntity.isBossDefeated) Icons.Default.CheckCircle else Icons.Default.Warning,
                                contentDescription = null,
                                tint = if (caseEntity.isBossDefeated) AccentGreen else AccentRed
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Boss: ${caseEntity.bossName}",
                                color = LightText,
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp
                            )
                        }
                        Text(text = caseEntity.bossDescriptionTkm, color = DimText, fontSize = 13.sp)

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Button(
                                onClick = { onStartLesson(caseEntity.caseId) },
                                modifier = Modifier.weight(1f),
                                colors = ButtonDefaults.buttonColors(containerColor = MysticPurple)
                            ) {
                                Icon(Icons.Default.School, contentDescription = null)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("Sapak / Test")
                            }

                            Button(
                                onClick = { onStartBossBattle(caseEntity.caseId) },
                                modifier = Modifier.weight(1f),
                                colors = ButtonDefaults.buttonColors(containerColor = if (caseEntity.isBossDefeated) CardBorder else AccentRed)
                            ) {
                                Icon(Icons.Default.SportsKabaddi, contentDescription = null)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(if (caseEntity.isBossDefeated) "Gaýtadan Söweş" else "Boss Söweşi!")
                            }
                        }
                    }
                }
            }
        }
    }
}
