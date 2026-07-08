package com.example

import com.example.data.*
import com.example.viewmodel.CertViewModel
import com.example.viewmodel.NavigationScreen
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.*
import org.junit.After
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@OptIn(ExperimentalCoroutinesApi::class)
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class CertViewModelTest {

    private val testDispatcher = StandardTestDispatcher()
    private lateinit var viewModel: CertViewModel

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        viewModel = CertViewModel()
        
        // Reset repositories/fakes to clean default state
        CertRepository.userProfile.value = UserProfile(
            id = "usr_992",
            name = "Alex Cloud",
            email = "alex.dev@cloudforge.io",
            role = UserRole.STUDENT,
            targetCertIds = listOf("aws_clf", "aws_aif", "gcp_ace", "tf_assoc", "cncf_cka", "gh_200")
        )
        CertRepository.examSessionsFlow.value = emptyList()
        CertRepository.roadmapsFlow.value = emptyList()
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun testInitialStateIsAuthScreen() = runTest {
        assertEquals(NavigationScreen.Auth, viewModel.currentScreen.value)
    }

    @Test
    fun testLoginWithStandardEmailAndRole() = runTest {
        viewModel.login("alex@dev.com", UserRole.STUDENT)
        testScheduler.advanceUntilIdle()

        val profile = viewModel.userProfile.value
        assertEquals("alex@dev.com", profile.email)
        assertEquals(UserRole.STUDENT, profile.role)
        assertEquals("Alex Cloud", profile.name)
        assertEquals(NavigationScreen.Home, viewModel.currentScreen.value)
    }

    @Test
    fun testLoginWithBlankEmailFallback() = runTest {
        viewModel.login("", UserRole.GUEST)
        testScheduler.advanceUntilIdle()

        val profile = viewModel.userProfile.value
        assertEquals("guest@certforge.ai", profile.email)
        assertEquals(UserRole.GUEST, profile.role)
        assertEquals("Guest Explorer", profile.name)
    }

    @Test
    fun testLoginAsAdminProvidesLeadAdminName() = runTest {
        viewModel.login("sarah@dev.com", UserRole.ADMIN)
        testScheduler.advanceUntilIdle()

        val profile = viewModel.userProfile.value
        assertEquals("Sarah Jenkins (Lead Admin)", profile.name)
        assertEquals(UserRole.ADMIN, profile.role)
    }

    @Test
    fun testRoleSwitchingUpdatesProfileAndNames() = runTest {
        viewModel.switchRole(UserRole.ADMIN)
        assertEquals("Sarah Jenkins (Lead Admin)", viewModel.userProfile.value.name)
        assertEquals(UserRole.ADMIN, viewModel.userProfile.value.role)

        viewModel.switchRole(UserRole.STUDENT)
        assertEquals("Alex Cloud", viewModel.userProfile.value.name)
        assertEquals(UserRole.STUDENT, viewModel.userProfile.value.role)

        viewModel.switchRole(UserRole.GUEST)
        assertEquals("Guest Explorer", viewModel.userProfile.value.name)
        assertEquals(UserRole.GUEST, viewModel.userProfile.value.role)
    }

    @Test
    fun testFilteringCertificationsByQueryAndVendor() = runTest {
        // Collect filteredCertifications in the background so stateIn updates its value
        backgroundScope.launch {
            viewModel.filteredCertifications.collect {}
        }

        // Find AWS Cloud Practitioner
        viewModel.setSearchQuery("Practitioner")
        testScheduler.advanceUntilIdle()
        var filtered = viewModel.filteredCertifications.value
        assertTrue(filtered.any { it.id == "aws_clf" })

        // Apply AWS vendor filter
        viewModel.setVendorFilter(Vendor.AWS)
        testScheduler.advanceUntilIdle()
        filtered = viewModel.filteredCertifications.value
        assertTrue(filtered.all { it.vendor == Vendor.AWS })

        // Apply search query that doesn't match AWS
        viewModel.setSearchQuery("Google Cloud")
        testScheduler.advanceUntilIdle()
        filtered = viewModel.filteredCertifications.value
        assertTrue(filtered.isEmpty()) // AWS vendor filter is still active
    }

    @Test
    fun testStartNewMockExamWithoutAI() = runTest {
        val cert = CertRepository.getCertById("aws_clf")!!
        viewModel.startMockExam(cert, aiGenerateNew = false)
        testScheduler.advanceUntilIdle()

        val activeSession = viewModel.currentExamSession.value
        assertNotNull(activeSession)
        assertEquals("aws_clf", activeSession!!.certId)
        assertFalse(activeSession.isCompleted)
        assertEquals(0, viewModel.currentQuestionIndex.value)

        // Verify we navigated to PracticeExam screen
        assertTrue(viewModel.currentScreen.value is NavigationScreen.PracticeExam)
    }

    @Test
    fun testStartMockExamWithAIGeneration() = runTest {
        val cert = CertRepository.getCertById("aws_clf")!!
        viewModel.startMockExam(cert, aiGenerateNew = true)
        testScheduler.advanceUntilIdle()

        val activeSession = viewModel.currentExamSession.value
        assertNotNull(activeSession)

        // Questions belonging to this session
        val sessionQuestions = viewModel.getQuestionsForCurrentSession()
        assertTrue(sessionQuestions.any { it.isAiGenerated })
        
        // Assert we can answer a question
        viewModel.selectAnswer(0, 1)
        assertEquals(1, viewModel.currentExamSession.value?.userAnswers?.get(0))
    }

    @Test
    fun testPracticeExamAnsweringFlaggingAndNavigation() = runTest {
        val cert = CertRepository.getCertById("aws_clf")!!
        viewModel.startMockExam(cert, aiGenerateNew = false)
        testScheduler.advanceUntilIdle()

        // Navigating next
        assertEquals(0, viewModel.currentQuestionIndex.value)
        viewModel.nextQuestion(5)
        assertEquals(1, viewModel.currentQuestionIndex.value)

        // Navigating previous
        viewModel.prevQuestion()
        assertEquals(0, viewModel.currentQuestionIndex.value)

        // Flag question
        assertFalse(viewModel.currentExamSession.value!!.flaggedIndices.contains(0))
        viewModel.toggleFlagQuestion(0)
        assertTrue(viewModel.currentExamSession.value!!.flaggedIndices.contains(0))

        // Toggle explanation modal
        assertFalse(viewModel.showExplanationModal.value)
        viewModel.toggleInstantExplanation()
        assertTrue(viewModel.showExplanationModal.value)
    }

    @Test
    fun testSubmitPracticeExamUpdatesScoresAndAnalytics() = runTest {
        val cert = CertRepository.getCertById("aws_clf")!!
        viewModel.startMockExam(cert, aiGenerateNew = false)
        testScheduler.advanceUntilIdle()

        val session = viewModel.currentExamSession.value!!
        val questions = viewModel.getQuestionsForCurrentSession()

        // Give answers
        questions.forEachIndexed { index, question ->
            viewModel.selectAnswer(index, question.correctOptionIndex) // 100% Correct
        }
        viewModel.submitExam()
        testScheduler.advanceUntilIdle()

        val finishedSession = viewModel.getSessionById(session.id)
        assertNotNull(finishedSession)
        assertTrue(finishedSession!!.isCompleted)
        assertEquals(100, finishedSession.scorePercent)
        assertTrue(finishedSession.passed)

        // Verify we navigated to ExamResult screen
        assertTrue(viewModel.currentScreen.value is NavigationScreen.ExamResult)
    }
}
