package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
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
fun CasesScreen(
    viewModel: GameViewModel,
    onBack: () -> Unit,
    onSelectCase: (Int) -> Unit
) {
    val cases by viewModel.cases.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Alty Ýagdaý Galasy (Падежи)", color = PrimaryGold, fontWeight = FontWeight.Bold) },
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
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = DarkSurfaceVariant),
                    shape = RoundedCornerShape(16.dp),
                    border = BorderStroke(1.dp, CardBorder)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "Rus diliniň 6 падежи - sözlemleriň arasyndaky baglanyşygy üpjün edýän jadyly güýç. Her падежы öwrenip, boss ýeňip geçiň!",
                            color = LightText,
                            fontSize = 14.sp
                        )
                    }
                }
            }

            items(cases) { c ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable(enabled = c.isUnlocked) {
                            onSelectCase(c.caseId)
                        },
                    colors = CardDefaults.cardColors(
                        containerColor = if (c.isUnlocked) DarkSurface else DarkSurfaceVariant.copy(alpha = 0.5f)
                    ),
                    shape = RoundedCornerShape(16.dp),
                    border = BorderStroke(
                        width = if (c.isUnlocked) 2.dp else 1.dp,
                        color = if (c.isUnlocked) PrimaryGold else CardBorder
                    )
                ) {
                    Row(
                        modifier = Modifier.padding(20.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(48.dp)
                                .background(
                                    color = if (c.isUnlocked) PrimaryGold.copy(alpha = 0.2f) else CardBorder,
                                    shape = RoundedCornerShape(12.dp)
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "${c.caseId}",
                                color = if (c.isUnlocked) PrimaryGold else DimText,
                                fontWeight = FontWeight.Bold,
                                fontSize = 18.sp
                            )
                        }

                        Spacer(modifier = Modifier.width(16.dp))

                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = c.nameTkm,
                                color = if (c.isUnlocked) LightText else DimText,
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = "Soraýyş: ${c.questionsTkm}",
                                color = PrimaryGold,
                                fontSize = 13.sp
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = if (c.isBossDefeated) Icons.Default.CheckCircle else Icons.Default.Shield,
                                    contentDescription = null,
                                    tint = if (c.isBossDefeated) AccentGreen else DimText,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = if (c.isBossDefeated) "Boss Ýeňildi! (${c.bossName})" else "Boss: ${c.bossName}",
                                    color = if (c.isBossDefeated) AccentGreen else DimText,
                                    fontSize = 12.sp
                                )
                            }
                        }

                        Icon(
                            imageVector = if (c.isUnlocked) Icons.Default.ChevronRight else Icons.Default.Lock,
                            contentDescription = null,
                            tint = if (c.isUnlocked) PrimaryGold else DimText
                        )
                    }
                }
            }
        }
    }
}
