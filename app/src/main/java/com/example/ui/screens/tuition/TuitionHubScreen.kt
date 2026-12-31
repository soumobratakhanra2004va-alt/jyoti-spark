package com.example.ui.screens.tuition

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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Assignment
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.HelpOutline
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.TuitionBatch
import com.example.ui.components.AcademyLinks
import com.example.ui.components.GoogleBusinessReviewCard
import com.example.ui.components.SectionHeader
import com.example.ui.components.SocialMediaTrafficRow
import com.example.ui.components.openGoogleBusinessReview
import com.example.ui.components.openGoogleDirections
import com.example.ui.components.openWhatsAppQuery
import com.example.ui.theme.CardDarkElevated
import com.example.ui.theme.DarkBorderColor
import com.example.ui.theme.FlameGold
import com.example.ui.theme.FlameGoldLight
import com.example.ui.theme.GoogleMapsBlue
import com.example.ui.theme.GoogleMapsYellow
import com.example.ui.theme.MathPurple
import com.example.ui.theme.MathPurpleContainer
import com.example.ui.theme.NeonAmber
import com.example.ui.theme.NeonCyan
import com.example.ui.theme.NeonGreen
import com.example.ui.theme.NeonPink
import com.example.ui.theme.NeonPurple
import com.example.ui.theme.ScienceTeal
import com.example.ui.theme.ScienceTealContainer
import com.example.ui.theme.SparkIndigo
import com.example.ui.theme.SparkIndigoContainer
import com.example.ui.theme.SuccessGreenContainer
import com.example.ui.theme.SurfaceDark
import com.example.ui.theme.WhatsAppGreen
import com.example.ui.viewmodel.AppScreen

@Composable
fun TuitionHubScreen(
    batches: List<TuitionBatch>,
    pendingHomeworkCount: Int,
    hasClaimedReviewReward: Boolean,
    onReviewClaimed: () -> Unit,
    onNavigate: (AppScreen) -> Unit,
    onAddBatch: (name: String, subject: String, grade: String, timing: String, days: String, teacher: String) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var showAddBatchDialog by remember { mutableStateOf(false) }

    Scaffold(
        modifier = modifier
            .fillMaxSize()
            .testTag("tuition_hub_screen"),
        containerColor = SurfaceDark,
        floatingActionButton = {
            FloatingActionButton(
                onClick = { showAddBatchDialog = true },
                containerColor = NeonCyan,
                contentColor = Color(0xFF041824),
                modifier = Modifier.testTag("add_batch_fab")
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add Batch")
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Academy Header & Location Card
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, NeonCyan.copy(alpha = 0.5f), RoundedCornerShape(22.dp)),
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = CardDarkElevated)
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Jyoti Tuition Academy",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Black,
                                color = Color.White
                            )
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = GoogleMapsYellow.copy(alpha = 0.2f)
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(3.dp)
                                ) {
                                    Text("⭐ 5.0 (2)", fontWeight = FontWeight.ExtraBold, color = GoogleMapsYellow, fontSize = 12.sp)
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(6.dp))

                        Row(verticalAlignment = Alignment.Top) {
                            Icon(Icons.Default.LocationOn, contentDescription = null, tint = NeonPink, modifier = Modifier.size(16.dp).padding(top = 2.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "Chatra Bowbazar, besides, Sheoraphuli, Singur, West Bengal",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }

                        Spacer(modifier = Modifier.height(4.dp))

                        val (statusLabel, isOpen) = remember { AcademyLinks.currentStatusLabel() }
                        Text(
                            text = "🕒 $statusLabel · Tutoring service",
                            style = MaterialTheme.typography.bodySmall,
                            color = if (isOpen) NeonGreen else NeonAmber,
                            fontWeight = FontWeight.SemiBold
                        )

                        Spacer(modifier = Modifier.height(14.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Button(
                                onClick = { openGoogleBusinessReview(context) },
                                modifier = Modifier.weight(1f).height(48.dp).testTag("tuition_hub_review_button"),
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = GoogleMapsBlue)
                            ) {
                                Text("Rate 5.0 ⭐", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = Color.White)
                            }

                            OutlinedButton(
                                onClick = { openGoogleDirections(context) },
                                modifier = Modifier.weight(1f).height(48.dp).testTag("tuition_hub_directions_button"),
                                shape = RoundedCornerShape(12.dp),
                                border = androidx.compose.foundation.BorderStroke(1.dp, NeonCyan.copy(alpha = 0.6f))
                            ) {
                                Text("Directions", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = NeonCyan)
                            }

                            Button(
                                onClick = { openWhatsAppQuery(context, "Hi Teacher Jyoti, I want admission enquiry for Jyoti Tuition Academy in Singur:") },
                                modifier = Modifier.weight(1f).height(48.dp).testTag("tuition_hub_whatsapp_button"),
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = WhatsAppGreen)
                            ) {
                                Text("WhatsApp", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = Color.White)
                            }
                        }
                    }
                }
            }

            // GMB Review Card
            item {
                GoogleBusinessReviewCard(
                    onReviewClaimed = onReviewClaimed,
                    hasClaimedReward = hasClaimedReviewReward
                )
            }

            // Social Channels
            item {
                SocialMediaTrafficRow()
            }

            // 4 Core Management Shortcuts
            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        HubFeatureCard(
                            title = "Doubt Box ⚡",
                            subtitle = "Instant Solver & Q&A",
                            icon = Icons.Default.HelpOutline,
                            containerColor = CardDarkElevated,
                            accentColor = NeonGreen,
                            modifier = Modifier.weight(1f),
                            onClick = { onNavigate(AppScreen.DOUBTS) }
                        )
                        HubFeatureCard(
                            title = "Homework",
                            subtitle = if (pendingHomeworkCount > 0) "$pendingHomeworkCount Pending" else "All Done 🎉",
                            icon = Icons.Default.Assignment,
                            containerColor = CardDarkElevated,
                            accentColor = NeonCyan,
                            modifier = Modifier.weight(1f),
                            onClick = { onNavigate(AppScreen.HOMEWORK) }
                        )
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        HubFeatureCard(
                            title = "Formulas",
                            subtitle = "Cheat Sheets & Rules",
                            icon = Icons.Default.MenuBook,
                            containerColor = CardDarkElevated,
                            accentColor = NeonPurple,
                            modifier = Modifier.weight(1f),
                            onClick = { onNavigate(AppScreen.STUDY_NOTES) }
                        )
                        HubFeatureCard(
                            title = "Attendance",
                            subtitle = "Log & Performance",
                            icon = Icons.Default.CalendarMonth,
                            containerColor = CardDarkElevated,
                            accentColor = NeonAmber,
                            modifier = Modifier.weight(1f),
                            onClick = { onNavigate(AppScreen.ATTENDANCE) }
                        )
                    }
                }
            }

            // Tuition Batches Section
            item {
                SectionHeader(
                    title = "Tuition Batches (${batches.size})",
                    actionText = "+ New Batch",
                    onActionClick = { showAddBatchDialog = true }
                )
            }

            items(batches) { batch ->
                BatchCard(batch = batch)
            }
        }

        if (showAddBatchDialog) {
            AddBatchDialog(
                onDismiss = { showAddBatchDialog = false },
                onConfirm = { name, subj, grade, timing, days, teacher ->
                    onAddBatch(name, subj, grade, timing, days, teacher)
                    showAddBatchDialog = false
                }
            )
        }
    }
}

@Composable
fun HubFeatureCard(
    title: String,
    subtitle: String,
    icon: ImageVector,
    containerColor: Color,
    accentColor: Color,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Card(
        modifier = modifier
            .height(108.dp)
            .border(1.dp, accentColor.copy(alpha = 0.4f), RoundedCornerShape(18.dp))
            .clip(RoundedCornerShape(18.dp))
            .clickable { onClick() }
            .testTag("hub_feature_${title.lowercase()}"),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = containerColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(14.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Surface(
                    shape = CircleShape,
                    color = accentColor.copy(alpha = 0.2f),
                    modifier = Modifier.size(36.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = icon,
                            contentDescription = null,
                            tint = accentColor,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                    contentDescription = null,
                    tint = accentColor,
                    modifier = Modifier.size(16.dp)
                )
            }

            Column {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = accentColor,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 11.sp
                )
            }
        }
    }
}

@Composable
fun BatchCard(batch: TuitionBatch) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, DarkBorderColor, RoundedCornerShape(18.dp)),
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
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = Color(0xFF1E2845)
                    ) {
                        Text(
                            text = batch.subject,
                            fontWeight = FontWeight.Bold,
                            color = NeonCyan,
                            fontSize = 11.sp,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                    Text(
                        text = batch.gradeTarget,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = Color(0xFF1E2238)
                ) {
                    Text(
                        text = "${batch.studentCount} Students",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Medium,
                        color = NeonGreen,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = batch.name,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )

            Spacer(modifier = Modifier.height(6.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.Schedule,
                    contentDescription = null,
                    modifier = Modifier.size(15.dp),
                    tint = NeonAmber
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "${batch.timing} (${batch.daysOfWeek})",
                    style = MaterialTheme.typography.bodySmall,
                    fontWeight = FontWeight.Medium,
                    color = Color.White.copy(alpha = 0.9f)
                )
            }

            Spacer(modifier = Modifier.height(4.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.School,
                    contentDescription = null,
                    modifier = Modifier.size(15.dp),
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "Instructor: ${batch.teacherName} · ${batch.roomOrBatchCode}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            Surface(
                shape = RoundedCornerShape(10.dp),
                color = Color(0xFF0F1222),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Current Topic: ",
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp,
                        color = NeonCyan
                    )
                    Text(
                        text = batch.currentTopic,
                        fontSize = 12.sp,
                        color = Color.White
                    )
                }
            }
        }
    }
}

@Composable
fun AddBatchDialog(
    onDismiss: () -> Unit,
    onConfirm: (name: String, subject: String, grade: String, timing: String, days: String, teacher: String) -> Unit
) {
    var name by remember { mutableStateOf("") }
    var subject by remember { mutableStateOf("Mathematics") }
    var grade by remember { mutableStateOf("Class 8") }
    var timing by remember { mutableStateOf("05:00 PM - 06:15 PM") }
    var days by remember { mutableStateOf("Mon, Wed, Fri") }
    var teacher by remember { mutableStateOf("Teacher Jyoti") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Add Tuition Batch", fontWeight = FontWeight.Bold, color = Color.White) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Batch Name (e.g. Science Champions)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = subject,
                    onValueChange = { subject = it },
                    label = { Text("Subject") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = grade,
                    onValueChange = { grade = it },
                    label = { Text("Target Class/Grade") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = timing,
                    onValueChange = { timing = it },
                    label = { Text("Timing (e.g. 5:00 PM - 6:15 PM)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = days,
                    onValueChange = { days = it },
                    label = { Text("Days (e.g. Mon, Wed, Fri)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = teacher,
                    onValueChange = { teacher = it },
                    label = { Text("Teacher Name") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    if (name.isNotBlank()) {
                        onConfirm(name, subject, grade, timing, days, teacher)
                    }
                },
                enabled = name.isNotBlank(),
                colors = ButtonDefaults.buttonColors(containerColor = NeonCyan, contentColor = Color(0xFF041824))
            ) {
                Text("Create Batch")
            }
        },
        dismissButton = {
            OutlinedButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    )
}
