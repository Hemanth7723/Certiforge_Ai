package com.example.data

enum class UserRole {
    STUDENT, ADMIN, GUEST
}

enum class Vendor(val displayName: String, val colorHex: Long) {
    AWS("AWS", 0xFFFF9900),
    GCP("Google Cloud", 0xFF4285F4),
    CNCF("CNCF / Linux", 0xFF326CE5),
    HASHICORP("HashiCorp", 0xFF000000),
    GITHUB("GitHub", 0xFF24292E),
    AZURE("Microsoft Azure", 0xFF0089D6),
    OCI("Oracle Cloud", 0xFFC74634)
}

enum class CertLevel {
    FOUNDATIONAL, ASSOCIATE, PROFESSIONAL, SPECIALTY
}

data class UserProfile(
    val id: String = "user_101",
    val name: String = "Alex Cloud",
    val email: String = "guest@certforge.ai",
    val role: UserRole = UserRole.GUEST,
    val targetCertIds: List<String> = listOf("aws_clf", "gcp_ace", "cka"),
    val overallReadinessScore: Int = 68
)

data class DomainWeight(
    val name: String,
    val weightPercent: Int
)

data class StudyResource(
    val title: String,
    val type: String, // "Official Guide", "Hands-on Lab", "Documentation", "Whitepaper"
    val url: String,
    val estimatedMinutes: Int
)

data class Certification(
    val id: String,
    val title: String,
    val examCode: String,
    val vendor: Vendor,
    val level: CertLevel,
    val description: String,
    val passingScorePercent: Int,
    val timeLimitMinutes: Int,
    val totalExamQuestions: Int,
    val domains: List<DomainWeight>,
    val officialExamGuideUrl: String,
    val officialDocsBaseUrl: String,
    val recommendedResources: List<StudyResource>
)

data class Question(
    val id: String,
    val certId: String,
    val domain: String,
    val scenario: String,
    val options: List<String>,
    val correctOptionIndex: Int,
    val detailedExplanation: String,
    val officialReferenceTitle: String,
    val officialReferenceUrl: String,
    val isAiGenerated: Boolean = false,
    var isVerifiedByAdmin: Boolean = true,
    var adminFeedback: String? = null
)

data class ExamSession(
    val id: String,
    val certId: String,
    val certTitle: String,
    val startTimeMillis: Long,
    val totalQuestions: Int,
    val timeLimitMinutes: Int,
    val userAnswers: MutableMap<Int, Int> = mutableMapOf(), // QuestionIndex -> OptionIndex
    val flaggedIndices: MutableSet<Int> = mutableSetOf(),
    var isCompleted: Boolean = false,
    var scorePercent: Int = 0,
    var passed: Boolean = false,
    var weakDomains: List<String> = emptyList(),
    val questionIds: List<String> = emptyList()
)

data class RoadmapPhase(
    val weekNumber: Int,
    val title: String,
    val focusDomain: String,
    val keyConcepts: List<String>,
    val handsOnLabTask: String,
    val officialDocReading: String
)

data class StudyRoadmap(
    val certId: String,
    val certTitle: String,
    val generatedForExperience: String,
    val hoursPerWeek: Int,
    val phases: List<RoadmapPhase>
)
