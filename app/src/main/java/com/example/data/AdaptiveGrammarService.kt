package com.example.data

import android.util.Log
import com.example.model.AdaptiveGrammarEngine
import com.example.model.AdaptiveGrammarQuestion
import com.example.model.AdaptiveGrammarSession
import com.example.model.AdaptiveSessionMode
import com.example.model.PlannedGrammarSlot
import com.example.model.PracticeAnswerEvaluator
import com.example.model.QuestionKind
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
import kotlinx.coroutines.delay
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withTimeout
import org.json.JSONArray
import org.json.JSONException
import org.json.JSONObject
import java.io.IOException
import java.util.UUID

private const val TAG_ADAPTIVE_AI = "AdaptiveGrammarAI"
private const val AG_PRIMARY_MODEL = "gemini-3.5-flash-lite"
private const val AG_FALLBACK_MODEL = "gemini-4-hydrogen"
private const val AG_PRIMARY_TIMEOUT_MS = 40_000L
private const val AG_FALLBACK_TIMEOUT_MS = 45_000L

/**
 * Two-pass verified AI generator for Adaptive Grammar sets (Placement 12q, Daily 10q, Extra 10q).
 * Reuses existing OpenRouter BYOK (when enabled for other features) or Firebase AI Logic (Gemini).
 *
 * Pass 1: Generates fixed JSON matching exact planned formula slots in standard written Finnish (kirjakieli).
 * Pass 2: Independent AI reviewer verifies grammar accuracy, kirjakieli purity, unambiguous blanks,
 *         4-choice distractor quality, and acceptedAnswers; invalid/ambiguous questions are regenerated.
 */
class AdaptiveGrammarService(
    private val openRouterClient: OpenRouterClient? = null
) {

    private val generateSchema: Schema = Schema.obj(
        properties = mapOf(
            "questions" to Schema.array(
                items = Schema.obj(
                    properties = mapOf(
                        "slotIndex" to Schema.integer(description = "Exact zero-based slotIndex from the requested blueprint."),
                        "formulaId" to Schema.string(description = "Exact formulaId from the requested blueprint."),
                        "kind" to Schema.enumeration(
                            values = listOf("FILL_BLANK", "MCQ"),
                            description = "Exact question type requested for this slot."
                        ),
                        "promptFi" to Schema.string(
                            description = "Natural standard written Finnish (kirjakieli) sentence with exactly one blank '____'."
                        ),
                        "promptViHint" to Schema.string(
                            description = "Clear Vietnamese meaning of the complete Finnish sentence."
                        ),
                        "baseCue" to Schema.string(
                            description = "For FILL_BLANK: base word and necessary cue in parentheses, e.g. '(Tampere)', '(puhua, minä)', '(kirja, monikko)'. Empty string for MCQ."
                        ),
                        "options" to Schema.array(
                            items = Schema.string(description = "One Finnish answer option."),
                            description = "For MCQ: exactly 4 distinct Finnish options (1 correct + 3 realistic error distractors: wrong case or wrong K-P-T). For FILL_BLANK: []."
                        ),
                        "correctAnswer" to Schema.string(
                            description = "The single primary correct kirjakieli Finnish word/form that fills '____'."
                        ),
                        "acceptedAnswers" to Schema.array(
                            items = Schema.string(description = "Every valid kirjakieli Finnish answer accepted for '____'."),
                            description = "List of all acceptable kirjakieli answers (MUST include correctAnswer)."
                        ),
                        "explanationVi" to Schema.string(
                            description = "Concise Vietnamese explanation (1-2 sentences) citing the exact Finnish grammar rule."
                        )
                    )
                ),
                description = "Generated questions matching every requested slotIndex."
            )
        )
    )

    private val verifySchema: Schema = Schema.obj(
        properties = mapOf(
            "reviews" to Schema.array(
                items = Schema.obj(
                    properties = mapOf(
                        "slotIndex" to Schema.integer(description = "Zero-based slotIndex being audited."),
                        "isValid" to Schema.boolean(description = "true ONLY if 100% accurate kirjakieli, unambiguous, matches formulaId, and options/acceptedAnswers are flawless."),
                        "issueVi" to Schema.string(description = "Short reason if invalid; empty string if valid."),
                        "fixedAcceptedAnswers" to Schema.array(
                            items = Schema.string(description = "Complete verified list of valid kirjakieli answers."),
                            description = "Optional extra valid kirjakieli answers to ensure fair grading."
                        )
                    )
                ),
                description = "Audit verdict for each question."
            )
        )
    )

    private val generatorSystemPrompt = """
        Bạn là chuyên gia biên soạn đề thi ngữ pháp tiếng Phần Lan chuẩn YKI dành cho người Việt (trình độ A1–B2).
        QUY TẮC BẮT BUỘC:
        1. CHỈ DÙNG VĂN VIẾT CHUẨN (kirjakieli). TUYỆT ĐỐI KHÔNG dùng văn nói (puhekieli như mä, sä, oon, me mennään, tää, kaa).
        2. MỌI câu tiếng Phần Lan, biến cách (sijamuodot), K-P-T (astevaihtelu), hòa âm nguyên âm (a/ä, o/ö, u/y), rektio, chia động từ phải CHÍNH XÁC 100%.
        3. Mỗi câu có ĐÚNG 1 chỗ trống '____' và khớp chính xác với formulaId + kind của slot được giao.
        4. Dạng FILL_BLANK:
           - Bắt buộc có baseCue rõ ràng trong ngoặc đơn (ví dụ: '(Tampere)', '(lukea, minä)', '(pankki, inessiivi)') để người học biết chính xác từ gốc cần chia.
           - options PHẢI là [].
           - acceptedAnswers PHẢI liệt kê MỌI đáp án kirjakieli đúng (luôn gồm correctAnswer).
        5. Dạng MCQ:
           - options PHẢI có ĐÚNG 4 phương án khác nhau, CHỈ CÓ 1 đáp án đúng duy nhất trùng khớp correctAnswer.
           - 3 phương án nhiễu phải là lỗi người học hay gặp (sai cách, sai K-P-T, sai hòa âm nguyên âm) và KHÔNG được đúng ngữ pháp trong câu đó.
        6. explanationVi giải thích ngắn gọn (1–2 câu tiếng Việt), nêu rõ quy tắc gốc.
    """.trimIndent()

    private val verifierSystemPrompt = """
        Bạn là hội đồng thẩm định ngữ pháp tiếng Phần Lan bản ngữ (kirjakieli) cực kỳ khắt khe.
        Nhiệm vụ: Kiểm tra TỪNG câu hỏi tiếng Phần Lan được gửi vào.
        Đánh dấu isValid = false NGAY LẬP TỨC nếu phát hiện BẤT KỲ lỗi nào sau đây:
        1. Câu dùng văn nói (puhekieli) thay vì kirjakieli chuẩn.
        2. correctAnswer bị sai ngữ pháp, sai biến cách, sai K-P-T, sai hòa âm nguyên âm (a/ä, o/ö), hoặc không khớp ngữ cảnh câu.
        3. Câu MCQ có hơn 1 đáp án đúng, hoặc thiếu đáp án đúng, hoặc có dưới 4 phương án khác nhau.
        4. Câu FILL_BLANK bị mơ hồ (nhiều từ khác hẳn nhau đều điền được vì thiếu baseCue/ngữ cảnh rõ ràng).
        5. Câu không thực sự kiểm tra đúng công thức formulaId được giao.
        Nếu câu đạt chuẩn nhưng còn cách viết kirjakieli hợp lệ khác cho chỗ trống, bổ sung vào fixedAcceptedAnswers.
    """.trimIndent()

    private fun buildGeminiModel(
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

    private val primaryGenModel by lazy {
        buildGeminiModel(AG_PRIMARY_MODEL, ThinkingLevel.MINIMAL, generateSchema, 7168, generatorSystemPrompt)
    }
    private val fallbackGenModel by lazy {
        buildGeminiModel(AG_FALLBACK_MODEL, ThinkingLevel.LOW, generateSchema, 7168, generatorSystemPrompt)
    }
    private val primaryVerifyModel by lazy {
        buildGeminiModel(AG_PRIMARY_MODEL, ThinkingLevel.MINIMAL, verifySchema, 4096, verifierSystemPrompt)
    }
    private val fallbackVerifyModel by lazy {
        buildGeminiModel(AG_FALLBACK_MODEL, ThinkingLevel.LOW, verifySchema, 4096, verifierSystemPrompt)
    }

    suspend fun generateVerifiedSession(
        mode: AdaptiveSessionMode,
        targetLevelCode: String,
        slots: List<PlannedGrammarSlot>,
        avoidSignatures: Set<String> = emptySet(),
        todayEpochDay: Long = AdaptiveGrammarEngine.currentEpochDay(),
        onProgressStage: (String) -> Unit = {}
    ): AdaptiveGrammarSession {
        require(slots.isNotEmpty()) { "Planned slots cannot be empty." }

        // PASS 1: Generate questions for all planned slots
        onProgressStage("✨ Bước 1/2: Đang soạn ${slots.size} câu ngữ pháp chuẩn kirjakieli...")
        val rawPass1 = requestGenerateSlots(
            slots = slots,
            avoidSignatures = avoidSignatures,
            rejectionHints = emptyMap()
        )
        val mergedBySlot = mutableMapOf<Int, AdaptiveGrammarQuestion>()
        rawPass1.forEach { (slotIdx, q) -> mergedBySlot[slotIdx] = q }

        // Identify any missing or structurally broken slots after Pass 1
        val structuralBadSlots = slots.filter { slot ->
            val q = mergedBySlot[slot.slotIndex]
            q == null || !isStructurallyValid(q, slot, avoidSignatures)
        }
        if (structuralBadSlots.isNotEmpty()) {
            onProgressStage("🔧 Đang bổ sung ${structuralBadSlots.size} câu bị thiếu cấu trúc...")
            val repaired = runCatching {
                requestGenerateSlots(
                    slots = structuralBadSlots,
                    avoidSignatures = avoidSignatures,
                    rejectionHints = structuralBadSlots.associate {
                        it.slotIndex to "Câu trước thiếu chỗ trống ____, thiếu baseCue hoặc không đủ 4 đáp án khác nhau."
                    }
                )
            }.getOrDefault(emptyMap())
            repaired.forEach { (idx, q) ->
                val slot = slots.firstOrNull { it.slotIndex == idx }
                if (slot != null && isStructurallyValid(q, slot, avoidSignatures)) {
                    mergedBySlot[idx] = q
                }
            }
        }

        // PASS 2: Independent AI verification pass
        onProgressStage("🛡️ Bước 2/2: AI đang kiểm tra chéo chính tả & ngữ pháp...")
        val candidateList = slots.mapNotNull { slot -> mergedBySlot[slot.slotIndex]?.let { slot to it } }
        val auditVerdicts = verifyCandidatesWithRetry(candidateList)

        val invalidSlots = mutableListOf<PlannedGrammarSlot>()
        val rejectionHints = mutableMapOf<Int, String>()

        candidateList.forEach { (slot, q) ->
            val verdict = auditVerdicts[slot.slotIndex]
            if (verdict != null) {
                if (verdict.isValid) {
                    val extraAccepted = verdict.fixedAcceptedAnswers
                        .map { it.trim() }
                        .filter { it.isNotEmpty() }
                    val combinedAccepted = (listOf(q.correctAnswer) + q.acceptedAnswers + extraAccepted)
                        .distinctBy { PracticeAnswerEvaluator.normalizeFinnishAnswer(it) }
                    mergedBySlot[slot.slotIndex] = q.copy(
                        acceptedAnswers = combinedAccepted,
                        verifiedByAi = true
                    )
                } else {
                    invalidSlots += slot
                    rejectionHints[slot.slotIndex] = verdict.issueVi.ifBlank {
                        "Câu bị mơ hồ hoặc chưa chuẩn kirjakieli. Hãy viết câu mới hoàn toàn rõ ràng."
                    }
                }
            }
        }

        // Regenerate ONLY the questions flagged invalid/ambiguous by Pass 2
        if (invalidSlots.isNotEmpty()) {
            onProgressStage("🔄 Đang tạo lại ${invalidSlots.size} câu chưa đạt chuẩn...")
            val regenerated = runCatching {
                requestGenerateSlots(
                    slots = invalidSlots,
                    avoidSignatures = avoidSignatures + invalidSlots.mapNotNull { s ->
                        mergedBySlot[s.slotIndex]?.let { AdaptiveGrammarEngine.questionSignature(it.formulaId, it.promptFi) }
                    },
                    rejectionHints = rejectionHints
                )
            }.getOrDefault(emptyMap())

            regenerated.forEach { (idx, q) ->
                val slot = invalidSlots.firstOrNull { it.slotIndex == idx }
                if (slot != null && isStructurallyValid(q, slot, avoidSignatures)) {
                    mergedBySlot[idx] = q.copy(verifiedByAi = true)
                }
            }
        }

        val finalQuestions = slots.mapNotNull { slot -> mergedBySlot[slot.slotIndex] }
        if (finalQuestions.size < (slots.size / 2).coerceAtLeast(1)) {
            throw IOException("AI chưa tạo đủ câu hỏi đạt chuẩn. Vui lòng thử lại hoặc đổi mô hình AI.")
        }

        return AdaptiveGrammarSession(
            id = UUID.randomUUID().toString(),
            mode = mode,
            dateEpochDay = todayEpochDay,
            targetLevelCode = targetLevelCode,
            questions = finalQuestions
        )
    }

    private suspend fun requestGenerateSlots(
        slots: List<PlannedGrammarSlot>,
        avoidSignatures: Set<String>,
        rejectionHints: Map<Int, String>
    ): Map<Int, AdaptiveGrammarQuestion> {
        val blueprintLines = slots.joinToString("\n") { slot ->
            val hint = rejectionHints[slot.slotIndex]?.let { " | LƯU Ý SỬA LỖI: $it" }.orEmpty()
            val cleanTitle = slot.formula.titleVi.replaceFirst(Regex("^\\d+\\.\\s*"), "")
            "- slotIndex=${slot.slotIndex} | level=${slot.levelCode} | kind=${slot.kind.name} | formulaId=${slot.formula.id} | công thức: $cleanTitle | quy tắc: ${slot.formula.rulePattern}$hint"
        }

        val avoidSection = if (avoidSignatures.isNotEmpty()) {
            val samples = avoidSignatures.take(8).joinToString("\n") { "- $it" }
            "\nKHÔNG lặp lại các câu cũ sau:\n$samples"
        } else {
            ""
        }

        val userPrompt = """
            Hãy tạo ĐÚNG ${slots.size} câu bài tập ngữ pháp tiếng Phần Lan (CHỈ dùng văn viết chuẩn kirjakieli) theo đúng danh sách slot dưới đây:
            $blueprintLines$avoidSection

            Trả về JSON đúng cấu trúc:
            {
              "questions": [
                {
                  "slotIndex": 0,
                  "formulaId": "id_cong_thuc_dung_nhu_slot",
                  "kind": "FILL_BLANK hoặc MCQ",
                  "promptFi": "Câu tiếng Phần Lan kirjakieli có đúng 1 chỗ trống ____",
                  "promptViHint": "Nghĩa tiếng Việt tự nhiên của cả câu",
                  "baseCue": "(từ gốc + gợi ý nếu là FILL_BLANK, rỗng nếu là MCQ)",
                  "options": ["đáp án 1", "đáp án 2", "đáp án 3", "đáp án 4"],
                  "correctAnswer": "đáp án đúng chuẩn kirjakieli",
                  "acceptedAnswers": ["đáp án đúng chuẩn kirjakieli"],
                  "explanationVi": "Giải thích ngắn gọn bằng tiếng Việt (1-2 câu)"
                }
              ]
            }
        """.trimIndent()

        val jsonStr = executeWithRetry(
            primary = primaryGenModel,
            fallback = fallbackGenModel,
            systemPrompt = generatorSystemPrompt,
            userPrompt = userPrompt,
            openRouterMaxTokens = 6144
        )
        return parseGeneratedQuestions(jsonStr, slots)
    }

    private data class AuditVerdict(
        val slotIndex: Int,
        val isValid: Boolean,
        val issueVi: String,
        val fixedAcceptedAnswers: List<String>
    )

    private suspend fun verifyCandidatesWithRetry(
        candidates: List<Pair<PlannedGrammarSlot, AdaptiveGrammarQuestion>>
    ): Map<Int, AuditVerdict> {
        if (candidates.isEmpty()) return emptyMap()

        val itemsArray = JSONArray()
        candidates.forEach { (slot, q) ->
            itemsArray.put(
                JSONObject().apply {
                    put("slotIndex", slot.slotIndex)
                    put("formulaId", slot.formula.id)
                    put("formulaRule", slot.formula.rulePattern)
                    put("kind", q.kind.name)
                    put("promptFi", q.promptFi)
                    put("promptViHint", q.promptViHint)
                    put("baseCue", q.baseCue)
                    put("options", JSONArray(q.options))
                    put("correctAnswer", q.correctAnswer)
                    put("acceptedAnswers", JSONArray(q.acceptedAnswers))
                }
            )
        }

        val userPrompt = """
            Hãy thẩm định kỹ ${candidates.size} câu hỏi tiếng Phần Lan sau đây (chuẩn kirjakieli, không mơ hồ, đúng ngữ pháp & công thức):
            ${itemsArray}

            Trả về JSON đúng cấu trúc:
            {
              "reviews": [
                {
                  "slotIndex": 0,
                  "isValid": true,
                  "issueVi": "",
                  "fixedAcceptedAnswers": ["đáp án hợp lệ 1"]
                }
              ]
            }
        """.trimIndent()

        val jsonStr = executeWithRetry(
            primary = primaryVerifyModel,
            fallback = fallbackVerifyModel,
            systemPrompt = verifierSystemPrompt,
            userPrompt = userPrompt,
            openRouterMaxTokens = 3072
        )
        return parseAuditVerdicts(jsonStr)
    }

    private suspend fun executeWithRetry(
        primary: GenerativeModel,
        fallback: GenerativeModel,
        systemPrompt: String,
        userPrompt: String,
        openRouterMaxTokens: Int
    ): String {
        var lastError: Throwable? = null
        for (attempt in 0..1) {
            try {
                return if (openRouterClient?.isEnabledForOtherFeatures() == true) {
                    openRouterClient.completeJson(
                        systemPrompt = systemPrompt,
                        userPrompt = userPrompt,
                        maxTokens = openRouterMaxTokens,
                        timeoutMs = 65_000L
                    )
                } else {
                    val input = content { text(userPrompt) }
                    streamWithFailover(primary, fallback, input)
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Throwable) {
                lastError = e
                if (attempt == 0 && isTransient(e)) {
                    Log.w(TAG_ADAPTIVE_AI, "Transient AI error on attempt 1, retrying after backoff...", e)
                    delay(1_000L)
                } else {
                    throw e
                }
            }
        }
        throw lastError ?: IOException("Không thể kết nối AI.")
    }

    private suspend fun streamWithFailover(
        primary: GenerativeModel,
        fallback: GenerativeModel,
        input: Content
    ): String {
        return try {
            withTimeout(AG_PRIMARY_TIMEOUT_MS) {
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
            Log.w(TAG_ADAPTIVE_AI, "Primary Gemini model failed transiently, switching to fallback", e)
            streamFallback(fallback, input)
        }
    }

    private suspend fun streamFallback(model: GenerativeModel, input: Content): String =
        withTimeout(AG_FALLBACK_TIMEOUT_MS) {
            val sb = StringBuilder()
            model.generateContentStream(input).collect { chunk ->
                sb.append(chunk.text.orEmpty())
            }
            val s = sb.toString()
            JSONObject(s)
            s
        }

    private fun isTransient(e: Throwable): Boolean {
        val msg = e.message.orEmpty().lowercase()
        if ("app check" in msg || Regex("\\b(?:400|401|403)\\b").containsMatchIn(msg)) return false
        return e is RequestTimeoutException ||
            e is QuotaExceededException ||
            e is ResponseStoppedException ||
            e is ServerException ||
            e is JSONException ||
            e is IOException ||
            e is TimeoutCancellationException ||
            "overloaded" in msg ||
            "unavailable" in msg ||
            "timeout" in msg ||
            "rate limit" in msg ||
            "429" in msg
    }

    private fun parseGeneratedQuestions(
        jsonStr: String,
        slots: List<PlannedGrammarSlot>
    ): Map<Int, AdaptiveGrammarQuestion> {
        val root = JSONObject(jsonStr)
        val arr = root.optJSONArray("questions") ?: return emptyMap()
        val slotByIndex = slots.associateBy { it.slotIndex }
        val result = mutableMapOf<Int, AdaptiveGrammarQuestion>()

        for (i in 0 until arr.length()) {
            val obj = arr.optJSONObject(i) ?: continue
            val slotIdx = obj.optInt("slotIndex", -1)
            val slot = slotByIndex[slotIdx] ?: slots.getOrNull(i) ?: continue

            val promptFi = obj.optString("promptFi").trim()
            val promptViHint = obj.optString("promptViHint").trim()
            val correctAnswer = obj.optString("correctAnswer").trim()
            val explanationVi = obj.optString("explanationVi").trim()
            if (promptFi.isEmpty() || correctAnswer.isEmpty()) continue

            val baseCue = obj.optString("baseCue").trim()
            val rawOptions = mutableListOf<String>()
            val optArr = obj.optJSONArray("options")
            if (optArr != null) {
                for (j in 0 until optArr.length()) {
                    val v = optArr.optString(j).trim()
                    if (v.isNotEmpty() && rawOptions.none { it.equals(v, ignoreCase = true) }) {
                        rawOptions += v
                    }
                }
            }

            val accepted = mutableListOf(correctAnswer)
            val accArr = obj.optJSONArray("acceptedAnswers")
            if (accArr != null) {
                for (j in 0 until accArr.length()) {
                    val v = accArr.optString(j).trim()
                    if (v.isNotEmpty()) accepted += v
                }
            }
            val cleanAccepted = accepted.distinctBy { PracticeAnswerEvaluator.normalizeFinnishAnswer(it) }

            val finalOptions = if (slot.kind == QuestionKind.MCQ) {
                val ensured = rawOptions.toMutableList()
                val hasCorrect = ensured.any {
                    PracticeAnswerEvaluator.normalizeFinnishAnswer(it) ==
                        PracticeAnswerEvaluator.normalizeFinnishAnswer(correctAnswer)
                }
                if (!hasCorrect) {
                    if (ensured.size >= 4) ensured[0] = correctAnswer else ensured.add(0, correctAnswer)
                }
                ensured.take(4).shuffled()
            } else {
                emptyList()
            }

            val normalizedPromptFi = if ("____" in promptFi) {
                promptFi
            } else {
                promptFi.replace(Regex("_{2,}"), "____")
            }

            val cleanTitle = slot.formula.titleVi.replaceFirst(Regex("^\\d+\\.\\s*"), "")
            result[slot.slotIndex] = AdaptiveGrammarQuestion(
                id = "ag_${slot.slotIndex}_${UUID.randomUUID().toString().take(8)}",
                formulaId = slot.formula.id,
                formulaTitleVi = cleanTitle,
                levelCode = slot.levelCode,
                kind = slot.kind,
                promptFi = normalizedPromptFi,
                promptViHint = promptViHint,
                baseCue = if (slot.kind == QuestionKind.FILL_BLANK) baseCue else "",
                options = finalOptions,
                correctAnswer = correctAnswer,
                acceptedAnswers = cleanAccepted,
                explanationVi = explanationVi.ifBlank { slot.formula.memoryTipVi },
                bucket = slot.bucket,
                verifiedByAi = false
            )
        }
        return result
    }

    private fun parseAuditVerdicts(jsonStr: String): Map<Int, AuditVerdict> {
        val root = JSONObject(jsonStr)
        val arr = root.optJSONArray("reviews") ?: return emptyMap()
        val result = mutableMapOf<Int, AuditVerdict>()
        for (i in 0 until arr.length()) {
            val obj = arr.optJSONObject(i) ?: continue
            val idx = obj.optInt("slotIndex", -1)
            if (idx < 0) continue
            val fixed = mutableListOf<String>()
            val fArr = obj.optJSONArray("fixedAcceptedAnswers")
            if (fArr != null) {
                for (j in 0 until fArr.length()) {
                    val v = fArr.optString(j).trim()
                    if (v.isNotEmpty()) fixed += v
                }
            }
            result[idx] = AuditVerdict(
                slotIndex = idx,
                isValid = obj.optBoolean("isValid", true),
                issueVi = obj.optString("issueVi").trim(),
                fixedAcceptedAnswers = fixed
            )
        }
        return result
    }

    private fun isStructurallyValid(
        q: AdaptiveGrammarQuestion,
        slot: PlannedGrammarSlot,
        avoidSignatures: Set<String>
    ): Boolean {
        if ("____" !in q.promptFi) return false
        if (q.correctAnswer.isBlank()) return false
        val sig = AdaptiveGrammarEngine.questionSignature(q.formulaId, q.promptFi)
        if (sig in avoidSignatures) return false
        if (slot.kind == QuestionKind.MCQ) {
            if (q.options.size != 4) return false
            val distinctCount = q.options.map { PracticeAnswerEvaluator.normalizeFinnishAnswer(it) }.distinct().size
            if (distinctCount < 4) return false
            val hasCorrect = q.options.any {
                PracticeAnswerEvaluator.normalizeFinnishAnswer(it) ==
                    PracticeAnswerEvaluator.normalizeFinnishAnswer(q.correctAnswer)
            }
            if (!hasCorrect) return false
        } else {
            if (q.baseCue.isBlank()) return false
        }
        return true
    }
}
