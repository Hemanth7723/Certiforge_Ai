package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.UserRole
import com.example.ui.screens.*
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.theme.TechCyan
import com.example.viewmodel.CertViewModel
import com.example.viewmodel.NavigationScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            MyApplicationTheme(darkTheme = true, dynamicColor = false) {
                val vm: CertViewModel = viewModel()
                val currentScreen by vm.currentScreen.collectAsStateWithLifecycle()
                val userProfile by vm.userProfile.collectAsStateWithLifecycle()
                val filteredCerts by vm.filteredCertifications.collectAsStateWithLifecycle()
                val selectedVendor by vm.selectedVendorFilter.collectAsStateWithLifecycle()
                val searchQuery by vm.searchQuery.collectAsStateWithLifecycle()
                val examSessions by vm.examSessions.collectAsStateWithLifecycle()
                val allQuestions by vm.allQuestions.collectAsStateWithLifecycle()
                val isGeneratingAi by vm.isGeneratingAi.collectAsStateWithLifecycle()

                val currentSession by vm.currentExamSession.collectAsStateWithLifecycle()
                val currentQIdx by vm.currentQuestionIndex.collectAsStateWithLifecycle()
                val showExplanation by vm.showExplanationModal.collectAsStateWithLifecycle()

                Box(modifier = Modifier.fillMaxSize()) {
                    when (val screen = currentScreen) {
                        NavigationScreen.Auth -> {
                            AuthScreen(
                                onLogin = { email, role -> vm.login(email, role) },
                                onGuestMode = { vm.login("guest@certforge.ai", UserRole.GUEST) }
                            )
                        }

                        NavigationScreen.Home -> {
                            HomeScreen(
                                userProfile = userProfile,
                                certifications = filteredCerts,
                                selectedVendor = selectedVendor,
                                searchQuery = searchQuery,
                                onVendorSelect = { vm.setVendorFilter(it) },
                                onSearchChange = { vm.setSearchQuery(it) },
                                onCertClick = { certId -> vm.navigateTo(NavigationScreen.CertDetail(certId)) },
                                onStartExam = { cert, aiGen -> vm.startMockExam(cert, aiGen) },
                                onOpenAnalytics = { vm.navigateTo(NavigationScreen.Analytics) },
                                onOpenAdminDashboard = { vm.navigateTo(NavigationScreen.AdminDashboard) },
                                onSwitchRole = { vm.switchRole(it) }
                            )
                        }

                        is NavigationScreen.CertDetail -> {
                            val cert = vm.allCertifications.find { it.id == screen.certId }
                            if (cert != null) {
                                CertDetailScreen(
                                    cert = cert,
                                    onBack = { vm.navigateTo(NavigationScreen.Home) },
                                    onStartExam = { aiGen -> vm.startMockExam(cert, aiGen) },
                                    onGenerateRoadmap = { exp, hrs -> vm.generateStudyRoadmap(cert, exp, hrs) }
                                )
                            }
                        }

                        is NavigationScreen.PracticeExam -> {
                            val session = vm.getSessionById(screen.sessionId)
                            val sessionQs = vm.getQuestionsForCurrentSession()
                            if (session != null && sessionQs.isNotEmpty()) {
                                PracticeExamScreen(
                                    session = session,
                                    questions = sessionQs,
                                    currentIndex = currentQIdx,
                                    showExplanation = showExplanation,
                                    onSelectOption = { qIdx, oIdx -> vm.selectAnswer(qIdx, oIdx) },
                                    onToggleFlag = { qIdx -> vm.toggleFlagQuestion(qIdx) },
                                    onGoToIndex = { idx -> vm.goToQuestion(idx) },
                                    onNext = { vm.nextQuestion(sessionQs.size) },
                                    onPrev = { vm.prevQuestion() },
                                    onToggleExplanation = { vm.toggleInstantExplanation() },
                                    onSubmit = { vm.submitExam() }
                                )
                            }
                        }

                        is NavigationScreen.ExamResult -> {
                            val session = vm.getSessionById(screen.sessionId)
                            if (session != null) {
                                ExamResultScreen(
                                    session = session,
                                    onReturnHome = { vm.navigateTo(NavigationScreen.Home) },
                                    onReviewQuestions = { vm.navigateTo(NavigationScreen.PracticeExam(session.id)) }
                                )
                            }
                        }

                        is NavigationScreen.RoadmapView -> {
                            RoadmapViewScreen(
                                roadmap = screen.roadmap,
                                onBack = { vm.navigateTo(NavigationScreen.Home) }
                            )
                        }

                        NavigationScreen.Analytics -> {
                            AnalyticsScreen(
                                userProfile = userProfile,
                                sessions = examSessions,
                                onBack = { vm.navigateTo(NavigationScreen.Home) }
                            )
                        }

                        NavigationScreen.AdminDashboard -> {
                            AdminDashboardScreen(
                                allQuestions = allQuestions,
                                onVerify = { qId, app, fdb -> vm.verifyAdminQuestion(qId, app, fdb) },
                                onBack = { vm.navigateTo(NavigationScreen.Home) }
                            )
                        }

                        else -> {
                            vm.navigateTo(NavigationScreen.Home)
                        }
                    }

                    if (isGeneratingAi) {
                        androidx.compose.material3.Surface(
                            color = androidx.compose.ui.graphics.Color(0xBB090D16),
                            modifier = Modifier.fillMaxSize()
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                androidx.compose.foundation.layout.Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    CircularProgressIndicator(color = TechCyan)
                                    androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(16.dp))
                                    androidx.compose.material3.Text(
                                        text = "⚡ Gemini 2.5 Flash is forging custom exam specs & labs...",
                                        color = androidx.compose.ui.graphics.Color.White,
                                        fontWeight = androidx.compose.ui.text.font.FontWeight.Bold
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
