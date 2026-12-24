package com.example.model

enum class WriteTopic(
    val id: String,
    val emoji: String,
    val titleVi: String,
    val promptTopic: String
) {
    DAILY_LIFE("daily", "🏡", "Đời sống", "Everyday life, family routines, weather, and hobbies in Finland"),
    WORK_STUDY("work", "💼", "Công việc & Học tập", "Workplace communication, schedules, Finnish classes, and job tasks"),
    SERVICES("services", "🏥", "Dịch vụ & Y tế", "Doctor appointments, pharmacy, bank, Posti, and housing services"),
    SHOPPING_TRANSIT("transit", "🚆", "Mua sắm & Đi lại", "Supermarket, restaurants, trains (VR), buses (HSL), and travel"),
    OPINION_NEWS("opinion", "🗞️", "Ý kiến & Xã hội", "Expressing opinions, environment, free time, and everyday news in Finland")
}

enum class WritingFormat(
    val id: String,
    val emoji: String,
    val labelVi: String,
    val finnishName: String,
    val guidanceEn: String
) {
    MESSAGE(
        id = "message",
        emoji = "💬",
        labelVi = "Tin nhắn",
        finnishName = "Viesti",
        guidanceEn = "Short everyday text/WhatsApp message (40-70 words) to a friend, colleague, or neighbor in Finland. Natural polite or semi-casual tone."
    ),
    EMAIL(
        id = "email",
        emoji = "📧",
        labelVi = "Email",
        finnishName = "Sähköposti",
        guidanceEn = "Clear, polite Finnish email (60-110 words) with greeting and sign-off (e.g., to a landlord, teacher, clinic, or employer)."
    ),
    PARAGRAPH(
        id = "paragraph",
        emoji = "📝",
        labelVi = "Đoạn văn",
        finnishName = "Teksti / Mielipide",
        guidanceEn = "Coherent Finnish paragraph (70-130 words) describing an experience or giving a reasoned opinion on an everyday topic (YKI-style)."
    )
}

enum class GrammarErrorType(
    val code: String,
    val labelVi: String
) {
    CASE("CASE", "Biến cách"),
    KPT("KPT", "K-P-T"),
    REKTIO("REKTIO", "Rektio"),
    WORD_ORDER("WORD_ORDER", "Trật tự từ"),
    VERB_TENSE("VERB_TENSE", "Động từ / Thì"),
    VOCAB_SPELLING("VOCAB_SPELLING", "Từ vựng / Chính tả");

    companion object {
        fun fromCode(raw: String): GrammarErrorType {
            val upper = raw.trim().uppercase()
            return when {
                upper == "CASE" || "BIẾN CÁCH" in upper || "SIJA" in upper -> CASE
                upper == "KPT" || "K-P-T" in upper || "ASTE" in upper -> KPT
                upper == "REKTIO" -> REKTIO
                upper == "WORD_ORDER" || "TRẬT TỰ" in upper || "ORDER" in upper || "JÄRJESTYS" in upper -> WORD_ORDER
                upper == "VERB_TENSE" || "ĐỘNG TỪ" in upper || "VERB" in upper || "TENSE" in upper -> VERB_TENSE
                else -> VOCAB_SPELLING
            }
        }
    }
}

data class WritingErrorItem(
    val category: GrammarErrorType,
    val wrongFragment: String,
    val correction: String,
    val explanationVi: String
)

data class SentenceTranslationGrade(
    val scoreOutOf10: Int,
    val userFinnish: String,
    val correctedFinnish: String,
    val naturalPuhekieli: String = "",
    val errors: List<WritingErrorItem>,
    val summaryVi: String
)

data class TranslationDrillItem(
    val index: Int, // 1..5 (Easy -> Hard)
    val difficultyLabelVi: String,
    val vietnameseSentence: String,
    val hintVi: String,
    val focusGrammarVi: String,
    val userInput: String = "",
    val isGrading: Boolean = false,
    val grade: SentenceTranslationGrade? = null,
    val gradeError: String? = null
)

data class TranslationDrillSet(
    val id: String,
    val levelCode: String,
    val topicId: String,
    val titleVi: String,
    val items: List<TranslationDrillItem>,
    val createdAtMs: Long = System.currentTimeMillis()
)

data class WritingPromptTask(
    val id: String,
    val format: WritingFormat,
    val levelCode: String,
    val titleVi: String,
    val instructionVi: String,
    val requiredPointsVi: List<String>,
    val usefulPhrasesFi: List<String>,
    val createdAtMs: Long = System.currentTimeMillis()
)

data class WritingSubmissionGrade(
    val overallScore: Int, // 0..100
    val caseGrammarScore: Int, // 0..100
    val kptSpellingScore: Int, // 0..100
    val rektioVocabScore: Int, // 0..100
    val wordOrderFlowScore: Int, // 0..100
    val userText: String,
    val errors: List<WritingErrorItem>,
    val correctedTextFi: String,
    val naturalAlternativeFi: String,
    val coachFeedbackVi: String
)

data class SavedWritingRecord(
    val id: String,
    val formatId: String,
    val levelCode: String,
    val titleVi: String,
    val promptInstructionVi: String,
    val grade: WritingSubmissionGrade,
    val createdAtMs: Long = System.currentTimeMillis()
)
