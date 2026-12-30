package com.example.data

import android.util.Log
import com.example.model.PracticeCategory
import com.example.model.PracticeDrillSession
import com.example.model.PracticeQuestion
import com.example.model.PracticeQuestionMode
import com.example.model.QuestionKind
import com.example.model.ReadingPassageLesson
import com.example.model.ReadingQuestion
import com.example.model.ReadingTopic
import com.example.model.ReadingVocabItem
import com.example.model.WeaknessItem
import com.google.firebase.Firebase
import com.google.firebase.ai.GenerativeModel
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.Content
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

private const val TAG_PR_AI = "PracticeService"
private const val PR_PRIMARY_MODEL = "gemini-3.5-flash-lite"
private const val PR_FALLBACK_MODEL = "gemini-4-hydrogen"

private const val PR_PRIMARY_TIMEOUT_MS = 32_000L
private const val PR_FALLBACK_TIMEOUT_MS = 35_000L
private const val SHARED_POOL_SLOTS = 3

class PracticeService(
    private val sharedCache: SharedAiCacheRepository? = null,
    private val openRouterClient: OpenRouterClient? = null
) {
    private val slotCounters = java.util.concurrent.ConcurrentHashMap<String, Int>()

    private fun nextSlot(bucketKey: String): Int {
        val current = slotCounters.getOrDefault(bucketKey, 0)
        slotCounters[bucketKey] = (current + 1) % SHARED_POOL_SLOTS
        return current
    }

    private val drillSchema: Schema = Schema.obj(
        properties = mapOf(
            "questions" to Schema.array(
                items = Schema.obj(
                    properties = mapOf(
                        "category" to Schema.enumeration(
                            values = listOf("REKTIO", "KPT", "PARTICIPLES", "PASSIVE"),
                            description = "Exact grammar category tested by this question."
                        ),
                        "kind" to Schema.enumeration(
                            values = listOf("MCQ", "FILL_BLANK"),
                            description = "MCQ (4 multiple choice options) or FILL_BLANK (learner types the exact Finnish word/form)."
                        ),
                        "promptFi" to Schema.string(
                            description = "Natural Finnish sentence with a clear blank '____' where the target form belongs."
                        ),
                        "promptViHint" to Schema.string(
                            description = "Natural Vietnamese translation of the complete sentence (so learner knows intended meaning)."
                        ),
                        "baseCue" to Schema.string(
                            description = "Base dictionary word(s) / tense cue in parentheses needed to form the blank (REQUIRED for FILL_BLANK, e.g., '(kahvi)', '(nukkua, minä)', '(puhua, passiivi preesens)', '(lukea, -nut)')."
                        ),
                        "options" to Schema.array(
                            items = Schema.string(description = "One Finnish choice."),
                            description = "Exactly 4 distinct Finnish choices for MCQ (must include correctAnswer); empty array [] for FILL_BLANK."
                        ),
                        "correctAnswer" to Schema.string(
                            description = "Exact single correct Finnish word or short phrase that fills '____'."
                        ),
                        "acceptedAnswers" to Schema.array(
                            items = Schema.string(description = "Alternative valid Finnish spelling/form if any."),
                            description = "Optional extra valid forms for FILL_BLANK (can be empty)."
                        ),
                        "explanationVi" to Schema.string(
                            description = "Short, crystal-clear Vietnamese grammar explanation (1-2 sentences) citing the exact Finnish rule (rektio/K-P-T/participle/passive)."
                        )
                    )
                ),
                description = "Exactly 8 high-accuracy Finnish grammar practice questions."
            )
        )
    )

    private val readingSchema: Schema = Schema.obj(
        properties = mapOf(
            "titleFi" to Schema.string(description = "Natural Finnish title for the reading passage."),
            "titleVi" to Schema.string(description = "Short Vietnamese translation of the title."),
            "passageFi" to Schema.string(description = "Authentic, natural Finnish reading passage (2-3 crisp paragraphs, 130-230 words appropriate for CEFR level)."),
            "summaryVi" to Schema.string(description = "1-2 short Vietnamese sentences summarizing the main idea (hidden until user chooses to view)."),
            "keyVocab" to Schema.array(
                items = Schema.obj(
                    properties = mapOf(
                        "finnishBase" to Schema.string(description = "Dictionary base form (perusmuoto) of a key Finnish word from the passage."),
                        "vietnamese" to Schema.string(description = "Concise Vietnamese meaning in context."),
                        "noteVi" to Schema.string(description = "Very short grammar/rektio/K-P-T note.")
                    )
                ),
                description = "5-6 useful vocabulary words from the passage."
            ),
            "questions" to Schema.array(
                items = Schema.obj(
                    properties = mapOf(
                        "questionFi" to Schema.string(description = "Reading comprehension question in Finnish."),
                        "questionVi" to Schema.string(description = "Short Vietnamese translation of the question."),
                        "options" to Schema.array(
                            items = Schema.string(description = "Concise Finnish answer choice."),
                            description = "Exactly 4 answer choices with only 1 clearly correct answer."
                        ),
                        "correctIndex" to Schema.integer(description = "Zero-based index (0..3) of the single correct option."),
                        "evidenceQuoteFi" to Schema.string(description = "Exact short sentence/phrase quoted from passageFi proving the answer."),
                        "explanationVi" to Schema.string(description = "Concise Vietnamese explanation showing why the correct answer matches the passage.")
                    )
                ),
                description = "Exactly 4 reading comprehension questions testing real understanding (main idea, detail, inference)."
            )
        )
    )

    private fun buildModel(
        modelName: String,
        level: ThinkingLevel,
        schema: Schema,
        maxTokens: Int,
        systemPrompt: String
    ): GenerativeModel = Firebase.ai.generativeModel(
        modelName = modelName,
        generationConfig = generationConfig {
            responseMimeType = "application/json"
            responseSchema = schema
            maxOutputTokens = maxTokens
            thinkingConfig = thinkingConfig { thinkingLevel = level }
        },
        systemInstruction = content { text(systemPrompt) }
    )

    private val drillSystemPrompt = """
        Bạn là giáo viên ngữ pháp tiếng Phần Lan bản ngữ chuyên biên soạn bài tập chuẩn xác tuyệt đối (Rektio, K-P-T, Phân từ, Bị động) cho người Việt trình độ A2–B2.
        QUY TẮC BẮT BUỘC:
        1. MỌI đáp án tiếng Phần Lan phải CHÍNH XÁC 100% về biến cách, K-P-T (astevaihtelu), hòa âm nguyên âm (a/ä, o/ö, u/y), phân từ (-va/-vä, -nut/-nyt, -tava/-tävä, -ttu/-tty) và bị động (passiivi).
        2. Với câu MCQ: PHẢI có đúng 4 lựa chọn khác nhau, trong đó ĐÚNG 1 lựa chọn trùng khớp hoàn toàn với correctAnswer, 3 phương án nhiễu phải thực tế (lỗi người Việt hay mắc).
        3. Với câu FILL_BLANK: PHẢI có baseCue rõ ràng (từ gốc + gợi ý thì/ngôi nếu cần) để CHỈ CÓ 1 đáp án duy nhất không gây mơ hồ; options = [].
        4. Giải thích tiếng Việt ngắn gọn, dễ nhớ, đúng quy tắc ngữ pháp tiếng Phần Lan (KHÔNG bịa quy tắc).
    """.trimIndent()

    private val readingSystemPrompt = """
        Bạn là giáo viên luyện thi YKI tiếng Phần Lan chuyên viết bài đọc hiểu chuẩn CEFR A2–B2 cho người Việt.
        QUY TẮC BẮT BUỘC:
        1. Viết đoạn văn tiếng Phần Lan tự nhiên, mạch lạc (2–3 đoạn ngắn, khoảng 130–220 từ), sát đời sống Phần Lan.
        2. Tạo ĐÚNG 4 câu hỏi đọc hiểu (4 lựa chọn mỗi câu, chỉ 1 đáp án đúng dựa hoàn toàn vào nội dung đoạn văn).
        3. Mỗi câu hỏi PHẢI có evidenceQuoteFi (trích đúng câu dẫn chứng trong đoạn văn) và explanationVi giải thích ngắn gọn bằng tiếng Việt.
    """.trimIndent()

    private val primaryDrillModel by lazy { buildModel(PR_PRIMARY_MODEL, ThinkingLevel.MINIMAL, drillSchema, 5120, drillSystemPrompt) }
    private val fallbackDrillModel by lazy { buildModel(PR_FALLBACK_MODEL, ThinkingLevel.LOW, drillSchema, 5120, drillSystemPrompt) }

    private val primaryReadingModel by lazy { buildModel(PR_PRIMARY_MODEL, ThinkingLevel.MINIMAL, readingSchema, 6144, readingSystemPrompt) }
    private val fallbackReadingModel by lazy { buildModel(PR_FALLBACK_MODEL, ThinkingLevel.LOW, readingSchema, 6144, readingSystemPrompt) }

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

    private suspend fun streamWithFailover(
        primary: GenerativeModel,
        fallback: GenerativeModel,
        input: Content
    ): String {
        return try {
            withTimeout(PR_PRIMARY_TIMEOUT_MS) {
                val sb = StringBuilder()
                primary.generateContentStream(input).collect { chunk ->
                    sb.append(chunk.text.orEmpty())
                }
                val s = sb.toString()
                JSONObject(s)
                s
            }
        } catch (e: TimeoutCancellationException) {
            currentCoroutineContext().ensureActive()
            streamFallback(fallback, input)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Throwable) {
            if (!isTransient(e)) throw e
            Log.w(TAG_PR_AI, "Primary Practice model failed transiently, switching to fallback", e)
            streamFallback(fallback, input)
        }
    }

    private suspend fun streamFallback(model: GenerativeModel, input: Content): String =
        withTimeout(PR_FALLBACK_TIMEOUT_MS) {
            val sb = StringBuilder()
            model.generateContentStream(input).collect { chunk ->
                sb.append(chunk.text.orEmpty())
            }
            sb.toString()
        }

    suspend fun generateTimedDrill(
        category: PracticeCategory,
        mode: PracticeQuestionMode,
        levelCode: String,
        timerSeconds: Int,
        weaknesses: List<WeaknessItem> = emptyList()
    ): PracticeDrillSession {
        val level = levelCode.uppercase().takeIf { it in setOf("A1", "A2", "B1", "B2") } ?: "B1"
        val modeInstruction = when (mode) {
            PracticeQuestionMode.MIXED -> "Tạo 4 câu MCQ (trắc nghiệm 4 đáp án) và 4 câu FILL_BLANK (điền từ vào chỗ trống)."
            PracticeQuestionMode.MCQ_ONLY -> "Tạo cả 8 câu đều là MCQ (trắc nghiệm 4 đáp án)."
            PracticeQuestionMode.FILL_ONLY -> "Tạo cả 8 câu đều là FILL_BLANK (điền từ vào chỗ trống, có baseCue rõ ràng)."
        }

        val weaknessContext = if (category == PracticeCategory.WEAKNESS_FOCUS && weaknesses.isNotEmpty()) {
            val topList = weaknesses.take(8).joinToString("\n") { w ->
                "- [${w.category.labelVi}] Đã sai '${w.userWrongAnswer}' (đúng: '${w.correctAnswer}') trong: ${w.promptFi}"
            }
            """
            Tập trung tạo câu mới (tương tự về quy tắc nhưng đổi ngữ cảnh) để luyện đúng các điểm yếu sau của học viên:
            $topList
            """.trimIndent()
        } else {
            category.promptGuidance
        }

        val input = content {
            text(
                """
                Tạo bộ ĐÚNG 8 câu bài tập ngữ pháp tiếng Phần Lan (trình độ $level):
                - Chuyên đề: ${category.labelVi} — $weaknessContext
                - Dạng câu hỏi: $modeInstruction
                - Đảm bảo 100% đúng chính tả tiếng Phần Lan (ä/ö/y, K-P-T, rektio, phân từ, bị động) và giải thích tiếng Việt ngắn gọn dễ hiểu.
                """.trimIndent()
            )
        }

        val cacheKey = if (category != PracticeCategory.WEAKNESS_FOCUS) {
            val slot = nextSlot("drill_${level}_${category.code}_${mode.name}")
            SharedAiCacheKey.forPracticeDrill(category.code, mode.name, level, slot)
        } else {
            null
        }
        val cachedJson = cacheKey?.let { sharedCache?.getJson(it) }
        val jsonStr = if (!cachedJson.isNullOrBlank()) {
            cachedJson
        } else {
            val freshJson = if (openRouterClient?.isEnabledForOtherFeatures() == true) {
                val orPrompt = """
                    Tạo bộ ĐÚNG 8 câu bài tập ngữ pháp tiếng Phần Lan (trình độ $level):
                    - Chuyên đề: ${category.labelVi} — $weaknessContext
                    - Dạng câu hỏi: $modeInstruction
                    Trả về JSON đúng cấu trúc:
                    {
                      "questions": [
                        {
                          "category": "REKTIO hoặc KPT hoặc PARTICIPLES hoặc PASSIVE",
                          "kind": "MCQ hoặc FILL_BLANK",
                          "promptFi": "Câu tiếng Phần Lan có chỗ trống ____",
                          "promptViHint": "Nghĩa tiếng Việt của cả câu",
                          "baseCue": "(từ gốc + gợi ý thì/ngôi cho FILL_BLANK)",
                          "options": ["đáp án 1", "đáp án 2", "đáp án 3", "đáp án 4"],
                          "correctAnswer": "đáp án đúng duy nhất",
                          "acceptedAnswers": [],
                          "explanationVi": "Giải thích quy tắc tiếng Việt ngắn gọn"
                        }
                      ]
                    }
                """.trimIndent()
                openRouterClient.completeJson(
                    systemPrompt = drillSystemPrompt,
                    userPrompt = orPrompt,
                    maxTokens = 4096,
                    timeoutMs = 50_000L
                )
            } else {
                streamWithFailover(primaryDrillModel, fallbackDrillModel, input)
            }
            if (cacheKey != null) {
                sharedCache?.putJson(
                    cacheKey = cacheKey,
                    kind = SharedAiCacheKind.PRACTICE_DRILL,
                    levelCode = level,
                    payloadJson = freshJson
                )
            }
            freshJson
        }
        val json = JSONObject(jsonStr)
        val arr = json.optJSONArray("questions")
        val parsed = buildList {
            if (arr != null) {
                for (i in 0 until arr.length()) {
                    val obj = arr.optJSONObject(i) ?: continue
                    val promptFi = obj.optString("promptFi", "").trim()
                    val correct = obj.optString("correctAnswer", "").trim()
                    if (promptFi.isEmpty() || correct.isEmpty()) continue

                    var kind = QuestionKind.fromCode(obj.optString("kind", "MCQ"))
                    val rawOpts = buildList {
                        val oArr = obj.optJSONArray("options")
                        if (oArr != null) {
                            for (j in 0 until oArr.length()) {
                                val s = oArr.optString(j, "").trim()
                                if (s.isNotEmpty()) add(s)
                            }
                        }
                    }.distinct()

                    val finalOptions = if (kind == QuestionKind.MCQ) {
                        if (rawOpts.size < 2) {
                            kind = QuestionKind.FILL_BLANK
                            emptyList()
                        } else if (rawOpts.any { it.equals(correct, ignoreCase = true) }) {
                            rawOpts
                        } else {
                            (rawOpts.take(3) + correct).shuffled()
                        }
                    } else {
                        emptyList()
                    }

                    val accepted = buildList {
                        val aArr = obj.optJSONArray("acceptedAnswers")
                        if (aArr != null) {
                            for (j in 0 until aArr.length()) {
                                val s = aArr.optString(j, "").trim()
                                if (s.isNotEmpty()) add(s)
                            }
                        }
                    }

                    add(
                        PracticeQuestion(
                            id = "pq_${i}_${UUID.randomUUID().toString().take(6)}",
                            category = PracticeCategory.fromCode(obj.optString("category", category.code)),
                            kind = kind,
                            promptFi = promptFi,
                            promptViHint = obj.optString("promptViHint", "").trim(),
                            baseCue = obj.optString("baseCue", "").trim(),
                            options = finalOptions,
                            correctAnswer = correct,
                            acceptedAnswers = accepted,
                            explanationVi = obj.optString("explanationVi", "").trim()
                        )
                    )
                }
            }
        }

        if (parsed.isEmpty()) {
            throw JSONException("No practice questions generated")
        }

        return PracticeDrillSession(
            id = "pr_${System.currentTimeMillis()}_${UUID.randomUUID().toString().take(5)}",
            levelCode = level,
            requestedCategory = category,
            mode = mode,
            timerTotalSeconds = timerSeconds,
            questions = parsed
        )
    }

    suspend fun generateReadingPassage(
        topic: ReadingTopic,
        customTopic: String,
        levelCode: String
    ): ReadingPassageLesson {
        val level = levelCode.uppercase().takeIf { it in setOf("A1", "A2", "B1", "B2") } ?: "B1"
        val cleanCustom = customTopic.trim()
        val scenario = if (cleanCustom.isNotEmpty()) {
            "Custom everyday topic in Finland: \"$cleanCustom\""
        } else {
            topic.promptTopic
        }

        val input = content {
            text(
                """
                Tạo 1 bài Đọc hiểu tiếng Phần Lan chuẩn trình độ $level:
                - Chủ đề: $scenario
                - Đoạn văn tiếng Phần Lan 2–3 đoạn rõ ràng (130–220 từ), kèm 5–6 từ vựng trọng tâm (perusmuoto + nghĩa Việt) và ĐÚNG 4 câu hỏi đọc hiểu (4 lựa chọn/câu + trích dẫn câu dẫn chứng + giải thích tiếng Việt).
                """.trimIndent()
            )
        }

        val cacheKey = if (cleanCustom.isEmpty()) {
            val slot = nextSlot("reading_${level}_${topic.id}")
            SharedAiCacheKey.forReadingPassage(topic.id, level, slot)
        } else {
            null
        }
        val cachedJson = cacheKey?.let { sharedCache?.getJson(it) }
        val jsonStr = if (!cachedJson.isNullOrBlank()) {
            cachedJson
        } else {
            val freshJson = if (openRouterClient?.isEnabledForOtherFeatures() == true) {
                val orPrompt = """
                    Tạo 1 bài Đọc hiểu tiếng Phần Lan chuẩn trình độ $level:
                    - Chủ đề: $scenario
                    Trả về JSON đúng cấu trúc:
                    {
                      "titleFi": "Tiêu đề tiếng Phần Lan",
                      "titleVi": "Tiêu đề tiếng Việt",
                      "passageFi": "Đoạn văn tiếng Phần Lan 2-3 đoạn (130-220 từ)",
                      "summaryVi": "Tóm tắt 1-2 câu tiếng Việt",
                      "keyVocab": [
                        { "finnishBase": "từ gốc", "vietnamese": "nghĩa Việt", "noteVi": "ghi chú ngắn" }
                      ],
                      "questions": [
                        {
                          "questionFi": "Câu hỏi tiếng Phần Lan",
                          "questionVi": "Dịch câu hỏi tiếng Việt",
                          "options": ["A", "B", "C", "D"],
                          "correctIndex": 0,
                          "evidenceQuoteFi": "Câu trích dẫn từ bài đọc",
                          "explanationVi": "Giải thích ngắn bằng tiếng Việt"
                        }
                      ]
                    }
                """.trimIndent()
                openRouterClient.completeJson(
                    systemPrompt = readingSystemPrompt,
                    userPrompt = orPrompt,
                    maxTokens = 4096,
                    timeoutMs = 50_000L
                )
            } else {
                streamWithFailover(primaryReadingModel, fallbackReadingModel, input)
            }
            if (cacheKey != null) {
                sharedCache?.putJson(
                    cacheKey = cacheKey,
                    kind = SharedAiCacheKind.READING_PASSAGE,
                    levelCode = level,
                    payloadJson = freshJson
                )
            }
            freshJson
        }
        val json = JSONObject(jsonStr)
        val passageFi = json.optString("passageFi", "").trim()
        if (passageFi.isEmpty()) {
            throw JSONException("Generated reading passage is empty")
        }

        val vocabArr = json.optJSONArray("keyVocab")
        val vocab = buildList {
            if (vocabArr != null) {
                for (i in 0 until vocabArr.length()) {
                    val vObj = vocabArr.optJSONObject(i) ?: continue
                    val base = vObj.optString("finnishBase", "").trim()
                    if (base.isNotEmpty()) {
                        add(
                            ReadingVocabItem(
                                finnishBase = base,
                                vietnamese = vObj.optString("vietnamese", "").trim(),
                                noteVi = vObj.optString("noteVi", "").trim()
                            )
                        )
                    }
                }
            }
        }

        val qArr = json.optJSONArray("questions")
        val questions = buildList {
            if (qArr != null) {
                for (i in 0 until qArr.length()) {
                    val qObj = qArr.optJSONObject(i) ?: continue
                    val optsArr = qObj.optJSONArray("options")
                    val opts = buildList {
                        if (optsArr != null) {
                            for (j in 0 until optsArr.length()) {
                                val s = optsArr.optString(j, "").trim()
                                if (s.isNotEmpty()) add(s)
                            }
                        }
                    }
                    if (opts.size >= 2) {
                        add(
                            ReadingQuestion(
                                id = "rq_${i}_${UUID.randomUUID().toString().take(6)}",
                                questionFi = qObj.optString("questionFi", "").trim(),
                                questionVi = qObj.optString("questionVi", "").trim(),
                                options = opts,
                                correctIndex = qObj.optInt("correctIndex", 0).coerceIn(0, opts.lastIndex),
                                evidenceQuoteFi = qObj.optString("evidenceQuoteFi", "").trim(),
                                explanationVi = qObj.optString("explanationVi", "").trim()
                            )
                        )
                    }
                }
            }
        }

        return ReadingPassageLesson(
            id = "rd_${System.currentTimeMillis()}_${UUID.randomUUID().toString().take(5)}",
            levelCode = level,
            topicId = if (cleanCustom.isNotEmpty()) "custom" else topic.id,
            titleFi = json.optString("titleFi", topic.titleVi).ifBlank { topic.titleVi },
            titleVi = json.optString("titleVi", cleanCustom.ifBlank { topic.titleVi }).ifBlank { topic.titleVi },
            passageFi = passageFi,
            summaryVi = json.optString("summaryVi", "").trim(),
            keyVocab = vocab,
            questions = questions
        )
    }
}
