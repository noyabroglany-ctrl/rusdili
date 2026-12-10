package com.example.ui

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.ui.screens.*
import com.example.viewmodel.GameViewModel

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Map : Screen("map")
    object Cases : Screen("cases")
    object CaseDetail : Screen("case_detail/{caseId}") {
        fun createRoute(caseId: Int) = "case_detail/$caseId"
    }
    object BossBattle : Screen("boss_battle/{caseId}") {
        fun createRoute(caseId: Int) = "boss_battle/$caseId"
    }
    object Lesson : Screen("lesson/{caseId}") {
        fun createRoute(caseId: Int) = "lesson/$caseId"
    }
    object Dictionary : Screen("dictionary")
    object Survival : Screen("survival")
    object Inventory : Screen("inventory")
    object Stats : Screen("stats")
}

@Composable
fun RussianQuestNavHost(viewModel: GameViewModel) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Screen.Home.route) {
        composable(Screen.Home.route) {
            HomeScreen(
                viewModel = viewModel,
                onNavigateToMap = { navController.navigate(Screen.Map.route) },
                onNavigateToCases = { navController.navigate(Screen.Cases.route) },
                onNavigateToDictionary = { navController.navigate(Screen.Dictionary.route) },
                onNavigateToSurvival = { navController.navigate(Screen.Survival.route) },
                onNavigateToInventory = { navController.navigate(Screen.Inventory.route) },
                onNavigateToStats = { navController.navigate(Screen.Stats.route) }
            )
        }
        composable(Screen.Map.route) {
            WorldMapScreen(
                viewModel = viewModel,
                onBack = { navController.popBackStack() },
                onSelectRegion = { regionId ->
                    if (regionId == 4) {
                        navController.navigate(Screen.Cases.route)
                    } else {
                        navController.navigate(Screen.Lesson.createRoute(1))
                    }
                }
            )
        }
        composable(Screen.Cases.route) {
            CasesScreen(
                viewModel = viewModel,
                onBack = { navController.popBackStack() },
                onSelectCase = { caseId ->
                    navController.navigate(Screen.CaseDetail.createRoute(caseId))
                }
            )
        }
        composable(
            route = Screen.CaseDetail.route,
            arguments = listOf(navArgument("caseId") { type = NavType.IntType })
        ) { backStackEntry ->
            val caseId = backStackEntry.arguments?.getInt("caseId") ?: 1
            CaseDetailScreen(
                viewModel = viewModel,
                caseId = caseId,
                onBack = { navController.popBackStack() },
                onStartLesson = { id -> navController.navigate(Screen.Lesson.createRoute(id)) },
                onStartBossBattle = { id -> navController.navigate(Screen.BossBattle.createRoute(id)) }
            )
        }
        composable(
            route = Screen.BossBattle.route,
            arguments = listOf(navArgument("caseId") { type = NavType.IntType })
        ) { backStackEntry ->
            val caseId = backStackEntry.arguments?.getInt("caseId") ?: 1
            BossBattleScreen(
                viewModel = viewModel,
                caseId = caseId,
                onBack = { navController.popBackStack() }
            )
        }
        composable(
            route = Screen.Lesson.route,
            arguments = listOf(navArgument("caseId") { type = NavType.IntType })
        ) { backStackEntry ->
            val caseId = backStackEntry.arguments?.getInt("caseId") ?: 1
            LessonScreen(
                viewModel = viewModel,
                caseId = caseId,
                onBack = { navController.popBackStack() }
            )
        }
        composable(Screen.Dictionary.route) {
            DictionaryScreen(
                viewModel = viewModel,
                onBack = { navController.popBackStack() }
            )
        }
        composable(Screen.Survival.route) {
            SurvivalModeScreen(
                viewModel = viewModel,
                onBack = { navController.popBackStack() }
            )
        }
        composable(Screen.Inventory.route) {
            InventoryScreen(
                viewModel = viewModel,
                onBack = { navController.popBackStack() }
            )
        }
        composable(Screen.Stats.route) {
            StatsScreen(
                viewModel = viewModel,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
