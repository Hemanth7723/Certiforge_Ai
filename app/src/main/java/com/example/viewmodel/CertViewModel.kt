package com.example.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.*
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

sealed interface NavigationScreen {
    object Auth : NavigationScreen
    object Home : NavigationScreen
    data class CertDetail(val certId: String) : NavigationScreen
    data class PracticeExam(val sessionId: String) : NavigationScreen
    data class ExamResult(val sessionId: String) : NavigationScreen
    data class RoadmapGenerator(val certId: String) : NavigationScreen
    data class RoadmapView(val roadmap: StudyRoadmap) : NavigationScreen
    object Analytics : NavigationScreen
    object AdminDashboard : NavigationScreen
}

class CertViewModel : ViewModel() {

    private val _currentScreen = MutableStateFlow<NavigationScreen>(NavigationScreen.Auth)
    val currentScreen: StateFlow<NavigationScreen> = _currentScreen.asStateFlow()

    val userProfile = CertRepository.userProfile.asStateFlow()
    val allCertifications = CertRepository.allCertifications
    val examSessions = CertRepository.examSessionsFlow.asStateFlow()
    val roadmaps = CertRepository.roadmapsFlow.asStateFlow()
    val allQuestions = CertRepository.allQuestionsFlow.asStateFlow()

    private val _selectedVendorFilter = MutableStateFlow<Vendor?>(null)
    val selectedVendorFilter: StateFlow<Vendor?> = _selectedVendorFilter.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _isGeneratingAi = MutableStateFlow(false)
    val isGeneratingAi: StateFlow<Boolean> = _isGeneratingAi.asStateFlow()

    private val _currentExamSession = MutableStateFlow<ExamSession?>(null)
    val currentExamSession: StateFlow<ExamSession?> = _currentExamSession.asStateFlow()

    private val _currentQuestionIndex = MutableStateFlow(0)
    val currentQuestionIndex: StateFlow<Int> = _currentQuestionIndex.asStateFlow()

    private val _showExplanationModal = MutableStateFlow(false)
    val showExplanationModal: StateFlow<Boolean> = _showExplanationModal.asStateFlow()

    val filteredCertifications: StateFlow<List<Certification>> = combine(
        _selectedVendorFilter,
        _searchQuery
    ) { vendor, query ->
        allCertifications.filter { cert ->
            val matchVendor = vendor == null || cert.vendor == vendor
            val matchQuery = query.isBlank() || cert.title.contains(query, ignoreCase = true) ||
                    cert.examCode.contains(query, ignoreCase = true) ||
                    cert.description.contains(query, ignoreCase = true)
            matchVendor && matchQuery
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), allCertifications)

    fun navigateTo(screen: NavigationScreen) {
        _currentScreen.value = screen
    }

    fun setVendorFilter(vendor: Vendor?) {
        _selectedVendorFilter.value = vendor
    }

    fun setSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun login(email: String, role: UserRole) {
        val old = userProfile.value
        CertRepository.userProfile.value = old.copy(
            email = if (email.isNotBlank()) email else "guest@certforge.ai",
            name = if (role == UserRole.ADMIN) "Sarah Jenkins (Lead Admin)" else if (role == UserRole.GUEST) "Guest Explorer" else "Alex Cloud",
            role = role
        )
        navigateTo(NavigationScreen.Home)
    }

    fun switchRole(newRole: UserRole) {
        val old = userProfile.value
        CertRepository.userProfile.value = old.copy(
            role = newRole,
            name = when(newRole) {
                UserRole.ADMIN -> "Sarah Jenkins (Lead Admin)"
                UserRole.GUEST -> "Guest Explorer"
                UserRole.STUDENT -> "Alex Cloud"
            }
        )
    }

    fun startMockExam(cert: Certification, aiGenerateNew: Boolean = false) {
        viewModelScope.launch {
            _isGeneratingAi.value = true
            val forceQuestions = if (aiGenerateNew) {
                val newQ = CertRepository.generateOrSimulateMockQuestions(cert, count = 5)
                val currentQ = CertRepository.allQuestionsFlow.value.toMutableList()
                currentQ.addAll(0, newQ)
                CertRepository.allQuestionsFlow.value = currentQ
                newQ
            } else {
                null
            }
            val session = CertRepository.startNewExamSession(cert, forceQuestions)
            _currentExamSession.value = session
            _currentQuestionIndex.value = 0
            _showExplanationModal.value = false
            _isGeneratingAi.value = false
            navigateTo(NavigationScreen.PracticeExam(session.id))
        }
    }

    fun selectAnswer(questionIndex: Int, optionIndex: Int) {
        _currentExamSession.value?.let { session ->
            session.userAnswers[questionIndex] = optionIndex
            _currentExamSession.value = session.copy()
        }
    }

    fun toggleFlagQuestion(questionIndex: Int) {
        _currentExamSession.value?.let { session ->
            if (session.flaggedIndices.contains(questionIndex)) {
                session.flaggedIndices.remove(questionIndex)
            } else {
                session.flaggedIndices.add(questionIndex)
            }
            _currentExamSession.value = session.copy()
        }
    }

    fun goToQuestion(index: Int) {
        _currentQuestionIndex.value = index
        _showExplanationModal.value = false
    }

    fun nextQuestion(total: Int) {
        if (_currentQuestionIndex.value < total - 1) {
            _currentQuestionIndex.value += 1
            _showExplanationModal.value = false
        }
    }

    fun prevQuestion() {
        if (_currentQuestionIndex.value > 0) {
            _currentQuestionIndex.value -= 1
            _showExplanationModal.value = false
        }
    }

    fun toggleInstantExplanation() {
        _showExplanationModal.value = !_showExplanationModal.value
    }

    fun submitExam() {
        _currentExamSession.value?.let { session ->
            CertRepository.submitExamSession(session)
            navigateTo(NavigationScreen.ExamResult(session.id))
        }
    }

    fun generateStudyRoadmap(cert: Certification, experience: String, hoursPerWeek: Int) {
        viewModelScope.launch {
            _isGeneratingAi.value = true
            val roadmap = CertRepository.generatePersonalizedRoadmap(cert, experience, hoursPerWeek)
            _isGeneratingAi.value = false
            navigateTo(NavigationScreen.RoadmapView(roadmap))
        }
    }

    fun verifyAdminQuestion(questionId: String, approve: Boolean, feedback: String?) {
        CertRepository.verifyQuestion(questionId, approve, feedback)
    }

    fun getQuestionsForCurrentSession(): List<Question> {
        val session = _currentExamSession.value ?: return emptyList()
        if (session.questionIds.isNotEmpty()) {
            val allQs = CertRepository.allQuestionsFlow.value
            return session.questionIds.mapNotNull { qId -> allQs.find { it.id == qId } }
        }
        return CertRepository.getQuestionsForCert(session.certId)
    }

    fun getSessionById(sessionId: String): ExamSession? {
        return examSessions.value.find { it.id == sessionId }
    }
}
