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
fun WorldMapScreen(
    viewModel: GameViewModel,
    onBack: () -> Unit,
    onSelectRegion: (Int) -> Unit
) {
    val regions by viewModel.regions.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Jadyly Karta / World Map", color = PrimaryGold, fontWeight = FontWeight.Bold) },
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
                Text(
                    text = "Rus diliniň jadyly dünýäsi. Her bir sebit bir grammatiki bölüme we gyzykly başdan geçirmelere wekilçilik edýär.",
                    color = DimText,
                    fontSize = 14.sp
                )
            }

            items(regions) { region ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable(enabled = region.isUnlocked) {
                            onSelectRegion(region.id)
                        },
                    colors = CardDefaults.cardColors(
                        containerColor = if (region.isUnlocked) DarkSurface else DarkSurfaceVariant.copy(alpha = 0.5f)
                    ),
                    shape = RoundedCornerShape(16.dp),
                    border = BorderStroke(
                        width = if (region.isUnlocked) 2.dp else 1.dp,
                        color = if (region.isUnlocked) PrimaryGold else CardBorder
                    )
                ) {
                    Row(
                        modifier = Modifier.padding(20.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(56.dp)
                                .background(
                                    color = if (region.isUnlocked) PrimaryGold.copy(alpha = 0.2f) else CardBorder,
                                    shape = RoundedCornerShape(12.dp)
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = if (region.isUnlocked) Icons.Default.Explore else Icons.Default.Lock,
                                contentDescription = null,
                                tint = if (region.isUnlocked) PrimaryGold else DimText,
                                modifier = Modifier.size(28.dp)
                            )
                        }

                        Spacer(modifier = Modifier.width(16.dp))

                        Column(modifier = Modifier.weight(1f)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = region.titleTkm,
                                    color = if (region.isUnlocked) LightText else DimText,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 16.sp
                                )
                                if (!region.isUnlocked) {
                                    Text(
                                        text = "Level ${region.requiredLevel}",
                                        color = AccentRed,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 12.sp
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = region.descriptionTkm,
                                color = DimText,
                                fontSize = 13.sp
                            )
                        }
                    }
                }
            }
        }
    }
}
