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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.*
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CertDetailScreen(
    cert: Certification,
    onBack: () -> Unit,
    onStartExam: (Boolean) -> Unit,
    onGenerateRoadmap: (String, Int) -> Unit
) {
    val context = LocalContext.current
    var showRoadmapDialog by remember { mutableStateOf(false) }
    var experienceLevel by remember { mutableStateOf("Beginner (0-1 yr)") }
    var hoursPerWeek by remember { mutableFloatStateOf(10f) }

    Scaffold(
        containerColor = Color(0xFF090D16),
        topBar = {
            TopAppBar(
                title = { Text(cert.examCode, color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = TechCyan)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF0F172A))
            )
        },
        bottomBar = {
            Surface(
                color = Color(0xFF0F172A),
                shadowElevation = 16.dp,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                        .navigationBarsPadding(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    OutlinedButton(
                        onClick = { showRoadmapDialog = true },
                        modifier = Modifier.weight(1f).height(50.dp),
                        border = androidx.compose.foundation.BorderStroke(1.5.dp, TechSapphire),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(Icons.Default.Timeline, contentDescription = null, tint = TechSapphire)
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("AI Study Roadmap", fontWeight = FontWeight.Bold)
                    }

                    Button(
                        onClick = { onStartExam(false) },
                        modifier = Modifier.weight(1f).height(50.dp).testTag("start_mock_exam_btn"),
                        colors = ButtonDefaults.buttonColors(containerColor = TechCyan, contentColor = Color(0xFF0F172A)),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(Icons.Default.PlayArrow, contentDescription = null)
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Start Mock Exam", fontWeight = FontWeight.ExtraBold)
                    }
                }
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            // Header card
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF131C2E)),
                    shape = RoundedCornerShape(16.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF334155))
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Surface(
                                color = Color(cert.vendor.colorHex).copy(alpha = 0.2f),
                                shape = RoundedCornerShape(6.dp),
                                border = androidx.compose.foundation.BorderStroke(1.dp, Color(cert.vendor.colorHex))
                            ) {
                                Text(
                                    text = cert.vendor.displayName,
                                    color = Color(cert.vendor.colorHex),
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                )
                            }
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(cert.level.name, color = Color(0xFF94A3B8), fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        Text(cert.title, color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(cert.description, color = Color(0xFFCBD5E1), fontSize = 14.sp, lineHeight = 20.sp)

                        Spacer(modifier = Modifier.height(16.dp))

                        // Official Exam Guide Shortcut
                        OutlinedCard(
                            onClick = {
                                try {
                                    context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(cert.officialExamGuideUrl)))
                                } catch (e: Exception) { e.printStackTrace() }
                            },
                            colors = CardDefaults.outlinedCardColors(containerColor = Color(0xFF0F172A)),
                            border = androidx.compose.foundation.BorderStroke(1.dp, TechCyan)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth().padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Default.PictureAsPdf, contentDescription = null, tint = TechRose)
                                    Spacer(modifier = Modifier.width(10.dp))
                                    Column {
                                        Text("Verified Official Exam Guide", color = Color.White, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                                        Text("Source reference syllabus", color = Color(0xFF64748B), fontSize = 11.sp)
                                    }
                                }
                                Icon(Icons.Default.OpenInNew, contentDescription = null, tint = TechCyan, modifier = Modifier.size(18.dp))
                            }
                        }
                    }
                }
            }

            // Exam Syllabus Domains
            item {
                Text("Exam Domains & Syllabus Weights", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
            }

            items(cert.domains) { dom ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF1E293B)),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(dom.name, color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
                            Text("${dom.weightPercent}%", color = TechCyan, fontWeight = FontWeight.Bold)
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        LinearProgressIndicator(
                            progress = { dom.weightPercent / 100f },
                            modifier = Modifier.fillMaxWidth().height(6.dp).clip(RoundedCornerShape(3.dp)),
                            color = TechCyan,
                            trackColor = Color(0xFF334155)
                        )
                    }
                }
            }

            // Verified Learning Paths & Labs
            item {
                Text("Verified Study Resources & Hands-on Labs", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
            }

            items(cert.recommendedResources) { res ->
                Card(
                    modifier = Modifier.fillMaxWidth().clickable {
                        try {
                            context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(res.url)))
                        } catch (e: Exception) { e.printStackTrace() }
                    },
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF131C2E)),
                    border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF334155)),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier.size(42.dp).background(Color(0xFF0F172A), CircleShape).border(1.dp, TechSapphire, CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                when(res.type) {
                                    "Hands-on Lab" -> Icons.Default.Computer
                                    "Whitepaper" -> Icons.Default.Description
                                    "Documentation" -> Icons.Default.MenuBook
                                    else -> Icons.Default.School
                                },
                                contentDescription = null,
                                tint = TechSapphire
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Surface(color = Color(0xFF1E293B), shape = RoundedCornerShape(4.dp)) {
                                Text(res.type.uppercase(), color = TechCyan, fontSize = 9.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp))
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(res.title, color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                            Text("~${res.estimatedMinutes / 60}h ${res.estimatedMinutes % 60}m estimated study time", color = Color(0xFF64748B), fontSize = 11.sp)
                        }
                        Icon(Icons.Default.ChevronRight, contentDescription = null, tint = Color(0xFF94A3B8))
                    }
                }
            }
        }
    }

    if (showRoadmapDialog) {
        AlertDialog(
            onDismissRequest = { showRoadmapDialog = false },
            containerColor = Color(0xFF131C2E),
            titleContentColor = Color.White,
            textContentColor = Color(0xFFCBD5E1),
            title = {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.AutoAwesome, contentDescription = null, tint = TechCyan)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Personalize AI Study Roadmap")
                }
            },
            text = {
                Column {
                    Text("Select your current cloud experience and weekly study dedication to generate a customized 4-week preparation timeline.")
                    Spacer(modifier = Modifier.height(16.dp))
                    Text("Current Background", color = Color(0xFF94A3B8), fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                    Spacer(modifier = Modifier.height(8.dp))
                    listOf("Complete Beginner", "Some Dev / IT Experience", "Experienced Cloud Engineer").forEach { lvl ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(if (experienceLevel == lvl) Color(0xFF0F2E4A) else Color(0xFF1E293B))
                                .border(1.dp, if (experienceLevel == lvl) TechCyan else Color.Transparent, RoundedCornerShape(8.dp))
                                .clickable { experienceLevel = lvl }
                                .padding(10.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            RadioButton(
                                selected = experienceLevel == lvl,
                                onClick = { experienceLevel = lvl },
                                colors = RadioButtonDefaults.colors(selectedColor = TechCyan, unselectedColor = Color(0xFF64748B))
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(lvl, color = Color.White, fontSize = 13.sp)
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))
                    Text("Weekly Study Commitment: ${hoursPerWeek.toInt()} hours/week", color = Color(0xFF94A3B8), fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                    Slider(
                        value = hoursPerWeek,
                        onValueChange = { hoursPerWeek = it },
                        valueRange = 5f..40f,
                        steps = 6,
                        colors = SliderDefaults.colors(thumbColor = TechCyan, activeTrackColor = TechCyan, inactiveTrackColor = Color(0xFF334155))
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        showRoadmapDialog = false
                        onGenerateRoadmap(experienceLevel, hoursPerWeek.toInt())
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = TechCyan, contentColor = Color(0xFF0F172A))
                ) {
                    Text("Generate Roadmap", fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showRoadmapDialog = false }) {
                    Text("Cancel", color = Color(0xFF94A3B8))
                }
            }
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RoadmapViewScreen(
    roadmap: StudyRoadmap,
    onBack: () -> Unit
) {
    val context = LocalContext.current

    Scaffold(
        containerColor = Color(0xFF090D16),
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Personalized Study Roadmap", color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                        Text("${roadmap.certTitle} • ${roadmap.hoursPerWeek}h/week", color = TechCyan, fontSize = 11.sp)
                    }
                },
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
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF0F2E4A)),
                    border = androidx.compose.foundation.BorderStroke(1.dp, TechCyan)
                ) {
                    Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.AutoAwesome, contentDescription = null, tint = TechCyan, modifier = Modifier.size(28.dp))
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(
                            text = "Generated for experience level: '${roadmap.generatedForExperience}'. Follow this 4-week milestone plan combining theory, official whitepapers, and hands-on labs.",
                            color = Color.White,
                            fontSize = 13.sp,
                            lineHeight = 18.sp
                        )
                    }
                }
            }

            items(roadmap.phases) { phase ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF131C2E)),
                    shape = RoundedCornerShape(16.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF334155))
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Surface(color = TechCyan, shape = CircleShape) {
                                Text("W${phase.weekNumber}", color = Color(0xFF0F172A), fontSize = 12.sp, fontWeight = FontWeight.ExtraBold, modifier = Modifier.padding(8.dp))
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Text(phase.title, color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                                Text("Domain Focus: ${phase.focusDomain}", color = TechSapphire, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                            }
                        }

                        Spacer(modifier = Modifier.height(14.dp))
                        Text("Key Concepts to Master:", color = Color(0xFF94A3B8), fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.height(6.dp))
                        phase.keyConcepts.forEach { concept ->
                            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(vertical = 2.dp)) {
                                Icon(Icons.Default.CheckCircleOutline, contentDescription = null, tint = TechEmerald, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(concept, color = Color(0xFFCBD5E1), fontSize = 13.sp)
                            }
                        }

                        Spacer(modifier = Modifier.height(14.dp))
                        Divider(color = Color(0xFF1E293B))
                        Spacer(modifier = Modifier.height(14.dp))

                        // Lab Task
                        Row(verticalAlignment = Alignment.Top) {
                            Icon(Icons.Default.Terminal, contentDescription = null, tint = TechAmber, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Column {
                                Text("Hands-On Lab Assignment:", color = TechAmber, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                                Text(phase.handsOnLabTask, color = Color.White, fontSize = 13.sp)
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        // Doc Reading
                        OutlinedButton(
                            onClick = {
                                try {
                                    context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(phase.officialDocReading)))
                                } catch (e: Exception) { e.printStackTrace() }
                            },
                            modifier = Modifier.fillMaxWidth(),
                            border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF334155)),
                            colors = ButtonDefaults.outlinedButtonColors(contentColor = TechCyan)
                        ) {
                            Icon(Icons.Default.MenuBook, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Read Verified Official Doc", fontSize = 12.sp)
                        }
                    }
                }
            }
        }
    }
}
