package com.example.model

enum class ListenTopic(
    val id: String,
    val emoji: String,
    val titleVi: String,
    val promptTopic: String
) {
    CAFE("cafe", "☕", "Quán cà phê", "Ordering coffee/food and chatting casually at a Finnish café"),
    SUPERMARKET("market", "🛒", "Siêu thị", "Asking staff for items, prices, and checking out at a Finnish supermarket"),
    HEALTH("health", "🏥", "Phòng khám", "Booking an appointment or talking to a nurse/pharmacist in Finland"),
    TRANSIT("transit", "🚌", "Đi lại & Xe buýt", "Buying tickets, asking directions, and discussing schedules on public transport"),
    WORKPLACE("work", "💼", "Công sở", "Coffee break chat with Finnish colleagues about work schedules and weekend plans"),
    HOUSING("housing", "🏠", "Thuê nhà", "Calling a landlord or talking with a neighbor about apartment maintenance")
}

data class DialogueLine(
    val speaker: String,
    val kirjakieli: String,
    val puhekieli: String,
    val vietnamese: String
)

data class ListeningQuestion(
    val id: String,
    val questionFi: String,
    val questionVi: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanationVi: String
)

data class ListeningDialogueLesson(
    val id: String,
    val levelCode: String,
    val topicId: String,
    val titleVi: String,
    val titleFi: String,
    val contextVi: String,
    val lines: List<DialogueLine>,
    val questions: List<ListeningQuestion>,
    val speakingPromptFi: String,
    val speakingPromptVi: String,
    val createdAtMs: Long = System.currentTimeMillis()
)

data class PronunciationIssue(
    val word: String,
    val issueVi: String,
    val howToFixVi: String
)

data class SpeakingEvaluation(
    val targetReferenceFi: String,
    val recognizedFinnish: String,
    val pronunciationScore: Int,
    val naturalnessScore: Int,
    val mispronouncedWords: List<PronunciationIssue>,
    val naturalKirjakieli: String,
    val naturalPuhekieli: String,
    val vietnameseMeaning: String,
    val coachSummaryVi: String
)
