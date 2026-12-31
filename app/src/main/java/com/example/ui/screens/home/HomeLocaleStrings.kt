package com.example.ui.screens.home

enum class AppLanguage(val code: String, val chipLabel: String) {
    EN("EN", "EN"),
    BN("BN", "বাং"),
    HI("HI", "हिं")
}

data class HomeStrings(
    val hiPrefix: String,
    val selectClass: String,
    val classPrefix: String,
    val puzzleTitle: String,
    val puzzleBadge: String,
    val gamesTitle: String,
    val gamesBadge: String,
    val askTitle: String,
    val askBadge: String,
    val academyTitle: String,
    val chestTitle: String,
    val chestSubClosed: String,
    val chestSubOpened: String,
    val chestOpenBtn: String,
    val chestDoneBtn: String,
    val rateUs: String,
    val rated: String,
    val playNow: String,
    val sparkyCheers: List<String>,
    val classExplorerTitle: (Int) -> String
)

fun homeStringsFor(language: AppLanguage): HomeStrings = when (language) {
    AppLanguage.EN -> HomeStrings(
        hiPrefix = "Hi",
        selectClass = "Pick Your Class:",
        classPrefix = "Class",
        puzzleTitle = "Puzzle",
        puzzleBadge = "+100 ⭐",
        gamesTitle = "Games",
        gamesBadge = "4 Fun",
        askTitle = "Ask Buddy",
        askBadge = "Instant",
        academyTitle = "Academy",
        chestTitle = "Daily Star Chest",
        chestSubClosed = "Tap to win +50 Stars!",
        chestSubOpened = "Opened! +50 Stars added",
        chestOpenBtn = "Open!",
        chestDoneBtn = "Done ✓",
        rateUs = "Rate Us 5.0",
        rated = "5.0 ★ Rated",
        playNow = "PLAY NOW!",
        sparkyCheers = listOf(
            "Tap me! ✨",
            "Woohoo! 🎉",
            "Let's learn! 🎓",
            "Puzzle time? 🧩"
        ),
        classExplorerTitle = { c ->
            when (c) {
                1 -> "Star Explorers"
                2 -> "Sky Builders"
                3 -> "Spark Wizards"
                4 -> "Math Racers"
                5 -> "Logic Heroes"
                6 -> "Science Champs"
                7 -> "Brain Ninjas"
                else -> "Super Scholars"
            }
        }
    )

    AppLanguage.BN -> HomeStrings(
        hiPrefix = "হ্যালো",
        selectClass = "তোমার ক্লাস বাছো:",
        classPrefix = "ক্লাস",
        puzzleTitle = "পাজল",
        puzzleBadge = "+100 ⭐",
        gamesTitle = "গেমস",
        gamesBadge = "৪টি মজা",
        askTitle = "প্রশ্ন করো",
        askBadge = "দ্রুত",
        academyTitle = "একাডেমি",
        chestTitle = "ডেইলি স্টার চেস্ট",
        chestSubClosed = "+50 তারা পেতে ট্যাপ করো!",
        chestSubOpened = "খোলা হয়েছে! +50 তারা পেয়েছো",
        chestOpenBtn = "খোলো!",
        chestDoneBtn = "হয়েছে ✓",
        rateUs = "রেট করো 5.0",
        rated = "5.0 ★ ধন্যবাদ",
        playNow = "এখন খেলো!",
        sparkyCheers = listOf(
            "ট্যাপ করো! ✨",
            "দারুণ! 🎉",
            "চলো শিখি! 🎓",
            "পাজল খেলবে? 🧩"
        ),
        classExplorerTitle = { c ->
            when (c) {
                1 -> "স্টার এক্সপ্লোরার"
                2 -> "স্কাই বিল্ডার"
                3 -> "স্পার্ক উইজার্ড"
                4 -> "গণিত রেসার"
                5 -> "লজিক হিরো"
                6 -> "বিজ্ঞান চ্যাম্প"
                7 -> "ব্রেন নিনজা"
                else -> "সুপার স্কলার"
            }
        }
    )

    AppLanguage.HI -> HomeStrings(
        hiPrefix = "नमस्ते",
        selectClass = "अपनी कक्षा चुनें:",
        classPrefix = "कक्षा",
        puzzleTitle = "पहेली",
        puzzleBadge = "+100 ⭐",
        gamesTitle = "गेम्स",
        gamesBadge = "4 मज़े",
        askTitle = "सवाल पूछो",
        askBadge = "तुरंत",
        academyTitle = "अकादमी",
        chestTitle = "डेली स्टार चेस्ट",
        chestSubClosed = "+50 स्टार पाने के लिए टैप करें!",
        chestSubOpened = "खुल गया! +50 स्टार मिल गए",
        chestOpenBtn = "खोलो!",
        chestDoneBtn = "मिला ✓",
        rateUs = "रेट करें 5.0",
        rated = "5.0 ★ शुक्रिया",
        playNow = "अभी खेलो!",
        sparkyCheers = listOf(
            "टैप करो! ✨",
            "वाह! 🎉",
            "चलो सीखें! 🎓",
            "पहेली खेलें? 🧩"
        ),
        classExplorerTitle = { c ->
            when (c) {
                1 -> "स्टार एक्सप्लोरर"
                2 -> "स्काई बिल्डर"
                3 -> "स्पार्क विज़ार्ड"
                4 -> "मैथ रेसर"
                5 -> "लॉजिक हीरो"
                6 -> "साइंस चैंप"
                7 -> "ब्रेन निंजा"
                else -> "सुपर स्कॉलर"
            }
        }
    )
}
