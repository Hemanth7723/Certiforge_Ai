package com.example.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.*
import com.example.ui.theme.*
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AnalyticsScreen(
    userProfile: UserProfile,
    sessions: List<ExamSession>,
    onBack: () -> Unit
) {
    val dateFormat = remember { SimpleDateFormat("MMM dd, yyyy • hh:mm a", Locale.getDefault()) }

    Scaffold(
        containerColor = Color(0xFF090D16),
        topBar = {
            TopAppBar(
                title = { Text("Candidate Performance Analytics", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = TechCyan)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF0F172A))
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Readiness Radar
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF131C2E)),
                    shape = RoundedCornerShape(16.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, TechCyan)
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.TrendingUp, contentDescription = null, tint = TechCyan)
                            Spacer(modifier = Modifier.width(10.dp))
                            Text("Exam Readiness Engine", color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                        }
                        Spacer(modifier = Modifier.height(14.dp))
                        Row(verticalAlignment = Alignment.Bottom) {
                            Text("${userProfile.overallReadinessScore}%", color = TechCyan, fontSize = 36.sp, fontWeight = FontWeight.ExtraBold)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("probability of first-attempt certification pass", color = Color(0xFF94A3B8), fontSize = 12.sp, modifier = Modifier.padding(bottom = 6.dp))
                        }
                        Spacer(modifier = Modifier.height(12.dp))
                        LinearProgressIndicator(
                            progress = { userProfile.overallReadinessScore / 100f },
                            modifier = Modifier.fillMaxWidth().height(10.dp).clip(RoundedCornerShape(5.dp)),
                            color = TechCyan,
                            trackColor = Color(0xFF1E293B)
                        )
                    }
                }
            }

            // Target Certifications
            item {
                Text("Target Exam Tracks", color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Bold)
            }

            item {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    userProfile.targetCertIds.take(3).forEach { id ->
                        Surface(color = Color(0xFF1E293B), shape = RoundedCornerShape(8.dp), border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF334155))) {
                            Text(id.uppercase(), color = TechCyan, fontSize = 12.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(10.dp))
                        }
                    }
                }
            }

            // Mock Exam History
            item {
                Spacer(modifier = Modifier.height(8.dp))
                Text("Completed Practice Sessions (${sessions.size})", color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Bold)
            }

            if (sessions.isEmpty()) {
                item {
                    Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = Color(0xFF131C2E))) {
                        Column(modifier = Modifier.padding(24.dp).fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
                            Icon(Icons.Default.HistoryToggleOff, contentDescription = null, tint = Color(0xFF64748B), modifier = Modifier.size(36.dp))
                            Spacer(modifier = Modifier.height(8.dp))
                            Text("No mock exams completed yet.", color = Color(0xFF94A3B8))
                        }
                    }
                }
            } else {
                items(sessions) { s ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFF131C2E)),
                        shape = RoundedCornerShape(12.dp),
                        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF334155))
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(s.certTitle, color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                                Text(dateFormat.format(Date(s.startTimeMillis)), color = Color(0xFF64748B), fontSize = 11.sp)
                            }

                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text("${s.scorePercent}%", color = if (s.passed) TechEmerald else TechRose, fontSize = 18.sp, fontWeight = FontWeight.ExtraBold)
                                Spacer(modifier = Modifier.width(10.dp))
                                Surface(
                                    color = if (s.passed) Color(0xFF063B2C) else Color(0xFF4A1525),
                                    shape = RoundedCornerShape(6.dp),
                                    border = androidx.compose.foundation.BorderStroke(1.dp, if (s.passed) TechEmerald else TechRose)
                                ) {
                                    Text(
                                        if (s.passed) "PASSED" else "REVISE",
                                        color = if (s.passed) TechEmerald else TechRose,
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminDashboardScreen(
    allQuestions: List<Question>,
    onVerify: (String, Boolean, String?) -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    var selectedFilter by remember { mutableStateOf("Pending AI Review") }

    val filteredList = when(selectedFilter) {
        "Pending AI Review" -> allQuestions.filter { !it.isVerifiedByAdmin }
        "Verified Active" -> allQuestions.filter { it.isVerifiedByAdmin }
        else -> allQuestions
    }

    Scaffold(
        containerColor = Color(0xFF090D16),
        topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.VerifiedUser, contentDescription = null, tint = TechRose)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Admin Verification Dashboard", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = TechRose)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF0F172A))
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF4A1525)),
                    border = androidx.compose.foundation.BorderStroke(1.dp, TechRose)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("🛡️ Content Verification Protocol", color = TechRose, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            "AI-generated mock exam items generated via Gemini API enter strict quarantine. Admins verify scenarios against official vendor documentation syllabi before publishing to candidate pools.",
                            color = Color(0xFFF1F5F9),
                            fontSize = 12.sp,
                            lineHeight = 18.sp
                        )
                    }
                }
            }

            // Tabs
            item {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("Pending AI Review", "Verified Active", "All Pool").forEach { tab ->
                        val active = selectedFilter == tab
                        Surface(
                            color = if (active) TechRose else Color(0xFF1E293B),
                            shape = RoundedCornerShape(8.dp),
                            modifier = Modifier.weight(1f).clickable { selectedFilter = tab }
                        ) {
                            Text(
                                text = tab,
                                color = if (active) Color.White else Color(0xFF94A3B8),
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(vertical = 10.dp),
                                textAlign = androidx.compose.ui.text.style.TextAlign.Center
                            )
                        }
                    }
                }
            }

            if (filteredList.isEmpty()) {
                item {
                    Box(modifier = Modifier.fillMaxWidth().padding(40.dp), contentAlignment = Alignment.Center) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Icon(Icons.Default.CheckCircle, contentDescription = null, tint = TechEmerald, modifier = Modifier.size(48.dp))
                            Spacer(modifier = Modifier.height(8.dp))
                            Text("Queue is empty! All items verified.", color = Color(0xFF94A3B8))
                        }
                    }
                }
            } else {
                items(filteredList, key = { it.id }) { q ->
                    AdminQuestionCard(question = q, onVerify = onVerify)
                }
            }
        }
    }
}

@Composable
fun AdminQuestionCard(
    question: Question,
    onVerify: (String, Boolean, String?) -> Unit
) {
    val context = LocalContext.current

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF131C2E)),
        shape = RoundedCornerShape(16.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, if (question.isVerifiedByAdmin) TechEmerald else TechRose)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Surface(color = Color(0xFF1E293B), shape = RoundedCornerShape(4.dp)) {
                        Text(question.certId.uppercase(), color = TechCyan, fontSize = 10.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp))
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(question.domain, color = Color(0xFF94A3B8), fontSize = 11.sp)
                }

                Surface(
                    color = if (question.isVerifiedByAdmin) Color(0xFF063B2C) else Color(0xFF4A1525),
                    shape = RoundedCornerShape(6.dp)
                ) {
                    Text(
                        if (question.isVerifiedByAdmin) "VERIFIED" else "QUARANTINED",
                        color = if (question.isVerifiedByAdmin) TechEmerald else TechRose,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.ExtraBold,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))
            Text(question.scenario, color = Color.White, fontSize = 13.sp, lineHeight = 19.sp)

            Spacer(modifier = Modifier.height(10.dp))
            question.options.forEachIndexed { idx, opt ->
                val correct = idx == question.correctOptionIndex
                Row(modifier = Modifier.padding(vertical = 2.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        if (correct) Icons.Default.CheckCircle else Icons.Default.RadioButtonUnchecked,
                        contentDescription = null,
                        tint = if (correct) TechEmerald else Color(0xFF64748B),
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(opt, color = if (correct) TechEmerald else Color(0xFFCBD5E1), fontSize = 12.sp, fontWeight = if (correct) FontWeight.Bold else FontWeight.Normal)
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
            Divider(color = Color(0xFF1E293B))
            Spacer(modifier = Modifier.height(12.dp))

            Text("Source Reference: ${question.officialReferenceTitle}", color = TechCyan, fontSize = 11.sp, modifier = Modifier.clickable {
                try { context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(question.officialReferenceUrl))) } catch (e: Exception) { e.printStackTrace() }
            })

            Spacer(modifier = Modifier.height(14.dp))

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                if (!question.isVerifiedByAdmin) {
                    Button(
                        onClick = { onVerify(question.id, true, "Approved against official syllabus") },
                        modifier = Modifier.weight(1f).height(40.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = TechEmerald, contentColor = Color(0xFF0F172A)),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Icon(Icons.Default.Check, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Approve Spec", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    }
                } else {
                    OutlinedButton(
                        onClick = { onVerify(question.id, false, "Needs citation check") },
                        modifier = Modifier.weight(1f).height(40.dp),
                        border = androidx.compose.foundation.BorderStroke(1.dp, TechRose),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = TechRose),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Icon(Icons.Default.Warning, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Quarantine Item", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}
