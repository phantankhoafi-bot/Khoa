package com.example.data

import android.graphics.Bitmap
import android.util.Log
import com.example.model.CefrLevel
import com.example.model.GrammarAnalysisResult
import com.example.model.TranslateDirection
import com.example.model.TranslationExample
import com.example.model.TranslationResult
import com.example.model.WordGrammarRow
import com.example.model.WordKeyForms
import com.google.firebase.Firebase
import com.google.firebase.ai.GenerativeModel
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.Content
import com.google.firebase.ai.type.QuotaExceededException
import com.google.firebase.ai.type.RequestTimeoutException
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
import org.json.JSONObject

private const val TAG = "GeminiTutorService"
private const val PRIMARY_MODEL = "gemini-3.5-flash-lite"
private const val FALLBACK_MODEL = "gemini-4-hydrogen"
private const val PRIMARY_TIMEOUT_MS = 25_000L
private const val DEEP_PRIMARY_TIMEOUT_MS = 35_000L
private const val FALLBACK_TIMEOUT_MS = 35_000L

private val TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:429|503|504)\\b")
private val NON_TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:400|401|403)\\b")
private val TRANSIENT_SERVER_ERROR_PHRASES = listOf(
    "unavailable",
    "overloaded",
    "high demand",
    "resource exhausted",
    "resource_exhausted",
    "quota",
    "rate limit",
    "too many requests",
    "deadline exceeded",
)

class GeminiTutorService(
    private val openRouterClient: OpenRouterClient? = null
) {

    private val coreAccuracyRules = """
        QUY TẮC CHÍNH XÁC TUYỆT ĐỐI (BẮT BUỘC):
        1. MỌI lời giải thích, nhận xét, tên loại từ, và lý do ngữ pháp PHẢI viết bằng tiếng Việt tự nhiên, rõ ràng, dễ hiểu cho người Việt học tiếng Phần Lan.
        2. KHÔNG BAO GIỜ bịa ra một từ tiếng Phần Lan, dạng biến cách, hay quy tắc không có thật. Nếu không chắc chắn về một dạng từ hoặc chữ trong ảnh bị mờ/khó đọc, hãy ghi rõ "Chưa chắc" và giải thích ngắn gọn phần chưa chắc.
        3. Nếu câu tiếng Phần Lan của người dùng có lỗi ngữ pháp, chính tả, biến cách, biến đổi phụ âm (k-p-t), hay hài hòa nguyên âm (vokaaliharmonia), BẮT BUỘC chỉ ra câu sửa đúng và giải thích rõ lý do bằng tiếng Việt.
        4. Luôn điều chỉnh độ sâu của giải thích phù hợp với trình độ CEFR của người học.
    """.trimIndent()

    // --- Grammar Analysis Schema ---
    private val grammarSchema: Schema = Schema.obj(
        properties = mapOf(
            "extractedText" to Schema.string(description = "Câu tiếng Phần Lan gốc (hoặc chữ trích xuất từ ảnh). Nếu mờ ghi kèm Chưa chắc."),
            "naturalMeaningVi" to Schema.string(description = "Nghĩa tiếng Việt tự nhiên của toàn câu."),
            "hasError" to Schema.boolean(description = "True nếu câu tiếng Phần Lan có lỗi ngữ pháp hoặc chính tả."),
            "correctedSentence" to Schema.string(description = "Câu tiếng Phần Lan đã sửa đúng (để rỗng nếu câu đã đúng)."),
            "errorReasonVi" to Schema.string(description = "Giải thích ngắn gọn, rõ ràng bằng tiếng Việt lý do cần sửa (để rỗng nếu câu đã đúng)."),
            "levelNoteVi" to Schema.string(description = "Ghi chú ngữ pháp quan trọng nhất phù hợp với trình độ người học."),
            "words" to Schema.array(
                items = Schema.obj(
                    properties = mapOf(
                        "formInSentence" to Schema.string(description = "Dạng từ xuất hiện trong câu."),
                        "baseForm" to Schema.string(description = "Từ gốc (perusmuoto). Nếu không chắc ghi Chưa chắc."),
                        "wordType" to Schema.string(description = "Loại từ (vd: Danh từ, Động từ, Tính từ, Đại từ, Giới từ/Hậu giới từ, Trạng từ, Liên từ)."),
                        "caseOrVerbForm" to Schema.string(description = "Cách (vd: Nominatiivi, Partitiivi, Inessiivi...) hoặc Dạng động từ (vd: Hiện tại ngôi minä, Quá khứ, Bị động...)."),
                        "ending" to Schema.string(description = "Đuôi biến cách hoặc hậu tố (vd: -ssa, -a, -n, -vat; hoặc 'Không' nếu là từ gốc)."),
                        "consonantGradation" to Schema.string(description = "Biến đổi phụ âm k-p-t nếu có (vd: kk → k, t → d, nt → nn; hoặc 'Không')."),
                        "whyUsedHere" to Schema.string(description = "Giải thích bằng tiếng Việt tại sao từ này lại dùng ở dạng/cách này trong câu.")
                    )
                ),
                description = "Bảng phân tích chi tiết cho từng từ trong câu theo đúng thứ tự."
            )
        )
    )

    // --- Translation Schema ---
    private val translationSchema: Schema = Schema.obj(
        properties = mapOf(
            "extractedText" to Schema.string(description = "Văn bản gốc (hoặc văn bản tiếng Phần Lan đọc được từ ảnh)."),
            "sourceLanguage" to Schema.string(description = "'fi' hoặc 'vi'."),
            "translation" to Schema.string(description = "Bản dịch tự nhiên và chính xác nhất."),
            "singleWord" to Schema.boolean(description = "True nếu đầu vào là một từ đơn hoặc cụm từ vựng ngắn (1-2 từ) nên hiển thị bảng từ điển đầy đủ."),
            "finnishBaseForm" to Schema.string(description = "Từ gốc tiếng Phần Lan (perusmuoto) của từ đơn/cụm chính."),
            "vietnameseMeaning" to Schema.string(description = "Nghĩa tiếng Việt ngắn gọn, rõ ràng."),
            "wordType" to Schema.string(description = "Loại từ (vd: Danh từ, Động từ loại 1, Tính từ...)."),
            "keyForms" to Schema.obj(
                properties = mapOf(
                    "category" to Schema.enumeration(
                        values = listOf("noun", "verb", "other"),
                        description = "Chọn 'noun' cho danh từ/tính từ, 'verb' cho động từ, 'other' cho loại khác."
                    ),
                    "nominative" to Schema.string(description = "Nominatiivi (chủ cách số ít). Để rỗng nếu không phải danh từ."),
                    "genitive" to Schema.string(description = "Genetiivi (sở hữu cách). Để rỗng nếu không phải danh từ."),
                    "partitive" to Schema.string(description = "Partitiivi (bộ phận cách số ít)."),
                    "illative" to Schema.string(description = "Illatiivi (cách vào trong)."),
                    "partitivePlural" to Schema.string(description = "Monikon partitiivi (partitive số nhiều)."),
                    "minaPresent" to Schema.string(description = "Dạng hiện tại ngôi minä (vd: minä puhun)."),
                    "minaPast" to Schema.string(description = "Dạng quá khứ ngôi minä (vd: minä puhuin)."),
                    "pastParticiple" to Schema.string(description = "Quá khứ phân từ (NUT-partisiippi, vd: puhunut)."),
                    "otherNotes" to Schema.string(description = "Các dạng quan trọng khác nếu thuộc nhóm 'other' hoặc ghi chú biến đổi k-p-t.")
                ),
                optionalProperties = listOf(
                    "nominative", "genitive", "partitive", "illative", "partitivePlural",
                    "minaPresent", "minaPast", "pastParticiple", "otherNotes"
                )
            ),
            "standardForm" to Schema.string(description = "Cách viết/nói chuẩn (kirjakieli)."),
            "spokenForm" to Schema.string(description = "Cách nói thông dụng ngoài đời (puhekieli). Nếu giống chuẩn hoặc không chắc ghi rõ."),
            "spokenNoteVi" to Schema.string(description = "Giải thích ngắn gọn bằng tiếng Việt sự khác nhau giữa puhekieli và kirjakieli."),
            "examples" to Schema.array(
                items = Schema.obj(
                    properties = mapOf(
                        "finnish" to Schema.string(description = "Câu ví dụ tiếng Phần Lan tự nhiên phù hợp trình độ."),
                        "vietnamese" to Schema.string(description = "Bản dịch tiếng Việt của câu ví dụ.")
                    )
                ),
                description = "Đúng 2 câu ví dụ ngắn gọn, thực tế."
            ),
            "hasError" to Schema.boolean(description = "True nếu câu tiếng Phần Lan đầu vào có lỗi."),
            "correctedInput" to Schema.string(description = "Bản tiếng Phần Lan đã sửa đúng nếu có lỗi."),
            "errorReasonVi" to Schema.string(description = "Lý do sửa lỗi bằng tiếng Việt nếu có lỗi."),
            "certaintyNoteVi" to Schema.string(description = "Ghi chú thêm hoặc ghi 'Chưa chắc' nếu có chi tiết chưa chắc chắn; để rỗng nếu chắc chắn.")
        ),
        optionalProperties = listOf("keyForms")
    )

    private fun grammarConfig(level: ThinkingLevel) = generationConfig {
        responseMimeType = "application/json"
        responseSchema = grammarSchema
        maxOutputTokens = 8192
        thinkingConfig = thinkingConfig {
            thinkingLevel = level
        }
    }

    private fun translationConfig(level: ThinkingLevel) = generationConfig {
        responseMimeType = "application/json"
        responseSchema = translationSchema
        maxOutputTokens = 4096
        thinkingConfig = thinkingConfig {
            thinkingLevel = level
        }
    }

    private val primaryGrammarModel by lazy {
        Firebase.ai.generativeModel(
            modelName = PRIMARY_MODEL,
            generationConfig = grammarConfig(ThinkingLevel.MINIMAL),
            systemInstruction = content { text(coreAccuracyRules) }
        )
    }

    private val deepGrammarModel by lazy {
        Firebase.ai.generativeModel(
            modelName = FALLBACK_MODEL,
            generationConfig = grammarConfig(ThinkingLevel.HIGH),
            systemInstruction = content { text(coreAccuracyRules) }
        )
    }

    private val fallbackGrammarModel by lazy {
        Firebase.ai.generativeModel(
            modelName = FALLBACK_MODEL,
            generationConfig = grammarConfig(ThinkingLevel.LOW),
            systemInstruction = content { text(coreAccuracyRules) }
        )
    }

    private val primaryTranslateModel by lazy {
        Firebase.ai.generativeModel(
            modelName = PRIMARY_MODEL,
            generationConfig = translationConfig(ThinkingLevel.MINIMAL),
            systemInstruction = content { text(coreAccuracyRules) }
        )
    }

    private val fallbackTranslateModel by lazy {
        Firebase.ai.generativeModel(
            modelName = FALLBACK_MODEL,
            generationConfig = translationConfig(ThinkingLevel.LOW),
            systemInstruction = content { text(coreAccuracyRules) }
        )
    }

    private fun createChatModel(
        modelName: String,
        thinkingLevel: ThinkingLevel,
        cefrLevel: CefrLevel
    ): GenerativeModel {
        val chatInstruction = """
            Bạn là SuomiViet — một gia sư tiếng Phần Lan tận tâm, ấm áp dành cho người Việt.
            Trình độ hiện tại của học viên: ${cefrLevel.code} (${cefrLevel.titleVi}).

            $coreAccuracyRules

            CÁCH TRÒ CHUYỆN:
            - Trả lời tự nhiên bằng tiếng Phần Lan ở mức độ phù hợp trình độ ${cefrLevel.code} (ngắn gọn, dễ hiểu cho A1-A2; tự nhiên, phong phú hơn cho B1-B2).
            - Ngay bên dưới câu tiếng Phần Lan của bạn, luôn kèm bản dịch/gợi ý ngắn bằng tiếng Việt trong dòng bắt đầu bằng "🇻🇳 ".
            - Nếu học viên viết tiếng Phần Lan có lỗi ngữ pháp, cách, chia động từ hay chính tả:
              1. Khen ngợi hoặc động viên nhẹ nhàng.
              2. Đưa ra mục "✅ Sửa lại:" với câu tiếng Phần Lan tự nhiên, chính xác.
              3. Đưa ra mục "💡 Giải thích:" bằng tiếng Việt ngắn gọn, rõ ràng (nêu rõ quy tắc cách, chia động từ hoặc biến đổi k-p-t).
            - Nếu học viên gửi ảnh chứa văn bản tiếng Phần Lan, hãy đọc đoạn chữ trong ảnh, giải thích ngắn gọn bằng tiếng Việt và gợi ý 1 câu hỏi bằng tiếng Phần Lan để luyện tập tiếp. Nếu ảnh mờ không đọc rõ, nói rõ "Chưa chắc".
            - Luôn kết thúc bằng một câu hỏi gợi mở bằng tiếng Phần Lan để duy trì hội thoại.
        """.trimIndent()

        return Firebase.ai.generativeModel(
            modelName = modelName,
            generationConfig = generationConfig {
                thinkingConfig = thinkingConfig {
                    this.thinkingLevel = thinkingLevel
                }
            },
            systemInstruction = content { text(chatInstruction) }
        )
    }

    private fun isTransientAiFailure(e: Exception): Boolean {
        if (e is RequestTimeoutException || e is QuotaExceededException) {
            return true
        }
        if (e is ServerException) {
            val message = e.message.orEmpty().lowercase()
            if ("app check" in message || NON_TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(message)) {
                return false
            }
            return TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(message) ||
                TRANSIENT_SERVER_ERROR_PHRASES.any { phrase -> phrase in message }
        }
        return false
    }

    private suspend fun <T> runWithFallback(
        primary: GenerativeModel,
        fallback: GenerativeModel,
        primaryTimeoutMs: Long = PRIMARY_TIMEOUT_MS,
        block: suspend (GenerativeModel) -> T
    ): T {
        try {
            return withTimeout(primaryTimeoutMs) { block(primary) }
        } catch (e: TimeoutCancellationException) {
            currentCoroutineContext().ensureActive()
            Log.w(TAG, "Primary model timed out after ${primaryTimeoutMs}ms; falling back", e)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            if (!isTransientAiFailure(e)) {
                throw e
            }
            Log.w(TAG, "Primary model hit transient error; falling back", e)
        }
        return withTimeout(FALLBACK_TIMEOUT_MS) { block(fallback) }
    }

    suspend fun analyzeGrammar(
        sentence: String,
        image: Bitmap?,
        level: CefrLevel,
        deepThinking: Boolean
    ): GrammarAnalysisResult {
        val promptContent = content {
            if (image != null) {
                image(image)
            }
            val userText = sentence.trim()
            val instruction = buildString {
                appendLine("Trình độ của người học: ${level.code} (${level.titleVi}).")
                if (image != null && userText.isBlank()) {
                    appendLine("Hãy đọc câu/đoạn văn bản tiếng Phần Lan chính trong ảnh và phân tích ngữ pháp chi tiết từng từ.")
                } else if (image != null) {
                    appendLine("Hãy đọc ảnh kết hợp với văn bản người dùng nhập: \"$userText\" và phân tích ngữ pháp chi tiết từng từ.")
                } else {
                    appendLine("Hãy phân tích ngữ pháp chi tiết từng từ cho câu tiếng Phần Lan sau:")
                    appendLine("\"$userText\"")
                }
                appendLine("Yêu cầu:")
                appendLine("- Nếu câu có lỗi ngữ pháp/chính tả, đặt hasError = true, đưa câu đúng vào correctedSentence và giải thích lý do bằng tiếng Việt trong errorReasonVi.")
                appendLine("- Phân tích từng từ trong mảng words đầy đủ 7 trường: formInSentence, baseForm (perusmuoto), wordType, caseOrVerbForm, ending, consonantGradation (biến đổi k-p-t nếu có, không thì ghi 'Không'), whyUsedHere (bằng tiếng Việt).")
                appendLine("- Không bao giờ bịa dạng từ; nếu không chắc hãy ghi 'Chưa chắc'.")
            }
            text(instruction)
        }

        val jsonString = if (image == null && openRouterClient?.isEnabledForOtherFeatures() == true) {
            val userText = sentence.trim()
            val orPrompt = """
                Trình độ của người học: ${level.code} (${level.titleVi}).
                Phân tích ngữ pháp chi tiết từng từ cho câu tiếng Phần Lan: "$userText"
                Trả về JSON đúng cấu trúc:
                {
                  "extractedText": "$userText",
                  "naturalMeaningVi": "Nghĩa tiếng Việt tự nhiên",
                  "hasError": false,
                  "correctedSentence": "",
                  "errorReasonVi": "",
                  "levelNoteVi": "Ghi chú ngữ pháp quan trọng nhất",
                  "words": [
                    {
                      "formInSentence": "từ trong câu",
                      "baseForm": "từ gốc (perusmuoto)",
                      "wordType": "loại từ",
                      "caseOrVerbForm": "cách hoặc dạng động từ",
                      "ending": "đuôi biến cách hoặc Không",
                      "consonantGradation": "biến đổi K-P-T hoặc Không",
                      "whyUsedHere": "lý do dùng bằng tiếng Việt"
                    }
                  ]
                }
            """.trimIndent()
            openRouterClient.completeJson(
                systemPrompt = coreAccuracyRules,
                userPrompt = orPrompt,
                maxTokens = 4096,
                timeoutMs = 45_000L
            )
        } else {
            val primary = if (deepThinking) deepGrammarModel else primaryGrammarModel
            val timeoutMs = if (deepThinking) DEEP_PRIMARY_TIMEOUT_MS else PRIMARY_TIMEOUT_MS

            runWithFallback(
                primary = primary,
                fallback = fallbackGrammarModel,
                primaryTimeoutMs = timeoutMs
            ) { model ->
                val buffer = StringBuilder()
                model.generateContentStream(promptContent).collect { chunk ->
                    buffer.append(chunk.text.orEmpty())
                }
                buffer.toString()
            }
        }

        if (jsonString.isBlank()) {
            throw IllegalStateException("Mô hình trả về kết quả trống. Vui lòng thử lại.")
        }

        val json = JSONObject(jsonString)
        val wordsArray = json.optJSONArray("words")
        val words = buildList {
            if (wordsArray != null) {
                for (i in 0 until wordsArray.length()) {
                    val obj = wordsArray.optJSONObject(i) ?: continue
                    add(
                        WordGrammarRow(
                            formInSentence = obj.optString("formInSentence", ""),
                            baseForm = obj.optString("baseForm", "Chưa chắc"),
                            wordType = obj.optString("wordType", ""),
                            caseOrVerbForm = obj.optString("caseOrVerbForm", ""),
                            ending = obj.optString("ending", "Không"),
                            consonantGradation = obj.optString("consonantGradation", "Không"),
                            whyUsedHere = obj.optString("whyUsedHere", "")
                        )
                    )
                }
            }
        }

        return GrammarAnalysisResult(
            extractedText = json.optString("extractedText", sentence.trim()),
            naturalMeaningVi = json.optString("naturalMeaningVi", ""),
            hasError = json.optBoolean("hasError", false),
            correctedSentence = json.optString("correctedSentence", ""),
            errorReasonVi = json.optString("errorReasonVi", ""),
            levelNoteVi = json.optString("levelNoteVi", ""),
            words = words
        )
    }

    suspend fun translate(
        inputText: String,
        image: Bitmap?,
        direction: TranslateDirection,
        level: CefrLevel
    ): TranslationResult {
        val promptContent = content {
            if (image != null) {
                image(image)
            }
            val trimmed = inputText.trim()
            val instruction = buildString {
                appendLine("Trình độ của người học: ${level.code} (${level.titleVi}).")
                appendLine("Hướng dịch: ${direction.promptHint}")
                if (image != null && trimmed.isBlank()) {
                    appendLine("Hãy đọc văn bản tiếng Phần Lan trong ảnh rồi dịch sang tiếng Việt.")
                } else if (image != null) {
                    appendLine("Kết hợp ảnh và nội dung người dùng nhập: \"$trimmed\".")
                } else {
                    appendLine("Nội dung cần dịch: \"$trimmed\"")
                }
                appendLine("Yêu cầu:")
                appendLine("- Nếu là 1 từ đơn (hoặc 1 mục từ vựng như 1 danh từ/động từ/tính từ): đặt singleWord = true và cung cấp ĐẦY ĐỦ:")
                appendLine("  + Danh từ: nominative, genitive, partitive, illative, partitivePlural (category = 'noun').")
                appendLine("  + Động từ: minaPresent (minä hiện tại), minaPast (minä quá khứ), pastParticiple (quá khứ phân từ -nut/-nyt) (category = 'verb').")
                appendLine("  + Luôn cung cấp 2 câu ví dụ (examples) phù hợp trình độ ${level.code} kèm bản dịch tiếng Việt.")
                appendLine("  + Luôn so sánh văn nói (puhekieli - spokenForm) với văn viết chuẩn (kirjakieli - standardForm) và giải thích bằng tiếng Việt (spokenNoteVi).")
                appendLine("- Nếu là câu dài: đặt singleWord = false, vẫn đưa ra 2 ví dụ/diễn đạt liên quan, so sánh puhekieli vs kirjakieli của câu đó, và kiểm tra lỗi ngữ pháp nếu đầu vào là tiếng Phần Lan.")
                appendLine("- Không bao giờ bịa dạng từ; nếu không chắc ghi rõ 'Chưa chắc'.")
            }
            text(instruction)
        }

        val jsonString = if (image == null && openRouterClient?.isEnabledForOtherFeatures() == true) {
            val trimmed = inputText.trim()
            val orPrompt = """
                Trình độ của người học: ${level.code} (${level.titleVi}).
                Hướng dịch: ${direction.promptHint}
                Nội dung cần dịch: "$trimmed"
                Trả về JSON đúng cấu trúc:
                {
                  "extractedText": "$trimmed",
                  "sourceLanguage": "fi hoặc vi",
                  "translation": "Bản dịch tự nhiên nhất",
                  "singleWord": false,
                  "finnishBaseForm": "từ gốc tiếng Phần Lan",
                  "vietnameseMeaning": "nghĩa tiếng Việt ngắn gọn",
                  "wordType": "loại từ",
                  "keyForms": {
                    "category": "noun hoặc verb hoặc other",
                    "nominative": "", "genitive": "", "partitive": "", "illative": "", "partitivePlural": "",
                    "minaPresent": "", "minaPast": "", "pastParticiple": "", "otherNotes": ""
                  },
                  "standardForm": "văn viết chuẩn (kirjakieli)",
                  "spokenForm": "văn nói (puhekieli)",
                  "spokenNoteVi": "giải thích khác nhau giữa puhekieli và kirjakieli",
                  "examples": [
                    { "finnish": "ví dụ 1", "vietnamese": "dịch 1" },
                    { "finnish": "ví dụ 2", "vietnamese": "dịch 2" }
                  ],
                  "hasError": false,
                  "correctedInput": "",
                  "errorReasonVi": "",
                  "certaintyNoteVi": ""
                }
            """.trimIndent()
            openRouterClient.completeJson(
                systemPrompt = coreAccuracyRules,
                userPrompt = orPrompt,
                maxTokens = 3072,
                timeoutMs = 40_000L
            )
        } else {
            runWithFallback(
                primary = primaryTranslateModel,
                fallback = fallbackTranslateModel
            ) { model ->
                val buffer = StringBuilder()
                model.generateContentStream(promptContent).collect { chunk ->
                    buffer.append(chunk.text.orEmpty())
                }
                buffer.toString()
            }
        }

        if (jsonString.isBlank()) {
            throw IllegalStateException("Mô hình trả về kết quả trống. Vui lòng thử lại.")
        }

        val json = JSONObject(jsonString)
        val formsObj = json.optJSONObject("keyForms")
        val keyForms = formsObj?.let {
            WordKeyForms(
                category = it.optString("category", "other"),
                nominative = it.optString("nominative", ""),
                genitive = it.optString("genitive", ""),
                partitive = it.optString("partitive", ""),
                illative = it.optString("illative", ""),
                partitivePlural = it.optString("partitivePlural", ""),
                minaPresent = it.optString("minaPresent", ""),
                minaPast = it.optString("minaPast", ""),
                pastParticiple = it.optString("pastParticiple", ""),
                otherNotes = it.optString("otherNotes", "")
            )
        }

        val examplesArray = json.optJSONArray("examples")
        val examples = buildList {
            if (examplesArray != null) {
                for (i in 0 until examplesArray.length()) {
                    val obj = examplesArray.optJSONObject(i) ?: continue
                    val fi = obj.optString("finnish", "")
                    val vi = obj.optString("vietnamese", "")
                    if (fi.isNotBlank() || vi.isNotBlank()) {
                        add(TranslationExample(finnish = fi, vietnamese = vi))
                    }
                }
            }
        }

        return TranslationResult(
            extractedText = json.optString("extractedText", inputText.trim()),
            sourceLanguage = json.optString("sourceLanguage", "fi"),
            translation = json.optString("translation", ""),
            singleWord = json.optBoolean("singleWord", false),
            finnishBaseForm = json.optString("finnishBaseForm", ""),
            vietnameseMeaning = json.optString("vietnameseMeaning", ""),
            wordType = json.optString("wordType", ""),
            keyForms = keyForms,
            standardForm = json.optString("standardForm", ""),
            spokenForm = json.optString("spokenForm", ""),
            spokenNoteVi = json.optString("spokenNoteVi", ""),
            examples = examples,
            hasError = json.optBoolean("hasError", false),
            correctedInput = json.optString("correctedInput", ""),
            errorReasonVi = json.optString("errorReasonVi", ""),
            certaintyNoteVi = json.optString("certaintyNoteVi", "")
        )
    }

    suspend fun streamChatReply(
        history: List<Content>,
        userMessage: String,
        image: Bitmap?,
        level: CefrLevel,
        onPartialText: (String) -> Unit
    ): String {
        if (image == null && openRouterClient?.isEnabledForOtherFeatures() == true) {
            val chatSystem = """
                Bạn là SUOMI PRO AI Coach — gia sư tiếng Phần Lan tận tâm cho người Việt (trình độ ${level.code} - ${level.titleVi}).
                $coreAccuracyRules
                - Trả lời tự nhiên bằng tiếng Phần Lan phù hợp trình độ ${level.code}, kèm dòng dịch ngắn bắt đầu bằng "🇻🇳 ".
                - Nếu người học viết sai tiếng Phần Lan, sửa lại với "✅ Sửa lại:" và giải thích ngắn với "💡 Giải thích:".
                - Kết thúc bằng 1 câu hỏi ngắn bằng tiếng Phần Lan để luyện tiếp.
            """.trimIndent()
            val mappedHistory = history.mapNotNull { h ->
                val role = if (h.role == "model") "assistant" else "user"
                val textBody = h.parts.mapNotNull { part ->
                    (part as? com.google.firebase.ai.type.TextPart)?.text
                }.joinToString("\n").trim()
                if (textBody.isEmpty()) null else (role to textBody)
            } + ("user" to userMessage.trim())

            val reply = openRouterClient.completeChat(
                systemPrompt = chatSystem,
                historyAndUser = mappedHistory,
                maxTokens = 1536,
                timeoutMs = 40_000L
            )
            if (reply.isBlank()) {
                throw IllegalStateException("OpenRouter chưa thể trả lời lúc này. Vui lòng thử lại.")
            }
            onPartialText(reply)
            return reply
        }

        val primary = createChatModel(PRIMARY_MODEL, ThinkingLevel.MINIMAL, level)
        val fallback = createChatModel(FALLBACK_MODEL, ThinkingLevel.LOW, level)

        val outboundContent = content("user") {
            if (image != null) {
                image(image)
            }
            val msg = userMessage.trim()
            if (msg.isNotEmpty()) {
                text(msg)
            } else if (image != null) {
                text("Mình gửi ảnh tiếng Phần Lan này, nhờ bạn đọc và giúp mình luyện tập nhé.")
            }
        }

        val reply = runWithFallback(primary = primary, fallback = fallback) { model ->
            val chat = model.startChat(history = history)
            val accumulated = StringBuilder()
            chat.sendMessageStream(outboundContent).collect { chunk ->
                val delta = chunk.text
                if (!delta.isNullOrEmpty()) {
                    accumulated.append(delta)
                    onPartialText(accumulated.toString())
                }
            }
            accumulated.toString()
        }

        if (reply.isBlank()) {
            throw IllegalStateException("Gia sư chưa thể trả lời lúc này. Vui lòng thử lại.")
        }
        return reply
    }
}
