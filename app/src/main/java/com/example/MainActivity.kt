package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.RussianQuestNavHost
import com.example.ui.theme.RussianQuestTheme
import com.example.viewmodel.GameViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RussianQuestTheme {
                val viewModel: GameViewModel = viewModel()
                RussianQuestNavHost(viewModel = viewModel)
            }
        }
    }
}
