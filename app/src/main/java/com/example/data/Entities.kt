package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_progress")
data class UserProgressEntity(
    @PrimaryKey val id: Int = 1,
    val level: Int = 1,
    val xp: Int = 0,
    val nextLevelXp: Int = 100,
    val coins: Int = 50,
    val health: Int = 100,
    val maxHealth: Int = 100,
    val currentRegionId: Int = 1
)

@Entity(tableName = "regions")
data class RegionEntity(
    @PrimaryKey val id: Int,
    val titleTkm: String,
    val descriptionTkm: String,
    val isUnlocked: Boolean,
    val iconName: String,
    val requiredLevel: Int
)

@Entity(tableName = "grammar_cases")
data class GrammarCaseEntity(
    @PrimaryKey val caseId: Int, // 1 to 6
    val nameRu: String,
    val nameTkm: String,
    val questionsRu: String, // e.g. "Кто? Что?"
    val questionsTkm: String, // e.g. "Kim? Näme?"
    val detailedExplanationTkm: String,
    val prepositions: String,
    val endingsInfoJson: String, // JSON or formatted string
    val examplesJson: String,
    val isUnlocked: Boolean,
    val isBossDefeated: Boolean,
    val bossName: String,
    val bossDescriptionTkm: String
)

@Entity(tableName = "dictionary")
data class DictionaryWordEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val wordRu: String,
    val wordTkm: String,
    val partOfSpeech: String, // Zaty, İşlik, Sypat, ý.b.
    val gender: String, // M, F, N, -
    val number: String, // Sing, Plur, Both
    val caseFormsJson: String, // 6 cases forms in Russian
    val examplesJson: String,
    val pronunciation: String
)

@Entity(tableName = "mistakes")
data class MistakeEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val caseId: Int,
    val questionText: String,
    val userWrongAnswer: String,
    val correctAnswer: String,
    val explanationTkm: String,
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "achievements")
data class AchievementEntity(
    @PrimaryKey val id: Int,
    val titleTkm: String,
    val descTkm: String,
    val iconName: String,
    val isUnlocked: Boolean,
    val rewardCoins: Int,
    val rewardXp: Int
)

@Entity(tableName = "inventory")
data class InventoryItemEntity(
    @PrimaryKey val id: Int,
    val nameTkm: String,
    val descriptionTkm: String,
    val iconName: String,
    val itemType: String, // weapon, potion, book
    val isEquipped: Boolean,
    val isOwned: Boolean,
    val price: Int
)
