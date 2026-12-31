package com.example.data.model

enum class GradeTier(val label: String, val classes: String, val emoji: String) {
    JUNIOR("Junior Stars", "Class 1 - 3", "🌱"),
    MIDDLE("Explorer Stars", "Class 4 - 5", "🚀"),
    SENIOR("Champion Stars", "Class 6 - 8", "⚡")
}

enum class PuzzleCategory(val title: String, val icon: String) {
    VISUAL_MATH("Fruit & Object Math", "🍎"),
    LOGIC_RIDDLE("Brain Riddle", "💡"),
    PATTERN_SEQUENCE("Pattern Mystery", "🔢"),
    EMOJI_ALGEBRA("Emoji Equation", "⭐"),
    TIME_AND_MEASURE("Time & Geometry", "⏱️")
}

data class BrainPuzzle(
    val id: String,
    val dayNumber: Int,
    val gradeTier: GradeTier,
    val category: PuzzleCategory,
    val title: String,
    val storyline: String,
    val visualEquation: String,
    val question: String,
    val options: List<String>,
    val correctOptionIndex: Int,
    val hint: String,
    val funExplanation: String,
    val sparkCoinsReward: Int = 75,
    val mascotReaction: String = "Sparky says: Brilliant cosmic deduction! ⭐"
)
