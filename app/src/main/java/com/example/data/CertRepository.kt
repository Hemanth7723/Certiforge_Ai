package com.example.data

import com.example.BuildConfig
import com.google.ai.client.generativeai.GenerativeModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import java.util.UUID

object CertRepository {

    val userProfile = MutableStateFlow(
        UserProfile(
            id = "usr_992",
            name = "Alex Cloud",
            email = "alex.dev@cloudforge.io",
            role = UserRole.STUDENT,
            targetCertIds = listOf("aws_clf", "aws_aif", "gcp_ace", "tf_assoc", "cncf_cka", "gh_200")
        )
    )

    val allCertifications = listOf(
        Certification(
            id = "aws_clf",
            title = "AWS Cloud Practitioner",
            examCode = "CLF-C02",
            vendor = Vendor.AWS,
            level = CertLevel.FOUNDATIONAL,
            description = "Validates foundational, high-level understanding of AWS Cloud concepts, core services, security, architecture, pricing, and support.",
            passingScorePercent = 70,
            timeLimitMinutes = 90,
            totalExamQuestions = 65,
            domains = listOf(
                DomainWeight("Cloud Concepts", 24),
                DomainWeight("Security and Compliance", 30),
                DomainWeight("Cloud Technology and Services", 34),
                DomainWeight("Billing, Pricing, and Support", 12)
            ),
            officialExamGuideUrl = "https://d1.awsstatic.com/training-and-certification/docs-cloud-practitioner/AWS-Certified-Cloud-Practitioner_Exam-Guide.pdf",
            officialDocsBaseUrl = "https://docs.aws.amazon.com",
            recommendedResources = listOf(
                StudyResource("AWS Cloud Essentials", "Official Path", "https://explore.skillbuilder.aws/learn/course/external/view/elearning/134/aws-cloud-practitioner-essentials", 360),
                StudyResource("AWS Well-Architected Framework", "Whitepaper", "https://docs.aws.amazon.com/wellarchitected/latest/framework/welcome.html", 60),
                StudyResource("IAM Hands-on Lab", "Hands-on Lab", "https://aws.amazon.com/getting-started/hands-on/", 45)
            )
        ),
        Certification(
            id = "aws_aif",
            title = "AWS Certified AI Practitioner",
            examCode = "AIF-C01",
            vendor = Vendor.AWS,
            level = CertLevel.FOUNDATIONAL,
            description = "Demonstrates foundational knowledge of Artificial Intelligence (AI), Machine Learning (ML), and Generative AI concepts on AWS.",
            passingScorePercent = 70,
            timeLimitMinutes = 120,
            totalExamQuestions = 65,
            domains = listOf(
                DomainWeight("Fundamentals of AI and ML", 20),
                DomainWeight("Fundamentals of Generative AI", 24),
                DomainWeight("Applications of Foundation Models", 28),
                DomainWeight("Guidelines for Responsible AI", 14),
                DomainWeight("Security, Compliance, and Governance", 14)
            ),
            officialExamGuideUrl = "https://d1.awsstatic.com/training-and-certification/docs-ai-practitioner/AWS-Certified-AI-Practitioner_Exam-Guide.pdf",
            officialDocsBaseUrl = "https://docs.aws.amazon.com/bedrock/",
            recommendedResources = listOf(
                StudyResource("Amazon Bedrock User Guide", "Documentation", "https://docs.aws.amazon.com/bedrock/latest/userguide/what-is-bedrock.html", 120),
                StudyResource("Generative AI on AWS Essentials", "Official Path", "https://skillbuilder.aws", 180),
                StudyResource("Responsible AI Policy", "Whitepaper", "https://aws.amazon.com/machine-learning/responsible-ai/", 40)
            )
        ),
        Certification(
            id = "aws_saa",
            title = "AWS Solutions Architect Associate",
            examCode = "SAA-C03",
            vendor = Vendor.AWS,
            level = CertLevel.ASSOCIATE,
            description = "Showcases ability to design highly available, cost-efficient, fault-tolerant, and scalable distributed systems on AWS.",
            passingScorePercent = 72,
            timeLimitMinutes = 130,
            totalExamQuestions = 65,
            domains = listOf(
                DomainWeight("Design Secure Architectures", 30),
                DomainWeight("Design Resilient Architectures", 26),
                DomainWeight("Design High-Performing Architectures", 24),
                DomainWeight("Design Cost-Optimized Architectures", 20)
            ),
            officialExamGuideUrl = "https://d1.awsstatic.com/training-and-certification/docs-sa-assoc/AWS-Certified-Solutions-Architect-Associate_Exam-Guide.pdf",
            officialDocsBaseUrl = "https://docs.aws.amazon.com",
            recommendedResources = listOf(
                StudyResource("AWS Storage Services Overview", "Documentation", "https://docs.aws.amazon.com/s3/latest/userguide/Welcome.html", 90),
                StudyResource("VPC Peering vs Transit Gateway", "Documentation", "https://docs.aws.amazon.com/vpc/latest/peering/what-is-vpc-peering.html", 60),
                StudyResource("Designing Auto Scaling Groups Lab", "Hands-on Lab", "https://aws.amazon.com/getting-started/hands-on/", 50)
            )
        ),
        Certification(
            id = "gcp_ace",
            title = "GCP Associate Cloud Engineer",
            examCode = "GCP-ACE",
            vendor = Vendor.GCP,
            level = CertLevel.ASSOCIATE,
            description = "Deploys applications, monitors operations, and manages enterprise solutions using Google Cloud Console and the Cloud SDK (gcloud).",
            passingScorePercent = 70,
            timeLimitMinutes = 120,
            totalExamQuestions = 50,
            domains = listOf(
                DomainWeight("Setting up Cloud Solution Environment", 20),
                DomainWeight("Planning and Configuring Cloud Solution", 18),
                DomainWeight("Deploying and Implementing Cloud Solution", 25),
                DomainWeight("Ensuring Successful Operation of Solution", 20),
                DomainWeight("Configuring Access and Security", 17)
            ),
            officialExamGuideUrl = "https://cloud.google.com/learn/certification/guides/cloud-engineer",
            officialDocsBaseUrl = "https://cloud.google.com/docs",
            recommendedResources = listOf(
                StudyResource("Google Cloud Engineer Learning Path", "Official Path", "https://www.cloudskillsboost.google/paths/11", 400),
                StudyResource("gcloud CLI Cheat Sheet", "Documentation", "https://cloud.google.com/sdk/gcloud/reference", 45),
                StudyResource("GKE Deployments Lab", "Hands-on Lab", "https://www.cloudskillsboost.google/", 60)
            )
        ),
        Certification(
            id = "gcp_devops",
            title = "GCP Cloud DevOps Engineer",
            examCode = "GCP-DEVOPS",
            vendor = Vendor.GCP,
            level = CertLevel.PROFESSIONAL,
            description = "Expert in efficient development operations balancing service reliability and delivery speed using Google SRE principles and CI/CD.",
            passingScorePercent = 70,
            timeLimitMinutes = 120,
            totalExamQuestions = 50,
            domains = listOf(
                DomainWeight("Applying Site Reliability Engineering Principles", 25),
                DomainWeight("Optimizing Service Performance", 20),
                DomainWeight("Implementing Service Monitoring and Observability", 25),
                DomainWeight("Building and Implementing CI/CD Pipelines", 30)
            ),
            officialExamGuideUrl = "https://cloud.google.com/learn/certification/guides/devops-engineer",
            officialDocsBaseUrl = "https://cloud.google.com/architecture/devops",
            recommendedResources = listOf(
                StudyResource("Google SRE Books (Free Online)", "Whitepaper", "https://sre.google/books/", 300),
                StudyResource("Cloud Build & Cloud Deploy Docs", "Documentation", "https://cloud.google.com/build/docs", 120)
            )
        ),
        Certification(
            id = "gcp_pca",
            title = "GCP Solutions Architect",
            examCode = "GCP-PCA",
            vendor = Vendor.GCP,
            level = CertLevel.PROFESSIONAL,
            description = "Enables organizations to leverage Google Cloud technologies to design robust, secure, scalable, and highly dynamic cloud solutions.",
            passingScorePercent = 70,
            timeLimitMinutes = 120,
            totalExamQuestions = 50,
            domains = listOf(
                DomainWeight("Designing and planning cloud solution architecture", 35),
                DomainWeight("Managing and provisioning cloud infrastructure", 25),
                DomainWeight("Designing for security and compliance", 20),
                DomainWeight("Analyzing and optimizing technical and business processes", 20)
            ),
            officialExamGuideUrl = "https://cloud.google.com/learn/certification/guides/professional-cloud-architect",
            officialDocsBaseUrl = "https://cloud.google.com/architecture",
            recommendedResources = listOf(
                StudyResource("Google Cloud Architecture Framework", "Documentation", "https://cloud.google.com/architecture/framework", 180),
                StudyResource("Mountkirk Games & EHR Case Studies", "Official Guide", "https://cloud.google.com/learn/certification/guides/professional-cloud-architect", 90)
            )
        ),
        Certification(
            id = "tf_assoc",
            title = "Terraform Associate (003)",
            examCode = "TA-003",
            vendor = Vendor.HASHICORP,
            level = CertLevel.ASSOCIATE,
            description = "Validates core Infrastructure as Code (IaC) skills with HashiCorp Terraform Open Source and Terraform Cloud enterprise workflows.",
            passingScorePercent = 70,
            timeLimitMinutes = 60,
            totalExamQuestions = 57,
            domains = listOf(
                DomainWeight("Understand IaC concepts", 10),
                DomainWeight("Understand Terraform basics", 15),
                DomainWeight("Use Terraform CLI (outside core workflow)", 12),
                DomainWeight("Interact with Terraform modules", 15),
                DomainWeight("Navigate Terraform workflow", 18),
                DomainWeight("Implement and maintain state", 15),
                DomainWeight("Read, generate, and modify configuration", 15)
            ),
            officialExamGuideUrl = "https://developer.hashicorp.com/certifications/terraform-associate",
            officialDocsBaseUrl = "https://developer.hashicorp.com/terraform/docs",
            recommendedResources = listOf(
                StudyResource("HashiCorp Learn: Terraform Tutorials", "Official Path", "https://developer.hashicorp.com/terraform/tutorials", 200),
                StudyResource("State Management Best Practices", "Documentation", "https://developer.hashicorp.com/terraform/language/state", 60)
            )
        ),
        Certification(
            id = "vault_assoc",
            title = "HashiCorp Vault Associate",
            examCode = "VA-002",
            vendor = Vendor.HASHICORP,
            level = CertLevel.ASSOCIATE,
            description = "Tests knowledge of secrets management, identity-based access, encryption as a service, and Vault architecture.",
            passingScorePercent = 70,
            timeLimitMinutes = 60,
            totalExamQuestions = 57,
            domains = listOf(
                DomainWeight("Compare Vault architecture", 15),
                DomainWeight("Explain Vault authentication methods", 20),
                DomainWeight("Define Vault secrets engines", 25),
                DomainWeight("Use Vault policies", 20),
                DomainWeight("Assess Vault tokens", 20)
            ),
            officialExamGuideUrl = "https://developer.hashicorp.com/certifications/vault-associate",
            officialDocsBaseUrl = "https://developer.hashicorp.com/vault/docs",
            recommendedResources = listOf(
                StudyResource("Vault Getting Started Tutorials", "Official Path", "https://developer.hashicorp.com/vault/tutorials/getting-started", 150)
            )
        ),
        Certification(
            id = "cncf_cka",
            title = "Certified Kubernetes Administrator (CKA)",
            examCode = "CKA",
            vendor = Vendor.CNCF,
            level = CertLevel.PROFESSIONAL,
            description = "Hands-on performance exam testing skills in installation, configuration, networking, storage, troubleshooting, and cluster administration.",
            passingScorePercent = 66,
            timeLimitMinutes = 120,
            totalExamQuestions = 17,
            domains = listOf(
                DomainWeight("Storage", 10),
                DomainWeight("Troubleshooting", 30),
                DomainWeight("Workloads & Scheduling", 15),
                DomainWeight("Cluster Architecture, Install & Maintenance", 25),
                DomainWeight("Services & Networking", 20)
            ),
            officialExamGuideUrl = "https://training.linuxfoundation.org/certification/certified-kubernetes-administrator-cka/",
            officialDocsBaseUrl = "https://kubernetes.io/docs",
            recommendedResources = listOf(
                StudyResource("Kubernetes Official Documentation", "Documentation", "https://kubernetes.io/docs/home/", 300),
                StudyResource("kubectl Cheat Sheet", "Documentation", "https://kubernetes.io/docs/reference/kubectl/quick-reference/", 40),
                StudyResource("Killer.sh Simulator", "Hands-on Lab", "https://killer.sh", 120)
            )
        ),
        Certification(
            id = "cncf_ckad",
            title = "Certified Kubernetes App Developer (CKAD)",
            examCode = "CKAD",
            vendor = Vendor.CNCF,
            level = CertLevel.ASSOCIATE,
            description = "Certifies ability to design, build, configure, and expose cloud native applications for Kubernetes.",
            passingScorePercent = 66,
            timeLimitMinutes = 120,
            totalExamQuestions = 16,
            domains = listOf(
                DomainWeight("Application Design and Build", 20),
                DomainWeight("Application Deployment", 20),
                DomainWeight("Application Observability and Maintenance", 15),
                DomainWeight("Application Environment, Config and Security", 25),
                DomainWeight("Services and Networking", 20)
            ),
            officialExamGuideUrl = "https://training.linuxfoundation.org/certification/certified-kubernetes-application-developer-ckad/",
            officialDocsBaseUrl = "https://kubernetes.io/docs/concepts/",
            recommendedResources = listOf(
                StudyResource("CKAD Exercises GitHub Repo", "Hands-on Lab", "https://github.com/dgkanatsios/CKAD-exercises", 180)
            )
        ),
        Certification(
            id = "gh_200",
            title = "GitHub Actions Certification",
            examCode = "GH-200",
            vendor = Vendor.GITHUB,
            level = CertLevel.ASSOCIATE,
            description = "Demonstrates expertise in automating software workflows, building CI/CD pipelines, managing reusable workflows, and securing runner environments.",
            passingScorePercent = 70,
            timeLimitMinutes = 120,
            totalExamQuestions = 60,
            domains = listOf(
                DomainWeight("Author and Maintain Workflows", 40),
                DomainWeight("Consume Workflows", 20),
                DomainWeight("Author and Maintain Actions", 25),
                DomainWeight("Manage GitHub Actions for Enterprise", 15)
            ),
            officialExamGuideUrl = "https://resources.github.com/learn/pathways/automation/",
            officialDocsBaseUrl = "https://docs.github.com/en/actions",
            recommendedResources = listOf(
                StudyResource("GitHub Actions Documentation", "Documentation", "https://docs.github.com/en/actions", 120),
                StudyResource("GitHub Skills: Automate Workflows", "Hands-on Lab", "https://skills.github.com/", 60)
            )
        ),
        Certification(
            id = "az_900",
            title = "Microsoft Azure Fundamentals",
            examCode = "AZ-900",
            vendor = Vendor.AZURE,
            level = CertLevel.FOUNDATIONAL,
            description = "Validates foundational knowledge of cloud concepts, Azure architecture, compute, networking, security, and governance.",
            passingScorePercent = 70,
            timeLimitMinutes = 60,
            totalExamQuestions = 40,
            domains = listOf(
                DomainWeight("Describe Cloud Concepts", 28),
                DomainWeight("Describe Azure Architecture and Services", 38),
                DomainWeight("Describe Azure Management and Governance", 34)
            ),
            officialExamGuideUrl = "https://learn.microsoft.com/en-us/credentials/certifications/azure-fundamentals/",
            officialDocsBaseUrl = "https://learn.microsoft.com/en-us/azure/",
            recommendedResources = listOf(
                StudyResource("Microsoft Learn AZ-900 Path", "Official Path", "https://learn.microsoft.com/training/paths/az-900-describe-cloud-concepts/", 240)
            )
        ),
        Certification(
            id = "oci_foundations",
            title = "Oracle Cloud Infrastructure Foundations",
            examCode = "1Z0-1085",
            vendor = Vendor.OCI,
            level = CertLevel.FOUNDATIONAL,
            description = "Covers OCI core architecture, autonomous databases, compute instances, VCN networking, IAM identity, and cost governance.",
            passingScorePercent = 68,
            timeLimitMinutes = 90,
            totalExamQuestions = 55,
            domains = listOf(
                DomainWeight("OCI Cloud Concepts", 20),
                DomainWeight("Core OCI Services", 45),
                DomainWeight("Security and Compliance", 20),
                DomainWeight("OCI Pricing and Operations", 15)
            ),
            officialExamGuideUrl = "https://education.oracle.com/oracle-cloud-infrastructure-2024-foundations-associate/pexam_1Z0-1085-24",
            officialDocsBaseUrl = "https://docs.oracle.com/en-us/iaas/",
            recommendedResources = listOf(
                StudyResource("Oracle University Free OCI Training", "Official Path", "https://mylearn.oracle.com/", 180)
            )
        )
    )

    private val initialQuestions = mutableListOf(
        // AWS CLF
        Question(
            id = "q_clf_1",
            certId = "aws_clf",
            domain = "Security and Compliance",
            scenario = "A financial company is building an application on AWS and needs to ensure that Amazon S3 bucket policies and IAM user permissions strictly follow the principle of least privilege. According to the AWS Shared Responsibility Model, which task is solely the customer's responsibility?",
            options = listOf(
                "Physical security of data center facilities hosting S3 servers.",
                "Patching the host operating system of Amazon S3 storage servers.",
                "Configuring IAM user password rotation policies and multi-factor authentication (MFA).",
                "Disposing of old disk drives used in AWS storage infrastructure."
            ),
            correctOptionIndex = 2,
            detailedExplanation = "Under the AWS Shared Responsibility Model, AWS is responsible for 'Security OF the Cloud' (physical security, host OS patching for managed storage like S3, hardware disposal). The customer is responsible for 'Security IN the Cloud', which includes IAM configuration, password policies, MFA enforcement, and data encryption choices.",
            officialReferenceTitle = "AWS Shared Responsibility Model Documentation",
            officialReferenceUrl = "https://docs.aws.amazon.com/whitepapers/latest/aws-risk-and-compliance/shared-responsibility-model.html"
        ),
        Question(
            id = "q_clf_2",
            certId = "aws_clf",
            domain = "Cloud Technology and Services",
            scenario = "An e-commerce startup experiences sudden traffic spikes during flash sales. Which AWS service should they configure to automatically add or remove Amazon EC2 compute instances based on CPU utilization?",
            options = listOf(
                "Elastic Load Balancing (ELB)",
                "AWS Auto Scaling",
                "Amazon CloudFront",
                "AWS Route 53"
            ),
            correctOptionIndex = 1,
            detailedExplanation = "AWS Auto Scaling automatically adjusts capacity to maintain steady, predictable performance at the lowest possible cost. While ELB distributes incoming traffic across instances, Auto Scaling is the service that adds/removes the underlying compute instances.",
            officialReferenceTitle = "Amazon EC2 Auto Scaling User Guide",
            officialReferenceUrl = "https://docs.aws.amazon.com/autoscaling/ec2/userguide/what-is-amazon-ec2-auto-scaling.html"
        ),
        // AWS AIF
        Question(
            id = "q_aif_1",
            certId = "aws_aif",
            domain = "Fundamentals of Generative AI",
            scenario = "A healthcare developer wants to use Amazon Bedrock to summarize patient medical notes. They notice that the foundation model occasionally hallucinates outdated treatments. Which technique allows the developer to supply real-time hospital protocol documents to ground the model's responses without retraining the underlying weights?",
            options = listOf(
                "Fine-Tuning the model with supervised instruction datasets.",
                "Continued Pre-Training on unlabelled hospital text archives.",
                "Retrieval-Augmented Generation (RAG) using Knowledge Bases for Amazon Bedrock.",
                "Reinforcement Learning from Human Feedback (RLHF)."
            ),
            correctOptionIndex = 2,
            detailedExplanation = "Retrieval-Augmented Generation (RAG) fetches relevant chunks from external authoritative documents (via vector store search) and inserts them into the prompt context. This grounds generative models in current data without expensive model fine-tuning or pre-training.",
            officialReferenceTitle = "Knowledge Bases for Amazon Bedrock",
            officialReferenceUrl = "https://docs.aws.amazon.com/bedrock/latest/userguide/knowledge-base.html"
        ),
        // GCP ACE
        Question(
            id = "q_ace_1",
            certId = "gcp_ace",
            domain = "Deploying and Implementing Cloud Solution",
            scenario = "You need to deploy a containerized stateless web API to Google Cloud. The application experiences unpredictable traffic ranging from zero requests overnight to thousands per minute during peak hours. You want zero infrastructure management and automatic scaling down to zero to save costs. Which GCP service is best suited?",
            options = listOf(
                "Google Kubernetes Engine (GKE) Standard",
                "Cloud Run",
                "Compute Engine Managed Instance Groups",
                "Dataproc"
            ),
            correctOptionIndex = 1,
            detailedExplanation = "Cloud Run is a fully managed compute platform that automatically scales containerized stateless applications from zero to thousands of instances instantaneously based on HTTP traffic, charging only when requests are being processed.",
            officialReferenceTitle = "Cloud Run Official Documentation",
            officialReferenceUrl = "https://cloud.google.com/run/docs/overview"
        ),
        // Terraform Associate
        Question(
            id = "q_tf_1",
            certId = "tf_assoc",
            domain = "Navigate Terraform workflow",
            scenario = "During a team infrastructure update, two DevOps engineers attempt to execute 'terraform apply' simultaneously on the same AWS environment. To prevent corrupted state files and race conditions, which Terraform feature must be enabled in the remote backend configuration?",
            options = listOf(
                "Terraform Workspace Separation",
                "State Locking (e.g. via DynamoDB table for S3 backend)",
                "Terraform Import command",
                "State Refresh Disable flag"
            ),
            correctOptionIndex = 1,
            detailedExplanation = "State locking prevents concurrent operations from modifying the same Terraform state file at the same time. When configured with an S3 backend, a DynamoDB table is standardly used to acquire and release state locks.",
            officialReferenceTitle = "Terraform Backend State Locking",
            officialReferenceUrl = "https://developer.hashicorp.com/terraform/language/state/locking"
        ),
        // CNCF CKA
        Question(
            id = "q_cka_1",
            certId = "cncf_cka",
            domain = "Troubleshooting",
            scenario = "A Kubernetes administrator notices that a newly deployed Pod is stuck in the 'Pending' state indefinitely. Running 'kubectl get pods' reveals no restarts. Which command will provide the exact scheduler event explaining why the Pod cannot be scheduled onto any worker node?",
            options = listOf(
                "kubectl logs <pod-name>",
                "kubectl describe pod <pod-name>",
                "kubectl exec -it <pod-name> -- sh",
                "kubectl top pod <pod-name>"
            ),
            correctOptionIndex = 1,
            detailedExplanation = "When a Pod is Pending, its containers have not started yet, so 'kubectl logs' or 'exec' will fail. 'kubectl describe pod' prints the Kubernetes Events at the bottom, which show scheduler errors (e.g. insufficient CPU/Memory, unsatisfied nodeSelector or taints).",
            officialReferenceTitle = "Kubernetes Debugging Pods Documentation",
            officialReferenceUrl = "https://kubernetes.io/docs/tasks/debug/debug-application/debug-pods/"
        ),
        // GitHub Actions GH-200
        Question(
            id = "q_gh_1",
            certId = "gh_200",
            domain = "Author and Maintain Workflows",
            scenario = "You are writing a GitHub Actions CI workflow for a repository with frontend and backend folders. You want the CI job to trigger on 'push' to the 'main' branch ONLY when files inside the 'src/backend/' directory are modified. How should you structure the trigger in '.github/workflows/ci.yml'?",
            options = listOf(
                "on: [push, branches: main, ignore: src/frontend]",
                "on:\n  push:\n    branches: [main]\n    paths: ['src/backend/**']",
                "on:\n  workflow_dispatch:\n    filter: 'src/backend'",
                "trigger: push -> branch: main if path == src/backend"
            ),
            correctOptionIndex = 1,
            detailedExplanation = "In GitHub Actions YAML syntax, filtering workflow execution by modified file paths is achieved using the 'paths:' key under the specific event trigger (such as push or pull_request). Glob patterns like 'src/backend/**' ensure it triggers on any nested file changes.",
            officialReferenceTitle = "GitHub Actions Workflow Syntax: Workflow Trigger Paths",
            officialReferenceUrl = "https://docs.github.com/en/actions/using-workflows/workflow-syntax-for-github-actions#onpushpull_requestpull_request_targetpathspaths-ignore"
        )
    )

    val allQuestionsFlow = MutableStateFlow(initialQuestions)
    val examSessionsFlow = MutableStateFlow<List<ExamSession>>(emptyList())
    val roadmapsFlow = MutableStateFlow<List<StudyRoadmap>>(emptyList())

    fun getCertById(id: String): Certification? = allCertifications.find { it.id == id }

    fun getQuestionsForCert(certId: String): List<Question> {
        val verified = allQuestionsFlow.value.filter { it.certId == certId && it.isVerifiedByAdmin }
        if (verified.isNotEmpty()) return verified
        // Fallback if none verified
        return allQuestionsFlow.value.filter { it.certId == certId }
    }

    suspend fun startNewExamSession(cert: Certification, forceQuestions: List<Question>? = null): ExamSession {
        val pool = if (forceQuestions != null && forceQuestions.isNotEmpty()) {
            forceQuestions
        } else {
            val certQuestions = getQuestionsForCert(cert.id)
            // If we have fewer questions than needed, let's duplicate or generate mock ones on the fly
            if (certQuestions.size >= 5) certQuestions.shuffled().take(10) else {
                val generated = generateOrSimulateMockQuestions(cert, count = 5)
                allQuestionsFlow.value.addAll(generated)
                allQuestionsFlow.value = ArrayList(allQuestionsFlow.value)
                generated
            }
        }
        val session = ExamSession(
            id = UUID.randomUUID().toString().take(8),
            certId = cert.id,
            certTitle = cert.title,
            startTimeMillis = System.currentTimeMillis(),
            totalQuestions = pool.size,
            timeLimitMinutes = 30,
            questionIds = pool.map { it.id }
        )
        val currentSessions = examSessionsFlow.value.toMutableList()
        currentSessions.add(0, session)
        examSessionsFlow.value = currentSessions
        return session
    }

    suspend fun generateOrSimulateMockQuestions(cert: Certification, count: Int = 5): List<Question> {
        val apiKey = BuildConfig.GEMINI_API_KEY
        if (apiKey.isNotBlank() && apiKey != "MY_GEMINI_API_KEY") {
            try {
                return generateQuestionsViaGemini(cert, count, apiKey)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
        // High quality simulated fallback questions if API key is not configured or offline
        return List(count) { index ->
            val domain = cert.domains[index % cert.domains.size].name
            Question(
                id = "ai_${cert.id}_${UUID.randomUUID().toString().take(6)}",
                certId = cert.id,
                domain = domain,
                scenario = "[AI Generated Exam Scenario] A cloud engineer is configuring ${cert.title} architecture for domain '$domain'. To satisfy enterprise compliance and fault tolerance requirements with minimum operational latency, which verified architectural practice should be applied?",
                options = listOf(
                    "Enable automated cross-region replication and centralized IAM audit logging.",
                    "Hardcode database connection strings in unencrypted config files.",
                    "Disable health checks on compute load balancers to save compute overhead.",
                    "Route all public traffic through unmanaged single-availability-zone gateways."
                ),
                correctOptionIndex = 0,
                detailedExplanation = "In ${cert.title} standard exam specifications, automated redundancy across zones/regions coupled with centralized identity & access monitoring ensures high availability and strict security auditing.",
                officialReferenceTitle = "${cert.vendor.displayName} Official Guide: $domain Best Practices",
                officialReferenceUrl = "${cert.officialDocsBaseUrl}/best-practices/$domain",
                isAiGenerated = true,
                isVerifiedByAdmin = false // Sent to admin dashboard for review!
            )
        }
    }

    private suspend fun generateQuestionsViaGemini(cert: Certification, count: Int, apiKey: String): List<Question> = withContext(Dispatchers.IO) {
        val model = GenerativeModel(
            modelName = "gemini-2.5-flash",
            apiKey = apiKey
        )
        val prompt = """
            You are an expert official exam author for ${cert.title} (${cert.examCode}).
            Generate $count challenging, original, scenario-based multiple-choice practice questions.
            Each question must test one of these domains: ${cert.domains.map { it.name }.joinToString()}.
            Return strictly valid JSON array format with objects containing:
            - domain: string (exact matching domain name)
            - scenario: string (realistic technical scenario)
            - options: array of exactly 4 strings
            - correctOptionIndex: integer (0 to 3)
            - detailedExplanation: string (explaining why correct is correct and others are wrong)
            - officialReferenceTitle: string (title of whitepaper or official doc)
            - officialReferenceUrl: string (valid URL starting with ${cert.officialDocsBaseUrl})
        """.trimIndent()

        val response = model.generateContent(prompt)
        val text = response.text ?: ""
        val jsonStart = text.indexOf('[')
        val jsonEnd = text.lastIndexOf(']')
        if (jsonStart != -1 && jsonEnd != -1) {
            val jsonArray = JSONArray(text.substring(jsonStart, jsonEnd + 1))
            val list = mutableListOf<Question>()
            for (i in 0 until jsonArray.length()) {
                val obj = jsonArray.getJSONObject(i)
                val opts = obj.getJSONArray("options")
                val optList = List(opts.length()) { idx -> opts.getString(idx) }
                list.add(
                    Question(
                        id = "gemini_${cert.id}_${UUID.randomUUID().toString().take(6)}",
                        certId = cert.id,
                        domain = obj.getString("domain"),
                        scenario = obj.getString("scenario"),
                        options = optList,
                        correctOptionIndex = obj.getInt("correctOptionIndex"),
                        detailedExplanation = obj.getString("detailedExplanation"),
                        officialReferenceTitle = obj.getString("officialReferenceTitle"),
                        officialReferenceUrl = obj.getString("officialReferenceUrl"),
                        isAiGenerated = true,
                        isVerifiedByAdmin = false // Requires Admin Verification in dashboard!
                    )
                )
            }
            return@withContext list
        }
        emptyList()
    }

    suspend fun generatePersonalizedRoadmap(cert: Certification, experience: String, hoursPerWeek: Int): StudyRoadmap {
        val apiKey = BuildConfig.GEMINI_API_KEY
        if (apiKey.isNotBlank() && apiKey != "MY_GEMINI_API_KEY") {
            try {
                val model = GenerativeModel("gemini-2.5-flash", apiKey)
                val prompt = """
                    Create a customized 4-week study roadmap for ${cert.title} (${cert.examCode}).
                    Student experience level: $experience. Dedicated time: $hoursPerWeek hours/week.
                    Return strictly valid JSON object with keys:
                    - phases: array of 4 objects containing:
                      - weekNumber: integer
                      - title: string
                      - focusDomain: string (one of ${cert.domains.map { it.name }.joinToString()})
                      - keyConcepts: array of 3 strings
                      - handsOnLabTask: string
                      - officialDocReading: string
                """.trimIndent()
                val res = model.generateContent(prompt)
                val txt = res.text ?: ""
                val start = txt.indexOf('{')
                val end = txt.lastIndexOf('}')
                if (start != -1 && end != -1) {
                    val jsonObj = JSONObject(txt.substring(start, end + 1))
                    val arr = jsonObj.getJSONArray("phases")
                    val phaseList = mutableListOf<RoadmapPhase>()
                    for (i in 0 until arr.length()) {
                        val p = arr.getJSONObject(i)
                        val kc = p.getJSONArray("keyConcepts")
                        phaseList.add(
                            RoadmapPhase(
                                weekNumber = p.getInt("weekNumber"),
                                title = p.getString("title"),
                                focusDomain = p.getString("focusDomain"),
                                keyConcepts = List(kc.length()) { idx -> kc.getString(idx) },
                                handsOnLabTask = p.getString("handsOnLabTask"),
                                officialDocReading = p.getString("officialDocReading")
                            )
                        )
                    }
                    val roadmap = StudyRoadmap(cert.id, cert.title, experience, hoursPerWeek, phaseList)
                    val current = roadmapsFlow.value.toMutableList()
                    current.add(0, roadmap)
                    roadmapsFlow.value = current
                    return roadmap
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }

        // High quality simulated roadmap
        val simulatedPhases = cert.domains.mapIndexed { idx, dom ->
            RoadmapPhase(
                weekNumber = idx + 1,
                title = "Phase ${idx + 1}: Mastering ${dom.name}",
                focusDomain = dom.name,
                keyConcepts = listOf("Core concepts of ${dom.name}", "Security boundaries & IAM", "Cost optimization strategies"),
                handsOnLabTask = "Complete official ${cert.vendor.displayName} hands-on workshop for ${dom.name}.",
                officialDocReading = "${cert.officialDocsBaseUrl}/guides/${dom.name.lowercase().replace(" ", "-")}"
            )
        }
        val roadmap = StudyRoadmap(cert.id, cert.title, experience, hoursPerWeek, simulatedPhases)
        val current = roadmapsFlow.value.toMutableList()
        current.add(0, roadmap)
        roadmapsFlow.value = current
        return roadmap
    }

    fun submitExamSession(session: ExamSession) {
        session.isCompleted = true
        val questions = if (session.questionIds.isNotEmpty()) {
            val allQs = allQuestionsFlow.value
            session.questionIds.mapNotNull { qId -> allQs.find { it.id == qId } }
        } else {
            getQuestionsForCert(session.certId)
        }
        var correctCount = 0
        val domainMistakes = mutableMapOf<String, Int>()

        session.userAnswers.forEach { (qIdx, chosenOpt) ->
            if (qIdx < questions.size) {
                val q = questions[qIdx]
                if (chosenOpt == q.correctOptionIndex) {
                    correctCount++
                } else {
                    domainMistakes[q.domain] = (domainMistakes[q.domain] ?: 0) + 1
                }
            }
        }
        val score = if (session.totalQuestions > 0) (correctCount * 100) / session.totalQuestions else 0
        session.scorePercent = score
        val cert = getCertById(session.certId)
        session.passed = score >= (cert?.passingScorePercent ?: 70)
        session.weakDomains = domainMistakes.entries.sortedByDescending { it.value }.map { it.key }

        // Update list flow
        val list = examSessionsFlow.value.map { if (it.id == session.id) session else it }
        examSessionsFlow.value = list

        // Update user readiness score
        val oldProfile = userProfile.value
        val newScore = (oldProfile.overallReadinessScore * 0.7 + score * 0.3).toInt().coerceIn(10, 99)
        userProfile.value = oldProfile.copy(overallReadinessScore = newScore)
    }

    fun verifyQuestion(questionId: String, approve: Boolean, feedback: String?) {
        val list = allQuestionsFlow.value.map { q ->
            if (q.id == questionId) {
                q.copy(isVerifiedByAdmin = approve, adminFeedback = feedback)
            } else q
        }
        allQuestionsFlow.value = list.toMutableList()
    }
}
