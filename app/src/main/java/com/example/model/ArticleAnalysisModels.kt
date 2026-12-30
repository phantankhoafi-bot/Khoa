package com.example.model

import com.google.firebase.ai.type.ThinkingLevel

enum class GeminiModelOption(
    val id: String,
    val modelName: String,
    val thinkingLevel: ThinkingLevel,
    val displayNameVi: String,
    val badgeVi: String,
    val descriptionVi: String,
    val maxOutputTokens: Int,
    val primaryTimeoutMs: Long
) {
    FLASH_LITE(
        id = "flash_lite",
        modelName = "gemini-3.5-flash-lite",
        thinkingLevel = ThinkingLevel.MINIMAL,
        displayNameVi = "Gemini 3.5 Flash-Lite",
        badgeVi = "Tiết kiệm · Mặc định",
        descriptionVi = "Siêu nhanh, giảm tối đa chi phí API (1 bước + dùng chung bộ nhớ đám mây).",
        maxOutputTokens = 8192,
        primaryTimeoutMs = 25_000L
    ),
    HYDROGEN_BALANCED(
        id = "hydrogen_low",
        modelName = "gemini-4-hydrogen",
        thinkingLevel = ThinkingLevel.LOW,
        displayNameVi = "Gemini Hydrogen · Cân bằng",
        badgeVi = "2 bước kiểm duyệt",
        descriptionVi = "Độ chính xác ngữ pháp cao kèm kiểm duyệt chéo lần 2.",
        maxOutputTokens = 8192,
        primaryTimeoutMs = 30_000L
    ),
    HYDROGEN_DEEP(
        id = "hydrogen_medium",
        modelName = "gemini-4-hydrogen",
        thinkingLevel = ThinkingLevel.MEDIUM,
        displayNameVi = "Gemini Hydrogen · Phân tích sâu",
        badgeVi = "Chuyên sâu",
        descriptionVi = "Mạnh về hình thái học, phân từ, rektio và mổ xẻ báo chí B1–C1.",
        maxOutputTokens = 8192,
        primaryTimeoutMs = 42_000L
    ),
    HYDROGEN_MAX(
        id = "hydrogen_high",
        modelName = "gemini-4-hydrogen",
        thinkingLevel = ThinkingLevel.HIGH,
        displayNameVi = "Gemini Hydrogen · Suy luận tối đa",
        badgeVi = "Sâu nhất",
        descriptionVi = "Dành cho câu báo chí rất phức tạp nhiều tầng phân từ (chậm hơn một chút).",
        maxOutputTokens = 16384,
        primaryTimeoutMs = 50_000L
    ),
    FLASH_38(
        id = "flash_38",
        modelName = "gemini-3.8-flash",
        thinkingLevel = ThinkingLevel.LOW,
        displayNameVi = "Gemini 3.8 Flash",
        badgeVi = "Ổn định",
        descriptionVi = "Mô hình dự phòng mạnh mẽ cho phân tích câu dài.",
        maxOutputTokens = 8192,
        primaryTimeoutMs = 30_000L
    );

    companion object {
        fun fromId(raw: String?): GeminiModelOption =
            entries.firstOrNull { it.id == raw } ?: FLASH_LITE
    }
}

enum class SentenceAnalysisStatus {
    PENDING,
    ANALYZING_PASS_1,
    VERIFYING_PASS_2,
    DONE,
    ERROR
}

data class ChunkGloss(
    val finnishChunk: String,
    val vietnameseGloss: String
)

data class SentenceStructure(
    val sentenceType: String,
    val clauses: List<String>,
    val subject: String,
    val verbChain: String,
    val obj: String,
    val adverbials: String
)

data class WordLinkGroup(
    val groupId: Int,
    val labelVi: String,
    val linkType: String,
    val wordIndices: List<Int>,
    val headWord: String,
    val relationVi: String
)

data class DeepWordAnalysis(
    val index: Int,
    val wordInSentence: String,
    val baseForm: String,
    val wordType: String,
    val stem: String,
    val endings: List<String>,
    val grammarForm: String,
    val consonantGradation: String,
    val causedByWord: String,
    val whyUsedHere: String,
    val contrastiveMeaning: String,
    val similarExample: String,
    val vietnameseGloss: String,
    val uncertain: Boolean = false
)

data class LinkedGrammarPoint(
    val titleVi: String,
    val explanationInSentenceVi: String,
    val formulaId: String
)

data class DeepSentenceAnalysis(
    val originalSentence: String,
    val naturalTranslationVi: String,
    val literalChunks: List<ChunkGloss>,
    val structure: SentenceStructure,
    val wordLinks: List<WordLinkGroup>,
    val words: List<DeepWordAnalysis>,
    val grammarPoints: List<LinkedGrammarPoint>,
    val verifiedBySecondPass: Boolean,
    val verificationNoteVi: String,
    val correctionsFromSecondPass: List<String>,
    val hasDoubt: Boolean,
    val modelUsedLabel: String
)

enum class BatchAnalysisMode(
    val concurrency: Int,
    val launchStaggerMs: Long,
    val shortLabelVi: String,
    val descVi: String
) {
    SEQUENTIAL_1(
        concurrency = 1,
        launchStaggerMs = 250L,
        shortLabelVi = "1 luồng · Siêu ổn định",
        descVi = "Chạy tuần tự từng câu, tối ưu cho model free/OpenRouter tránh rớt câu"
    ),
    STABLE_2(
        concurrency = 2,
        launchStaggerMs = 400L,
        shortLabelVi = "2 luồng · Khuyên dùng",
        descVi = "Cân bằng tốc độ & độ ổn định, tự cứu câu lỗi cuối vòng"
    ),
    FAST_3(
        concurrency = 3,
        launchStaggerMs = 250L,
        shortLabelVi = "3 luồng · Nhanh",
        descVi = "Tốc độ cao (phù hợp model trả phí tốc độ lớn)"
    )
}

data class SentenceAnalysisSlot(
    val index: Int,
    val originalSentence: String,
    val status: SentenceAnalysisStatus = SentenceAnalysisStatus.PENDING,
    val analysis: DeepSentenceAnalysis? = null,
    val errorMessage: String? = null,
    val stageMessage: String = ""
)

data class ArticleAnalysisProgress(
    val totalSentences: Int = 0,
    val completedSentences: Int = 0,
    val currentSentenceNumber: Int = 0,
    val currentStageVi: String = "",
    val isRunning: Boolean = false
) {
    val fraction: Float
        get() = if (totalSentences <= 0) 0f else (completedSentences.toFloat() / totalSentences.toFloat()).coerceIn(0f, 1f)
}

data class SampleArticle(
    val id: String,
    val title: String,
    val levelTag: String,
    val text: String
)

val DEFAULT_TEST_SENTENCE =
    "Ilmavoimat on ampunut alas Suomen ilmatilaan saapuneen todennäköisesti miehittämättömän ilma-aluksen."

val BUILT_IN_SAMPLE_ARTICLES = listOf(
    SampleArticle(
        id = "test_yle",
        title = "Tin Yle: Câu phân từ & Rektio",
        levelTag = "B1–B2",
        text = DEFAULT_TEST_SENTENCE
    ),
    SampleArticle(
        id = "daily_life",
        title = "Mẫu 1: Đời sống hàng ngày (Arki)",
        levelTag = "A2–B1",
        text = "Aamulla herään kello seitsemän ja keitän vahvaa kahvia. Sitten kävelen bussipysäkille, vaikka ulkona sataa lunta. Illalla tapaan ystäviäni kirjastossa ja harjoittelemme suomea yhdessä."
    ),
    SampleArticle(
        id = "yle_nature",
        title = "Mẫu 2: Thiên nhiên & Mùa đông Phần Lan",
        levelTag = "B1",
        text = "Suomessa talvi on pitkä, mutta revontulet valaisevat pimeää taivasta pohjoisessa. Monet ihmiset käyvät avannossa uimassa ja lämmittelevät sen jälkeen saunassa. Luonnossa liikkuminen auttaa jaksamaan arjessa."
    ),
    SampleArticle(
        id = "work_study",
        title = "Mẫu 3: Đi làm & Học tiếng (Työelämä)",
        levelTag = "B1",
        text = "Uuden kielen oppiminen vaatii kärsivällisyyttä ja säännöllistä harjoittelua joka päivä. Työpaikalla puhun rohkeasti suomea työkavereiden kanssa, vaikka tekisin joskus pieniä virheitä. Jokainen keskustelu kasvattaa itseluottamusta."
    ),
    SampleArticle(
        id = "travel_helsinki",
        title = "Mẫu 4: Cuối tuần ở Helsinki",
        levelTag = "B1+",
        text = "Viikonloppuna matkustimme junalla Helsinkiin tapaamaan sukulaisia. Kävimme kauppatorilla maistamassa tuoretta lohikeittoa ja ihailimme merinäköalaa. Kotimatkalla suunnittelimme jo seuraavaa retkeä."
    )
)
