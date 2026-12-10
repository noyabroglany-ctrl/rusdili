package com.example.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.*
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class GameViewModel(application: Application) : AndroidViewModel(application) {
    private val database = AppDatabase.getDatabase(application)
    private val progressDao = database.userProgressDao()
    private val regionDao = database.regionDao()
    private val caseDao = database.grammarCaseDao()
    private val dictionaryDao = database.dictionaryDao()
    private val mistakeDao = database.mistakeDao()
    private val achievementDao = database.achievementDao()
    private val inventoryDao = database.inventoryDao()

    val userProgress: StateFlow<UserProgressEntity> = progressDao.getUserProgress()
        .filterNotNull()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), UserProgressEntity())

    val regions: StateFlow<List<RegionEntity>> = regionDao.getAllRegions()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val cases: StateFlow<List<GrammarCaseEntity>> = caseDao.getAllCases()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val dictionaryWords: StateFlow<List<DictionaryWordEntity>> = dictionaryDao.getAllWords()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val mistakes: StateFlow<List<MistakeEntity>> = mistakeDao.getAllMistakes()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val achievements: StateFlow<List<AchievementEntity>> = achievementDao.getAllAchievements()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val inventory: StateFlow<List<InventoryItemEntity>> = inventoryDao.getAllItems()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    fun setSearchQuery(query: String) {
        _searchQuery.value = query
    }

    val searchResults: StateFlow<List<DictionaryWordEntity>> = searchQuery
        .debounce(300)
        .flatMapLatest { query ->
            if (query.isBlank()) dictionaryDao.getAllWords()
            else dictionaryDao.searchWords(query)
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun addRewards(xpGained: Int, coinsGained: Int) {
        viewModelScope.launch {
            val current = progressDao.getUserProgressSync() ?: return@launch
            var newXp = current.xp + xpGained
            var newLevel = current.level
            var nextXp = current.nextLevelXp
            var newCoins = current.coins + coinsGained

            while (newXp >= nextXp) {
                newXp -= nextXp
                newLevel += 1
                nextXp = (nextXp * 1.5).toInt()
                unlockRegionsForLevel(newLevel)
            }

            progressDao.insertOrUpdate(
                current.copy(
                    level = newLevel,
                    xp = newXp,
                    nextLevelXp = nextXp,
                    coins = newCoins
                )
            )
        }
    }

    private suspend fun unlockRegionsForLevel(level: Int) {
        val allRegions = regions.value
        for (reg in allRegions) {
            if (level >= reg.requiredLevel && !reg.isUnlocked) {
                regionDao.unlockRegion(reg.id)
            }
        }
        if (level >= 2) caseDao.unlockCase(2)
        if (level >= 3) caseDao.unlockCase(3)
        if (level >= 4) caseDao.unlockCase(4)
        if (level >= 5) caseDao.unlockCase(5)
        if (level >= 6) caseDao.unlockCase(6)
    }

    fun defeatBoss(caseId: Int) {
        viewModelScope.launch {
            caseDao.defeatBoss(caseId)
            addRewards(150, 50)
            if (caseId < 6) {
                caseDao.unlockCase(caseId + 1)
            }
            if (caseId == 6) {
                achievementDao.unlockAchievement(2)
            }
        }
    }

    fun recordMistake(caseId: Int, question: String, wrong: String, correct: String, explanation: String) {
        viewModelScope.launch {
            mistakeDao.insertMistake(
                MistakeEntity(
                    caseId = caseId,
                    questionText = question,
                    userWrongAnswer = wrong,
                    correctAnswer = correct,
                    explanationTkm = explanation
                )
            )
        }
    }

    fun buyItem(item: InventoryItemEntity) {
        viewModelScope.launch {
            val current = progressDao.getUserProgressSync() ?: return@launch
            if (current.coins >= item.price && !item.isOwned) {
                progressDao.insertOrUpdate(current.copy(coins = current.coins - item.price))
                inventoryDao.buyItem(item.id)
            }
        }
    }

    fun toggleEquip(item: InventoryItemEntity) {
        viewModelScope.launch {
            inventoryDao.setEquipped(item.id, !item.isEquipped)
        }
    }

    fun updateHealth(newHealth: Int) {
        viewModelScope.launch {
            val current = progressDao.getUserProgressSync() ?: return@launch
            val clamped = newHealth.coerceIn(0, current.maxHealth)
            progressDao.insertOrUpdate(current.copy(health = clamped))
        }
    }
}
