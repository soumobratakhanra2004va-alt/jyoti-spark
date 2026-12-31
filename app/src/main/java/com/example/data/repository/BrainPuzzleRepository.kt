package com.example.data.repository

import com.example.data.model.BrainPuzzle
import com.example.data.model.GradeTier
import com.example.data.model.PuzzleCategory

object BrainPuzzleRepository {

    val allPuzzles: List<BrainPuzzle> = listOf(
        // ==========================================
        // JUNIOR STARS (Class 1 to 3)
        // ==========================================
        BrainPuzzle(
            id = "junior_1",
            dayNumber = 1,
            gradeTier = GradeTier.JUNIOR,
            category = PuzzleCategory.VISUAL_MATH,
            title = "🍎 Fruit Stand Mystery",
            storyline = "Sparky is setting up the cosmic juice stand in Singur! Can you help him count the bananas?",
            visualEquation = "🍎 + 🍎 = 8\n🍎 + 🍌 = 9\n🍌 = ?",
            question = "If two apples make 8, and an apple plus a banana makes 9, what is the value of 🍌?",
            options = listOf("3", "4", "5", "6"),
            correctOptionIndex = 2,
            hint = "Each apple 🍎 is 4 because 4 + 4 = 8. Now find 4 + ? = 9!",
            funExplanation = "🍎 is 4 because 4 + 4 = 8. Since 4 + 🍌 = 9, 🍌 must be 9 - 4 = 5! You earned fresh starry juice! ⭐",
            sparkCoinsReward = 60,
            mascotReaction = "Sparky says: Woohoo! You know your fruits! ⭐🍎"
        ),
        BrainPuzzle(
            id = "junior_2",
            dayNumber = 2,
            gradeTier = GradeTier.JUNIOR,
            category = PuzzleCategory.VISUAL_MATH,
            title = "🐱 Starry Kitties & Puppies",
            storyline = "Three cheerful cartoon kitties are playing in the garden!",
            visualEquation = "🐱 + 🐱 + 🐱 = 6\n🐱 + 🐶 = 7\n🐶 = ?",
            question = "Three equal kittens add up to 6. One kitten plus a puppy equals 7. What is 🐶?",
            options = listOf("4", "5", "6", "3"),
            correctOptionIndex = 1,
            hint = "6 divided among 3 kittens is 2 each! So 🐱 = 2.",
            funExplanation = "Each 🐱 is 2 (2 + 2 + 2 = 6). Then 2 + 🐶 = 7, which means 🐶 = 7 - 2 = 5! Woof woof! 🐶⭐",
            sparkCoinsReward = 60,
            mascotReaction = "Sparky says: Pawsome job! You cracked the pet puzzle! 🐾"
        ),
        BrainPuzzle(
            id = "junior_3",
            dayNumber = 3,
            gradeTier = GradeTier.JUNIOR,
            category = PuzzleCategory.PATTERN_SEQUENCE,
            title = "🍭 Candy Train Pattern",
            storyline = "The Sparky Express train is chugging with candy boxes on its wagons!",
            visualEquation = "🍬 2 ➔ 🍬 4 ➔ 🍬 6 ➔ 🍬 8 ➔ ❓",
            question = "What number should be painted on the next candy wagon?",
            options = listOf("9", "10", "11", "12"),
            correctOptionIndex = 1,
            hint = "The train skips by 2 each time: 2, 4, 6, 8... add 2 more!",
            funExplanation = "Each wagon adds +2 candies! 8 + 2 = 10! The next wagon carries 10 candies! 🍭",
            sparkCoinsReward = 60,
            mascotReaction = "Sparky says: Choo-choo! Full steam ahead with 10 candies! 🚂"
        ),
        BrainPuzzle(
            id = "junior_4",
            dayNumber = 4,
            gradeTier = GradeTier.JUNIOR,
            category = PuzzleCategory.LOGIC_RIDDLE,
            title = "🍕 Pizza Slice Sharing",
            storyline = "Sparky baked a yummy round pizza with cheese and stars!",
            visualEquation = "🍕 (Cut into 4 equal slices)\nSparky eats 1 slice 😋\nSlices left = ❓",
            question = "Sparky slices a round pizza into 4 slices. He eats 1 slice. How many slices are left for his friends?",
            options = listOf("1", "2", "3", "4"),
            correctOptionIndex = 2,
            hint = "Start with 4 slices and subtract the 1 slice Sparky ate!",
            funExplanation = "4 slices - 1 slice eaten = 3 delicious slices remaining! 🍕🍕🍕",
            sparkCoinsReward = 60,
            mascotReaction = "Sparky says: Yummy math! 3 slices left for the party! 🎉"
        ),
        BrainPuzzle(
            id = "junior_5",
            dayNumber = 5,
            gradeTier = GradeTier.JUNIOR,
            category = PuzzleCategory.TIME_AND_MEASURE,
            title = "🔺 Triangle Corner Count",
            storyline = "Sparky is building shapes with glowing neon sticks!",
            visualEquation = "🔺 has 3 corners\n🔺 has 3 corners\nTotal corners in 2 triangles = ❓",
            question = "A triangle has 3 sharp corners. How many corners do 2 triangles have altogether?",
            options = listOf("5", "6", "7", "8"),
            correctOptionIndex = 1,
            hint = "Count: 3 corners on the first triangle plus 3 corners on the second!",
            funExplanation = "3 corners + 3 corners = 6 corners in total! Shapes are fun! 🔺🔺",
            sparkCoinsReward = 60,
            mascotReaction = "Sparky says: Sharp thinking! You nailed the corners! ⭐"
        ),

        // ==========================================
        // MIDDLE STARS (Class 4 to 5)
        // ==========================================
        BrainPuzzle(
            id = "middle_1",
            dayNumber = 1,
            gradeTier = GradeTier.MIDDLE,
            category = PuzzleCategory.EMOJI_ALGEBRA,
            title = "🚀 Cosmic Rocket Fuel",
            storyline = "The starship at Jyoti Academy needs the right formula to blast off!",
            visualEquation = "⭐ + ⭐ = 20\n⭐ × 🚀 = 50\n🚀 + 🌙 = 12\n⭐ + 🚀 + 🌙 = ?",
            question = "Find the sum of one Star, one Rocket, and one Moon!",
            options = listOf("20", "22", "25", "17"),
            correctOptionIndex = 1,
            hint = "⭐ + ⭐ = 20 means ⭐ = 10. Now find 10 × 🚀 = 50!",
            funExplanation = "⭐ = 10 (since 10 + 10 = 20).\n10 × 🚀 = 50 means 🚀 = 5.\n5 + 🌙 = 12 means 🌙 = 7.\nTotal: 10 + 5 + 7 = 22! Blast off! 🚀",
            sparkCoinsReward = 75,
            mascotReaction = "Sparky says: 3... 2... 1... Ignition! Super algebra skills! 🌌"
        ),
        BrainPuzzle(
            id = "middle_2",
            dayNumber = 2,
            gradeTier = GradeTier.MIDDLE,
            category = PuzzleCategory.TIME_AND_MEASURE,
            title = "⏱️ Tuition Clock Mystery",
            storyline = "Class starts in Singur soon! What time does the bell ring?",
            visualEquation = "🕒 Current Time: 3:15 PM\n⏳ Wait Time: 45 minutes\n🔔 Class Starts at = ?",
            question = "If the clock shows 3:15 PM, and the tuition batch starts in 45 minutes, what time does class start?",
            options = listOf("3:45 PM", "4:00 PM", "4:15 PM", "4:30 PM"),
            correctOptionIndex = 1,
            hint = "Add 45 minutes to 15 minutes past 3. Remember 60 minutes = 1 hour!",
            funExplanation = "15 minutes + 45 minutes = 60 minutes (1 full hour). So 3:00 + 1 hour = 4:00 PM on the dot! ⏰",
            sparkCoinsReward = 75,
            mascotReaction = "Sparky says: Right on time for tuition class! 🔔"
        ),
        BrainPuzzle(
            id = "middle_3",
            dayNumber = 3,
            gradeTier = GradeTier.MIDDLE,
            category = PuzzleCategory.PATTERN_SEQUENCE,
            title = "🔢 Doubling Number Sequence",
            storyline = "Sparky discovered a magic number scroll where each number doubles!",
            visualEquation = "3 ➔ 6 ➔ 12 ➔ 24 ➔ ❓",
            question = "What is the next number in this multiplying sequence?",
            options = listOf("30", "36", "48", "50"),
            correctOptionIndex = 2,
            hint = "Each step multiplies by 2: 3×2=6, 6×2=12, 12×2=24... now 24×2!",
            funExplanation = "Each number is multiplied by 2: 24 × 2 = 48! Geometric progression made easy! ⚡",
            sparkCoinsReward = 75,
            mascotReaction = "Sparky says: Power multiplication unlocked! 48 it is! 🌟"
        ),
        BrainPuzzle(
            id = "middle_4",
            dayNumber = 4,
            gradeTier = GradeTier.MIDDLE,
            category = PuzzleCategory.LOGIC_RIDDLE,
            title = "⚖️ Balance Scale Weight",
            storyline = "On Sparky's balancing scale, fruits are balanced perfectly!",
            visualEquation = "🍏 🍏 (2 Apples) = 🍍 (1 Pineapple)\n🍍 (1 Pineapple) = 600 grams\nWeight of 1 🍏 = ?",
            question = "Two equal apples weigh the exact same as one 600g pineapple. How heavy is one apple?",
            options = listOf("200g", "300g", "400g", "150g"),
            correctOptionIndex = 1,
            hint = "Divide the total 600 grams equally between the 2 apples!",
            funExplanation = "Since 2 apples = 600g, 1 apple = 600 ÷ 2 = 300 grams! Balanced to perfection! ⚖️",
            sparkCoinsReward = 75,
            mascotReaction = "Sparky says: Balanced like a true scientist! ⚖️✨"
        ),
        BrainPuzzle(
            id = "middle_5",
            dayNumber = 5,
            gradeTier = GradeTier.MIDDLE,
            category = PuzzleCategory.LOGIC_RIDDLE,
            title = "🍬 Sweet Shop Change",
            storyline = "Sparky visits the local stationery shop in Chatra Bowbazar!",
            visualEquation = "✏️ Pencil: ₹5\n📓 Notebook: ₹20\n💵 Note Given: ₹50\nChange Received = ?",
            question = "Sparky buys a pencil for ₹5 and a notebook for ₹20. He hands over a ₹50 note. How much change does he get back?",
            options = listOf("₹15", "₹25", "₹30", "₹20"),
            correctOptionIndex = 1,
            hint = "Total spent = ₹5 + ₹20 = ₹25. Now subtract from ₹50!",
            funExplanation = "Total spent = ₹5 + ₹20 = ₹25.\nChange = ₹50 - ₹25 = ₹25! Always count your change! 💰",
            sparkCoinsReward = 75,
            mascotReaction = "Sparky says: Master of money math! Pocket full of sparks! 🪙"
        ),

        // ==========================================
        // SENIOR STARS (Class 6 to 8)
        // ==========================================
        BrainPuzzle(
            id = "senior_1",
            dayNumber = 1,
            gradeTier = GradeTier.SENIOR,
            category = PuzzleCategory.EMOJI_ALGEBRA,
            title = "⚡ BODMAS Cosmic Trap",
            storyline = "Beware of the order of operations! Sparky's hardest logic test!",
            visualEquation = "🐱 + 🐱 + 🐱 = 30\n🐱 + 🐶 + 🐶 = 20\n🐶 + 🐭 + 🐭 = 9\n🐱 + 🐶 × 🐭 = ?",
            question = "What is the final result of 🐱 + 🐶 × 🐭? Remember your math rules!",
            options = listOf("30", "20", "25", "17"),
            correctOptionIndex = 1,
            hint = "🐱 = 10, 🐶 = 5, 🐭 = 2. Remember: Multiplication before Addition (BODMAS)!",
            funExplanation = "🐱 = 10\n10 + 2🐶 = 20 ➔ 🐶 = 5\n5 + 2🐭 = 9 ➔ 🐭 = 2\nNow BODMAS: 10 + (5 × 2) = 10 + 10 = 20! (Not 15 × 2 = 30!)",
            sparkCoinsReward = 100,
            mascotReaction = "Sparky says: You didn't fall for the trap! Order of operations genius! 🧠⚡"
        ),
        BrainPuzzle(
            id = "senior_2",
            dayNumber = 2,
            gradeTier = GradeTier.SENIOR,
            category = PuzzleCategory.LOGIC_RIDDLE,
            title = "🧩 Two-Digit Secret Number",
            storyline = "A mysterious two-digit number whispers riddles from the blackboard!",
            visualEquation = "• Odd 2-digit number\n• Sum of digits = 9\n• Tens digit = 2 × Units digit\nNumber = ?",
            question = "The sum of my digits is 9. My tens digit is twice my units digit. What number am I?",
            options = listOf("72", "63", "54", "81"),
            correctOptionIndex = 1,
            hint = "If units digit is x, tens digit is 2x. 2x + x = 9!",
            funExplanation = "3x = 9 ➔ x = 3 (Units digit).\nTens digit = 2 × 3 = 6.\nNumber is 63! And 63 is odd with 6 + 3 = 9! 🎯",
            sparkCoinsReward = 100,
            mascotReaction = "Sparky says: Number detective at work! Solved in a flash! 🕵️‍♂️"
        ),
        BrainPuzzle(
            id = "senior_3",
            dayNumber = 3,
            gradeTier = GradeTier.SENIOR,
            category = PuzzleCategory.TIME_AND_MEASURE,
            title = "📐 Secret Triangle Angle",
            storyline = "In geometry class at Jyoti Tuition, the third angle went missing!",
            visualEquation = "∠A = 50°\n∠B = 60°\n∠A + ∠B + ∠C = 180°\n∠C = ?",
            question = "In triangle ABC, angle A is 50° and angle B is 60°. What is the measure of angle C?",
            options = listOf("60°", "70°", "80°", "90°"),
            correctOptionIndex = 1,
            hint = "Sum of all interior angles of a triangle is always 180°!",
            funExplanation = "50° + 60° = 110°.\n∠C = 180° - 110° = 70°! Triangle theorem mastered! 📐",
            sparkCoinsReward = 100,
            mascotReaction = "Sparky says: Pure geometric precision! Angle solved! 📐⭐"
        ),
        BrainPuzzle(
            id = "senior_4",
            dayNumber = 4,
            gradeTier = GradeTier.SENIOR,
            category = PuzzleCategory.LOGIC_RIDDLE,
            title = "🏎️ Speed Train Half-Hour Sprint",
            storyline = "The Howrah-Singur local train speeds through the tracks!",
            visualEquation = "Speed = 60 km/h\nTime = 30 minutes (0.5 hour)\nDistance = Speed × Time = ?",
            question = "A train travels at a constant speed of 60 km/h. How many kilometers will it cover in 30 minutes?",
            options = listOf("20 km", "30 km", "40 km", "15 km"),
            correctOptionIndex = 1,
            hint = "30 minutes is half an hour (1/2 hour). What is half of 60 km?",
            funExplanation = "Distance = 60 km/h × 0.5 h = 30 km! Physics and math working in harmony! 🚂⚡",
            sparkCoinsReward = 100,
            mascotReaction = "Sparky says: Lightning fast physics calculation! ⚡"
        ),
        BrainPuzzle(
            id = "senior_5",
            dayNumber = 5,
            gradeTier = GradeTier.SENIOR,
            category = PuzzleCategory.VISUAL_MATH,
            title = "🧪 Class 8 Ratio Mystery",
            storyline = "In the science lab batch at Jyoti Tuition Academy, test tubes are counted in ratios!",
            visualEquation = "Ratio Boys : Girls = 3 : 2\nBoys = 15\nGirls = ?",
            question = "In a tuition batch, the ratio of boys to girls is 3:2. If there are 15 boys, how many girls are there?",
            options = listOf("8", "10", "12", "14"),
            correctOptionIndex = 1,
            hint = "3 parts = 15 boys. So 1 part = 15 ÷ 3 = 5. Now find 2 parts!",
            funExplanation = "1 part = 15 ÷ 3 = 5 students.\nGirls = 2 parts × 5 = 10 girls! Total students in batch = 25! 🏫",
            sparkCoinsReward = 100,
            mascotReaction = "Sparky says: Proportional reasoning master! 🏆"
        )
    )

    fun getPuzzlesForTier(tier: GradeTier): List<BrainPuzzle> {
        return allPuzzles.filter { it.gradeTier == tier }
    }

    fun getTodayPuzzle(tier: GradeTier): BrainPuzzle {
        val list = getPuzzlesForTier(tier)
        // Rotate through days
        return list.firstOrNull() ?: allPuzzles.first()
    }
}
