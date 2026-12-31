package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.data.model.AttendanceRecord
import com.example.data.model.DoubtItem
import com.example.data.model.GameScoreRecord
import com.example.data.model.HomeworkItem
import com.example.data.model.StudentProfile
import com.example.data.model.StudyNote
import com.example.data.model.TuitionBatch
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
    entities = [
        StudentProfile::class,
        HomeworkItem::class,
        TuitionBatch::class,
        StudyNote::class,
        AttendanceRecord::class,
        GameScoreRecord::class,
        DoubtItem::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun studentDao(): StudentDao
    abstract fun homeworkDao(): HomeworkDao
    abstract fun tuitionBatchDao(): TuitionBatchDao
    abstract fun studyNotesDao(): StudyNotesDao
    abstract fun attendanceDao(): AttendanceDao
    abstract fun gameDao(): GameDao
    abstract fun doubtDao(): DoubtDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "jyoti_sparks_hub.db"
                )
                .addCallback(DatabaseCallback())
                .build()
                INSTANCE = instance
                instance
            }
        }

        private class DatabaseCallback : RoomDatabase.Callback() {
            override fun onCreate(db: SupportSQLiteDatabase) {
                super.onCreate(db)
                INSTANCE?.let { database ->
                    CoroutineScope(Dispatchers.IO).launch {
                        seedInitialData(database)
                    }
                }
            }
        }

        suspend fun seedInitialData(database: AppDatabase) {
            // Seed Student Profile
            database.studentDao().insertProfile(
                StudentProfile(
                    id = 1,
                    name = "Aarav Sharma",
                    grade = "Class 8",
                    avatarEmoji = "⭐",
                    sparkCoins = 420,
                    streakDays = 7,
                    lastActiveDate = "2026-09-26",
                    totalGamesPlayed = 24,
                    homeworkDoneCount = 14
                )
            )

            // Seed Tuition Batches
            database.tuitionBatchDao().insertAll(
                listOf(
                    TuitionBatch(
                        name = "Sparks Math Wizards",
                        subject = "Mathematics",
                        gradeTarget = "Class 7 - 8",
                        timing = "04:30 PM - 05:45 PM",
                        daysOfWeek = "Mon, Wed, Fri",
                        roomOrBatchCode = "Hall A / Online Live",
                        teacherName = "Mrs. Jyoti Sen",
                        currentTopic = "Linear Equations & Graphing",
                        studentCount = 16
                    ),
                    TuitionBatch(
                        name = "Science Explorers Lab",
                        subject = "Science & Physics",
                        gradeTarget = "Class 8 - 9",
                        timing = "06:00 PM - 07:15 PM",
                        daysOfWeek = "Tue, Thu, Sat",
                        roomOrBatchCode = "Lab B",
                        teacherName = "Dr. K. Mukherjee",
                        currentTopic = "Light Reflection, Refraction & Lens",
                        studentCount = 18
                    ),
                    TuitionBatch(
                        name = "English & Vocabulary Sparks",
                        subject = "English Language",
                        gradeTarget = "Class 6 - 8",
                        timing = "03:15 PM - 04:15 PM",
                        daysOfWeek = "Mon, Wed, Sat",
                        roomOrBatchCode = "Studio 1",
                        teacherName = "Ms. Ananya Das",
                        currentTopic = "Active & Passive Voice + Vocab Boost",
                        studentCount = 12
                    ),
                    TuitionBatch(
                        name = "Junior Sparks Foundation",
                        subject = "Mental Math & Logic",
                        gradeTarget = "Class 4 - 6",
                        timing = "05:00 PM - 06:00 PM",
                        daysOfWeek = "Tue, Thu, Fri",
                        roomOrBatchCode = "Room 3",
                        teacherName = "Mrs. Jyoti Sen",
                        currentTopic = "Speed Multiplication & Fractions",
                        studentCount = 14
                    )
                )
            )

            // Seed Homework Items
            database.homeworkDao().insertAll(
                listOf(
                    HomeworkItem(
                        title = "Solve Exercise 4.2 Linear Equations",
                        subject = "Mathematics",
                        description = "Complete questions 1 to 10 on page 78. Show all algebraic steps clearly.",
                        dueDate = "Today, 7:00 PM",
                        isCompleted = false,
                        sparkReward = 60,
                        teacherName = "Mrs. Jyoti Sen"
                    ),
                    HomeworkItem(
                        title = "Diagram of Convex & Concave Mirror Rays",
                        subject = "Science",
                        description = "Draw ray diagrams for object at F, between F and 2F. Label principal focus and center of curvature.",
                        dueDate = "Tomorrow, 5:00 PM",
                        isCompleted = false,
                        sparkReward = 50,
                        teacherName = "Dr. K. Mukherjee"
                    ),
                    HomeworkItem(
                        title = "Vocabulary Sheet: 15 Synonyms & Antonyms",
                        subject = "English",
                        description = "Write sentences using: Resilient, Prodigious, Meticulous, Candor, and Eloquent.",
                        dueDate = "Monday, 4:00 PM",
                        isCompleted = true,
                        sparkReward = 40,
                        teacherName = "Ms. Ananya Das",
                        completedAt = System.currentTimeMillis() - 86400000
                    ),
                    HomeworkItem(
                        title = "Practice 10 Speed Math Drills",
                        subject = "Mental Math",
                        description = "Complete 2-digit multiplication table drills up to 25.",
                        dueDate = "Sunday, 8:00 PM",
                        isCompleted = true,
                        sparkReward = 45,
                        teacherName = "Mrs. Jyoti Sen",
                        completedAt = System.currentTimeMillis() - 172800000
                    )
                )
            )

            // Seed Study Notes & Formula Sheets
            database.studyNotesDao().insertAll(
                listOf(
                    StudyNote(
                        title = "Key Algebraic Identities",
                        subject = "Mathematics",
                        category = "Formulas",
                        content = "Essential algebraic identities needed for fast factoring and solving polynomial equations.",
                        keyPoints = "(a + b)² = a² + 2ab + b²|(a - b)² = a² - 2ab + b²|a² - b² = (a - b)(a + b)|(x + a)(x + b) = x² + (a + b)x + ab",
                        isBookmarked = true
                    ),
                    StudyNote(
                        title = "Laws of Reflection & Mirror Formula",
                        subject = "Science",
                        category = "CheatSheet",
                        content = "1. Angle of incidence equals angle of reflection (∠i = ∠r).\n2. Incident ray, reflected ray, and normal lie on the same plane.\nMirror Formula: 1/f = 1/v + 1/u.\nMagnification m = -v/u = h'/h.",
                        keyPoints = "∠i = ∠r|1/f = 1/v + 1/u|m = -v/u = h'/h|Focal length of convex mirror is positive, concave is negative",
                        isBookmarked = true
                    ),
                    StudyNote(
                        title = "Rules of Active & Passive Voice",
                        subject = "English",
                        category = "Rules",
                        content = "Subject performs action in Active Voice; Subject receives action in Passive Voice.\nPresent Simple: S + V1 + O -> O + is/am/are + V3 + by S.\nPast Continuous: S + was/were + V-ing -> O + was/were + being + V3 + by S.",
                        keyPoints = "Always use Past Participle (V3) in passive|Include 'by' phrase when agent is relevant|Tense never changes, only form changes",
                        isBookmarked = false
                    ),
                    StudyNote(
                        title = "Speed Math Tricks: Square Numbers Ending in 5",
                        subject = "Mental Math",
                        category = "Summary",
                        content = "To square any number ending with 5:\n1. Multiply the leading digit by the next integer (n * (n + 1)).\n2. Suffix '25'.\nExample: 35² = (3*4) & 25 = 1225. 75² = (7*8) & 25 = 5625.",
                        keyPoints = "n5² = (n * (n+1))25|35² = 1225|65² = 4225|95² = 9025",
                        isBookmarked = true
                    )
                )
            )

            // Seed Attendance Records
            database.attendanceDao().insertAll(
                listOf(
                    AttendanceRecord(
                        dateString = "2026-09-26",
                        dayOfWeek = "Saturday",
                        batchName = "Science Explorers Lab",
                        status = "PRESENT",
                        topicCovered = "Ray tracing for concave mirrors",
                        remarks = "Answered all oral questions promptly"
                    ),
                    AttendanceRecord(
                        dateString = "2026-09-25",
                        dayOfWeek = "Friday",
                        batchName = "Sparks Math Wizards",
                        status = "PRESENT",
                        topicCovered = "Elimination method in 2-variable equations",
                        remarks = "Top scorer in class spot test"
                    ),
                    AttendanceRecord(
                        dateString = "2026-09-23",
                        dayOfWeek = "Wednesday",
                        batchName = "Sparks Math Wizards",
                        status = "PRESENT",
                        topicCovered = "Substitution method in linear systems",
                        remarks = "Homework submitted on time"
                    ),
                    AttendanceRecord(
                        dateString = "2026-09-22",
                        dayOfWeek = "Tuesday",
                        batchName = "Science Explorers Lab",
                        status = "PRESENT",
                        topicCovered = "Spherical mirrors & terms: Pole, Focus, Curvature",
                        remarks = "Very engaged in practical demonstration"
                    ),
                    AttendanceRecord(
                        dateString = "2026-09-20",
                        dayOfWeek = "Sunday",
                        batchName = "Weekly Revision & Mock Drill",
                        status = "PRESENT",
                        topicCovered = "Weekly mock test & error analysis",
                        remarks = "Scored 94/100"
                    )
                )
            )

            // Seed Doubts
            database.doubtDao().insertAll(
                listOf(
                    DoubtItem(
                        subject = "Mathematics",
                        topic = "Linear Equations",
                        question = "Why do we multiply by LCM when clearing fractions in equations like x/2 + x/3 = 10?",
                        solutionExplanation = "Multiplying every term on both sides by the LCM (6) cancels out all denominators without altering equality: 6*(x/2) + 6*(x/3) = 6*10 -> 3x + 2x = 60 -> 5x = 60 -> x = 12. It transforms the fraction equation into simple integers!",
                        isResolved = true,
                        askedBy = "Aarav Sharma",
                        answeredBy = "Teacher Jyoti"
                    ),
                    DoubtItem(
                        subject = "Science",
                        topic = "Refraction",
                        question = "Why does a pencil appear bent when placed in a glass of water?",
                        solutionExplanation = "Light travels slower in water than in air because water is optically denser. As light rays travel from water into air, they bend AWAY from the normal at the surface. To our eyes, the rays seem to originate from a shallower point, creating the illusion of a bent pencil.",
                        isResolved = true,
                        askedBy = "Aarav Sharma",
                        answeredBy = "Dr. K. Mukherjee"
                    )
                )
            )

            // Seed Initial Game Scores
            database.gameDao().insertScore(
                GameScoreRecord(
                    gameType = "MATH_RUSH",
                    score = 850,
                    accuracy = 95,
                    maxStreak = 12,
                    stars = 3,
                    sparkCoinsEarned = 75
                )
            )
            database.gameDao().insertScore(
                GameScoreRecord(
                    gameType = "WORD_SPARK",
                    score = 720,
                    accuracy = 90,
                    maxStreak = 8,
                    stars = 3,
                    sparkCoinsEarned = 60
                )
            )
            database.gameDao().insertScore(
                GameScoreRecord(
                    gameType = "SCIENCE_LAB",
                    score = 680,
                    accuracy = 88,
                    maxStreak = 7,
                    stars = 2,
                    sparkCoinsEarned = 50
                )
            )
        }
    }
}
