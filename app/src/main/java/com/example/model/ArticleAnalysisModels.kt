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
    HYDROGEN_DEEP(
        id = "hydrogen_medium",
        modelName = "gemini-4-hydrogen",
        thinkingLevel = ThinkingLevel.MEDIUM,
        displayNameVi = "Gemini Hydrogen · Phân tích sâu",
        badgeVi = "Khuyên dùng",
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
    HYDROGEN_BALANCED(
        id = "hydrogen_low",
        modelName = "gemini-4-hydrogen",
        thinkingLevel = ThinkingLevel.LOW,
        displayNameVi = "Gemini Hydrogen · Cân bằng",
        badgeVi = "Nhanh",
        descriptionVi = "Phản hồi nhanh hơn nhưng vẫn giữ độ chính xác ngữ pháp cao.",
        maxOutputTokens = 8192,
        primaryTimeoutMs = 30_000L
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
    ),
    FLASH_LITE(
        id = "flash_lite",
        modelName = "gemini-3.5-flash-lite",
        thinkingLevel = ThinkingLevel.MINIMAL,
        displayNameVi = "Gemini 3.5 Flash-Lite",
        badgeVi = "Siêu tốc",
        descriptionVi = "Tốc độ tối đa cho bài ngắn hoặc kiểm tra nhanh.",
        maxOutputTokens = 8192,
        primaryTimeoutMs = 25_000L
    );

    companion object {
        fun fromId(raw: String?): GeminiModelOption =
            entries.firstOrNull { it.id == raw } ?: HYDROGEN_DEEP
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

data class SentenceAnalysisSlot(
    val index: Int,
    val originalSentence: String,
    val status: SentenceAnalysisStatus = SentenceAnalysisStatus.PENDING,
    val analysis: DeepSentenceAnalysis? = null,
    val errorMessage: String? = null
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
        title = "Câu thử chuẩn Yle (Phân từ & Rektio)",
        levelTag = "B1–B2",
        text = DEFAULT_TEST_SENTENCE
    ),
    SampleArticle(
        id = "hoiva_1",
        title = "Mẫu 1: Hoiva-avustajan työpäivä",
        levelTag = "A2–B1",
        text = "Hoiva-avustajan aamuvuoro alkaa kello seitsemän palvelutalossa. Ensin hän auttaa asukkaita pukeutumaan ja peseytymään rauhallisesti. Aamupalan jälkeen hoiva-avustaja juttelee ikäihmisten kanssa ja huolehtii siisteydestä."
    ),
    SampleArticle(
        id = "hoiva_2",
        title = "Mẫu 2: Hygienia ja ergonomia",
        levelTag = "B1",
        text = "Hyvä käsihygienia ehkäisee infektioiden leviämistä tehokkaasti hoitotyössä. Työntekijän täytyy desinfioida kätensä aina ennen asukkaan kohtaamista ja sen jälkeen. Oikea työasento säästää selkää, kun asukasta autetaan nousemaan sängystä."
    ),
    SampleArticle(
        id = "hoiva_3",
        title = "Mẫu 3: Muistisairaan kohtaaminen",
        levelTag = "B1+",
        text = "Muistisairaan ihmisen kohtaamisessa rauhallinen puhetapa ja katsekontakti ovat erittäin tärkeitä. Jos asukas on levoton tai hämmentynyt, häntä ei pidä kiirehtiä eikä väitellä hänen kanssaan. Tutut rutiinit luovat turvallisuuden tunnetta jokaiseen päivään."
    ),
    SampleArticle(
        id = "hoiva_4",
        title = "Mẫu 4: Työhaastattelu & Oppisopimus",
        levelTag = "B1",
        text = "Olen hakenut hoiva-avustajan oppisopimuspaikkaa, koska haluan oppia käytännön työtä suomalaisessa työyhteisössä. Minulla on kokemusta asiakaspalvelusta ja tulen hyvin toimeen erilaisten ihmisten kanssa."
    )
)
