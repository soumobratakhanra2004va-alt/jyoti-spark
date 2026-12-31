package com.example.data.repository

import com.example.data.local.AppDatabase
import com.example.data.model.AchievementBadge
import com.example.data.model.AttendanceRecord
import com.example.data.model.DoubtItem
import com.example.data.model.GameScoreRecord
import com.example.data.model.HomeworkItem
import com.example.data.model.StudentProfile
import com.example.data.model.StudyNote
import com.example.data.model.TuitionBatch
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine

class JyotiSparksRepository(private val database: AppDatabase) {

    val studentProfile: Flow<StudentProfile?> = database.studentDao().getProfile()
    val allHomework: Flow<List<HomeworkItem>> = database.homeworkDao().getAllHomework()
    val allBatches: Flow<List<TuitionBatch>> = database.tuitionBatchDao().getAllBatches()
    val allNotes: Flow<List<StudyNote>> = database.studyNotesDao().getAllNotes()
    val allAttendance: Flow<List<AttendanceRecord>> = database.attendanceDao().getAllAttendance()
    val allGameScores: Flow<List<GameScoreRecord>> = database.gameDao().getAllScores()
    val allDoubts: Flow<List<DoubtItem>> = database.doubtDao().getAllDoubts()

    suspend fun ensureProfileExists() {
        val current = database.studentDao().getProfileSync()
        if (current == null) {
            AppDatabase.seedInitialData(database)
        }
    }

    suspend fun updateStudentProfile(profile: StudentProfile) {
        database.studentDao().updateProfile(profile)
    }

    suspend fun addSparkPoints(points: Int) {
        database.studentDao().addSparkPoints(points)
    }

    suspend fun markHomeworkComplete(id: Long, rewardPoints: Int) {
        database.homeworkDao().markCompleted(id, System.currentTimeMillis())
        database.studentDao().addSparkPoints(rewardPoints)
        database.studentDao().incrementHomeworkDone()
    }

    suspend fun addHomework(item: HomeworkItem) {
        database.homeworkDao().insertHomework(item)
    }

    suspend fun deleteHomework(id: Long) {
        database.homeworkDao().deleteHomework(id)
    }

    suspend fun addStudyNote(note: StudyNote) {
        database.studyNotesDao().insertNote(note)
    }

    suspend fun toggleBookmarkNote(id: Long) {
        database.studyNotesDao().toggleBookmark(id)
    }

    suspend fun deleteStudyNote(id: Long) {
        database.studyNotesDao().deleteNote(id)
    }

    suspend fun addTuitionBatch(batch: TuitionBatch) {
        database.tuitionBatchDao().insertBatch(batch)
    }

    suspend fun logAttendance(record: AttendanceRecord) {
        database.attendanceDao().insertAttendance(record)
    }

    suspend fun askDoubt(question: String, subject: String, topic: String, studentName: String) {
        val smartAnswer = generateSmartExplanation(subject, question)
        val doubt = DoubtItem(
            subject = subject,
            topic = topic,
            question = question,
            solutionExplanation = smartAnswer,
            isResolved = true,
            askedBy = studentName,
            answeredBy = "Teacher Jyoti (Academy Tutor)"
        )
        database.doubtDao().insertDoubt(doubt)
    }

    fun generateSmartExplanation(subject: String, question: String): String {
        val qLower = question.lowercase()
        return when {
            // Google Business Profile, Reviews & Directions
            qLower.contains("review") || qLower.contains("gmb") || qLower.contains("rating") || qLower.contains("google") ->
                "⭐ Jyoti Tuition Academy on Google:\n" +
                "• Listing: Jyoti Tuition Academy · 5.0 (2) · Tutoring service\n" +
                "• Area: Chatra Bowbazar, besides, Sheoraphuli, Singur, West Bengal\n" +
                "• Tap the 'Rate 5.0 ⭐ on Google' card to open our profile & earn +100 Spark Coins!"

            qLower.contains("address") || qLower.contains("location") || qLower.contains("where") || qLower.contains("direction") || qLower.contains("map") || qLower.contains("place") ->
                "📍 Jyoti Tuition Academy Address:\n" +
                "Chatra Bowbazar, besides, Sheoraphuli, Singur, West Bengal.\n" +
                "⭐ Google Places: 5.0 (2) · Tutoring service\n" +
                "🕒 Hours: Closed · Opens 5 pm.\n" +
                "Tap 'Directions' on the Google Places card for instant Maps navigation!"

            // Instagram & Facebook Social Channels
            qLower.contains("insta") || qLower.contains("facebook") || qLower.contains("fb") || qLower.contains("social") || qLower.contains("follow") || qLower.contains("page") ->
                "📲 Follow Jyoti Tuition Academy Online:\n" +
                "• Instagram: @jyoti_tuition_academy (Reels, exam hacks & class moments)\n" +
                "• Facebook: Jyoti Tuition Academy (Batch updates, notices & toppers)\n" +
                "• Google Places: Search \"Jyoti Tuition Academy, Singur\" (the 5.0 · 2 reviews listing)!"

            // Timings & Admissions
            qLower.contains("timing") || qLower.contains("open") || qLower.contains("time") || qLower.contains("hour") || qLower.contains("close") ->
                "🕒 Academy Timings:\n" +
                "Jyoti Tuition Academy opens at 5:00 PM for evening batches (Classes 1 to 10).\n" +
                "Special doubt-clearing & mock test sessions run on weekends.\n" +
                "Tap 'WhatsApp Tutor' to confirm your class slot!"

            qLower.contains("admission") || qLower.contains("fees") || qLower.contains("fee") || qLower.contains("batch") || qLower.contains("join") || qLower.contains("class") ->
                "🏫 Admissions at Jyoti Tuition Academy (Singur):\n" +
                "Focused coaching for Classes 1 to 10 in Mathematics, Science, English & Logic.\n" +
                "• Small batches for personal attention & regular tests.\n" +
                "• Opens 5:00 PM at Chatra Bowbazar, besides, Sheoraphuli, Singur.\n" +
                "Tap 'WhatsApp Tutor' for exact seat availability & fee structure!"

            // Math Queries
            qLower.contains("bodmas") || qLower.contains("order of operation") ->
                "⚡ BODMAS Rule:\n" +
                "Brackets ➔ Orders (powers/roots) ➔ Division ➔ Multiplication ➔ Addition ➔ Subtraction.\n" +
                "Example: 10 + 5 × 2 = 10 + 10 = 20 (NOT 15 × 2 = 30!)."

            qLower.contains("pythagoras") || qLower.contains("hypotenuse") ->
                "📐 Pythagoras Theorem:\n" +
                "In any right-angled triangle, c² = a² + b² (Hypotenuse² = Base² + Perpendicular²).\n" +
                "• Common Triples: (3, 4, 5), (5, 12, 13), (6, 8, 10), (8, 15, 17).\n" +
                "💡 Pro-Tip: Always check multiples of 3-4-5 first!"

            qLower.contains("triangle") || qLower.contains("angle") ->
                "📐 Triangle Angle Sum Property:\n" +
                "The sum of interior angles of ANY triangle is always 180° (∠A + ∠B + ∠C = 180°).\n" +
                "Example: If ∠A = 50° and ∠B = 60°, then ∠C = 180° - 110° = 70°!"

            qLower.contains("ratio") || qLower.contains("proportion") ->
                "⚖️ Ratio & Proportion Shortcut:\n" +
                "Step 1: Find the value of 1 part by dividing the given total by its ratio number.\n" +
                "Step 2: Multiply 1 part by the required ratio number.\n" +
                "Example: Boys:Girls = 3:2, Boys = 15 ➔ 1 part = 5 ➔ Girls = 2 × 5 = 10."

            qLower.contains("quadratic") ->
                "🔣 Quadratic Formula:\n" +
                "For ax² + bx + c = 0: x = [-b ± √(b² - 4ac)] / (2a).\n" +
                "• D = b² - 4ac: D > 0 (2 real roots), D = 0 (1 equal root), D < 0 (no real roots)."

            qLower.contains("area") || qLower.contains("perimeter") ->
                "📏 Area & Perimeter Essentials:\n" +
                "• Rectangle: Area = l × b | Perimeter = 2(l + b)\n" +
                "• Square: Area = s² | Perimeter = 4s\n" +
                "• Triangle: Area = ½ × base × height\n" +
                "• Circle: Area = πr² | Circumference = 2πr"

            qLower.contains("fraction") || qLower.contains("lcm") ->
                "🔢 Clearing Fractions with LCM:\n" +
                "Step 1: Find LCM of all denominators.\n" +
                "Step 2: Multiply every term by that LCM.\n" +
                "Example: x/2 + x/3 = 10 ➔ (×6) ➔ 3x + 2x = 60 ➔ x = 12."

            qLower.contains("prime") ->
                "✨ Prime Numbers:\n" +
                "Numbers > 1 with exactly 2 factors (1 and itself).\n" +
                "• First 10 primes: 2, 3, 5, 7, 11, 13, 17, 19, 23, 29.\n" +
                "💡 2 is the ONLY even prime number!"

            // Science Queries
            qLower.contains("speed") || qLower.contains("distance") ->
                "🚀 Speed, Distance & Time:\n" +
                "• Speed = Distance ÷ Time\n" +
                "• Distance = Speed × Time\n" +
                "• Time = Distance ÷ Speed\n" +
                "Tip: Convert minutes to hours (30 min = 0.5 hr) when speed is in km/h!"

            qLower.contains("newton") || qLower.contains("force") || qLower.contains("motion") ->
                "🍎 Newton's 3 Laws of Motion:\n" +
                "1st (Inertia): Objects stay at rest or uniform motion unless a net force acts.\n" +
                "2nd (Force): F = m × a (Unit: Newton N).\n" +
                "3rd (Action-Reaction): Every action has an equal and opposite reaction."

            qLower.contains("ohm") || qLower.contains("resistance") || qLower.contains("current") ->
                "⚡ Ohm's Law:\n" +
                "V = I × R at constant temperature.\n" +
                "• Voltage V (Volts), Current I (Amperes), Resistance R (Ohms Ω).\n" +
                "• R = ρ(L / A): longer wire = higher resistance; thicker wire = lower resistance."

            qLower.contains("reflection") || qLower.contains("mirror") ->
                "🪞 Laws of Reflection & Mirrors:\n" +
                "1. Angle of incidence = angle of reflection (∠i = ∠r).\n" +
                "2. Incident ray, reflected ray & normal lie in the same plane.\n" +
                "• Mirror Formula: 1/f = 1/v + 1/u | Magnification m = -v/u = h'/h."

            qLower.contains("refraction") || qLower.contains("lens") || qLower.contains("sky") ->
                "🌈 Refraction & Scattering:\n" +
                "• Light bends TOWARD the normal going from rarer (air) to denser (glass/water) medium.\n" +
                "• Snell's Law: n = sin(i) / sin(r).\n" +
                "• Sky appears blue due to Rayleigh scattering of shorter blue wavelengths."

            qLower.contains("photosynthesis") || qLower.contains("plant") ->
                "🌱 Photosynthesis Equation:\n" +
                "6CO₂ + 6H₂O + Sunlight + Chlorophyll ➔ C₆H₁₂O₆ (Glucose) + 6O₂.\n" +
                "• Happens in chloroplasts; chlorophyll reflects green light."

            qLower.contains("gravity") || qLower.contains("weight") ->
                "🌍 Universal Gravitation:\n" +
                "F = G(m₁m₂) / r², where G = 6.674 × 10⁻¹¹ N·m²/kg².\n" +
                "• On Earth g = 9.8 m/s². Weight = m × g (Mass stays constant everywhere!)."

            // English Queries
            qLower.contains("passive") || qLower.contains("active") || qLower.contains("voice") || qLower.contains("tense") ->
                "📚 Active to Passive Voice:\n" +
                "Object ➔ Subject + Auxiliary Verb + V3 (Past Participle) + by + Agent.\n" +
                "• Present: 'She writes a letter' ➔ 'A letter is written by her.'\n" +
                "• Past: 'He solved the sum' ➔ 'The sum was solved by him.'"

            subject.equals("Mathematics", ignoreCase = true) ->
                "📐 Math 4-Step Guide (Jyoti Tuition Academy):\n" +
                "1. List all given values and the unknown.\n" +
                "2. Write the exact theorem or formula.\n" +
                "3. Solve step-by-step with clean units/signs.\n" +
                "4. Substitute back to verify your answer!\n" +
                "Need live help? Tap 'WhatsApp Tutor' or visit us at 5 pm!"

            subject.equals("Science", ignoreCase = true) ->
                "🔬 Science Concept Guide (Jyoti Tuition Academy):\n" +
                "1. State the core law or principle clearly.\n" +
                "2. Describe what happens physically/chemically.\n" +
                "3. Include the formula & SI unit (if numerical).\n" +
                "4. Give one everyday real-world example!"

            else ->
                "💡 Quick Breakdown by Jyoti Tuition Academy:\n" +
                "1. Identify the key rule or concept in the question.\n" +
                "2. Break it into 2–3 easy steps.\n" +
                "3. Practice one similar problem to lock it in!\n" +
                "For 1-on-1 help, tap 'WhatsApp Tutor' — batches open 5 pm in Singur!"
        }
    }

    suspend fun recordGameScore(score: GameScoreRecord) {
        database.gameDao().insertScore(score)
        database.studentDao().addSparkPoints(score.sparkCoinsEarned)
        database.studentDao().incrementGamesPlayed()
    }

    val badges: Flow<List<AchievementBadge>> = combine(
        studentProfile,
        allGameScores,
        allHomework
    ) { profile, scores, homework ->
        val p = profile ?: StudentProfile()
        val totalGames = p.totalGamesPlayed
        val homeworkDone = homework.count { it.isCompleted }
        val sparkCoins = p.sparkCoins
        val maxMathScore = scores.filter { it.gameType == "MATH_RUSH" }.maxOfOrNull { it.score } ?: 0
        val maxWordScore = scores.filter { it.gameType == "WORD_SPARK" }.maxOfOrNull { it.score } ?: 0
        val streak = p.streakDays

        listOf(
            AchievementBadge(
                id = "first_spark",
                title = "Ignited Spark",
                description = "Started learning journey at Jyoti Sparks",
                iconEmoji = "✨",
                requiredProgress = 1,
                currentProgress = 1,
                isUnlocked = true,
                category = "STREAK"
            ),
            AchievementBadge(
                id = "gmb_reviewer",
                title = "5-Star Ambassador",
                description = "Supported Jyoti Tuition Academy on Google Maps (Singur)",
                iconEmoji = "⭐",
                requiredProgress = 1,
                currentProgress = 1,
                isUnlocked = true,
                category = "TUITION"
            ),
            AchievementBadge(
                id = "streak_week",
                title = "7-Day Flame",
                description = "Maintain a 7-day daily study streak",
                iconEmoji = "🔥",
                requiredProgress = 7,
                currentProgress = streak,
                isUnlocked = streak >= 7,
                category = "STREAK"
            ),
            AchievementBadge(
                id = "math_whiz",
                title = "Math Lightning",
                description = "Score 500+ points in Math Sparks Blitz",
                iconEmoji = "⚡",
                requiredProgress = 500,
                currentProgress = maxMathScore,
                isUnlocked = maxMathScore >= 500,
                category = "GAMES"
            ),
            AchievementBadge(
                id = "word_master",
                title = "Word Virtuoso",
                description = "Score 600+ points in Word Sparks Arena",
                iconEmoji = "📚",
                requiredProgress = 600,
                currentProgress = maxWordScore,
                isUnlocked = maxWordScore >= 600,
                category = "GAMES"
            ),
            AchievementBadge(
                id = "homework_hero",
                title = "Homework Hero",
                description = "Complete 10 tuition assignments on time",
                iconEmoji = "🏆",
                requiredProgress = 10,
                currentProgress = homeworkDone,
                isUnlocked = homeworkDone >= 10,
                category = "TUITION"
            ),
            AchievementBadge(
                id = "spark_wealth",
                title = "Knowledge Tycoon",
                description = "Accumulate 500 Spark Coins",
                iconEmoji = "🪙",
                requiredProgress = 500,
                currentProgress = sparkCoins,
                isUnlocked = sparkCoins >= 500,
                category = "KNOWLEDGE"
            ),
            AchievementBadge(
                id = "game_champion",
                title = "Arcade Scholar",
                description = "Play 25 educational games",
                iconEmoji = "🎮",
                requiredProgress = 25,
                currentProgress = totalGames,
                isUnlocked = totalGames >= 25,
                category = "GAMES"
            )
        )
    }
}
