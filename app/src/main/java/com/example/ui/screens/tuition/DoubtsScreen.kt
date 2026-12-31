package com.example.ui.screens.tuition

import android.content.Intent
import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.DoubtItem
import com.example.ui.components.AcademyLinks
import com.example.ui.components.GoogleBusinessReviewCard
import com.example.ui.components.SocialMediaTrafficRow
import com.example.ui.components.openWhatsAppQuery
import com.example.ui.theme.CardDark
import com.example.ui.theme.CardDarkElevated
import com.example.ui.theme.DarkBorderColor
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.FlameGold
import com.example.ui.theme.FlameGoldLight
import com.example.ui.theme.NeonAmber
import com.example.ui.theme.NeonCyan
import com.example.ui.theme.NeonGreen
import com.example.ui.theme.NeonPink
import com.example.ui.theme.NeonPurple
import com.example.ui.theme.ScienceTeal
import com.example.ui.theme.ScienceTealContainer
import com.example.ui.theme.SparkIndigo
import com.example.ui.theme.SparkIndigoContainer
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SuccessGreenContainer
import com.example.ui.theme.SurfaceDark
import com.example.ui.theme.WhatsAppGreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DoubtsScreen(
    doubts: List<DoubtItem>,
    onAskDoubt: (question: String, subject: String, topic: String) -> Unit,
    onReviewClaimed: () -> Unit,
    hasClaimedReviewReward: Boolean,
    onExit: () -> Unit,
    onAskDoubtInstant: ((question: String, subject: String, topic: String) -> String)? = null,
    modifier: Modifier = Modifier
) {
    BackHandler { onExit() }
    val context = LocalContext.current

    var quickQuestionInput by remember { mutableStateOf("") }
    var selectedSubject by remember { mutableStateOf("Mathematics") }
    var searchQuery by remember { mutableStateOf("") }
    var subjectFilter by remember { mutableStateOf("ALL") }
    var showFullDialog by remember { mutableStateOf(false) }
    var latestInstantQuestion by remember { mutableStateOf<String?>(null) }
    var latestInstantAnswer by remember { mutableStateOf<String?>(null) }

    val quickPresets = remember {
        listOf(
            Pair("📐 Pythagoras Theorem", "Mathematics"),
            Pair("⚡ Ohm's Law (V = IR)", "Science"),
            Pair("🪞 Laws of Reflection", "Science"),
            Pair("🌱 Photosynthesis Formula", "Science"),
            Pair("🔢 Fractions LCM Trick", "Mathematics"),
            Pair("📍 Academy Address & Directions", "Tuition Hub"),
            Pair("🕒 Batch Timings (Opens 5 PM)", "Tuition Hub"),
            Pair("⭐ Google Review & 5.0 Rating", "Tuition Hub"),
            Pair("📱 Instagram & Facebook Links", "Tuition Hub"),
            Pair("🏫 Admission & Class 4-10 Fees", "Tuition Hub"),
            Pair("📚 Active to Passive Voice Rules", "English")
        )
    }

    val liveSuggestions = remember(quickQuestionInput) {
        val q = quickQuestionInput.trim()
        if (q.length < 2) emptyList()
        else quickPresets.filter { (label, subj) ->
            label.contains(q, ignoreCase = true) || subj.contains(q, ignoreCase = true)
        }.take(4)
    }

    fun submitFastQuery(question: String, subject: String, topic: String) {
        val clean = question.trim()
        if (clean.isBlank()) return
        if (onAskDoubtInstant != null) {
            latestInstantQuestion = clean
            latestInstantAnswer = onAskDoubtInstant(clean, subject, topic)
        } else {
            onAskDoubt(clean, subject, topic)
            latestInstantQuestion = clean
            latestInstantAnswer = "Added to Solved Queries below! +15 Spark Coins earned."
        }
        Toast.makeText(context, "Solved instantly! +15 Sparks", Toast.LENGTH_SHORT).show()
    }

    val filteredDoubts = doubts.filter { item ->
        val matchesSubject = (subjectFilter == "ALL" || item.subject.equals(subjectFilter, ignoreCase = true))
        val matchesSearch = searchQuery.isBlank() ||
                item.question.contains(searchQuery, ignoreCase = true) ||
                item.solutionExplanation.contains(searchQuery, ignoreCase = true) ||
                item.topic.contains(searchQuery, ignoreCase = true)
        matchesSubject && matchesSearch
    }

    Scaffold(
        modifier = modifier
            .fillMaxSize()
            .testTag("doubts_screen"),
        containerColor = SurfaceDark,
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Doubt & Query Desk ⚡", fontWeight = FontWeight.ExtraBold, color = NeonCyan)
                        Text("Instant Smart Solvers · Jyoti Tuition", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onExit) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color.White)
                    }
                },
                actions = {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = WhatsAppGreen.copy(alpha = 0.2f),
                        modifier = Modifier
                            .padding(end = 12.dp)
                            .minimumInteractiveComponentSize()
                            .clip(RoundedCornerShape(12.dp))
                            .clickable { openWhatsAppQuery(context, "Hi Teacher Jyoti, I have an academic doubt from the Jyoti Sparks App:") }
                            .testTag("doubts_whatsapp_topbar_button")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text("💬", fontSize = 13.sp)
                            Text("WhatsApp", fontWeight = FontWeight.Bold, color = WhatsAppGreen, fontSize = 12.sp)
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = SurfaceDark)
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { showFullDialog = true },
                containerColor = NeonPurple,
                contentColor = Color.White,
                modifier = Modifier.testTag("ask_doubt_fab")
            ) {
                Icon(Icons.Default.Add, contentDescription = "Detailed Query")
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Fast Query Box (Instant 1-Tap Asking)
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.5.dp, NeonCyan.copy(alpha = 0.6f), RoundedCornerShape(20.dp))
                        .testTag("instant_query_card"),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = CardDarkElevated)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text("⚡", fontSize = 20.sp)
                                Text(
                                    text = "Ask Any Query / Problem",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = Color.White
                                )
                            }
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = NeonGreen.copy(alpha = 0.15f)
                            ) {
                                Text(
                                    text = "+15 Sparks",
                                    fontWeight = FontWeight.Bold,
                                    color = NeonGreen,
                                    fontSize = 11.sp,
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        // Subject Selector Row
                        LazyRow(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            items(listOf("Mathematics", "Science", "Tuition Hub", "English")) { subj ->
                                val isSelected = selectedSubject == subj
                                Surface(
                                    shape = RoundedCornerShape(10.dp),
                                    color = if (isSelected) NeonCyan else Color(0xFF1E2238),
                                    modifier = Modifier
                                        .minimumInteractiveComponentSize()
                                        .clip(RoundedCornerShape(10.dp))
                                        .clickable { selectedSubject = subj }
                                ) {
                                    Text(
                                        text = subj,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = if (isSelected) Color(0xFF041824) else Color(0xFFCBD5E1),
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        // Fast Input
                        OutlinedTextField(
                            value = quickQuestionInput,
                            onValueChange = { quickQuestionInput = it },
                            placeholder = { Text("e.g. How does Ohm's Law work or Batch Timings?", color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f), fontSize = 13.sp) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("quick_doubt_input"),
                            shape = RoundedCornerShape(14.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = NeonCyan,
                                unfocusedBorderColor = DarkBorderColor,
                                focusedContainerColor = SurfaceDark,
                                unfocusedContainerColor = SurfaceDark,
                                focusedTextColor = Color.White,
                                unfocusedTextColor = Color.White
                            ),
                            trailingIcon = {
                                if (quickQuestionInput.isNotBlank()) {
                                    IconButton(
                                        onClick = {
                                            submitFastQuery(quickQuestionInput, selectedSubject, "Fast Query")
                                            quickQuestionInput = ""
                                        },
                                        modifier = Modifier.testTag("submit_quick_doubt_button")
                                    ) {
                                        Icon(Icons.AutoMirrored.Filled.Send, contentDescription = "Submit", tint = NeonCyan)
                                    }
                                }
                            }
                        )

                        // Live Auto-Suggestions while typing
                        AnimatedVisibility(visible = liveSuggestions.isNotEmpty()) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(top = 8.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text(
                                    text = "Smart Suggestions:",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = NeonCyan
                                )
                                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    items(liveSuggestions) { (prompt, subj) ->
                                        Surface(
                                            shape = RoundedCornerShape(10.dp),
                                            color = NeonCyan.copy(alpha = 0.12f),
                                            modifier = Modifier
                                                .border(1.dp, NeonCyan.copy(alpha = 0.4f), RoundedCornerShape(10.dp))
                                                .minimumInteractiveComponentSize()
                                                .clip(RoundedCornerShape(10.dp))
                                                .clickable {
                                                    selectedSubject = subj
                                                    submitFastQuery(prompt, subj, "Smart Suggest")
                                                    quickQuestionInput = ""
                                                }
                                        ) {
                                            Text(
                                                text = prompt,
                                                fontSize = 11.sp,
                                                fontWeight = FontWeight.SemiBold,
                                                color = Color.White,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis,
                                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp)
                                            )
                                        }
                                    }
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        Button(
                            onClick = {
                                if (quickQuestionInput.isNotBlank()) {
                                    submitFastQuery(quickQuestionInput, selectedSubject, "Fast Query")
                                    quickQuestionInput = ""
                                }
                            },
                            enabled = quickQuestionInput.isNotBlank(),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                                .testTag("instant_solve_button"),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = NeonCyan,
                                contentColor = Color(0xFF041824)
                            )
                        ) {
                            Icon(Icons.Default.Bolt, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Instant Solve & Save (+15 Sparks)", fontWeight = FontWeight.ExtraBold, fontSize = 13.sp)
                        }

                        // Inline Instant Answer Preview
                        AnimatedVisibility(visible = latestInstantAnswer != null) {
                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = SurfaceDark,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(top = 12.dp)
                                    .border(1.dp, NeonGreen.copy(alpha = 0.55f), RoundedCornerShape(14.dp))
                                    .testTag("doubts_instant_answer_preview")
                            ) {
                                Column(modifier = Modifier.padding(12.dp)) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = "⚡ Instant Answer · +15 Sparks",
                                            fontSize = 12.sp,
                                            fontWeight = FontWeight.ExtraBold,
                                            color = NeonGreen
                                        )
                                        IconButton(
                                            onClick = {
                                                latestInstantAnswer = null
                                                latestInstantQuestion = null
                                            }
                                        ) {
                                            Icon(
                                                Icons.Default.Clear,
                                                contentDescription = "Dismiss answer",
                                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                                modifier = Modifier.size(16.dp)
                                            )
                                        }
                                    }
                                    if (!latestInstantQuestion.isNullOrBlank()) {
                                        Text(
                                            text = "Q: $latestInstantQuestion",
                                            fontSize = 12.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = NeonCyan
                                        )
                                        Spacer(modifier = Modifier.height(4.dp))
                                    }
                                    Text(
                                        text = latestInstantAnswer.orEmpty(),
                                        style = MaterialTheme.typography.bodySmall,
                                        color = Color(0xFFE2E8F0),
                                        lineHeight = 18.sp
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Quick Tap Suggested Questions
            item {
                Column {
                    Text(
                        text = "1-Tap Popular Queries:",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = NeonAmber
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(quickPresets) { (prompt, subj) ->
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = CardDarkElevated,
                                modifier = Modifier
                                    .border(1.dp, DarkBorderColor, RoundedCornerShape(10.dp))
                                    .minimumInteractiveComponentSize()
                                    .clip(RoundedCornerShape(10.dp))
                                    .clickable {
                                        selectedSubject = subj
                                        submitFastQuery(prompt, subj, "Quick Topic")
                                    }
                            ) {
                                Text(
                                    text = prompt,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = Color.White,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                                )
                            }
                        }
                    }
                }
            }

            // GMB 5.0 Review Spotlight & Social Media Traffic Diverter
            item {
                GoogleBusinessReviewCard(
                    onReviewClaimed = onReviewClaimed,
                    hasClaimedReward = hasClaimedReviewReward
                )
            }

            item {
                SocialMediaTrafficRow()
            }

            // Search & Subject Filter Chips
            item {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = { searchQuery = it },
                        placeholder = { Text("Search solved questions...", fontSize = 12.sp) },
                        leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = NeonCyan, modifier = Modifier.size(18.dp)) },
                        trailingIcon = {
                            if (searchQuery.isNotBlank()) {
                                IconButton(onClick = { searchQuery = "" }) {
                                    Icon(Icons.Default.Clear, contentDescription = "Clear", tint = Color.White, modifier = Modifier.size(16.dp))
                                }
                            }
                        },
                        singleLine = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("doubts_search_input"),
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = NeonCyan,
                            unfocusedBorderColor = DarkBorderColor,
                            focusedContainerColor = CardDark,
                            unfocusedContainerColor = CardDark,
                            focusedTextColor = Color.White,
                            unfocusedTextColor = Color.White
                        )
                    )

                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(listOf("ALL", "Mathematics", "Science", "English", "Tuition Hub")) { filter ->
                            val isSelected = subjectFilter == filter
                            FilterChip(
                                selected = isSelected,
                                onClick = { subjectFilter = filter },
                                label = {
                                    Text(
                                        text = if (filter == "ALL") "All (${doubts.size})" else filter,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 12.sp
                                    )
                                },
                                colors = FilterChipDefaults.filterChipColors(
                                    containerColor = CardDark,
                                    labelColor = Color(0xFFCBD5E1),
                                    selectedContainerColor = NeonPurple.copy(alpha = 0.25f),
                                    selectedLabelColor = NeonCyan
                                ),
                                border = FilterChipDefaults.filterChipBorder(
                                    enabled = true,
                                    selected = isSelected,
                                    borderColor = DarkBorderColor,
                                    selectedBorderColor = NeonCyan
                                ),
                                modifier = Modifier.testTag("doubts_filter_${filter.lowercase().replace(" ", "_")}")
                            )
                        }
                    }
                }
            }

            // Solved Queries List
            if (filteredDoubts.isEmpty()) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "No questions match your filter. Tap any quick query above!",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            } else {
                items(filteredDoubts, key = { it.id }) { item ->
                    DoubtCard(item = item)
                }
            }
        }

        if (showFullDialog) {
            AskDoubtDialog(
                onDismiss = { showFullDialog = false },
                onConfirm = { question, subject, topic ->
                    submitFastQuery(question, subject, topic)
                    showFullDialog = false
                }
            )
        }
    }
}

@Composable
fun DoubtCard(item: DoubtItem) {
    val context = LocalContext.current
    val clipboardManager = LocalClipboardManager.current

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, DarkBorderColor, RoundedCornerShape(18.dp))
            .testTag("doubt_card_${item.id}"),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = CardDarkElevated),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = when (item.subject) {
                        "Mathematics" -> SparkIndigoContainer
                        "Science" -> ScienceTealContainer
                        "Tuition Hub" -> Color(0xFF2E2413)
                        else -> Color(0xFF26182B)
                    }
                ) {
                    Text(
                        text = "${item.subject} • ${item.topic}",
                        fontWeight = FontWeight.Bold,
                        fontSize = 11.sp,
                        color = when (item.subject) {
                            "Mathematics" -> NeonCyan
                            "Science" -> NeonGreen
                            "Tuition Hub" -> NeonAmber
                            else -> NeonPink
                        },
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }

                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = SuccessGreenContainer
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(Icons.Default.CheckCircle, contentDescription = null, tint = SuccessGreen, modifier = Modifier.size(12.dp))
                        Text(
                            text = "Resolved ⚡",
                            fontWeight = FontWeight.Bold,
                            fontSize = 11.sp,
                            color = SuccessGreen
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Student's Question
            Row(verticalAlignment = Alignment.Top) {
                Text(text = "Q: ", fontWeight = FontWeight.ExtraBold, color = NeonCyan, fontSize = 16.sp)
                Text(
                    text = item.question,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }

            // Teacher's Explanation
            if (item.solutionExplanation.isNotBlank()) {
                Spacer(modifier = Modifier.height(12.dp))
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = Color(0xFF27172B),
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, Color(0xFF633E63), RoundedCornerShape(14.dp))
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Default.Psychology,
                                    contentDescription = null,
                                    tint = NeonAmber,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "${item.answeredBy}'s Explanation:",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 12.sp,
                                    color = NeonAmber
                                )
                            }

                            Row(verticalAlignment = Alignment.CenterVertically) {
                                IconButton(
                                    onClick = {
                                        clipboardManager.setText(AnnotatedString(item.solutionExplanation))
                                        Toast.makeText(context, "Answer copied!", Toast.LENGTH_SHORT).show()
                                    },
                                    modifier = Modifier.testTag("copy_answer_${item.id}")
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.ContentCopy,
                                        contentDescription = "Copy answer",
                                        tint = Color.White.copy(alpha = 0.75f),
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                                IconButton(
                                    onClick = {
                                        val shareBody = """
                                            Q: ${item.question}
                                            A: ${item.solutionExplanation}

                                            Solved on Jyoti Sparks · ${AcademyLinks.ACADEMY_NAME} (${AcademyLinks.ACADEMY_TAGLINE})
                                            📍 ${AcademyLinks.ACADEMY_ADDRESS}
                                            ⭐ Review: ${AcademyLinks.GMB_MAPS_URL}
                                            📸 Instagram: ${AcademyLinks.INSTAGRAM_URL}
                                            📘 Facebook: ${AcademyLinks.FACEBOOK_URL}
                                        """.trimIndent()
                                        val sendIntent = Intent(Intent.ACTION_SEND).apply {
                                            type = "text/plain"
                                            putExtra(Intent.EXTRA_TEXT, shareBody)
                                        }
                                        context.startActivity(Intent.createChooser(sendIntent, "Share solved query"))
                                    },
                                    modifier = Modifier.testTag("share_answer_${item.id}")
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Share,
                                        contentDescription = "Share answer",
                                        tint = NeonCyan.copy(alpha = 0.9f),
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = item.solutionExplanation,
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color(0xFFE2E8F0),
                            lineHeight = 20.sp
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        // WhatsApp Forward / Live Doubt Button
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = WhatsAppGreen.copy(alpha = 0.15f),
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(8.dp))
                                .clickable {
                                    openWhatsAppQuery(
                                        context,
                                        "Hi Teacher Jyoti, I was studying: \"${item.question}\". Could you please explain this in today's 5 PM batch?"
                                    )
                                }
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center
                            ) {
                                Text("💬 Need more help? Forward to Teacher Jyoti on WhatsApp", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = WhatsAppGreen)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun AskDoubtDialog(
    onDismiss: () -> Unit,
    onConfirm: (question: String, subject: String, topic: String) -> Unit
) {
    var question by remember { mutableStateOf("") }
    var subject by remember { mutableStateOf("Mathematics") }
    var topic by remember { mutableStateOf("General Concepts") }

    val textFieldColors = OutlinedTextFieldDefaults.colors(
        focusedBorderColor = NeonCyan,
        unfocusedBorderColor = DarkBorderColor,
        focusedContainerColor = SurfaceDark,
        unfocusedContainerColor = SurfaceDark,
        focusedTextColor = Color.White,
        unfocusedTextColor = Color.White,
        focusedLabelColor = NeonCyan,
        unfocusedLabelColor = MaterialTheme.colorScheme.onSurfaceVariant
    )

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = CardDarkElevated,
        titleContentColor = Color.White,
        shape = RoundedCornerShape(22.dp),
        title = { Text("Ask Detailed Question ⚡", fontWeight = FontWeight.ExtraBold, color = Color.White) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(
                    value = question,
                    onValueChange = { question = it },
                    label = { Text("Your Question / Math Sum / Science Problem") },
                    modifier = Modifier.fillMaxWidth().testTag("dialog_question_input"),
                    maxLines = 4,
                    shape = RoundedCornerShape(14.dp),
                    colors = textFieldColors
                )
                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    items(listOf("Mathematics", "Science", "English", "Tuition Hub")) { subj ->
                        val isSelected = subject == subj
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = if (isSelected) NeonCyan else SurfaceDark,
                            modifier = Modifier
                                .border(
                                    1.dp,
                                    if (isSelected) NeonCyan else DarkBorderColor,
                                    RoundedCornerShape(10.dp)
                                )
                                .minimumInteractiveComponentSize()
                                .clip(RoundedCornerShape(10.dp))
                                .clickable { subject = subj }
                        ) {
                            Text(
                                text = subj,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (isSelected) Color(0xFF041824) else Color.White,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp)
                            )
                        }
                    }
                }
                OutlinedTextField(
                    value = topic,
                    onValueChange = { topic = it },
                    label = { Text("Chapter / Topic") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth().testTag("dialog_topic_input"),
                    shape = RoundedCornerShape(14.dp),
                    colors = textFieldColors
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    if (question.isNotBlank()) {
                        onConfirm(question, subject, topic)
                    }
                },
                enabled = question.isNotBlank(),
                colors = ButtonDefaults.buttonColors(containerColor = NeonCyan, contentColor = Color(0xFF041824)),
                modifier = Modifier.height(48.dp)
            ) {
                Text("Get Instant Answer", fontWeight = FontWeight.Bold)
            }
        },
        dismissButton = {
            OutlinedButton(
                onClick = onDismiss,
                border = BorderStroke(1.dp, DarkBorderColor),
                modifier = Modifier.height(48.dp)
            ) {
                Text("Cancel", color = Color.White)
            }
        }
    )
}
