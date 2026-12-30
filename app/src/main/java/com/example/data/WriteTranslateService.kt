package com.example.data

import android.util.Log
import com.example.model.GrammarErrorType
import com.example.model.SentenceTranslationGrade
import com.example.model.TranslationDrillItem
import com.example.model.TranslationDrillSet
import com.example.model.WriteTopic
import com.example.model.WritingErrorItem
import com.example.model.WritingFormat
import com.example.model.WritingPromptTask
import com.example.model.WritingSubmissionGrade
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
import org.json.JSONArray
import org.json.JSONException
import org.json.JSONObject
import java.io.IOException
import java.util.UUID

private const val TAG_WT_AI = "WriteTranslateService"
private const val WT_PRIMARY_MODEL = "gemini-3.5-flash-lite"
private const val WT_FALLBACK_MODEL = "gemini-4-hydrogen"

private const val WT_PRIMARY_TIMEOUT_MS = 30_000L
private const val WT_FALLBACK_TIMEOUT_MS = 32_000L
private const val WT_SHARED_POOL_SLOTS = 3

class WriteTranslateService(
    private val sharedCache: SharedAiCacheRepository? = null,
    private val openRouterClient: OpenRouterClient? = null
) {
    private val slotCounters = java.util.concurrent.ConcurrentHashMap<String, Int>()

    private fun nextSlot(bucketKey: String): Int {
        val current = slotCounters.getOrDefault(bucketKey, 0)
        slotCounters[bucketKey] = (current + 1) % WT_SHARED_POOL_SLOTS
        return current
    }

    private val errorItemSchema: Schema = Schema.obj(
        properties = mapOf(
            "category" to Schema.enumeration(
                values = listOf("CASE", "KPT", "REKTIO", "WORD_ORDER", "VERB_TENSE", "VOCAB_SPELLING"),
                description = "Exact grammar error category: CASE (biến cách/sijamuodot), KPT (astevaihtelu K-P-T), REKTIO (verb/adj government case), WORD_ORDER (trật tự từ), VERB_TENSE (chia động từ/thì), VOCAB_SPELLING (từ vựng/chính tả)."
            ),
            "wrongFragment" to Schema.string(
                description = "Exact substring copied verbatim from the learner's Finnish text where the error occurs (so the app can highlight it inline)."
            ),
            "correction" to Schema.string(
                description = "Exact corrected Finnish word or short phrase."
            ),
            "explanationVi" to Schema.string(
                description = "Short, crystal-clear Vietnamese explanation of WHY it is wrong and what Finnish rule applies."
            )
        )
    )

    private val drillSetSchema: Schema = Schema.obj(
        properties = mapOf(
            "titleVi" to Schema.string(description = "Short natural Vietnamese title for this 5-sentence translation drill."),
            "items" to Schema.array(
                items = Schema.obj(
                    properties = mapOf(
                        "index" to Schema.integer(description = "Sentence number from 1 (easiest) to 5 (hardest)."),
                        "difficultyLabelVi" to Schema.string(description = "Short difficulty label: 'Dễ', 'Cơ bản', 'Trung bình', 'Khá khó', or 'Khó'."),
                        "vietnameseSentence" to Schema.string(description = "Natural everyday Vietnamese sentence to translate into Finnish."),
                        "hintVi" to Schema.string(description = "Short helpful vocabulary/base-form hint in Vietnamese without giving away the full conjugated answer."),
                        "focusGrammarVi" to Schema.string(description = "1 short tag naming the key Finnish grammar tested (e.g., 'Partitiivi + K-P-T', 'Rektio tykätä + -sta', 'Trật tự từ + Mệnh đề phụ').")
                    )
                ),
                description = "Exactly 5 Vietnamese sentences strictly ordered from easiest (1) to hardest (5)."
            )
        )
    )

    private val sentenceGradeSchema: Schema = Schema.obj(
        properties = mapOf(
            "scoreOutOf10" to Schema.integer(description = "Fair score from 0 to 10."),
            "correctedFinnish" to Schema.string(description = "Accurate, natural standard written Finnish (Kirjakieli) sentence."),
            "naturalPuhekieli" to Schema.string(description = "Natural everyday spoken Finnish (Puhekieli) version if applicable."),
            "errors" to Schema.array(
                items = errorItemSchema,
                description = "Every distinct error in the learner's translation (empty ONLY if the sentence is fully correct and natural)."
            ),
            "summaryVi" to Schema.string(description = "1-2 short Vietnamese sentences summarizing what was good and the key fix.")
        )
    )

    private val writingPromptSchema: Schema = Schema.obj(
        properties = mapOf(
            "titleVi" to Schema.string(description = "Short Vietnamese title of the writing task."),
            "instructionVi" to Schema.string(description = "Clear 2-sentence Vietnamese scenario explaining who the learner is writing to and why."),
            "requiredPointsVi" to Schema.array(
                items = Schema.string(description = "1 concrete content point the learner must include."),
                description = "Exactly 3 bullet points to cover in the message/email/paragraph."
            ),
            "usefulPhrasesFi" to Schema.array(
                items = Schema.string(description = "Useful Finnish starter phrase with short Vietnamese gloss in parentheses."),
                description = "3-4 helpful Finnish expressions suitable for this format and CEFR level."
            )
        )
    )

    private val writingGradeSchema: Schema = Schema.obj(
        properties = mapOf(
            "overallScore" to Schema.integer(description = "Overall score from 0 to 100."),
            "caseGrammarScore" to Schema.integer(description = "Score 0..100 for Finnish cases (biến cách / sijamuodot) & noun/adjective agreement."),
            "kptSpellingScore" to Schema.integer(description = "Score 0..100 for K-P-T consonant gradation & spelling."),
            "rektioVocabScore" to Schema.integer(description = "Score 0..100 for Rektio & natural vocabulary."),
            "wordOrderFlowScore" to Schema.integer(description = "Score 0..100 for Finnish word order (trật tự từ), tone, and coherence."),
            "errors" to Schema.array(
                items = errorItemSchema,
                description = "Detailed list of every grammar/case/K-P-T/rektio/word-order error found in the learner's text, each with verbatim wrongFragment from the learner's text."
            ),
            "correctedTextFi" to Schema.string(description = "Full corrected and polished Finnish text preserving the learner's meaning."),
            "naturalAlternativeFi" to Schema.string(description = "Optional even more idiomatic Finnish phrasing (or natural Puhekieli version for a casual message)."),
            "coachFeedbackVi" to Schema.string(description = "2-3 concise Vietnamese sentences explaining main strengths and the top 1-2 error patterns to improve.")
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
        Bạn là giáo viên tiếng Phần Lan bản ngữ thiết kế bài tập dịch Việt → Phần Lan cho người Việt.
        QUY TẮC BẮT BUỘC:
        1. Tạo ĐÚNG 5 câu tiếng Việt đời sống tự nhiên, sắp xếp độ khó tăng dần rõ rệt từ Câu 1 (Dễ) → Câu 5 (Khó) phù hợp trình độ CEFR yêu cầu.
        2. 5 câu phải lồng ghép tự nhiên các điểm ngữ pháp cốt lõi tiếng Phần Lan: Biến cách (partitiivi, genetiivi, paikallissijat), K-P-T (astevaihtelu), Rektio và Trật tự từ.
        3. Gợi ý (hintVi) chỉ nêu 2–3 từ gốc (perusmuoto) hữu ích, KHÔNG viết sẵn câu đáp án đã chia.
    """.trimIndent()

    private val graderSystemPrompt = """
        Bạn là giám khảo YKI tiếng Phần Lan chuyên chấm bài viết và dịch Việt → Phần Lan cho người Việt.
        QUY TẮC BẮT BUỘC:
        1. Soi kỹ và phân loại CHÍNH XÁC từng lỗi theo đúng 6 nhãn:
           - CASE: lỗi biến cách (partitiivi, genetiivi, illatiivi, inessiivi, adessiivi, allatiivi, t-monikko...)
           - KPT: lỗi biến đổi phụ âm K-P-T (astevaihtelu)
           - REKTIO: dùng sai cách đi kèm động từ/tính từ (vd: tykätä + -sta, odottaa + partitiivi, tutustua + -Vn...)
           - WORD_ORDER: sai trật tự từ tiếng Phần Lan (đảo ngữ, vị trí trạng ngữ, phủ định ei, câu hỏi...)
           - VERB_TENSE: sai chia ngôi động từ, phủ định, quá khứ/hiện tại hoàn thành, bị động
           - VOCAB_SPELLING: sai từ vựng, hòa âm nguyên âm (ä/ö/y), thiếu nguyên âm/phụ âm đôi
        2. Trường wrongFragment PHẢI trích NGUYÊN VĂN đoạn chữ sai từ bài làm của học viên để app gạch chân đánh dấu đúng chỗ.
        3. Giải thích tiếng Việt ngắn gọn, trực diện, không lan man.
        4. Luôn đưa câu/đoạn tiếng Phần Lan ĐÚNG và tự nhiên. Nếu học viên viết đúng hoàn toàn thì chấm điểm cao (9–10 hoặc 90–100) và để mảng errors rỗng, không bới móc lỗi giả.
    """.trimIndent()

    private val promptTaskSystemPrompt = """
        Bạn là giáo viên tiếng Phần Lan tạo đề luyện viết thực tế (Tin nhắn / Email / Đoạn văn) theo đời sống tại Phần Lan (trình độ A2–B2).
        Tạo đề rõ ràng bằng tiếng Việt gồm bối cảnh + đúng 3 ý bắt buộc phải nhắc tới + 3–4 cụm mở đầu tiếng Phần Lan hữu ích.
    """.trimIndent()

    private val primaryDrillModel by lazy { buildModel(WT_PRIMARY_MODEL, ThinkingLevel.MINIMAL, drillSetSchema, 3072, drillSystemPrompt) }
    private val fallbackDrillModel by lazy { buildModel(WT_FALLBACK_MODEL, ThinkingLevel.LOW, drillSetSchema, 3072, drillSystemPrompt) }

    private val primarySentGradeModel by lazy { buildModel(WT_PRIMARY_MODEL, ThinkingLevel.MINIMAL, sentenceGradeSchema, 2048, graderSystemPrompt) }
    private val fallbackSentGradeModel by lazy { buildModel(WT_FALLBACK_MODEL, ThinkingLevel.LOW, sentenceGradeSchema, 2048, graderSystemPrompt) }

    private val primaryPromptModel by lazy { buildModel(WT_PRIMARY_MODEL, ThinkingLevel.MINIMAL, writingPromptSchema, 2048, promptTaskSystemPrompt) }
    private val fallbackPromptModel by lazy { buildModel(WT_FALLBACK_MODEL, ThinkingLevel.LOW, writingPromptSchema, 2048, promptTaskSystemPrompt) }

    private val primaryWritingGradeModel by lazy { buildModel(WT_PRIMARY_MODEL, ThinkingLevel.MINIMAL, writingGradeSchema, 4096, graderSystemPrompt) }
    private val fallbackWritingGradeModel by lazy { buildModel(WT_FALLBACK_MODEL, ThinkingLevel.LOW, writingGradeSchema, 4096, graderSystemPrompt) }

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
            withTimeout(WT_PRIMARY_TIMEOUT_MS) {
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
            Log.w(TAG_WT_AI, "Primary WriteTranslate model failed transiently, switching to fallback", e)
            streamFallback(fallback, input)
        }
    }

    private suspend fun streamFallback(model: GenerativeModel, input: Content): String =
        withTimeout(WT_FALLBACK_TIMEOUT_MS) {
            val sb = StringBuilder()
            model.generateContentStream(input).collect { chunk ->
                sb.append(chunk.text.orEmpty())
            }
            sb.toString()
        }

    suspend fun generate5SentenceDrill(
        topic: WriteTopic,
        customTopic: String,
        levelCode: String
    ): TranslationDrillSet {
        val level = levelCode.uppercase().takeIf { it in setOf("A1", "A2", "B1", "B2") } ?: "B1"
        val cleanCustom = customTopic.trim()
        val topicDesc = if (cleanCustom.isNotEmpty()) {
            "Custom topic requested by learner: \"$cleanCustom\""
        } else {
            topic.promptTopic
        }

        val input = content {
            text(
                """
                Tạo bộ ĐÚNG 5 câu dịch Việt → Phần Lan sắp xếp từ DỄ (câu 1) đến KHÓ (câu 5):
                - Trình độ CEFR: $level
                - Chủ đề: $topicDesc
                - Độ khó tăng dần: Câu 1 (Dễ) → Câu 2 (Cơ bản) → Câu 3 (Trung bình) → Câu 4 (Khá khó) → Câu 5 (Khó).
                """.trimIndent()
            )
        }

        val cacheKey = if (cleanCustom.isEmpty()) {
            val slot = nextSlot("translate_${level}_${topic.id}")
            SharedAiCacheKey.forTranslateDrill(topic.id, level, slot)
        } else {
            null
        }
        val cachedJson = cacheKey?.let { sharedCache?.getJson(it) }
        val jsonStr = if (!cachedJson.isNullOrBlank()) {
            cachedJson
        } else {
            val freshJson = if (openRouterClient?.isEnabledForOtherFeatures() == true) {
                val orPrompt = """
                    Tạo bộ ĐÚNG 5 câu dịch Việt → Phần Lan sắp xếp từ DỄ (câu 1) đến KHÓ (câu 5):
                    - Trình độ CEFR: $level
                    - Chủ đề: $topicDesc
                    Trả về JSON đúng cấu trúc:
                    {
                      "titleVi": "Tiêu đề ngắn tiếng Việt",
                      "items": [
                        {
                          "index": 1,
                          "difficultyLabelVi": "Dễ",
                          "vietnameseSentence": "Câu tiếng Việt cần dịch",
                          "hintVi": "2-3 từ gốc (perusmuoto) gợi ý",
                          "focusGrammarVi": "Trọng tâm ngữ pháp"
                        }
                      ]
                    }
                """.trimIndent()
                openRouterClient.completeJson(
                    systemPrompt = drillSystemPrompt,
                    userPrompt = orPrompt,
                    maxTokens = 2500,
                    timeoutMs = 45_000L
                )
            } else {
                streamWithFailover(primaryDrillModel, fallbackDrillModel, input)
            }
            if (cacheKey != null) {
                sharedCache?.putJson(
                    cacheKey = cacheKey,
                    kind = SharedAiCacheKind.TRANSLATE_DRILL,
                    levelCode = level,
                    payloadJson = freshJson
                )
            }
            freshJson
        }
        val json = JSONObject(jsonStr)
        val arr = json.optJSONArray("items")
        val defaultLabels = listOf("Dễ", "Cơ bản", "Trung bình", "Khá khó", "Khó")
        val items = buildList {
            if (arr != null) {
                for (i in 0 until arr.length()) {
                    val obj = arr.optJSONObject(i) ?: continue
                    val vi = obj.optString("vietnameseSentence", "").trim()
                    if (vi.isNotEmpty()) {
                        add(
                            TranslationDrillItem(
                                index = (size + 1),
                                difficultyLabelVi = obj.optString("difficultyLabelVi", defaultLabels.getOrElse(size) { "Trung bình" })
                                    .ifBlank { defaultLabels.getOrElse(size) { "Trung bình" } },
                                vietnameseSentence = vi,
                                hintVi = obj.optString("hintVi", "").trim(),
                                focusGrammarVi = obj.optString("focusGrammarVi", "").trim()
                            )
                        )
                    }
                }
            }
        }.take(5)

        if (items.isEmpty()) {
            throw JSONException("No translation sentences generated")
        }

        return TranslationDrillSet(
            id = "drill_${System.currentTimeMillis()}_${UUID.randomUUID().toString().take(5)}",
            levelCode = level,
            topicId = if (cleanCustom.isNotEmpty()) "custom" else topic.id,
            titleVi = json.optString("titleVi", cleanCustom.ifBlank { topic.titleVi }).ifBlank { topic.titleVi },
            items = items
        )
    }

    suspend fun gradeSentenceTranslation(
        vietnameseSource: String,
        userFinnish: String,
        levelCode: String,
        focusGrammarVi: String
    ): SentenceTranslationGrade {
        val level = levelCode.uppercase().takeIf { it in setOf("A1", "A2", "B1", "B2") } ?: "B1"
        val input = content {
            text(
                """
                Chấm câu dịch Việt → Phần Lan (trình độ $level):
                - Câu gốc tiếng Việt: "$vietnameseSource"
                - Trọng tâm ngữ pháp: "$focusGrammarVi"
                - Bản dịch của học viên: "$userFinnish"

                Yêu cầu:
                1. Chấm điểm công tâm 0–10.
                2. Đánh dấu từng lỗi (CASE / KPT / REKTIO / WORD_ORDER / VERB_TENSE / VOCAB_SPELLING), trích nguyên văn wrongFragment từ bài học viên và giải thích ngắn gọn tiếng Việt.
                3. Đưa ra câu đúng chuẩn (correctedFinnish) và bản khẩu ngữ tự nhiên (naturalPuhekieli).
                """.trimIndent()
            )
        }

        val jsonStr = if (openRouterClient?.isEnabledForOtherFeatures() == true) {
            val orPrompt = """
                Chấm câu dịch Việt → Phần Lan (trình độ $level):
                - Câu gốc tiếng Việt: "$vietnameseSource"
                - Trọng tâm ngữ pháp: "$focusGrammarVi"
                - Bản dịch của học viên: "$userFinnish"

                Trả về JSON đúng cấu trúc:
                {
                  "scoreOutOf10": 8,
                  "correctedFinnish": "Câu tiếng Phần Lan đúng chuẩn (Kirjakieli)",
                  "naturalPuhekieli": "Bản khẩu ngữ tự nhiên (Puhekieli)",
                  "errors": [
                    {
                      "category": "CASE hoặc KPT hoặc REKTIO hoặc WORD_ORDER hoặc VERB_TENSE hoặc VOCAB_SPELLING",
                      "wrongFragment": "đoạn sai nguyên văn từ bài học viên",
                      "correction": "bản sửa đúng",
                      "explanationVi": "giải thích ngắn bằng tiếng Việt"
                    }
                  ],
                  "summaryVi": "1-2 câu nhận xét ngắn bằng tiếng Việt"
                }
            """.trimIndent()
            openRouterClient.completeJson(
                systemPrompt = graderSystemPrompt,
                userPrompt = orPrompt,
                maxTokens = 2048,
                timeoutMs = 40_000L
            )
        } else {
            streamWithFailover(primarySentGradeModel, fallbackSentGradeModel, input)
        }
        val json = JSONObject(jsonStr)
        return SentenceTranslationGrade(
            scoreOutOf10 = json.optInt("scoreOutOf10", 0).coerceIn(0, 10),
            userFinnish = userFinnish,
            correctedFinnish = json.optString("correctedFinnish", "").trim(),
            naturalPuhekieli = json.optString("naturalPuhekieli", "").trim(),
            errors = parseErrorsArray(json.optJSONArray("errors")),
            summaryVi = json.optString("summaryVi", "").trim()
        )
    }

    suspend fun generateWritingPrompt(
        format: WritingFormat,
        topic: WriteTopic,
        customTopic: String,
        levelCode: String
    ): WritingPromptTask {
        val level = levelCode.uppercase().takeIf { it in setOf("A1", "A2", "B1", "B2") } ?: "B1"
        val cleanCustom = customTopic.trim()
        val topicDesc = if (cleanCustom.isNotEmpty()) cleanCustom else topic.promptTopic

        val input = content {
            text(
                """
                Tạo 1 đề luyện viết tiếng Phần Lan thực tế:
                - Hình thức: ${format.labelVi} (${format.finnishName}) — ${format.guidanceEn}
                - Trình độ CEFR: $level
                - Chủ đề: $topicDesc
                """.trimIndent()
            )
        }

        val cacheKey = if (cleanCustom.isEmpty()) {
            val slot = nextSlot("wprompt_${level}_${format.name}_${topic.id}")
            SharedAiCacheKey.forWritingPrompt(format.name, topic.id, level, slot)
        } else {
            null
        }
        val cachedJson = cacheKey?.let { sharedCache?.getJson(it) }
        val jsonStr = if (!cachedJson.isNullOrBlank()) {
            cachedJson
        } else {
            val freshJson = if (openRouterClient?.isEnabledForOtherFeatures() == true) {
                val orPrompt = """
                    Tạo 1 đề luyện viết tiếng Phần Lan thực tế:
                    - Hình thức: ${format.labelVi} (${format.finnishName}) — ${format.guidanceEn}
                    - Trình độ CEFR: $level
                    - Chủ đề: $topicDesc
                    Trả về JSON đúng cấu trúc:
                    {
                      "titleVi": "Tiêu đề đề viết tiếng Việt",
                      "instructionVi": "2 câu bối cảnh rõ ràng bằng tiếng Việt",
                      "requiredPointsVi": ["Ý bắt buộc 1", "Ý bắt buộc 2", "Ý bắt buộc 3"],
                      "usefulPhrasesFi": ["Cụm tiếng Phần Lan 1 (nghĩa Việt)", "Cụm 2", "Cụm 3"]
                    }
                """.trimIndent()
                openRouterClient.completeJson(
                    systemPrompt = promptTaskSystemPrompt,
                    userPrompt = orPrompt,
                    maxTokens = 2048,
                    timeoutMs = 40_000L
                )
            } else {
                streamWithFailover(primaryPromptModel, fallbackPromptModel, input)
            }
            if (cacheKey != null) {
                sharedCache?.putJson(
                    cacheKey = cacheKey,
                    kind = SharedAiCacheKind.WRITING_PROMPT,
                    levelCode = level,
                    payloadJson = freshJson
                )
            }
            freshJson
        }
        val json = JSONObject(jsonStr)
        return WritingPromptTask(
            id = "task_${System.currentTimeMillis()}_${UUID.randomUUID().toString().take(5)}",
            format = format,
            levelCode = level,
            titleVi = json.optString("titleVi", "${format.labelVi}: ${topic.titleVi}").ifBlank { format.labelVi },
            instructionVi = json.optString("instructionVi", "").trim(),
            requiredPointsVi = parseStringArray(json.optJSONArray("requiredPointsVi")),
            usefulPhrasesFi = parseStringArray(json.optJSONArray("usefulPhrasesFi"))
        )
    }

    suspend fun gradeWritingSubmission(
        format: WritingFormat,
        levelCode: String,
        promptInstructionVi: String,
        userTextFi: String
    ): WritingSubmissionGrade {
        val level = levelCode.uppercase().takeIf { it in setOf("A1", "A2", "B1", "B2") } ?: "B1"
        val input = content {
            text(
                """
                Chấm bài viết tiếng Phần Lan (trình độ $level):
                - Hình thức: ${format.labelVi} (${format.finnishName})
                - Đề bài / Ngữ cảnh: ${promptInstructionVi.ifBlank { "Học viên tự chọn chủ đề viết ${format.labelVi} bằng tiếng Phần Lan." }}
                - Bài viết của học viên:
                \"\"\"
                $userTextFi
                \"\"\"

                Yêu cầu:
                1. Chấm điểm tổng (0–100) và 4 tiêu chí thành phần (Biến cách, K-P-T & Chính tả, Rektio & Từ vựng, Trật tự từ & Mạch lạc).
                2. Soi kỹ và đánh dấu TỪNG LỖI với đúng category (CASE, KPT, REKTIO, WORD_ORDER, VERB_TENSE, VOCAB_SPELLING), trích nguyên văn wrongFragment có trong bài viết của học viên, đưa bản sửa và giải thích tiếng Việt ngắn gọn dễ hiểu.
                3. Viết lại bài sửa hoàn chỉnh tự nhiên (correctedTextFi) và nếu phù hợp đưa thêm 1 gợi ý diễn đạt tự nhiên hơn / khẩu ngữ hơn (naturalAlternativeFi).
                """.trimIndent()
            )
        }

        val jsonStr = if (openRouterClient?.isEnabledForOtherFeatures() == true) {
            val orPrompt = """
                Chấm bài viết tiếng Phần Lan (trình độ $level):
                - Hình thức: ${format.labelVi} (${format.finnishName})
                - Đề bài / Ngữ cảnh: ${promptInstructionVi.ifBlank { "Học viên tự chọn chủ đề viết ${format.labelVi} bằng tiếng Phần Lan." }}
                - Bài viết của học viên:
                "$userTextFi"

                Trả về JSON đúng cấu trúc:
                {
                  "overallScore": 80,
                  "caseGrammarScore": 80,
                  "kptSpellingScore": 80,
                  "rektioVocabScore": 80,
                  "wordOrderFlowScore": 80,
                  "errors": [
                    {
                      "category": "CASE hoặc KPT hoặc REKTIO hoặc WORD_ORDER hoặc VERB_TENSE hoặc VOCAB_SPELLING",
                      "wrongFragment": "đoạn sai nguyên văn trong bài học viên",
                      "correction": "bản sửa đúng",
                      "explanationVi": "giải thích ngắn bằng tiếng Việt"
                    }
                  ],
                  "correctedTextFi": "Toàn bộ bài đã sửa chuẩn tiếng Phần Lan",
                  "naturalAlternativeFi": "Cách diễn đạt tự nhiên/khẩu ngữ hơn (nếu phù hợp)",
                  "coachFeedbackVi": "2-3 câu nhận xét tổng quan bằng tiếng Việt"
                }
            """.trimIndent()
            openRouterClient.completeJson(
                systemPrompt = graderSystemPrompt,
                userPrompt = orPrompt,
                maxTokens = 3500,
                timeoutMs = 50_000L
            )
        } else {
            streamWithFailover(primaryWritingGradeModel, fallbackWritingGradeModel, input)
        }
        val json = JSONObject(jsonStr)
        return WritingSubmissionGrade(
            overallScore = json.optInt("overallScore", 0).coerceIn(0, 100),
            caseGrammarScore = json.optInt("caseGrammarScore", 0).coerceIn(0, 100),
            kptSpellingScore = json.optInt("kptSpellingScore", 0).coerceIn(0, 100),
            rektioVocabScore = json.optInt("rektioVocabScore", 0).coerceIn(0, 100),
            wordOrderFlowScore = json.optInt("wordOrderFlowScore", 0).coerceIn(0, 100),
            userText = userTextFi,
            errors = parseErrorsArray(json.optJSONArray("errors")),
            correctedTextFi = json.optString("correctedTextFi", "").trim(),
            naturalAlternativeFi = json.optString("naturalAlternativeFi", "").trim(),
            coachFeedbackVi = json.optString("coachFeedbackVi", "").trim()
        )
    }

    private fun parseErrorsArray(arr: JSONArray?): List<WritingErrorItem> = buildList {
        if (arr == null) return@buildList
        for (i in 0 until arr.length()) {
            val obj = arr.optJSONObject(i) ?: continue
            val wrong = obj.optString("wrongFragment", "").trim()
            val corr = obj.optString("correction", "").trim()
            val exp = obj.optString("explanationVi", "").trim()
            if (wrong.isNotEmpty() || corr.isNotEmpty() || exp.isNotEmpty()) {
                add(
                    WritingErrorItem(
                        category = GrammarErrorType.fromCode(obj.optString("category", "")),
                        wrongFragment = wrong,
                        correction = corr,
                        explanationVi = exp
                    )
                )
            }
        }
    }

    private fun parseStringArray(arr: JSONArray?): List<String> = buildList {
        if (arr == null) return@buildList
        for (i in 0 until arr.length()) {
            val s = arr.optString(i, "").trim()
            if (s.isNotEmpty()) add(s)
        }
    }
}
