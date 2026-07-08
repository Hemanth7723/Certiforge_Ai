package com.example.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.*
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PracticeExamScreen(
    session: ExamSession,
    questions: List<Question>,
    currentIndex: Int,
    showExplanation: Boolean,
    onSelectOption: (Int, Int) -> Unit,
    onToggleFlag: (Int) -> Unit,
    onGoToIndex: (Int) -> Unit,
    onNext: () -> Unit,
    onPrev: () -> Unit,
    onToggleExplanation: () -> Unit,
    onSubmit: () -> Unit
) {
    val context = LocalContext.current
    var showGridModal by remember { mutableStateOf(false) }

    if (questions.isEmpty()) {
        Box(modifier = Modifier.fillMaxSize().background(Color(0xFF090D16)), contentAlignment = Alignment.Center) {
            Text("Loading question pool...", color = Color.White)
        }
        return
    }

    val currentQ = questions[currentIndex]
    val selectedOption = session.userAnswers[currentIndex]
    val isFlagged = session.flaggedIndices.contains(currentIndex)

    Scaffold(
        containerColor = Color(0xFF090D16),
        topBar = {
            Column(modifier = Modifier.background(Color(0xFF0F172A)).statusBarsPadding()) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 10.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Surface(color = TechCyan, shape = RoundedCornerShape(6.dp)) {
                            Text(
                                "Q${currentIndex + 1} / ${questions.size}",
                                color = Color(0xFF0F172A),
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 12.sp,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(session.certTitle, color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.Bold, maxLines = 1)
                    }

                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        // Flag button
                        IconButton(
                            onClick = { onToggleFlag(currentIndex) },
                            modifier = Modifier.size(36.dp).background(if (isFlagged) Color(0xFF4A1525) else Color(0xFF1E293B), CircleShape)
                        ) {
                            Icon(Icons.Default.Flag, contentDescription = "Flag", tint = if (isFlagged) TechRose else Color(0xFF94A3B8), modifier = Modifier.size(18.dp))
                        }

                        // Grid navigator
                        IconButton(
                            onClick = { showGridModal = true },
                            modifier = Modifier.size(36.dp).background(Color(0xFF1E293B), CircleShape)
                        ) {
                            Icon(Icons.Default.GridView, contentDescription = "Grid", tint = TechCyan, modifier = Modifier.size(18.dp))
                        }
                    }
                }

                LinearProgressIndicator(
                    progress = { (currentIndex + 1) / questions.size.toFloat() },
                    modifier = Modifier.fillMaxWidth().height(3.dp),
                    color = TechCyan,
                    trackColor = Color(0xFF1E293B)
                )
            }
        },
        bottomBar = {
            Surface(color = Color(0xFF0F172A), shadowElevation = 16.dp) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(16.dp).navigationBarsPadding(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedButton(
                        onClick = onPrev,
                        enabled = currentIndex > 0,
                        shape = RoundedCornerShape(10.dp),
                        border = androidx.compose.foundation.BorderStroke(1.dp, if (currentIndex > 0) TechCyan else Color(0xFF334155))
                    ) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Prev")
                    }

                    OutlinedButton(
                        onClick = onToggleExplanation,
                        shape = RoundedCornerShape(10.dp),
                        border = androidx.compose.foundation.BorderStroke(1.dp, TechAmber),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = TechAmber)
                    ) {
                        Icon(Icons.Default.Lightbulb, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(if (showExplanation) "Hide Reference" else "Verified Reference", fontSize = 12.sp)
                    }

                    if (currentIndex == questions.size - 1) {
                        Button(
                            onClick = onSubmit,
                            modifier = Modifier.testTag("submit_exam_final_btn"),
                            colors = ButtonDefaults.buttonColors(containerColor = TechEmerald, contentColor = Color(0xFF0F172A)),
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Text("Submit Exam", fontWeight = FontWeight.ExtraBold)
                            Spacer(modifier = Modifier.width(4.dp))
                            Icon(Icons.Default.Check, contentDescription = null, modifier = Modifier.size(18.dp))
                        }
                    } else {
                        Button(
                            onClick = onNext,
                            colors = ButtonDefaults.buttonColors(containerColor = TechCyan, contentColor = Color(0xFF0F172A)),
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Text("Next", fontWeight = FontWeight.Bold)
                            Spacer(modifier = Modifier.width(4.dp))
                            Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, modifier = Modifier.size(16.dp))
                        }
                    }
                }
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Domain Tag
            item {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Surface(color = Color(0xFF1E293B), shape = RoundedCornerShape(4.dp)) {
                        Text(
                            text = "DOMAIN: ${currentQ.domain.uppercase()}",
                            color = TechSapphire,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                    if (currentQ.isAiGenerated) {
                        Spacer(modifier = Modifier.width(8.dp))
                        Surface(color = Color(0xFF332A0F), shape = RoundedCornerShape(4.dp)) {
                            Text(
                                text = "✨ AI GENERATED SPEC",
                                color = TechAmber,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                    }
                }
            }

            // Scenario Card
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF131C2E)),
                    shape = RoundedCornerShape(16.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF334155))
                ) {
                    Text(
                        text = currentQ.scenario,
                        color = Color.White,
                        fontSize = 15.sp,
                        lineHeight = 22.sp,
                        modifier = Modifier.padding(18.dp)
                    )
                }
            }

            // Options
            currentQ.options.forEachIndexed { optIdx, optionText ->
                item(key = optIdx) {
                    val isSelected = selectedOption == optIdx
                    val optionLetter = listOf("A", "B", "C", "D")[optIdx % 4]

                    val bgCol = if (isSelected) Color(0xFF0F2E4A) else Color(0xFF131C2E)
                    val borderCol = if (isSelected) TechCyan else Color(0xFF334155)

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onSelectOption(currentIndex, optIdx) }
                            .testTag("question_option_$optIdx"),
                        colors = CardDefaults.cardColors(containerColor = bgCol),
                        shape = RoundedCornerShape(12.dp),
                        border = androidx.compose.foundation.BorderStroke(if (isSelected) 2.dp else 1.dp, borderCol)
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                color = if (isSelected) TechCyan else Color(0xFF1E293B),
                                shape = CircleShape,
                                modifier = Modifier.size(32.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text(
                                        text = optionLetter,
                                        color = if (isSelected) Color(0xFF0F172A) else Color.White,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.width(14.dp))
                            Text(
                                text = optionText,
                                color = if (isSelected) Color.White else Color(0xFFCBD5E1),
                                fontSize = 14.sp,
                                lineHeight = 20.sp,
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }
            }

            // Explanation Section if toggled
            if (showExplanation) {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFF1E293B)),
                        border = androidx.compose.foundation.BorderStroke(1.dp, TechAmber)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.VerifiedUser, contentDescription = null, tint = TechAmber)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("Verified Official Explanation", color = TechAmber, fontWeight = FontWeight.Bold)
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(currentQ.detailedExplanation, color = Color.White, fontSize = 13.sp, lineHeight = 19.sp)

                            Spacer(modifier = Modifier.height(12.dp))
                            Divider(color = Color(0xFF334155))
                            Spacer(modifier = Modifier.height(12.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth().clickable {
                                    try {
                                        context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(currentQ.officialReferenceUrl)))
                                    } catch (e: Exception) { e.printStackTrace() }
                                },
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Column {
                                    Text("Source Reference Document", color = Color(0xFF94A3B8), fontSize = 11.sp)
                                    Text(currentQ.officialReferenceTitle, color = TechCyan, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                                }
                                Icon(Icons.Default.OpenInNew, contentDescription = null, tint = TechCyan, modifier = Modifier.size(18.dp))
                            }
                        }
                    }
                }
            }
        }
    }

    if (showGridModal) {
        AlertDialog(
            onDismissRequest = { showGridModal = false },
            containerColor = Color(0xFF131C2E),
            titleContentColor = Color.White,
            title = { Text("Question Overview & Navigator") },
            text = {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(5),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.height(260.dp)
                ) {
                    itemsIndexed(questions) { idx, _ ->
                        val ans = session.userAnswers[idx] != null
                        val flag = session.flaggedIndices.contains(idx)
                        val curr = currentIndex == idx

                        val boxBg = if (curr) TechCyan else if (ans) Color(0xFF0F2E4A) else Color(0xFF1E293B)
                        val txtCol = if (curr) Color(0xFF0F172A) else if (ans) TechCyan else Color.White

                        Box(
                            modifier = Modifier
                                .aspectRatio(1f)
                                .clip(RoundedCornerShape(8.dp))
                                .background(boxBg)
                                .border(1.dp, if (flag) TechRose else Color.Transparent, RoundedCornerShape(8.dp))
                                .clickable {
                                    onGoToIndex(idx)
                                    showGridModal = false
                                },
                            contentAlignment = Alignment.Center
                        ) {
                            Text("${idx + 1}", color = txtCol, fontWeight = FontWeight.Bold)
                            if (flag) {
                                Icon(Icons.Default.Flag, contentDescription = null, tint = TechRose, modifier = Modifier.size(10.dp).align(Alignment.TopEnd).padding(2.dp))
                            }
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { showGridModal = false }) {
                    Text("Close", color = TechCyan)
                }
            }
        )
    }
}

@Composable
fun ExamResultScreen(
    session: ExamSession,
    onReturnHome: () -> Unit,
    onReviewQuestions: () -> Unit
) {
    Scaffold(containerColor = Color(0xFF090D16)) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(24.dp)
                .systemBarsPadding(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier
                    .size(110.dp)
                    .background(if (session.passed) Color(0xFF063B2C) else Color(0xFF4A1525), CircleShape)
                    .border(3.dp, if (session.passed) TechEmerald else TechRose, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    if (session.passed) Icons.Default.EmojiEvents else Icons.Default.Replay,
                    contentDescription = null,
                    tint = if (session.passed) TechEmerald else TechRose,
                    modifier = Modifier.size(64.dp)
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = if (session.passed) "EXAM VERIFIED PASSED 🎉" else "NEEDS REVISION 📚",
                color = if (session.passed) TechEmerald else TechRose,
                fontSize = 22.sp,
                fontWeight = FontWeight.ExtraBold
            )

            Text(
                text = session.certTitle,
                color = Color.White,
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Score Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF131C2E)),
                shape = RoundedCornerShape(16.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF334155))
            ) {
                Column(modifier = Modifier.padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Final Measured Readiness", color = Color(0xFF94A3B8), fontSize = 12.sp)
                    Text("${session.scorePercent}%", color = Color.White, fontSize = 48.sp, fontWeight = FontWeight.ExtraBold)
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        "Answered ${session.userAnswers.size} of ${session.totalQuestions} questions.",
                        color = Color(0xFFCBD5E1),
                        fontSize = 13.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            if (session.weakDomains.isNotEmpty()) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF1E293B)),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.WarningAmber, contentDescription = null, tint = TechAmber, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Identified Weak Domains (Focus Areas)", color = TechAmber, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        session.weakDomains.forEach { wd ->
                            Text("• $wd", color = Color.White, fontSize = 13.sp, modifier = Modifier.padding(vertical = 2.dp))
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = onReviewQuestions,
                modifier = Modifier.fillMaxWidth().height(50.dp),
                colors = ButtonDefaults.buttonColors(containerColor = TechSapphire, contentColor = Color.White),
                shape = RoundedCornerShape(12.dp)
            ) {
                Icon(Icons.Default.FactCheck, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Review Explanations & Source Docs", fontWeight = FontWeight.Bold)
            }

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedButton(
                onClick = onReturnHome,
                modifier = Modifier.fillMaxWidth().height(50.dp).testTag("return_home_btn"),
                border = androidx.compose.foundation.BorderStroke(1.5.dp, TechCyan),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = TechCyan),
                shape = RoundedCornerShape(12.dp)
            ) {
                Icon(Icons.Default.Home, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Return to Academy Home", fontWeight = FontWeight.Bold)
            }
        }
    }
}
