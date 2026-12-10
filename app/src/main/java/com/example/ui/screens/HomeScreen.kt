package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.*
import com.example.viewmodel.GameViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    viewModel: GameViewModel,
    onNavigateToMap: () -> Unit,
    onNavigateToCases: () -> Unit,
    onNavigateToDictionary: () -> Unit,
    onNavigateToSurvival: () -> Unit,
    onNavigateToInventory: () -> Unit,
    onNavigateToStats: () -> Unit
) {
    val progress by viewModel.userProgress.collectAsState()
    val cases by viewModel.cases.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Castle, contentDescription = null, tint = PrimaryGold)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("РУССКИЙ КВЕСТ", fontWeight = FontWeight.Bold, color = PrimaryGold)
                    }
                },
                actions = {
                    IconButton(onClick = onNavigateToInventory) {
                        Icon(Icons.Default.Backpack, contentDescription = "Inventory", tint = PrimaryGold)
                    }
                    IconButton(onClick = onNavigateToStats) {
                        Icon(Icons.Default.BarChart, contentDescription = "Stats", tint = PrimaryGold)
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
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Player RPG Stats Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = DarkSurfaceVariant),
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(1.dp, CardBorder)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(48.dp)
                                    .background(PrimaryGold, CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "${progress.level}",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 20.sp,
                                    color = DarkBackground
                                )
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Text("Söweşiji / Gahryman", color = DimText, fontSize = 12.sp)
                                Text("Derwezeçi (Level ${progress.level})", color = LightText, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                            }
                        }

                        // Coins & XP
                        Column(horizontalAlignment = Alignment.End) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.MonetizationOn, contentDescription = null, tint = PrimaryGold, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("${progress.coins}", color = PrimaryGold, fontWeight = FontWeight.Bold)
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text("XP: ${progress.xp} / ${progress.nextLevelXp}", color = DimText, fontSize = 12.sp)
                        }
                    }

                    // XP Progress bar
                    val progressVal = if (progress.nextLevelXp > 0) progress.xp.toFloat() / progress.nextLevelXp.toFloat() else 0f
                    LinearProgressIndicator(
                        progress = { progressVal.coerceIn(0f, 1f) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                            .clip(RoundedCornerShape(4.dp)),
                        color = PrimaryGold,
                        trackColor = DarkBackground
                    )

                    // Health Bar
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Favorite, contentDescription = null, tint = AccentRed, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Janlylyk (HP)", color = DimText, fontSize = 12.sp)
                        }
                        Text("${progress.health} / ${progress.maxHealth}", color = AccentRed, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                    }
                    val healthVal = if (progress.maxHealth > 0) progress.health.toFloat() / progress.maxHealth.toFloat() else 0f
                    LinearProgressIndicator(
                        progress = { healthVal.coerceIn(0f, 1f) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(6.dp)
                            .clip(RoundedCornerShape(3.dp)),
                        color = AccentRed,
                        trackColor = DarkBackground
                    )
                }
            }

            // Hero Banner / Quick Play Button
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onNavigateToCases() },
                colors = CardDefaults.cardColors(containerColor = DarkSurface),
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(2.dp, PrimaryGold)
            ) {
                Row(
                    modifier = Modifier.padding(20.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(56.dp)
                            .background(PrimaryGold.copy(alpha = 0.2f), RoundedCornerShape(12.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Default.PlayArrow, contentDescription = null, tint = PrimaryGold, modifier = Modifier.size(32.dp))
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Doly 6 Падеж Söhbeti", color = PrimaryGold, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                        Text("Alty Ýagdaý Galasyna girip, bosslar bilen söweşiň!", color = DimText, fontSize = 13.sp)
                    }
                    Icon(Icons.Default.ChevronRight, contentDescription = null, tint = PrimaryGold)
                }
            }

            // Grid of Game Modes
            Text("Oýun Rejeleri we Dünýä", color = PrimaryGold, fontWeight = FontWeight.Bold, fontSize = 18.sp)

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                MenuCard(
                    modifier = Modifier.weight(1f),
                    title = "Jadyly Karta",
                    subtitle = "Regionlara syýahat",
                    icon = Icons.Default.Map,
                    onClick = onNavigateToMap
                )
                MenuCard(
                    modifier = Modifier.weight(1f),
                    title = "Rus-Türkmen Sözlük",
                    subtitle = "Sözler we падежи",
                    icon = Icons.Default.Book,
                    onClick = onNavigateToDictionary
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                MenuCard(
                    modifier = Modifier.weight(1f),
                    title = "Çydamlylyk Rejimi",
                    subtitle = "Gramer Survival",
                    icon = Icons.Default.LocalFireDepartment,
                    onClick = onNavigateToSurvival
                )
                MenuCard(
                    modifier = Modifier.weight(1f),
                    title = "Eşya & Enjamlar",
                    subtitle = "Serişdeler",
                    icon = Icons.Default.Inventory2,
                    onClick = onNavigateToInventory
                )
            }

            // Daily Quests Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = DarkSurfaceVariant),
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(1.dp, CardBorder)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.TaskAlt, contentDescription = null, tint = AccentGreen)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Gündelik Wepalyk Wezipeleri", color = LightText, fontWeight = FontWeight.Bold)
                    }
                    Text("• 3 sany падеж soragyna dogry jogap beriň (0/3)", color = DimText, fontSize = 13.sp)
                    Text("• Sözlükden täze söz gözläň (0/1)", color = DimText, fontSize = 13.sp)
                }
            }
        }
    }
}

@Composable
fun MenuCard(
    modifier: Modifier = Modifier,
    title: String,
    subtitle: String,
    icon: ImageVector,
    onClick: () -> Unit
) {
    Card(
        modifier = modifier
            .clickable { onClick() },
        colors = CardDefaults.cardColors(containerColor = DarkSurface),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, CardBorder)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .background(PrimaryGold.copy(alpha = 0.15f), RoundedCornerShape(10.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = null, tint = PrimaryGold, modifier = Modifier.size(24.dp))
            }
            Column {
                Text(title, color = LightText, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Spacer(modifier = Modifier.height(2.dp))
                Text(subtitle, color = DimText, fontSize = 12.sp)
            }
        }
    }
}
