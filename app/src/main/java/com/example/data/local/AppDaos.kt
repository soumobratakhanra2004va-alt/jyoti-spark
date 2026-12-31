package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.data.model.AttendanceRecord
import com.example.data.model.DoubtItem
import com.example.data.model.GameScoreRecord
import com.example.data.model.HomeworkItem
import com.example.data.model.StudentProfile
import com.example.data.model.StudyNote
import com.example.data.model.TuitionBatch
import kotlinx.coroutines.flow.Flow

@Dao
interface StudentDao {
    @Query("SELECT * FROM student_profile WHERE id = 1 LIMIT 1")
    fun getProfile(): Flow<StudentProfile?>

    @Query("SELECT * FROM student_profile WHERE id = 1 LIMIT 1")
    suspend fun getProfileSync(): StudentProfile?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProfile(profile: StudentProfile)

    @Update
    suspend fun updateProfile(profile: StudentProfile)

    @Query("UPDATE student_profile SET sparkCoins = sparkCoins + :points WHERE id = 1")
    suspend fun addSparkPoints(points: Int)

    @Query("UPDATE student_profile SET totalGamesPlayed = totalGamesPlayed + 1 WHERE id = 1")
    suspend fun incrementGamesPlayed()

    @Query("UPDATE student_profile SET homeworkDoneCount = homeworkDoneCount + 1 WHERE id = 1")
    suspend fun incrementHomeworkDone()
}

@Dao
interface HomeworkDao {
    @Query("SELECT * FROM homework_items ORDER BY isCompleted ASC, dueDate ASC")
    fun getAllHomework(): Flow<List<HomeworkItem>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertHomework(item: HomeworkItem): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(items: List<HomeworkItem>)

    @Update
    suspend fun updateHomework(item: HomeworkItem)

    @Query("UPDATE homework_items SET isCompleted = 1, completedAt = :timestamp WHERE id = :id")
    suspend fun markCompleted(id: Long, timestamp: Long)

    @Query("DELETE FROM homework_items WHERE id = :id")
    suspend fun deleteHomework(id: Long)
}

@Dao
interface TuitionBatchDao {
    @Query("SELECT * FROM tuition_batches ORDER BY id ASC")
    fun getAllBatches(): Flow<List<TuitionBatch>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBatch(batch: TuitionBatch): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(batches: List<TuitionBatch>)

    @Query("DELETE FROM tuition_batches WHERE id = :id")
    suspend fun deleteBatch(id: Long)
}

@Dao
interface StudyNotesDao {
    @Query("SELECT * FROM study_notes ORDER BY isBookmarked DESC, id DESC")
    fun getAllNotes(): Flow<List<StudyNote>>

    @Query("SELECT * FROM study_notes WHERE subject = :subject ORDER BY id DESC")
    fun getNotesBySubject(subject: String): Flow<List<StudyNote>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertNote(note: StudyNote): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(notes: List<StudyNote>)

    @Update
    suspend fun updateNote(note: StudyNote)

    @Query("UPDATE study_notes SET isBookmarked = CASE WHEN isBookmarked = 1 THEN 0 ELSE 1 END WHERE id = :id")
    suspend fun toggleBookmark(id: Long)

    @Query("DELETE FROM study_notes WHERE id = :id")
    suspend fun deleteNote(id: Long)
}

@Dao
interface AttendanceDao {
    @Query("SELECT * FROM attendance_records ORDER BY dateString DESC")
    fun getAllAttendance(): Flow<List<AttendanceRecord>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAttendance(record: AttendanceRecord): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(records: List<AttendanceRecord>)
}

@Dao
interface GameDao {
    @Query("SELECT * FROM game_scores ORDER BY timestamp DESC")
    fun getAllScores(): Flow<List<GameScoreRecord>>

    @Query("SELECT * FROM game_scores WHERE gameType = :type ORDER BY score DESC LIMIT 5")
    fun getTopScoresForGame(type: String): Flow<List<GameScoreRecord>>

    @Query("SELECT MAX(score) FROM game_scores WHERE gameType = :type")
    fun getHighScoreForGame(type: String): Flow<Int?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertScore(score: GameScoreRecord): Long
}

@Dao
interface DoubtDao {
    @Query("SELECT * FROM doubt_items ORDER BY isResolved ASC, timestamp DESC")
    fun getAllDoubts(): Flow<List<DoubtItem>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDoubt(doubt: DoubtItem): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(doubts: List<DoubtItem>)

    @Query("UPDATE doubt_items SET isResolved = 1, solutionExplanation = :solution WHERE id = :id")
    suspend fun resolveDoubt(id: Long, solution: String)

    @Query("DELETE FROM doubt_items WHERE id = :id")
    suspend fun deleteDoubt(id: Long)
}
