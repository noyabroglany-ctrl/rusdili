package com.example.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface UserProgressDao {
    @Query("SELECT * FROM user_progress WHERE id = 1")
    fun getUserProgress(): Flow<UserProgressEntity?>

    @Query("SELECT * FROM user_progress WHERE id = 1")
    suspend fun getUserProgressSync(): UserProgressEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOrUpdate(progress: UserProgressEntity)
}

@Dao
interface RegionDao {
    @Query("SELECT * FROM regions")
    fun getAllRegions(): Flow<List<RegionEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(regions: List<RegionEntity>)

    @Query("UPDATE regions SET isUnlocked = 1 WHERE id = :regionId")
    suspend fun unlockRegion(regionId: Int)
}

@Dao
interface GrammarCaseDao {
    @Query("SELECT * FROM grammar_cases ORDER BY caseId ASC")
    fun getAllCases(): Flow<List<GrammarCaseEntity>>

    @Query("SELECT * FROM grammar_cases WHERE caseId = :caseId")
    suspend fun getCaseById(caseId: Int): GrammarCaseEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(cases: List<GrammarCaseEntity>)

    @Query("UPDATE grammar_cases SET isUnlocked = 1 WHERE caseId = :caseId")
    suspend fun unlockCase(caseId: Int)

    @Query("UPDATE grammar_cases SET isBossDefeated = 1 WHERE caseId = :caseId")
    suspend fun defeatBoss(caseId: Int)
}

@Dao
interface DictionaryDao {
    @Query("SELECT * FROM dictionary ORDER BY wordRu ASC")
    fun getAllWords(): Flow<List<DictionaryWordEntity>>

    @Query("SELECT * FROM dictionary WHERE wordRu LIKE '%' || :query || '%' OR wordTkm LIKE '%' || :query || '%'")
    fun searchWords(query: String): Flow<List<DictionaryWordEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(words: List<DictionaryWordEntity>)
}

@Dao
interface MistakeDao {
    @Query("SELECT * FROM mistakes ORDER BY timestamp DESC")
    fun getAllMistakes(): Flow<List<MistakeEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMistake(mistake: MistakeEntity)

    @Query("DELETE FROM mistakes WHERE id = :id")
    suspend fun deleteMistake(id: Int)

    @Query("DELETE FROM mistakes")
    suspend fun clearMistakes()
}

@Dao
interface AchievementDao {
    @Query("SELECT * FROM achievements")
    fun getAllAchievements(): Flow<List<AchievementEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(achievements: List<AchievementEntity>)

    @Query("UPDATE achievements SET isUnlocked = 1 WHERE id = :id")
    suspend fun unlockAchievement(id: Int)
}

@Dao
interface InventoryDao {
    @Query("SELECT * FROM inventory")
    fun getAllItems(): Flow<List<InventoryItemEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(items: List<InventoryItemEntity>)

    @Query("UPDATE inventory SET isOwned = 1 WHERE id = :id")
    suspend fun buyItem(id: Int)

    @Query("UPDATE inventory SET isEquipped = :isEquipped WHERE id = :id")
    suspend fun setEquipped(id: Int, isEquipped: Boolean)
}
