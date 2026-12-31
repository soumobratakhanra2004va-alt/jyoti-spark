package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.AppDatabase
import com.example.data.model.AchievementBadge
import com.example.data.model.AttendanceRecord
import com.example.data.model.DoubtItem
import com.example.data.model.GameScoreRecord
import com.example.data.model.HomeworkItem
import com.example.data.model.StudentProfile
import com.example.data.model.StudyNote
import com.example.data.model.TuitionBatch
import com.example.data.repository.JyotiSparksRepository
import com.example.data.model.BrainPuzzle
import com.example.data.model.GradeTier
import com.example.data.repository.BrainPuzzleRepository
import com.example.ui.components.SparkyMood
import com.example.ui.screens.home.AppLanguage
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlin.random.Random

// Screen routes / destinations
enum class AppScreen {
    HOME,
    GAMES_HUB,
    BRAIN_PUZZLE,
    MATH_GAME,
    WORD_GAME,
    SCIENCE_GAME,
    MEMORY_GAME,
    TUITION_HUB,
    HOMEWORK,
    STUDY_NOTES,
    DOUBTS,
    ATTENDANCE,
    PROFILE
}

// Brain Puzzle State (Class 1 to 8)
data class BrainPuzzleState(
    val selectedTier: GradeTier = GradeTier.MIDDLE,
    val currentPuzzle: BrainPuzzle? = null,
    val selectedOptionIndex: Int? = null,
    val isAnswerChecked: Boolean = false,
    val isCorrect: Boolean? = null,
    val showHint: Boolean = false,
    val solvedPuzzleIds: Set<String> = emptySet(),
    val mascotMood: SparkyMood = SparkyMood.HAPPY,
    val mascotMessage: String = "Pick your star tier and crack today's cosmic puzzle! ⭐",
    val earnedCoinsThisSession: Int = 0,
    val isCelebrationVisible: Boolean = false
)

// Math Game State
data class MathQuestion(
    val prompt: String,
    val options: List<Int>,
    val correctIndex: Int,
    val explanation: String
)

data class MathGameState(
    val isRunning: Boolean = false,
    val isGameOver: Boolean = false,
    val currentQuestion: MathQuestion? = null,
    val score: Int = 0,
    val comboMultiplier: Int = 1,
    val streak: Int = 0,
    val maxStreak: Int = 0,
    val timeLeftSeconds: Int = 45,
    val totalQuestions: Int = 0,
    val correctAnswers: Int = 0,
    val feedbackMessage: String? = null,
    val lastSelectedOption: Int? = null,
    val isLastAnswerCorrect: Boolean? = null
)

// Word Game State
data class WordPuzzle(
    val word: String,
    val scrambled: String,
    val hint: String,
    val definition: String,
    val category: String
)

data class WordGameState(
    val isRunning: Boolean = false,
    val isGameOver: Boolean = false,
    val currentPuzzleIndex: Int = 0,
    val currentPuzzle: WordPuzzle? = null,
    val userGuess: String = "",
    val score: Int = 0,
    val streak: Int = 0,
    val showHint: Boolean = false,
    val solvedWords: Int = 0,
    val feedbackMessage: String? = null,
    val isCorrect: Boolean? = null
)

// Science Lab Quiz State
data class ScienceQuestion(
    val question: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String,
    val topic: String
)

data class ScienceGameState(
    val isRunning: Boolean = false,
    val isGameOver: Boolean = false,
    val currentIndex: Int = 0,
    val currentQuestion: ScienceQuestion? = null,
    val selectedOption: Int? = null,
    val isAnswerChecked: Boolean = false,
    val score: Int = 0,
    val correctCount: Int = 0,
    val totalQuestions: Int = 5
)

// Memory Match Game State
data class MemoryCard(
    val id: Int,
    val matchId: Int,
    val text: String,
    val isFlipped: Boolean = false,
    val isMatched: Boolean = false
)

data class MemoryGameState(
    val isRunning: Boolean = false,
    val isGameOver: Boolean = false,
    val cards: List<MemoryCard> = emptyList(),
    val flippedCardIndices: List<Int> = emptyList(),
    val moves: Int = 0,
    val matchesFound: Int = 0,
    val score: Int = 0,
    val secondsElapsed: Int = 0
)

class JyotiSparksViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: JyotiSparksRepository

    init {
        val database = AppDatabase.getDatabase(application)
        repository = JyotiSparksRepository(database)
        viewModelScope.launch {
            repository.ensureProfileExists()
        }
        viewModelScope.launch {
            repository.studentProfile.collect { profile ->
                val parsed = parseClassNumber(profile?.grade)
                if (parsed != null && !_hasUserPickedClass) {
                    _selectedClass.value = parsed
                    val tier = when (parsed) {
                        in 1..3 -> GradeTier.JUNIOR
                        in 4..5 -> GradeTier.MIDDLE
                        else -> GradeTier.SENIOR
                    }
                    selectBrainPuzzleTier(tier)
                }
            }
        }
    }

    private var _hasUserPickedClass = false

    private fun parseClassNumber(gradeText: String?): Int? {
        if (gradeText.isNullOrBlank()) return null
        val digits = gradeText.filter { it.isDigit() }.toIntOrNull() ?: return null
        return digits.coerceIn(1, 8)
    }

    // Active Screen & Navigation
    private val _currentScreen = MutableStateFlow(AppScreen.HOME)
    val currentScreen: StateFlow<AppScreen> = _currentScreen.asStateFlow()

    fun navigateTo(screen: AppScreen) {
        _currentScreen.value = screen
    }

    // Reactive State from Repository
    val studentProfile: StateFlow<StudentProfile?> = repository.studentProfile
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    val allHomework: StateFlow<List<HomeworkItem>> = repository.allHomework
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val allBatches: StateFlow<List<TuitionBatch>> = repository.allBatches
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val allNotes: StateFlow<List<StudyNote>> = repository.allNotes
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val allAttendance: StateFlow<List<AttendanceRecord>> = repository.allAttendance
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val allGameScores: StateFlow<List<GameScoreRecord>> = repository.allGameScores
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val allDoubts: StateFlow<List<DoubtItem>> = repository.allDoubts
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val badges: StateFlow<List<AchievementBadge>> = repository.badges
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Profile Actions
    fun updateProfile(name: String, grade: String, avatar: String) {
        parseClassNumber(grade)?.let { cls ->
            _hasUserPickedClass = true
            _selectedClass.value = cls
            val tier = when (cls) {
                in 1..3 -> GradeTier.JUNIOR
                in 4..5 -> GradeTier.MIDDLE
                else -> GradeTier.SENIOR
            }
            selectBrainPuzzleTier(tier)
        }
        viewModelScope.launch {
            val current = studentProfile.value ?: StudentProfile()
            repository.updateStudentProfile(
                current.copy(name = name, grade = grade, avatarEmoji = avatar)
            )
        }
    }

    // Homework Actions
    fun completeHomework(item: HomeworkItem) {
        viewModelScope.launch {
            repository.markHomeworkComplete(item.id, item.sparkReward)
        }
    }

    fun addHomework(title: String, subject: String, desc: String, dueDate: String, reward: Int) {
        viewModelScope.launch {
            val item = HomeworkItem(
                title = title,
                subject = subject,
                description = desc,
                dueDate = dueDate,
                sparkReward = reward
            )
            repository.addHomework(item)
        }
    }

    fun deleteHomework(id: Long) {
        viewModelScope.launch {
            repository.deleteHomework(id)
        }
    }

    // Notes Actions
    fun addStudyNote(title: String, subject: String, category: String, content: String, keyPoints: String) {
        viewModelScope.launch {
            val note = StudyNote(
                title = title,
                subject = subject,
                category = category,
                content = content,
                keyPoints = keyPoints,
                isBookmarked = false
            )
            repository.addStudyNote(note)
        }
    }

    fun toggleBookmarkNote(id: Long) {
        viewModelScope.launch {
            repository.toggleBookmarkNote(id)
        }
    }

    fun deleteStudyNote(id: Long) {
        viewModelScope.launch {
            repository.deleteStudyNote(id)
        }
    }

    private val _hasClaimedReviewReward = MutableStateFlow(false)
    val hasClaimedReviewReward: StateFlow<Boolean> = _hasClaimedReviewReward.asStateFlow()

    fun claimGoogleReviewReward() {
        if (!_hasClaimedReviewReward.value) {
            _hasClaimedReviewReward.value = true
            viewModelScope.launch {
                repository.addSparkPoints(100)
            }
        }
    }

    // Kid-Friendly Home State: Class 1–8 Selector, Language (EN/বাং/हिं), Daily Star Chest
    private val _selectedClass = MutableStateFlow(1)
    val selectedClass: StateFlow<Int> = _selectedClass.asStateFlow()

    private val _selectedLanguage = MutableStateFlow(AppLanguage.EN)
    val selectedLanguage: StateFlow<AppLanguage> = _selectedLanguage.asStateFlow()

    private val _hasOpenedDailyChest = MutableStateFlow(false)
    val hasOpenedDailyChest: StateFlow<Boolean> = _hasOpenedDailyChest.asStateFlow()

    fun selectClass(classNumber: Int) {
        val clamped = classNumber.coerceIn(1, 8)
        _hasUserPickedClass = true
        _selectedClass.value = clamped
        val tier = when (clamped) {
            in 1..3 -> GradeTier.JUNIOR
            in 4..5 -> GradeTier.MIDDLE
            else -> GradeTier.SENIOR
        }
        selectBrainPuzzleTier(tier)
        viewModelScope.launch {
            val current = studentProfile.value ?: return@launch
            repository.updateStudentProfile(current.copy(grade = "Class $clamped"))
        }
    }

    fun selectLanguage(language: AppLanguage) {
        _selectedLanguage.value = language
    }

    fun openDailyStarChest(): Int {
        if (_hasOpenedDailyChest.value) return 0
        _hasOpenedDailyChest.value = true
        val reward = 50
        viewModelScope.launch {
            repository.addSparkPoints(reward)
        }
        return reward
    }

    // Doubts & Fast Queries Actions
    fun askDoubt(question: String, subject: String, topic: String) {
        val studentName = studentProfile.value?.name ?: "Student"
        viewModelScope.launch {
            repository.askDoubt(question, subject, topic, studentName)
            repository.addSparkPoints(15) // +15 reward for asking queries
        }
    }

    fun askDoubtInstant(question: String, subject: String, topic: String = "Quick Query"): String {
        val trimmed = question.trim()
        val answer = repository.generateSmartExplanation(subject, trimmed)
        val studentName = studentProfile.value?.name ?: "Student"
        viewModelScope.launch {
            repository.askDoubt(trimmed, subject, topic, studentName)
            repository.addSparkPoints(15) // +15 reward for asking queries
        }
        return answer
    }

    // Batches Actions
    fun addTuitionBatch(name: String, subject: String, grade: String, timing: String, days: String, teacher: String) {
        viewModelScope.launch {
            repository.addTuitionBatch(
                TuitionBatch(
                    name = name,
                    subject = subject,
                    gradeTarget = grade,
                    timing = timing,
                    daysOfWeek = days,
                    roomOrBatchCode = "Hall C / Online",
                    teacherName = teacher,
                    currentTopic = "Foundations & Practice",
                    studentCount = 10
                )
            )
        }
    }

    // Attendance Actions
    fun logAttendance(batchName: String, status: String, topic: String, remarks: String) {
        viewModelScope.launch {
            val dateStr = "2026-09-26"
            repository.logAttendance(
                AttendanceRecord(
                    dateString = dateStr,
                    dayOfWeek = "Saturday",
                    batchName = batchName,
                    status = status,
                    topicCovered = topic,
                    remarks = remarks
                )
            )
            if (status == "PRESENT") {
                repository.addSparkPoints(25)
            }
        }
    }

    // ==========================================
    // 1. MATH SPARKS BLITZ GAME LOGIC
    // ==========================================
    private val _mathGameState = MutableStateFlow(MathGameState())
    val mathGameState: StateFlow<MathGameState> = _mathGameState.asStateFlow()
    private var mathTimerJob: Job? = null

    fun startMathGame() {
        mathTimerJob?.cancel()
        _mathGameState.value = MathGameState(
            isRunning = true,
            isGameOver = false,
            score = 0,
            comboMultiplier = 1,
            streak = 0,
            maxStreak = 0,
            timeLeftSeconds = 45,
            totalQuestions = 0,
            correctAnswers = 0
        )
        generateNextMathQuestion()
        startMathTimer()
    }

    private fun startMathTimer() {
        mathTimerJob = viewModelScope.launch {
            while (_mathGameState.value.timeLeftSeconds > 0 && _mathGameState.value.isRunning) {
                delay(1000)
                val currentSec = _mathGameState.value.timeLeftSeconds - 1
                if (currentSec <= 0) {
                    endMathGame()
                    break
                } else {
                    _mathGameState.value = _mathGameState.value.copy(timeLeftSeconds = currentSec)
                }
            }
        }
    }

    private fun generateNextMathQuestion() {
        val studentClass = _selectedClass.value
        val opCount = when (studentClass) {
            in 1..2 -> 2 // +, -
            in 3..4 -> 3 // +, -, ×
            else -> 4    // +, -, ×, ÷ / squares
        }
        val op = Random.nextInt(opCount)
        val a: Int
        val b: Int
        val prompt: String
        val answer: Int
        val expl: String

        when (op) {
            0 -> { // Addition scaled by Class 1–8
                val maxAdd = when (studentClass) {
                    1 -> 12
                    2 -> 25
                    3 -> 45
                    in 4..5 -> 75
                    else -> 120
                }
                a = Random.nextInt(2, maxAdd)
                b = Random.nextInt(2, maxAdd)
                prompt = "$a + $b"
                answer = a + b
                expl = "$a + $b = $answer"
            }
            1 -> { // Subtraction scaled by Class 1–8
                val maxSub = when (studentClass) {
                    1 -> 15
                    2 -> 30
                    3 -> 60
                    in 4..5 -> 95
                    else -> 150
                }
                a = Random.nextInt(maxOf(6, maxSub / 3), maxSub)
                b = Random.nextInt(2, a)
                prompt = "$a - $b"
                answer = a - b
                expl = "$a - $b = $answer"
            }
            2 -> { // Multiplication scaled by Class 3–8
                val maxFactor = if (studentClass <= 4) 10 else if (studentClass <= 6) 13 else 16
                a = Random.nextInt(2, maxFactor)
                b = Random.nextInt(2, maxFactor)
                prompt = "$a × $b"
                answer = a * b
                expl = "$a × $b = $answer"
            }
            else -> { // Division or squares for Class 5–8
                if (studentClass <= 6 || Random.nextBoolean()) {
                    val divisor = Random.nextInt(3, if (studentClass <= 6) 10 else 12)
                    answer = Random.nextInt(3, if (studentClass <= 6) 12 else 16)
                    val dividend = divisor * answer
                    prompt = "$dividend ÷ $divisor"
                    expl = "$dividend ÷ $divisor = $answer"
                } else {
                    val base = Random.nextInt(4, if (studentClass == 7) 12 else 16)
                    prompt = "$base²"
                    answer = base * base
                    expl = "$base squared is $answer"
                }
            }
        }

        // Generate 4 distinct options including correct answer
        val optionsSet = mutableSetOf(answer)
        while (optionsSet.size < 4) {
            val delta = Random.nextInt(-10, 11)
            val fake = answer + delta
            if (fake > 0 && fake != answer) {
                optionsSet.add(fake)
            }
        }
        val options = optionsSet.shuffled()
        val correctIndex = options.indexOf(answer)

        _mathGameState.value = _mathGameState.value.copy(
            currentQuestion = MathQuestion(prompt, options, correctIndex, expl),
            feedbackMessage = null,
            lastSelectedOption = null,
            isLastAnswerCorrect = null
        )
    }

    fun submitMathAnswer(selectedIndex: Int) {
        val state = _mathGameState.value
        val question = state.currentQuestion ?: return
        if (!state.isRunning || state.isGameOver) return

        val isCorrect = selectedIndex == question.correctIndex
        val newTotal = state.totalQuestions + 1
        val newCorrect = if (isCorrect) state.correctAnswers + 1 else state.correctAnswers
        val newStreak = if (isCorrect) state.streak + 1 else 0
        val maxStreak = maxOf(state.maxStreak, newStreak)
        val combo = when {
            newStreak >= 5 -> 3
            newStreak >= 3 -> 2
            else -> 1
        }
        val pointsEarned = if (isCorrect) (50 * combo) else 0
        val newScore = state.score + pointsEarned

        _mathGameState.value = state.copy(
            score = newScore,
            streak = newStreak,
            maxStreak = maxStreak,
            comboMultiplier = combo,
            totalQuestions = newTotal,
            correctAnswers = newCorrect,
            feedbackMessage = if (isCorrect) "Awesome! +$pointsEarned pts (x$combo streak)" else "Oops! Correct was ${question.options[question.correctIndex]}",
            lastSelectedOption = selectedIndex,
            isLastAnswerCorrect = isCorrect
        )

        viewModelScope.launch {
            delay(500)
            if (_mathGameState.value.isRunning && !_mathGameState.value.isGameOver) {
                generateNextMathQuestion()
            }
        }
    }

    private fun endMathGame() {
        mathTimerJob?.cancel()
        val state = _mathGameState.value
        val accuracy = if (state.totalQuestions > 0) (state.correctAnswers * 100) / state.totalQuestions else 0
        val stars = when {
            state.score >= 500 && accuracy >= 80 -> 3
            state.score >= 250 -> 2
            state.score > 0 -> 1
            else -> 0
        }
        val sparkCoins = maxOf(10, state.score / 10)

        _mathGameState.value = state.copy(
            isRunning = false,
            isGameOver = true
        )

        viewModelScope.launch {
            repository.recordGameScore(
                GameScoreRecord(
                    gameType = "MATH_RUSH",
                    score = state.score,
                    accuracy = accuracy,
                    maxStreak = state.maxStreak,
                    stars = stars,
                    sparkCoinsEarned = sparkCoins
                )
            )
        }
    }

    // ==========================================
    // 2. WORD SPARK GAME LOGIC
    // ==========================================
    private val wordPuzzles = listOf(
        WordPuzzle("GRAVITY", "VTRAGIY", "Invisible force keeping us grounded", "The force by which a planet draws objects toward its center.", "Science"),
        WordPuzzle("FRACTION", "ACTNFIRO", "Part of a whole number", "A numerical quantity that is not a whole number.", "Math"),
        WordPuzzle("PHOTOSYNTHESIS", "PHOYTINSEOSTHS", "How plants make food using light", "Process used by plants to synthesize nutrients from light & water.", "Biology"),
        WordPuzzle("SPECTRUM", "MCTPREUS", "Band of rainbow colors formed by a prism", "A band of colors, as seen in a rainbow, produced by separation of light.", "Physics"),
        WordPuzzle("EQUATION", "NTOIUEQA", "Mathematical statement with an equal sign", "A statement that the values of two mathematical expressions are equal.", "Math"),
        WordPuzzle("ECOSYSTEM", "SYETMCOSE", "Community of living organisms & environment", "A biological community of interacting organisms and physical environment.", "Environment"),
        WordPuzzle("SYLLABLE", "LBYALLES", "A unit of pronunciation in a word", "A unit of pronunciation having one vowel sound.", "English"),
        WordPuzzle("CATALYST", "YTALCACT", "Substance that speeds up a reaction", "A substance that increases the rate of a chemical reaction without undergoing permanent change.", "Chemistry")
    )

    private val _wordGameState = MutableStateFlow(WordGameState())
    val wordGameState: StateFlow<WordGameState> = _wordGameState.asStateFlow()

    fun startWordGame() {
        val puzzle = wordPuzzles[0]
        _wordGameState.value = WordGameState(
            isRunning = true,
            isGameOver = false,
            currentPuzzleIndex = 0,
            currentPuzzle = puzzle,
            userGuess = "",
            score = 0,
            streak = 0,
            showHint = false,
            solvedWords = 0,
            feedbackMessage = null,
            isCorrect = null
        )
    }

    fun updateWordGuess(guess: String) {
        _wordGameState.value = _wordGameState.value.copy(
            userGuess = guess.uppercase(),
            feedbackMessage = null,
            isCorrect = null
        )
    }

    fun toggleWordHint() {
        _wordGameState.value = _wordGameState.value.copy(showHint = true)
    }

    fun submitWordGuess() {
        val state = _wordGameState.value
        val puzzle = state.currentPuzzle ?: return
        if (!state.isRunning || state.isGameOver) return

        val isMatch = state.userGuess.trim().equals(puzzle.word, ignoreCase = true)
        if (isMatch) {
            val points = if (state.showHint) 70 else 100
            val newScore = state.score + points
            val newSolved = state.solvedWords + 1
            val nextIndex = state.currentPuzzleIndex + 1

            if (nextIndex < wordPuzzles.size) {
                _wordGameState.value = state.copy(
                    score = newScore,
                    streak = state.streak + 1,
                    solvedWords = newSolved,
                    feedbackMessage = "Correct! +$points pts: ${puzzle.definition}",
                    isCorrect = true
                )
                viewModelScope.launch {
                    delay(1200)
                    val nextPuzzle = wordPuzzles[nextIndex]
                    _wordGameState.value = _wordGameState.value.copy(
                        currentPuzzleIndex = nextIndex,
                        currentPuzzle = nextPuzzle,
                        userGuess = "",
                        showHint = false,
                        feedbackMessage = null,
                        isCorrect = null
                    )
                }
            } else {
                // All puzzles cleared!
                endWordGame(newScore, newSolved)
            }
        } else {
            _wordGameState.value = state.copy(
                streak = 0,
                feedbackMessage = "Not quite! Try unscrambling again or use a hint.",
                isCorrect = false
            )
        }
    }

    fun skipWordPuzzle() {
        val state = _wordGameState.value
        val nextIndex = state.currentPuzzleIndex + 1
        if (nextIndex < wordPuzzles.size) {
            val nextPuzzle = wordPuzzles[nextIndex]
            _wordGameState.value = state.copy(
                currentPuzzleIndex = nextIndex,
                currentPuzzle = nextPuzzle,
                userGuess = "",
                showHint = false,
                streak = 0,
                feedbackMessage = "Skipped to next word!",
                isCorrect = null
            )
        } else {
            endWordGame(state.score, state.solvedWords)
        }
    }

    private fun endWordGame(finalScore: Int, solved: Int) {
        val accuracy = (solved * 100) / wordPuzzles.size
        val stars = when {
            solved >= 6 -> 3
            solved >= 3 -> 2
            solved > 0 -> 1
            else -> 0
        }
        val sparkCoins = maxOf(10, finalScore / 10)

        _wordGameState.value = _wordGameState.value.copy(
            isRunning = false,
            isGameOver = true,
            score = finalScore,
            solvedWords = solved
        )

        viewModelScope.launch {
            repository.recordGameScore(
                GameScoreRecord(
                    gameType = "WORD_SPARK",
                    score = finalScore,
                    accuracy = accuracy,
                    maxStreak = solved,
                    stars = stars,
                    sparkCoinsEarned = sparkCoins
                )
            )
        }
    }

    // ==========================================
    // 3. SCIENCE LAB QUIZ LOGIC
    // ==========================================
    private val scienceQuestions = listOf(
        ScienceQuestion(
            question = "What happens to the focal length of a concave mirror when it is submerged in water?",
            options = listOf("Increases", "Decreases", "Remains unchanged", "Becomes infinite"),
            correctIndex = 2,
            explanation = "Focal length of spherical mirrors depends only on the curvature radius (f = R/2), which is independent of the surrounding medium.",
            topic = "Light & Optics"
        ),
        ScienceQuestion(
            question = "Which organelle is famously known as the 'Powerhouse of the Cell'?",
            options = listOf("Ribosome", "Mitochondria", "Nucleus", "Endoplasmic Reticulum"),
            correctIndex = 1,
            explanation = "Mitochondria generate most of the chemical energy needed to power the cell's biochemical reactions, stored in adenosine triphosphate (ATP).",
            topic = "Biology"
        ),
        ScienceQuestion(
            question = "What is the SI unit of electric resistance?",
            options = listOf("Ampere", "Volt", "Ohm", "Watt"),
            correctIndex = 2,
            explanation = "The SI unit of electrical resistance is the Ohm (Ω), defined by Ohm's Law (V = IR, so R = V/I).",
            topic = "Electricity"
        ),
        ScienceQuestion(
            question = "Which gas is primarily responsible for the greenhouse effect on Earth?",
            options = listOf("Oxygen", "Nitrogen", "Carbon Dioxide & Water Vapor", "Argon"),
            correctIndex = 2,
            explanation = "Carbon Dioxide (CO₂) and water vapor absorb infrared thermal radiation re-radiated by Earth, keeping our planet warm enough to sustain life.",
            topic = "Ecology & Climate"
        ),
        ScienceQuestion(
            question = "What is the pH of pure water at 25°C?",
            options = listOf("0", "5", "7", "14"),
            correctIndex = 2,
            explanation = "At 25°C, pure neutral water has equal concentrations of H+ and OH- ions ([H+] = 10^-7 M), giving a neutral pH of exactly 7.",
            topic = "Chemistry"
        )
    )

    private val _scienceGameState = MutableStateFlow(ScienceGameState())
    val scienceGameState: StateFlow<ScienceGameState> = _scienceGameState.asStateFlow()

    fun startScienceGame() {
        _scienceGameState.value = ScienceGameState(
            isRunning = true,
            isGameOver = false,
            currentIndex = 0,
            currentQuestion = scienceQuestions[0],
            selectedOption = null,
            isAnswerChecked = false,
            score = 0,
            correctCount = 0,
            totalQuestions = scienceQuestions.size
        )
    }

    fun selectScienceOption(index: Int) {
        if (_scienceGameState.value.isAnswerChecked) return
        _scienceGameState.value = _scienceGameState.value.copy(selectedOption = index)
    }

    fun checkScienceAnswer() {
        val state = _scienceGameState.value
        val q = state.currentQuestion ?: return
        val sel = state.selectedOption ?: return

        val isCorrect = sel == q.correctIndex
        val pts = if (isCorrect) 100 else 0
        val newCorrect = if (isCorrect) state.correctCount + 1 else state.correctCount
        val newScore = state.score + pts

        _scienceGameState.value = state.copy(
            isAnswerChecked = true,
            score = newScore,
            correctCount = newCorrect
        )
    }

    fun nextScienceQuestion() {
        val state = _scienceGameState.value
        val nextIdx = state.currentIndex + 1
        if (nextIdx < scienceQuestions.size) {
            _scienceGameState.value = state.copy(
                currentIndex = nextIdx,
                currentQuestion = scienceQuestions[nextIdx],
                selectedOption = null,
                isAnswerChecked = false
            )
        } else {
            endScienceGame()
        }
    }

    private fun endScienceGame() {
        val state = _scienceGameState.value
        val accuracy = (state.correctCount * 100) / scienceQuestions.size
        val stars = when {
            state.correctCount == scienceQuestions.size -> 3
            state.correctCount >= 3 -> 2
            state.correctCount >= 1 -> 1
            else -> 0
        }
        val sparkCoins = maxOf(15, state.score / 10)

        _scienceGameState.value = state.copy(
            isRunning = false,
            isGameOver = true
        )

        viewModelScope.launch {
            repository.recordGameScore(
                GameScoreRecord(
                    gameType = "SCIENCE_LAB",
                    score = state.score,
                    accuracy = accuracy,
                    maxStreak = state.correctCount,
                    stars = stars,
                    sparkCoinsEarned = sparkCoins
                )
            )
        }
    }

    // ==========================================
    // 4. MEMORY SPARK MATCH GAME LOGIC
    // ==========================================
    private val _memoryGameState = MutableStateFlow(MemoryGameState())
    val memoryGameState: StateFlow<MemoryGameState> = _memoryGameState.asStateFlow()
    private var memoryTimerJob: Job? = null

    fun startMemoryGame() {
        memoryTimerJob?.cancel()
        val pairs = listOf(
            Pair("7 × 8", "56"),
            Pair("H₂O", "Water"),
            Pair("1/2", "50%"),
            Pair("Speed", "Dist ÷ Time"),
            Pair("NaCl", "Table Salt"),
            Pair("√144", "12")
        )
        val cardList = mutableListOf<MemoryCard>()
        var id = 0
        pairs.forEachIndexed { matchId, (textA, textB) ->
            cardList.add(MemoryCard(id = id++, matchId = matchId, text = textA))
            cardList.add(MemoryCard(id = id++, matchId = matchId, text = textB))
        }
        val shuffled = cardList.shuffled()

        _memoryGameState.value = MemoryGameState(
            isRunning = true,
            isGameOver = false,
            cards = shuffled,
            flippedCardIndices = emptyList(),
            moves = 0,
            matchesFound = 0,
            score = 0,
            secondsElapsed = 0
        )

        memoryTimerJob = viewModelScope.launch {
            while (_memoryGameState.value.isRunning && !_memoryGameState.value.isGameOver) {
                delay(1000)
                _memoryGameState.value = _memoryGameState.value.copy(
                    secondsElapsed = _memoryGameState.value.secondsElapsed + 1
                )
            }
        }
    }

    fun flipMemoryCard(cardIndex: Int) {
        val state = _memoryGameState.value
        if (!state.isRunning || state.isGameOver) return
        val card = state.cards.getOrNull(cardIndex) ?: return
        if (card.isFlipped || card.isMatched) return
        if (state.flippedCardIndices.size >= 2) return

        val newFlipped = state.flippedCardIndices + cardIndex
        val updatedCards = state.cards.toMutableList()
        updatedCards[cardIndex] = card.copy(isFlipped = true)

        if (newFlipped.size == 2) {
            val idx1 = newFlipped[0]
            val idx2 = newFlipped[1]
            val card1 = updatedCards[idx1]
            val card2 = updatedCards[idx2]
            val isMatch = card1.matchId == card2.matchId
            val newMoves = state.moves + 1

            if (isMatch) {
                updatedCards[idx1] = card1.copy(isMatched = true)
                updatedCards[idx2] = card2.copy(isMatched = true)
                val newMatches = state.matchesFound + 1
                val newScore = state.score + 120

                val totalPairs = state.cards.size / 2
                val isCleared = newMatches == totalPairs

                _memoryGameState.value = state.copy(
                    cards = updatedCards,
                    flippedCardIndices = emptyList(),
                    moves = newMoves,
                    matchesFound = newMatches,
                    score = newScore
                )

                if (isCleared) {
                    endMemoryGame(newScore, newMoves)
                }
            } else {
                _memoryGameState.value = state.copy(
                    cards = updatedCards,
                    flippedCardIndices = newFlipped,
                    moves = newMoves
                )
                viewModelScope.launch {
                    delay(800)
                    val resetCards = _memoryGameState.value.cards.toMutableList()
                    resetCards[idx1] = resetCards[idx1].copy(isFlipped = false)
                    resetCards[idx2] = resetCards[idx2].copy(isFlipped = false)
                    _memoryGameState.value = _memoryGameState.value.copy(
                        cards = resetCards,
                        flippedCardIndices = emptyList()
                    )
                }
            }
        } else {
            _memoryGameState.value = state.copy(
                cards = updatedCards,
                flippedCardIndices = newFlipped
            )
        }
    }

    private fun endMemoryGame(score: Int, moves: Int) {
        memoryTimerJob?.cancel()
        val timeSec = _memoryGameState.value.secondsElapsed
        val stars = when {
            moves <= 10 && timeSec <= 40 -> 3
            moves <= 14 -> 2
            else -> 1
        }
        val sparkCoins = 40 + (stars * 15)

        _memoryGameState.value = _memoryGameState.value.copy(
            isRunning = false,
            isGameOver = true
        )

        viewModelScope.launch {
            repository.recordGameScore(
                GameScoreRecord(
                    gameType = "MEMORY_SPARK",
                    score = score,
                    accuracy = if (moves > 0) ((6 * 100) / moves) else 100,
                    maxStreak = 6,
                    stars = stars,
                    sparkCoinsEarned = sparkCoins
                )
            )
        }
    }

    // ==========================================
    // 5. DAILY BRAIN PUZZLE LOGIC (Class 1 to 8)
    // ==========================================
    private val _brainPuzzleState = MutableStateFlow(
        BrainPuzzleState(
            selectedTier = GradeTier.MIDDLE,
            currentPuzzle = BrainPuzzleRepository.getTodayPuzzle(GradeTier.MIDDLE),
            mascotMood = SparkyMood.HAPPY,
            mascotMessage = "Hey Explorer! Ready to train your brain for Jyoti Tuition Academy? ⭐"
        )
    )
    val brainPuzzleState: StateFlow<BrainPuzzleState> = _brainPuzzleState.asStateFlow()

    fun selectBrainPuzzleTier(tier: GradeTier) {
        val puzzle = BrainPuzzleRepository.getTodayPuzzle(tier)
        val solved = _brainPuzzleState.value.solvedPuzzleIds.contains(puzzle.id)
        val greeting = when (tier) {
            GradeTier.JUNIOR -> "Welcome Junior Star (Class 1-3)! Count the fruits and shapes with me! 🌱⭐"
            GradeTier.MIDDLE -> "Welcome Explorer Star (Class 4-5)! Let's solve today's logic quest! 🚀⭐"
            GradeTier.SENIOR -> "Welcome Champion Star (Class 6-8)! Mind your algebra and BODMAS rules! ⚡⭐"
        }
        _brainPuzzleState.value = _brainPuzzleState.value.copy(
            selectedTier = tier,
            currentPuzzle = puzzle,
            selectedOptionIndex = null,
            isAnswerChecked = solved,
            isCorrect = if (solved) true else null,
            showHint = false,
            mascotMood = if (solved) SparkyMood.CELEBRATING else SparkyMood.HAPPY,
            mascotMessage = if (solved) "You already solved this puzzle today! Cosmic work! ⭐" else greeting,
            isCelebrationVisible = false
        )
    }

    fun selectBrainPuzzle(puzzle: BrainPuzzle) {
        val solved = _brainPuzzleState.value.solvedPuzzleIds.contains(puzzle.id)
        _brainPuzzleState.value = _brainPuzzleState.value.copy(
            selectedTier = puzzle.gradeTier,
            currentPuzzle = puzzle,
            selectedOptionIndex = null,
            isAnswerChecked = solved,
            isCorrect = if (solved) true else null,
            showHint = false,
            mascotMood = if (solved) SparkyMood.CELEBRATING else SparkyMood.THINKING,
            mascotMessage = if (solved) "Already cracked! ${puzzle.mascotReaction}" else "Can you figure out: ${puzzle.title}?",
            isCelebrationVisible = false
        )
    }

    fun selectBrainPuzzleOption(optionIndex: Int) {
        if (_brainPuzzleState.value.isAnswerChecked && _brainPuzzleState.value.isCorrect == true) return
        _brainPuzzleState.value = _brainPuzzleState.value.copy(
            selectedOptionIndex = optionIndex,
            mascotMood = SparkyMood.THINKING,
            mascotMessage = "Option selected! Ready to submit and verify with Sparky? 🧐"
        )
    }

    fun toggleBrainPuzzleHint() {
        val currentShow = _brainPuzzleState.value.showHint
        _brainPuzzleState.value = _brainPuzzleState.value.copy(
            showHint = !currentShow,
            mascotMood = if (!currentShow) SparkyMood.WINKING else SparkyMood.HAPPY,
            mascotMessage = if (!currentShow) "Psst! Sparky has a cosmic clue for you! 💡" else "Back to solving! You've got this! ⭐"
        )
    }

    fun checkBrainPuzzleAnswer() {
        val state = _brainPuzzleState.value
        val puzzle = state.currentPuzzle ?: return
        val selected = state.selectedOptionIndex ?: return

        val isCorrect = selected == puzzle.correctOptionIndex
        val alreadySolved = state.solvedPuzzleIds.contains(puzzle.id)

        if (isCorrect) {
            val newSolvedSet = state.solvedPuzzleIds + puzzle.id
            val coinsEarned = if (!alreadySolved) puzzle.sparkCoinsReward else 0

            _brainPuzzleState.value = state.copy(
                isAnswerChecked = true,
                isCorrect = true,
                mascotMood = SparkyMood.CELEBRATING,
                mascotMessage = puzzle.mascotReaction,
                solvedPuzzleIds = newSolvedSet,
                earnedCoinsThisSession = state.earnedCoinsThisSession + coinsEarned,
                isCelebrationVisible = !alreadySolved
            )

            if (!alreadySolved) {
                viewModelScope.launch {
                    repository.recordGameScore(
                        GameScoreRecord(
                            gameType = "BRAIN_PUZZLE",
                            score = puzzle.sparkCoinsReward * 10,
                            accuracy = 100,
                            maxStreak = 1,
                            stars = 3,
                            sparkCoinsEarned = puzzle.sparkCoinsReward
                        )
                    )
                }
            }
        } else {
            _brainPuzzleState.value = state.copy(
                isAnswerChecked = true,
                isCorrect = false,
                mascotMood = SparkyMood.OOPS_TRY_AGAIN,
                mascotMessage = "Oops! Not quite. Check the hint and give it another try! Sparky believes in you! 💪"
            )
        }
    }

    fun dismissBrainCelebration() {
        _brainPuzzleState.value = _brainPuzzleState.value.copy(isCelebrationVisible = false)
    }
}
