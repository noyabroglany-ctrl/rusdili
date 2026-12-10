package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.*
import com.example.viewmodel.GameViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StatsScreen(
    viewModel: GameViewModel,
    onBack: () -> Unit
) {
    val mistakes by viewModel.mistakes.collectAsState()
    val progress by viewModel.userProgress.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Statistika & Ýalňyşlyklar", color = PrimaryGold, fontWeight = FontWeight.Bold) },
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
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = DarkSurfaceVariant),
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(1.dp, CardBorder)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Oýunçy Barada Maglumat", color = PrimaryGold, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    Text("Derwezeçi Derejesi: ${progress.level}", color = LightText, fontSize = 14.sp)
                    Text("Jemi XP: ${progress.xp}", color = LightText, fontSize = 14.sp)
                    Text("Yazylan ýalňyşlyklar: ${mistakes.size}", color = LightText, fontSize = 14.sp)
                }
            }

            Text("Gaýtalanmaly Ýalňyşlyklar", color = PrimaryGold, fontWeight = FontWeight.Bold, fontSize = 18.sp)

            LazyColumn(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(mistakes) { mistake ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = DarkSurface),
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.dp, AccentRed.copy(alpha = 0.5f))
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text(text = mistake.questionText, color = LightText, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                            Text(text = "Siziň jogabyňyz: ${mistake.userWrongAnswer}", color = AccentRed, fontSize = 13.sp)
                            Text(text = "Dogry jogap: ${mistake.correctAnswer}", color = AccentGreen, fontSize = 13.sp)
                            Text(text = "Düşündiriş: ${mistake.explanationTkm}", color = DimText, fontSize = 12.sp)
                        }
                    }
                }
            }
        }
    }
}
