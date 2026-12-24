package com.example.model

enum class PracticeCategory(
    val code: String,
    val emoji: String,
    val labelVi: String,
    val promptGuidance: String
) {
    REKTIO(
        code = "REKTIO",
        emoji = "🔗",
        labelVi = "Rektio",
        promptGuidance = "Finnish verb/adjective rektio (e.g., tykätä + -sta, tutustua + -Vn, pitää + -sta, odottaa + partitiivi, osallistua + -Vn, riippua + -sta, luottaa + -Vn, kertoa + -sta)."
    ),
    KPT(
        code = "KPT",
        emoji = "🔄",
        labelVi = "K-P-T",
        promptGuidance = "Finnish consonant gradation astevaihtelu (kk-k, pp-p, tt-t, k-∅, p-v, t-d, nt-nn, mp-mm, lt-ll, rt-rr, nk-ng) across noun cases and verb stems (both direct and inverse gradation)."
    ),
    PARTICIPLES(
        code = "PARTICIPLES",
        emoji = "🧩",
        labelVi = "Phân từ",
        promptGuidance = "Finnish participles: active present (-va/-vä), active past (-nut/-nyt/-neet), passive present (-tava/-tävä), and passive past (-ttu/-tty/-tu/-ty) used as adjectives or verb structures."
    ),
    PASSIVE(
        code = "PASSIVE",
        emoji = "🛡️",
        labelVi = "Bị động",
        promptGuidance = "Finnish passive voice (passiivi): present passive (puhutaan, tehdään), past passive (puhuttiin, tehtiin), negative passive (ei puhuta, ei tehty), and perfect passive (on tehty), plus colloquial 'me mennään'."
    ),
    MIXED(
        code = "MIXED",
        emoji = "🎲",
        labelVi = "Tổng hợp 4 mục",
        promptGuidance = "Balanced mix of ALL FOUR topics: Rektio (2 questions), K-P-T consonant gradation (2 questions), Participles (2 questions), and Passive voice (2 questions)."
    ),
    WEAKNESS_FOCUS(
        code = "WEAKNESS_FOCUS",
        emoji = "🎯",
        labelVi = "Ôn điểm yếu",
        promptGuidance = "Targeted remedial Finnish grammar questions specifically drilling the learner's recorded past mistakes."
    ),
    READING(
        code = "READING",
        emoji = "📖",
        labelVi = "Đọc hiểu",
        promptGuidance = "Finnish reading comprehension."
    );

    companion object {
        val selectableDrillCategories = listOf(REKTIO, KPT, PARTICIPLES, PASSIVE, MIXED)

        fun fromCode(raw: String): PracticeCategory {
            val u = raw.trim().uppercase()
            return when {
                u == "REKTIO" -> REKTIO
                u == "KPT" || "K-P-T" in u -> KPT
                u == "PARTICIPLES" || "PHÂN TỪ" in u || "PARTICIPLE" in u -> PARTICIPLES
                u == "PASSIVE" || "BỊ ĐỘNG" in u || "PASSIIVI" in u -> PASSIVE
                u == "READING" || "ĐỌC HIỂU" in u -> READING
                u == "WEAKNESS_FOCUS" -> WEAKNESS_FOCUS
                else -> REKTIO
            }
        }
    }
}

enum class PracticeQuestionMode(val id: String, val labelVi: String) {
    MIXED("mixed", "Trắc nghiệm + Điền từ"),
    MCQ_ONLY("mcq", "Chỉ Trắc nghiệm"),
    FILL_ONLY("fill", "Chỉ Điền từ")
}

enum class TimerOption(val seconds: Int, val labelVi: String) {
    THREE_MIN(180, "3 phút"),
    FIVE_MIN(300, "5 phút"),
    NO_LIMIT(0, "Không giới hạn")
}

enum class QuestionKind(val code: String) {
    MCQ("MCQ"),
    FILL_BLANK("FILL_BLANK");

    companion object {
        fun fromCode(raw: String): QuestionKind =
            if (raw.trim().uppercase().contains("FILL")) FILL_BLANK else MCQ
    }
}

data class PracticeQuestion(
    val id: String,
    val category: PracticeCategory,
    val kind: QuestionKind,
    val promptFi: String,
    val promptViHint: String,
    val baseCue: String, // e.g., "(tykätä + kahvi)" or "(nukkua -> minä)" for fill-in-blank
    val options: List<String>, // 4 options for MCQ, empty for FILL_BLANK
    val correctAnswer: String,
    val acceptedAnswers: List<String>,
    val explanationVi: String
)

data class PracticeDrillSession(
    val id: String,
    val levelCode: String,
    val requestedCategory: PracticeCategory,
    val mode: PracticeQuestionMode,
    val timerTotalSeconds: Int,
    val questions: List<PracticeQuestion>,
    val createdAtMs: Long = System.currentTimeMillis()
)

data class QuestionAnswerRecord(
    val userAnswer: String,
    val isCorrect: Boolean
)

enum class ReadingTopic(
    val id: String,
    val emoji: String,
    val titleVi: String,
    val promptTopic: String
) {
    EVERYDAY("everyday", "🏡", "Đời sống Phần Lan", "Daily life, seasons, sauna, and community routines in Finland"),
    NEWS_SOCIETY("news", "🗞️", "Tin tức & Xã hội", "Short Selkouutiset-style news article about Finnish society, transport, or environment"),
    HEALTH_SERVICES("health", "🏥", "Y tế & Dịch vụ", "Visiting terveysasema, Kela, library (kirjasto), or municipal services in Finland"),
    WORK_STUDY("work", "💼", "Công việc & Học tập", "Finnish workplace culture, vocational study, or job searching in Finland"),
    NATURE_CULTURE("nature", "🌲", "Thiên nhiên & Văn hóa", "Everyman's rights (jokaisenoikeudet), berries, lakes, and Finnish holidays")
}

data class ReadingVocabItem(
    val finnishBase: String,
    val vietnamese: String,
    val noteVi: String
)

data class ReadingQuestion(
    val id: String,
    val questionFi: String,
    val questionVi: String,
    val options: List<String>,
    val correctIndex: Int,
    val evidenceQuoteFi: String,
    val explanationVi: String
)

data class ReadingPassageLesson(
    val id: String,
    val levelCode: String,
    val topicId: String,
    val titleFi: String,
    val titleVi: String,
    val passageFi: String,
    val summaryVi: String,
    val keyVocab: List<ReadingVocabItem>,
    val questions: List<ReadingQuestion>,
    val createdAtMs: Long = System.currentTimeMillis()
)

data class WeaknessItem(
    val id: String,
    val category: PracticeCategory,
    val promptFi: String,
    val userWrongAnswer: String,
    val correctAnswer: String,
    val explanationVi: String,
    val wrongCount: Int = 1,
    val lastWrongAtMs: Long = System.currentTimeMillis()
)

object PracticeAnswerEvaluator {

    /**
     * Evaluates a learner's fill-in-the-blank or MCQ Finnish answer strictly on Finnish letters
     * (preserving ä/ö/y distinctions!) while ignoring case, extra spaces, and outer punctuation.
     */
    fun isAnswerCorrect(
        userRaw: String,
        correctAnswer: String,
        acceptedAnswers: List<String> = emptyList()
    ): Boolean {
        val normalizedUser = normalizeFinnishAnswer(userRaw)
        if (normalizedUser.isEmpty()) return false
        val candidates = (listOf(correctAnswer) + acceptedAnswers)
            .map(::normalizeFinnishAnswer)
            .filter { it.isNotEmpty() }
            .toSet()
        return normalizedUser in candidates
    }

    fun normalizeFinnishAnswer(raw: String): String {
        return raw.trim()
            .trim('.', ',', '!', '?', ';', ':', '"', '\'')
            .replace(Regex("\\s+"), " ")
            .lowercase()
    }
}
