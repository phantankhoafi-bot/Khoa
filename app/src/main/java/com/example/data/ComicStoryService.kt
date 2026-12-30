package com.example.data

import android.util.Log
import com.example.model.CefrLevel
import com.example.model.ComicChapter
import com.example.model.ComicPanel
import com.example.model.ComicStyle
import com.example.model.FlashcardAiExample
import com.example.model.FlashcardAiInsight
import com.example.model.ORIGINAL_CHARACTER_BIBLE_EN
import com.example.model.SavedWord
import com.example.model.WeaknessOverview
import com.google.firebase.Firebase
import com.google.firebase.ai.GenerativeModel
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.QuotaExceededException
import com.google.firebase.ai.type.RequestTimeoutException
import com.google.firebase.ai.type.ResponseStoppedException
import com.google.firebase.ai.type.Schema
import com.google.firebase.ai.type.ServerException
import com.google.firebase.ai.type.ThinkingLevel
import com.google.firebase.ai.type.content
import com.google.firebase.ai.type.generationConfig
import com.google.firebase.ai.type.thinkingConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withTimeout
import org.json.JSONException
import org.json.JSONObject
import java.io.IOException
import java.util.UUID

private const val TAG = "ComicStoryService"
private const val TEXT_PRIMARY_MODEL = "gemini-3.5-flash-lite"
private const val TEXT_FALLBACK_MODEL = "gemini-4-hydrogen"

private const val SCRIPT_PRIMARY_TIMEOUT_MS = 28_000L
private const val SCRIPT_FALLBACK_TIMEOUT_MS = 35_000L
private const val HELPER_TIMEOUT_MS = 25_000L

/**
 * Generates:
 * 1. Continuous 4-panel Finnish/Vietnamese comic scripts + consistent English 2x2 image prompt
 *    (NO image generation API call — user copies the English prompt to an external image AI and uploads the image back).
 * 2. Flashcard AI example sentences & weakness tips ONLY (SRS schedule is strictly computed in Kotlin code).
 */
class ComicStoryService(
    private val openRouterClient: OpenRouterClient? = null
) {

    private val comicScriptSchema: Schema = Schema.obj(
        properties = mapOf(
            "titleFi" to Schema.string(description = "Short natural Finnish episode title."),
            "titleVi" to Schema.string(description = "Fun Vietnamese comic episode title."),
            "recapForNextEpisode" to Schema.string(description = "1-2 Vietnamese sentences summarizing where Meo U and Minh end up so the next page continues seamlessly."),
            "panels" to Schema.array(
                items = Schema.obj(
                    properties = mapOf(
                        "panelNumber" to Schema.integer(description = "Panel index from 1 to 4."),
                        "settingEn" to Schema.string(description = "Detailed English description of the location, background, lighting, and props in this panel."),
                        "actionEn" to Schema.string(description = "Specific English description of what Meo U and Minh are doing physically in this panel."),
                        "expressionEn" to Schema.string(description = "Specific English description of each character's facial expression and body language."),
                        "cameraAngleEn" to Schema.string(description = "Explicit camera shot and angle in English (e.g., 'wide establishing shot at eye level', 'medium two-shot', 'close-up comedic reaction shot', 'dynamic slightly low-angle shot')."),
                        "finnishDialogue" to Schema.string(description = "Natural, grammatically correct Finnish dialogue (1-2 short sentences) weaving in target vocabulary words."),
                        "vietnameseTranslation" to Schema.string(description = "Concise, lively, accurate Vietnamese translation of the Finnish dialogue."),
                        "usedWords" to Schema.array(
                            items = Schema.string(),
                            description = "Target Finnish vocabulary words used in this panel."
                        )
                    )
                ),
                description = "Exactly 4 panels forming one complete comic page with a light cliffhanger for the next page."
            )
        )
    )

    private val flashcardCoachSchema: Schema = Schema.obj(
        properties = mapOf(
            "examples" to Schema.array(
                items = Schema.obj(
                    properties = mapOf(
                        "finnish" to Schema.string(description = "Natural everyday Finnish sentence using the target word."),
                        "vietnamese" to Schema.string(description = "Concise, natural Vietnamese translation.")
                    )
                ),
                description = "Exactly 2 practical everyday Finnish example sentences."
            ),
            "weaknessTipVi" to Schema.string(description = "Short Vietnamese memory/grammar tip (1-2 sentences) highlighting tricky endings, K-P-T, rektio, or common mistakes for Vietnamese learners.")
        )
    )

    private val weaknessOverviewSchema: Schema = Schema.obj(
        properties = mapOf(
            "summaryVi" to Schema.string(description = "1-2 concise Vietnamese sentences diagnosing the main pattern behind the user's frequently forgotten Finnish words."),
            "focusPoints" to Schema.array(
                items = Schema.string(),
                description = "3 short, actionable Vietnamese bullet tips (each under 18 words) on what to practice next."
            )
        )
    )

    private val vocabEnrichSchema: Schema = Schema.obj(
        properties = mapOf(
            "words" to Schema.array(
                items = Schema.obj(
                    properties = mapOf(
                        "finnish" to Schema.string(description = "Từ tiếng Phần Lan ở dạng gốc chuẩn từ điển (perusmuoto) hoặc giữ nguyên cụm từ người dùng nhập."),
                        "vietnamese" to Schema.string(description = "Nghĩa tiếng Việt tự nhiên, ngắn gọn, chính xác."),
                        "wordType" to Schema.string(description = "Loại từ ngắn gọn bằng tiếng Việt (vd: Danh từ, Động từ, Tính từ, Trạng từ, Cụm từ)."),
                        "keyForms" to Schema.string(description = "Các dạng biến cách/chia chính ngắn gọn (vd: 'revontulet · Genetiivi: revontulen · Partitiivi: revontulta' hoặc 'puhua (Loại 1) · puhun · puhuin')."),
                        "spokenForm" to Schema.string(description = "Dạng văn nói puhekieli phổ biến nếu có, không có để chuỗi rỗng."),
                        "exampleSentence" to Schema.string(description = "1 câu ví dụ tiếng Phần Lan tự nhiên đời sống kèm nghĩa tiếng Việt trong ngoặc, vd: 'Revontulet valaisevat taivasta. (Cực quang thắp sáng bầu trời.)'."),
                        "notes" to Schema.string(description = "Mẹo ngữ pháp ngắn 1 câu (K-P-T, rektio, cách dùng) nếu có.")
                    )
                ),
                description = "Danh sách đầy đủ tất cả từ người dùng nhập, không bỏ sót từ nào."
            )
        )
    )

    private fun buildScriptModel(modelName: String, level: ThinkingLevel): GenerativeModel =
        Firebase.ai.generativeModel(
            modelName = modelName,
            generationConfig = generationConfig {
                responseMimeType = "application/json"
                responseSchema = comicScriptSchema
                maxOutputTokens = 4096
                thinkingConfig = thinkingConfig { thinkingLevel = level }
            },
            systemInstruction = content {
                text(
                    """
                    You are a creative Finnish-learning comic scriptwriter featuring two 100% ORIGINAL characters:
                    - Mèo Lumi (an original plump warm ginger-orange and cream Nordic tabby cat with tufted ears, emerald eyes, a forest-green knitted scarf, and a small tan leather shoulder satchel)
                    - Minh (a cheerful Vietnamese learner living in Finland)
                    NEVER mention, imitate, or reference any copyrighted characters, franchises, or brands.
                    RULES:
                    1. Write EXACTLY 4 panels for 1 continuous comic page (continuing the previous page's recap if provided).
                    2. Weave ALL target Finnish words naturally and grammatically into the 4 panels' Finnish dialogues (conjugate/inflect naturally in real Finnish).
                    3. Keep Finnish dialogues natural and crisp (1-2 short sentences per panel) with lively, accurate Vietnamese translations.
                    4. For each panel, provide vivid ENGLISH visual directions in settingEn, actionEn, expressionEn, and cameraAngleEn — never include any dialogue text inside the visual descriptions because the image must have EMPTY speech bubbles.
                    """.trimIndent()
                )
            }
        )

    private val primaryScriptModel by lazy { buildScriptModel(TEXT_PRIMARY_MODEL, ThinkingLevel.MINIMAL) }
    private val fallbackScriptModel by lazy { buildScriptModel(TEXT_FALLBACK_MODEL, ThinkingLevel.LOW) }

    private val flashcardCoachModel by lazy {
        Firebase.ai.generativeModel(
            modelName = TEXT_PRIMARY_MODEL,
            generationConfig = generationConfig {
                responseMimeType = "application/json"
                responseSchema = flashcardCoachSchema
                maxOutputTokens = 1024
                thinkingConfig = thinkingConfig { thinkingLevel = ThinkingLevel.MINIMAL }
            }
        )
    }

    private val weaknessOverviewModel by lazy {
        Firebase.ai.generativeModel(
            modelName = TEXT_PRIMARY_MODEL,
            generationConfig = generationConfig {
                responseMimeType = "application/json"
                responseSchema = weaknessOverviewSchema
                maxOutputTokens = 1024
                thinkingConfig = thinkingConfig { thinkingLevel = ThinkingLevel.MINIMAL }
            }
        )
    }

    private fun buildVocabEnrichModel(modelName: String, level: ThinkingLevel): GenerativeModel =
        Firebase.ai.generativeModel(
            modelName = modelName,
            generationConfig = generationConfig {
                responseMimeType = "application/json"
                responseSchema = vocabEnrichSchema
                maxOutputTokens = 6144
                thinkingConfig = thinkingConfig { thinkingLevel = level }
            },
            systemInstruction = content {
                text(
                    "Bạn là từ điển & gia sư tiếng Phần Lan cho người Việt. " +
                        "Dịch chuẩn xác, ghi dạng biến cách/chia động từ ngắn gọn, tạo 1 câu ví dụ tự nhiên đúng trình độ CEFR kèm nghĩa tiếng Việt, và mẹo K-P-T/rektio ngắn gọn. " +
                        "KHÔNG bỏ sót từ nào trong danh sách."
                )
            }
        )

    private val primaryVocabEnrichModel by lazy { buildVocabEnrichModel(TEXT_PRIMARY_MODEL, ThinkingLevel.MINIMAL) }
    private val fallbackVocabEnrichModel by lazy { buildVocabEnrichModel(TEXT_FALLBACK_MODEL, ThinkingLevel.LOW) }

    private fun isTransient(e: Throwable): Boolean {
        val msg = e.message.orEmpty().lowercase()
        if ("app check" in msg || Regex("\\b(?:400|401|403)\\b").containsMatchIn(msg)) return false
        return e is RequestTimeoutException ||
            e is QuotaExceededException ||
            e is ResponseStoppedException ||
            e is ServerException ||
            e is JSONException ||
            e is IOException ||
            "something unexpected happened" in msg ||
            "overloaded" in msg ||
            "unavailable" in msg
    }

    suspend fun generateComicScript(
        words: List<SavedWord>,
        style: ComicStyle,
        level: CefrLevel,
        episodeNumber: Int,
        previousRecap: String?
    ): ComicChapter {
        val wordSummary = words.joinToString("\n") { w ->
            "- ${w.finnish} (${w.vietnamese.ifBlank { "từ tiếng Phần Lan" }})"
        }
        val continuityBlock = if (!previousRecap.isNullOrBlank()) {
            "Continue directly from Page ${episodeNumber - 1} recap:\n$previousRecap"
        } else {
            "This is Page 1 (opening episode) of Mèo Lumi & Minh's humorous everyday adventure in Finland."
        }

        val prompt = """
            Visual mood: ${style.labelVi} (${style.subtitleVi}).
            Learner CEFR level: ${level.code}.
            Current Page: Page $episodeNumber.
            $continuityBlock

            Weave ALL of these Finnish target words naturally into the 4 panels:
            $wordSummary
        """.trimIndent()

        val jsonStr = if (openRouterClient?.isEnabledForOtherFeatures() == true) {
            val orPrompt = """
                $prompt

                Return JSON with this exact schema:
                {
                  "titleFi": "Short Finnish episode title",
                  "titleVi": "Fun Vietnamese title",
                  "recapForNextEpisode": "1-2 Vietnamese sentences summarizing the ending",
                  "panels": [
                    {
                      "panelNumber": 1,
                      "settingEn": "English background/lighting/props",
                      "actionEn": "English character action",
                      "expressionEn": "English facial expressions",
                      "cameraAngleEn": "English camera shot/angle",
                      "finnishDialogue": "1-2 short natural Finnish sentences",
                      "vietnameseTranslation": "Natural Vietnamese translation",
                      "usedWords": ["word1"]
                    }
                  ]
                }
                (EXACTLY 4 panels, 100% original characters Mèo Lumi & Minh, NO copyrighted characters).
            """.trimIndent()
            openRouterClient.completeJson(
                systemPrompt = "You are a Finnish-learning comic scriptwriter featuring two 100% ORIGINAL characters: Mèo Lumi (plump ginger-orange and cream Nordic tabby cat with emerald eyes and forest-green scarf) and Minh (Vietnamese learner in Finland).",
                userPrompt = orPrompt,
                maxTokens = 3072,
                timeoutMs = 45_000L
            )
        } else {
            try {
                withTimeout(SCRIPT_PRIMARY_TIMEOUT_MS) {
                    val sb = StringBuilder()
                    primaryScriptModel.generateContentStream(prompt).collect { chunk ->
                        sb.append(chunk.text.orEmpty())
                    }
                    val s = sb.toString()
                    JSONObject(s)
                    s
                }
            } catch (e: TimeoutCancellationException) {
                currentCoroutineContext().ensureActive()
                streamFallbackScript(prompt)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Throwable) {
                if (!isTransient(e)) throw e
                Log.w(TAG, "Primary comic script model failed transiently, switching to fallback", e)
                streamFallbackScript(prompt)
            }
        }

        val json = JSONObject(jsonStr)
        val panelsArr = json.optJSONArray("panels")
        val panels = buildList {
            if (panelsArr != null) {
                for (i in 0 until panelsArr.length()) {
                    val obj = panelsArr.optJSONObject(i) ?: continue
                    val usedArr = obj.optJSONArray("usedWords")
                    val usedList = buildList {
                        if (usedArr != null) {
                            for (j in 0 until usedArr.length()) {
                                val token = usedArr.optString(j, "").trim()
                                if (token.isNotEmpty()) add(token)
                            }
                        }
                    }
                    add(
                        ComicPanel(
                            panelNumber = obj.optInt("panelNumber", i + 1),
                            settingEn = obj.optString("settingEn", "Cozy snowy Finnish street."),
                            actionEn = obj.optString("actionEn", "Meo U and Minh interact playfully."),
                            expressionEn = obj.optString("expressionEn", "Bright curious expressions."),
                            cameraAngleEn = obj.optString("cameraAngleEn", "Medium eye-level shot."),
                            finnishDialogue = obj.optString("finnishDialogue", ""),
                            vietnameseTranslation = obj.optString("vietnameseTranslation", ""),
                            usedWords = usedList
                        )
                    )
                }
            }
        }

        val titleFi = json.optString("titleFi", "Sivu $episodeNumber")
        val titleVi = json.optString("titleVi", "Trang $episodeNumber: Cuộc phiêu lưu của Mèo Lumi")
        val englishPrompt = composeConsistent2x2Prompt(
            episodeNumber = episodeNumber,
            style = style,
            panels = panels
        )

        return ComicChapter(
            id = UUID.randomUUID().toString(),
            episodeNumber = episodeNumber,
            titleVi = titleVi,
            titleFi = titleFi,
            style = style,
            targetWords = words.map { it.finnish },
            panels = panels,
            englishImagePrompt = englishPrompt,
            recapForNextEpisode = json.optString("recapForNextEpisode", ""),
            attachedImagePath = null
        )
    }

    /**
     * Deterministically composes a rich, copy-ready English 2x2 comic page prompt
     * that locks character design, art style, 4 panel details, and strictly BLANK speech bubbles (NO TEXT).
     */
    private fun composeConsistent2x2Prompt(
        episodeNumber: Int,
        style: ComicStyle,
        panels: List<ComicPanel>
    ): String {
        val positions = listOf("Top-Left", "Top-Right", "Bottom-Left", "Bottom-Right")
        val panelsBlock = panels.take(4).mapIndexed { index, p ->
            val pos = positions.getOrElse(index) { "Panel ${p.panelNumber}" }
            """
            - Panel ${p.panelNumber} ($pos):
              * Camera Angle: ${p.cameraAngleEn}
              * Setting: ${p.settingEn}
              * Action: ${p.actionEn}
              * Expressions: ${p.expressionEn}
              * Speech Bubble: Place 1 clean, completely BLANK white comic speech bubble pointing toward the speaker (NO text inside).
            """.trimIndent()
        }.joinToString("\n\n")

        return """
            Create ONE single full-color 4-panel comic book page (Page $episodeNumber of a continuing series) laid out as a crisp, symmetrical 2x2 grid (Top-Left = Panel 1, Top-Right = Panel 2, Bottom-Left = Panel 3, Bottom-Right = Panel 4) with neat thin black panel frames and clean white gutters.

            $ORIGINAL_CHARACTER_BIBLE_EN

            ART STYLE & COLOR LOCK (keep identical across every page of the series):
            ${style.artStyleLockEn}

            STRICT NO-TEXT RULE (CRITICAL):
            Every speech bubble MUST be 100% BLANK pure white inside. Do NOT draw ANY text, letters, words, numbers, sound effects, signs, captions, or watermarks anywhere in the entire image.

            PANEL-BY-PANEL DIRECTIONS:
            $panelsBlock
        """.trimIndent()
    }

    private suspend fun streamFallbackScript(prompt: String): String {
        return withTimeout(SCRIPT_FALLBACK_TIMEOUT_MS) {
            val sb = StringBuilder()
            fallbackScriptModel.generateContentStream(prompt).collect { chunk ->
                sb.append(chunk.text.orEmpty())
            }
            sb.toString()
        }
    }

    /**
     * AI helper strictly for generating 2 fresh everyday Finnish examples and a concise weakness tip
     * for a flashcard (never decides review intervals or schedule).
     */
    suspend fun generateFlashcardExamplesAndTip(
        word: SavedWord,
        frequentlyForgottenWords: List<SavedWord>,
        level: CefrLevel
    ): FlashcardAiInsight {
        val weakContext = if (frequentlyForgottenWords.isNotEmpty()) {
            "Một số từ người học hay quên gần đây: " +
                frequentlyForgottenWords.take(6).joinToString(", ") { "${it.finnish} (${it.vietnamese})" }
        } else {
            "Người học đang ôn đều đặn trình độ ${level.code}."
        }

        val prompt = """
            Từ mục tiêu tiếng Phần Lan: "${word.finnish}"
            Nghĩa tiếng Việt: "${word.vietnamese}"
            Loại từ / biến cách: "${word.wordType} ${word.keyForms}".
            Trình độ: ${level.code}.
            $weakContext

            Hãy tạo đúng 2 câu ví dụ tiếng Phần Lan tự nhiên hằng ngày (kèm dịch tiếng Việt ngắn gọn) sử dụng từ "${word.finnish}", và 1 mẹo ngắn gọn (1-2 câu tiếng Việt) chỉ ra điểm dễ sai (K-P-T, cách/rektio, dễ nhầm nghĩa) giúp nhớ lâu.
        """.trimIndent()

        val jsonStr = if (openRouterClient?.isEnabledForOtherFeatures() == true) {
            openRouterClient.completeJson(
                systemPrompt = "Bạn là trợ lý ôn thẻ từ vựng tiếng Phần Lan cho người Việt.",
                userPrompt = """
                    $prompt

                    Trả về JSON đúng cấu trúc:
                    {
                      "examples": [
                        { "finnish": "Câu ví dụ 1", "vietnamese": "Dịch Việt 1" },
                        { "finnish": "Câu ví dụ 2", "vietnamese": "Dịch Việt 2" }
                      ],
                      "weaknessTipVi": "1-2 câu mẹo ghi nhớ ngữ pháp tiếng Việt"
                    }
                """.trimIndent(),
                maxTokens = 1024,
                timeoutMs = HELPER_TIMEOUT_MS
            )
        } else {
            withTimeout(HELPER_TIMEOUT_MS) {
                val sb = StringBuilder()
                flashcardCoachModel.generateContentStream(prompt).collect { chunk ->
                    sb.append(chunk.text.orEmpty())
                }
                sb.toString()
            }
        }

        val json = JSONObject(jsonStr)
        val arr = json.optJSONArray("examples")
        val examples = buildList {
            if (arr != null) {
                for (i in 0 until arr.length()) {
                    val obj = arr.optJSONObject(i) ?: continue
                    val fi = obj.optString("finnish", "").trim()
                    val vi = obj.optString("vietnamese", "").trim()
                    if (fi.isNotEmpty()) add(FlashcardAiExample(fi, vi))
                }
            }
        }
        return FlashcardAiInsight(
            wordId = word.id,
            examples = examples,
            weaknessTipVi = json.optString("weaknessTipVi", "Chú ý chia đúng đuôi cách theo động từ đi kèm.")
        )
    }

    suspend fun analyzeWeaknessOverview(
        weakWords: List<SavedWord>,
        level: CefrLevel
    ): WeaknessOverview {
        val listText = weakWords.take(15).joinToString("\n") {
            "- ${it.finnish} (${it.vietnamese}) ${it.keyForms}"
        }
        val prompt = """
            Người học tiếng Phần Lan trình độ ${level.code} hay quên những từ sau:
            $listText

            Hãy nhận xét ngắn gọn điểm yếu chung của nhóm từ này (vd: biến âm K-P-T, đuôi partitiivi/illatiivi, động từ rektio, từ ghép dài...) và gợi ý 3 mẹo tập trung thực tế bằng tiếng Việt.
        """.trimIndent()

        val jsonStr = if (openRouterClient?.isEnabledForOtherFeatures() == true) {
            openRouterClient.completeJson(
                systemPrompt = "Bạn là cố vấn học tiếng Phần Lan cho người Việt.",
                userPrompt = """
                    $prompt

                    Trả về JSON đúng cấu trúc:
                    {
                      "summaryVi": "1-2 câu chẩn đoán điểm yếu chung bằng tiếng Việt",
                      "focusPoints": ["Mẹo tập trung 1", "Mẹo tập trung 2", "Mẹo tập trung 3"]
                    }
                """.trimIndent(),
                maxTokens = 1024,
                timeoutMs = HELPER_TIMEOUT_MS
            )
        } else {
            withTimeout(HELPER_TIMEOUT_MS) {
                val sb = StringBuilder()
                weaknessOverviewModel.generateContentStream(prompt).collect { chunk ->
                    sb.append(chunk.text.orEmpty())
                }
                sb.toString()
            }
        }

        val json = JSONObject(jsonStr)
        val arr = json.optJSONArray("focusPoints")
        val points = buildList {
            if (arr != null) {
                for (i in 0 until arr.length()) {
                    val p = arr.optString(i, "").trim()
                    if (p.isNotEmpty()) add(p)
                }
            }
        }
        return WeaknessOverview(
            summaryVi = json.optString("summaryVi", "Bạn nên chú ý gốc từ và đuôi biến cách khi ôn lại các từ này."),
            focusPoints = points
        )
    }

    /**
     * AI auto-translates and enriches a batch of Finnish words (typed manually or imported from `.txt`)
     * with Vietnamese meaning, wordType, keyForms, spokenForm, exampleSentence, and grammar notes.
     * Routes to OpenRouter BYOK when enabled for other features, otherwise Firebase AI Logic Gemini.
     */
    suspend fun enrichVocabularyBatch(
        entries: List<RawVocabImportEntry>,
        level: CefrLevel
    ): List<EnrichedWordDraft> {
        if (entries.isEmpty()) return emptyList()

        val numberedList = entries.mapIndexed { idx, entry ->
            if (entry.vietnameseHint.isNotBlank()) {
                "${idx + 1}. ${entry.finnish} (gợi ý nghĩa: ${entry.vietnameseHint})"
            } else {
                "${idx + 1}. ${entry.finnish}"
            }
        }.joinToString("\n")

        val prompt = """
            Trình độ học viên: ${level.code} (${level.titleVi}).
            Hãy dịch và hoàn thiện thẻ từ vựng cho TẤT CẢ ${entries.size} từ/cụm tiếng Phần Lan sau (không bỏ sót từ nào, mỗi trường ngắn gọn súc tích):
            $numberedList

            Yêu cầu cho từng từ:
            - finnish: dạng gốc chuẩn từ điển (perusmuoto) hoặc giữ đúng cụm từ nếu là cụm cố định.
            - vietnamese: nghĩa tiếng Việt chuẩn, dễ hiểu (ưu tiên giữ đúng ý nếu người dùng có gợi ý nghĩa).
            - wordType: Danh từ / Động từ / Tính từ / Trạng từ / Cụm từ...
            - keyForms: các dạng biến cách cốt lõi (vd danh từ: Genetiivi · Partitiivi · Số nhiều; động từ: Loại động từ · ngôi 1 hiện tại · quá khứ).
            - spokenForm: dạng puhekieli phổ biến nếu có, không thì để "".
            - exampleSentence: 1 câu ví dụ tiếng Phần Lan tự nhiên kèm dịch tiếng Việt trong ngoặc.
            - notes: 1 mẹo ngắn gọn về K-P-T / rektio / cách dùng (hoặc "").
        """.trimIndent()

        val jsonStr = if (openRouterClient?.isEnabledForOtherFeatures() == true) {
            openRouterClient.completeJson(
                systemPrompt = "Bạn là từ điển & gia sư tiếng Phần Lan cho người Việt. Dịch chính xác, ngắn gọn, đầy đủ ví dụ và biến cách.",
                userPrompt = """
                    $prompt

                    Trả về ĐÚNG 1 JSON object theo cấu trúc:
                    {
                      "words": [
                        {
                          "finnish": "revontuli",
                          "vietnamese": "cực quang",
                          "wordType": "Danh từ",
                          "keyForms": "revontulet (số nhiều) · Genetiivi: revontulen · Partitiivi: revontulta",
                          "spokenForm": "",
                          "exampleSentence": "Revontulet valaisevat talvitaivasta. (Cực quang thắp sáng bầu trời mùa đông.)",
                          "notes": "Thường dùng ở số nhiều 'revontulet'."
                        }
                      ]
                    }
                """.trimIndent(),
                maxTokens = 6144,
                timeoutMs = 65_000L
            )
        } else {
            try {
                withTimeout(45_000L) {
                    val sb = StringBuilder()
                    primaryVocabEnrichModel.generateContentStream(prompt).collect { chunk ->
                        sb.append(chunk.text.orEmpty())
                    }
                    val s = sb.toString()
                    JSONObject(s)
                    s
                }
            } catch (e: TimeoutCancellationException) {
                currentCoroutineContext().ensureActive()
                streamFallbackVocabEnrich(prompt)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Throwable) {
                if (!isTransient(e)) throw e
                Log.w(TAG, "Primary vocab enrich failed transiently, switching to fallback", e)
                streamFallbackVocabEnrich(prompt)
            }
        }

        val json = JSONObject(jsonStr)
        val arr = json.optJSONArray("words")
        val enriched = mutableListOf<EnrichedWordDraft>()
        if (arr != null) {
            for (i in 0 until arr.length()) {
                val obj = arr.optJSONObject(i) ?: continue
                val fi = obj.optString("finnish", "").trim()
                val vi = obj.optString("vietnamese", "").trim()
                if (fi.isNotEmpty() && vi.isNotEmpty()) {
                    enriched.add(
                        EnrichedWordDraft(
                            finnish = fi,
                            vietnamese = vi,
                            wordType = obj.optString("wordType", "").trim(),
                            keyForms = obj.optString("keyForms", "").trim(),
                            spokenForm = obj.optString("spokenForm", "").trim(),
                            exampleSentence = obj.optString("exampleSentence", "").trim(),
                            notes = obj.optString("notes", "").trim()
                        )
                    )
                }
            }
        }
        return enriched
    }

    private suspend fun streamFallbackVocabEnrich(prompt: String): String =
        withTimeout(45_000L) {
            val sb = StringBuilder()
            fallbackVocabEnrichModel.generateContentStream(prompt).collect { chunk ->
                sb.append(chunk.text.orEmpty())
            }
            val s = sb.toString()
            JSONObject(s)
            s
        }
}
