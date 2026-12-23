package com.example.data

import android.util.Log
import com.example.model.CefrLevel
import com.example.model.ChunkGloss
import com.example.model.DeepSentenceAnalysis
import com.example.model.DeepWordAnalysis
import com.example.model.GeminiModelOption
import com.example.model.LinkedGrammarPoint
import com.example.model.SentenceStructure
import com.example.model.WordLinkGroup
import com.google.firebase.Firebase
import com.google.firebase.ai.GenerativeModel
import com.google.firebase.ai.ai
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
import org.json.JSONArray
import org.json.JSONObject

private const val TAG = "DeepArticleAnalyzer"
private const val FALLBACK_MODEL_NAME = "gemini-3.5-flash-lite"
private const val VERIFY_MODEL_NAME = "gemini-4-hydrogen"
private const val FALLBACK_TIMEOUT_MS = 35_000L
private const val VERIFY_PRIMARY_TIMEOUT_MS = 30_000L

private val TRANSIENT_HTTP_REGEX = Regex("\\b(?:429|503|504)\\b")
private val NON_TRANSIENT_HTTP_REGEX = Regex("\\b(?:400|401|403)\\b")
private val TRANSIENT_PHRASES = listOf(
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

class DeepArticleAnalyzerService {

    private val availableFormulaIds = GrammarFormulaBank.formulas.joinToString(", ") {
        "${it.id} (${it.titleVi})"
    }

    private val deepAnalysisSchema: Schema = Schema.obj(
        properties = mapOf(
            "naturalTranslationVi" to Schema.string(description = "Dịch tiếng Việt tự nhiên, sát văn phong báo chí/đời sống."),
            "literalChunks" to Schema.array(
                items = Schema.obj(
                    properties = mapOf(
                        "finnishChunk" to Schema.string(description = "Cụm từ tiếng Phần Lan theo đúng trật tự câu."),
                        "vietnameseGloss" to Schema.string(description = "Nghĩa dịch sát từng cụm bằng tiếng Việt.")
                    )
                ),
                description = "Dịch sát nghĩa từng cụm (literal chunk-by-chunk) bao phủ toàn bộ câu."
            ),
            "structure" to Schema.obj(
                properties = mapOf(
                    "sentenceType" to Schema.string(description = "Loại câu (vd: Câu đơn khẳng định, Câu phức có cụm phân từ định ngữ, Câu bị động...)."),
                    "clauses" to Schema.array(
                        items = Schema.string(),
                        description = "Các mệnh đề hoặc cụm cú pháp chính trong câu."
                    ),
                    "subject" to Schema.string(description = "Chủ ngữ (Subjekti) và giải thích ngắn."),
                    "verbChain" to Schema.string(description = "Chuỗi động từ (Predikaatti / chuỗi trợ động từ + phân từ + tiểu từ)."),
                    "obj" to Schema.string(description = "Tân ngữ (Objekti) và loại tân ngữ (totaali/partitiivi) nếu có."),
                    "adverbials" to Schema.string(description = "Trạng ngữ (Adverbiaali: thời gian, nơi chốn, cách thức...) nếu có.")
                )
            ),
            "wordLinks" to Schema.array(
                items = Schema.obj(
                    properties = mapOf(
                        "groupId" to Schema.integer(description = "ID nhóm liên kết bắt đầu từ 0."),
                        "labelVi" to Schema.string(description = "Tên ngắn của nhóm liên kết (vd: 'Chuỗi động từ kép', 'Cụm tân ngữ + phân từ đồng dạng', 'Rektio saapua + mihin')."),
                        "linkType" to Schema.string(description = "Loại liên kết: 'multi_word_verb' | 'rektio' | 'agreement' | 'possession' | 'adverb_modifier' | 'subject_verb'."),
                        "wordIndices" to Schema.array(
                            items = Schema.integer(),
                            description = "Danh sách chỉ số 0-based của các từ thuộc nhóm liên kết này (khớp đúng index trong mảng words)."
                        ),
                        "headWord" to Schema.string(description = "Từ trung tâm / từ chi phối trong nhóm."),
                        "relationVi" to Schema.string(description = "Giải thích rõ từ nào bổ nghĩa hoặc chi phối cách/dạng của từ nào bằng tiếng Việt.")
                    )
                ),
                description = "Các nhóm liên kết từ (động từ nhiều từ, rektio, sự đồng dạng kongruenssi, sở hữu, bổ ngữ)."
            ),
            "words" to Schema.array(
                items = Schema.obj(
                    properties = mapOf(
                        "index" to Schema.integer(description = "Thứ tự 0-based của từ trong câu."),
                        "wordInSentence" to Schema.string(description = "Từ đúng như xuất hiện trong câu (giữ nguyên hoa/thường, bỏ dấu câu cuối)."),
                        "baseForm" to Schema.string(description = "Từ gốc từ điển (perusmuoto). Nếu không chắc ghi 'Chưa chắc'."),
                        "wordType" to Schema.string(description = "Loại từ tiếng Việt (Danh từ, Động từ, Trợ động từ, Phân từ, Tính từ, Trạng từ, Tiểu từ...)."),
                        "stem" to Schema.string(description = "Thân từ (vartalo) sau khi tách đuôi."),
                        "endings" to Schema.array(
                            items = Schema.string(),
                            description = "Tách RIÊNG từng hậu tố/đuôi biến cách theo đúng thứ tự (vd: ['-nee-', '-n'] hoặc ['-mättömä-', '-n'] hoặc ['-ssa']). Mảng rỗng nếu là từ gốc không đuôi."
                        ),
                        "grammarForm" to Schema.string(description = "Cách / thì / ngôi / dạng phân từ chính xác (vd: 'NUT-partisiippi chủ động của ampua (kết hợp on tạo Perfekti)', 'Genetiivi-akkusatiivi số ít')."),
                        "consonantGradation" to Schema.string(description = "Biến đổi phụ âm K-P-T nếu thực sự có (vd: 'K-P-T ngược: t → tt (miehittämätön → miehittämättömän)'), nếu không có ghi 'Không'."),
                        "causedByWord" to Schema.string(description = "TỪ NÀO trong câu gây ra dạng/cách này (vd: 'Động từ on ampunut alas (tân ngữ toàn phần)' hoặc 'Đồng dạng với ilma-aluksen')."),
                        "whyUsedHere" to Schema.string(description = "Giải thích TẠI SAO dùng dạng/cách này bằng tiếng Việt dễ hiểu cho người học B1."),
                        "contrastiveMeaning" to Schema.string(description = "Nếu đổi sang một dạng/cách khác phổ biến thì nghĩa sẽ đổi thế nào (vd: 'Nếu dùng partitiivi ilma-alusta thì hiểu là bắn vào nhưng chưa chắc đã hạ hoàn toàn')."),
                        "similarExample" to Schema.string(description = "1 câu ví dụ tương tự (tiếng Phần Lan + nghĩa tiếng Việt) giúp nhớ nhanh cấu trúc."),
                        "vietnameseGloss" to Schema.string(description = "Nghĩa tiếng Việt ngắn gọn của từ này trong câu."),
                        "uncertain" to Schema.boolean(description = "True nếu có chi tiết chưa chắc chắn và đã ghi 'Chưa chắc'.")
                    )
                ),
                description = "Phân tích ĐẦY ĐỦ MỌI TỪ trong câu theo đúng thứ tự, TUYỆT ĐỐI không bỏ sót từ nào."
            ),
            "grammarPoints" to Schema.array(
                items = Schema.obj(
                    properties = mapOf(
                        "titleVi" to Schema.string(description = "Tên điểm ngữ pháp xuất hiện trong câu."),
                        "explanationInSentenceVi" to Schema.string(description = "Giải thích ngắn gọn cách điểm ngữ pháp này hoạt động trong chính câu này."),
                        "formulaId" to Schema.string(description = "Chọn ID công thức khớp nhất từ danh sách hệ thống, hoặc chuỗi rỗng nếu chưa có.")
                    )
                ),
                description = "Các điểm ngữ pháp quan trọng trong câu gắn với kho Công thức."
            )
        )
    )

    private val verificationSchema: Schema = Schema.obj(
        properties = mapOf(
            "verificationNoteVi" to Schema.string(description = "Nhận xét kiểm duyệt lần 2 bằng tiếng Việt (vd: 'Đã kiểm tra 10/10 từ: khớp gốc từ, phân từ, rektio và K-P-T.' hoặc nêu rõ các điểm đã chỉnh sửa/còn nghi ngờ)."),
            "correctionsMade" to Schema.array(
                items = Schema.string(),
                description = "Danh sách các lỗi đã phát hiện và sửa từ bản phân tích lần 1 (rỗng nếu lần 1 đã chính xác hoàn toàn)."
            ),
            "hasDoubt" to Schema.boolean(description = "True nếu vẫn còn chi tiết chưa chắc chắn cần đánh dấu 'Chưa chắc'."),
            "updatedWords" to Schema.array(
                items = Schema.obj(
                    properties = mapOf(
                        "index" to Schema.integer(description = "Index 0-based của từ cần cập nhật."),
                        "baseForm" to Schema.string(),
                        "wordType" to Schema.string(),
                        "stem" to Schema.string(),
                        "endings" to Schema.array(items = Schema.string()),
                        "grammarForm" to Schema.string(),
                        "consonantGradation" to Schema.string(),
                        "causedByWord" to Schema.string(),
                        "whyUsedHere" to Schema.string(),
                        "contrastiveMeaning" to Schema.string(),
                        "uncertain" to Schema.boolean()
                    )
                ),
                description = "CHỈ liệt kê những từ cần sửa hoặc cần gắn cờ uncertain=true / 'Chưa chắc'. Để mảng rỗng [] nếu mọi từ ở lần 1 đã chính xác!"
            )
        )
    )

    private val pass1SystemPrompt = """
        Bạn là chuyên gia ngôn ngữ học tiếng Phần Lan (suomen kieli) dạy cho người Việt trình độ B1 (mục tiêu YKI & làm việc tại Phần Lan).
        QUY TẮC TỐI THƯỢNG:
        1. MỌI giải thích, nhận xét, tên loại từ và lý do đều viết bằng tiếng Việt tự nhiên, chuẩn xác, dễ hiểu.
        2. TUYỆT ĐỐI KHÔNG bỏ sót bất kỳ từ nào trong câu (kể cả trợ động từ ngắn như 'on', tiểu từ như 'alas', liên từ như 'ja').
        3. KHÔNG BAO GIỜ bịa đặt từ gốc, đuôi biến cách hay quy tắc K-P-T. Nếu không chắc chắn 100%, hãy ghi rõ "Chưa chắc" và đặt uncertain = true.
        4. Đặc biệt cẩn thận với các bẫy ngữ pháp tiếng Phần Lan:
           - Thì Perfekti (on + NUT-partisiippi): trợ động từ 'on' gốc là 'olla', còn từ thứ hai (vd: 'ampunut') gốc là động từ chính ('ampua'), TUYỆT ĐỐI KHÔNG nhầm là phân từ của 'olla'!
           - Cụm động từ tiểu từ (partikkeliverbi) như 'ampua alas' phải được liên kết với nhau trong wordLinks.
           - Cụm phân từ định ngữ (partisiippiattribuutti) như 'saapuneen ... miehittämättömän ilma-aluksen': tất cả các phân từ bổ nghĩa đồng dạng (kongruenssi) với danh từ chính phải được liên kết cùng nhóm và tách rõ thân + từng hậu tố (vd: saapu + -nee- + -n; miehittä + -mättömä- + -n với K-P-T ngược t → tt; ilma-alukse + -n).
           - Rektio: chỉ rõ động từ/phân từ nào chi phối cách của danh từ (vd: 'ilmatilaan' ở Illatiivi là do rektio của 'saapuneen' [saapua + mihin]).
        5. Gắn formulaId khớp nhất từ kho công thức sau (nếu phù hợp): $availableFormulaIds
    """.trimIndent()

    private val pass2VerifierPrompt = """
        Bạn là Giám khảo Ngôn ngữ học tiếng Phần Lan (Lớp kiểm duyệt độc lập lần 2).
        Nhiệm vụ của bạn là RÀ SOÁT KỸ bản phân tích JSON lần 1 cho câu tiếng Phần Lan gốc và SỬA MỌI SAI SÓT về:
        1. Từ gốc (perusmuoto) sai hoặc nhầm động từ (ví dụ: nhầm NUT-partisiippi của động từ chính thành của 'olla').
        2. Tách thân từ (stem) và từng đuôi (endings) chưa chính xác.
        3. Nhận diện sai biến âm K-P-T (bịa ra K-P-T khi không có, hoặc bỏ sót K-P-T ngược như t → tt ở đuôi -maton/-mätön → -mattoma-/-mättömä-).
        4. Sai tên cách (Nominatiivi / Genetiivi / Akkusatiivi / Partitiivi / Illatiivi...) hoặc sai từ chi phối (causedByWord / rektio).
        5. Bất kỳ điểm nào không chắc chắn 100% phải đánh dấu "Chưa chắc" và uncertain = true.
        Nếu một từ ở lần 1 đã hoàn toàn đúng, KHÔNG cần đưa vào mảng updatedWords. Chỉ trả về những từ cần sửa hoặc đánh dấu chưa chắc.
    """.trimIndent()

    private fun buildModel(
        modelName: String,
        thinkingLevel: ThinkingLevel,
        schema: Schema,
        maxTokens: Int,
        instruction: String
    ): GenerativeModel = Firebase.ai.generativeModel(
        modelName = modelName,
        generationConfig = generationConfig {
            responseMimeType = "application/json"
            responseSchema = schema
            maxOutputTokens = maxTokens
            thinkingConfig = thinkingConfig {
                this.thinkingLevel = thinkingLevel
            }
        },
        systemInstruction = content { text(instruction) }
    )

    private fun isTransientAiFailure(e: Exception): Boolean {
        if (e is RequestTimeoutException || e is QuotaExceededException) return true
        if (e is ServerException) {
            val msg = e.message.orEmpty().lowercase()
            if ("app check" in msg || NON_TRANSIENT_HTTP_REGEX.containsMatchIn(msg)) return false
            return TRANSIENT_HTTP_REGEX.containsMatchIn(msg) ||
                TRANSIENT_PHRASES.any { it in msg }
        }
        return false
    }

    private suspend fun streamJsonWithFallback(
        primary: GenerativeModel,
        fallback: GenerativeModel,
        primaryTimeoutMs: Long,
        prompt: String
    ): Pair<String, Boolean> {
        try {
            val text = withTimeout(primaryTimeoutMs) {
                val sb = StringBuilder()
                primary.generateContentStream(prompt).collect { chunk ->
                    sb.append(chunk.text.orEmpty())
                }
                sb.toString()
            }
            if (text.isNotBlank()) return text to false
        } catch (e: TimeoutCancellationException) {
            currentCoroutineContext().ensureActive()
            Log.w(TAG, "Primary model timed out after ${primaryTimeoutMs}ms; falling back", e)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            if (!isTransientAiFailure(e)) throw e
            Log.w(TAG, "Primary model transient error; falling back", e)
        }

        val fallbackText = withTimeout(FALLBACK_TIMEOUT_MS) {
            val sb = StringBuilder()
            fallback.generateContentStream(prompt).collect { chunk ->
                sb.append(chunk.text.orEmpty())
            }
            sb.toString()
        }
        return fallbackText to true
    }

    suspend fun analyzeSentenceTwoPass(
        sentence: String,
        level: CefrLevel,
        selectedModel: GeminiModelOption,
        onStageChanged: (String) -> Unit
    ): DeepSentenceAnalysis {
        // --- PASS 1: Deep Morphological & Syntactic Analysis ---
        onStageChanged("Bước 1/2: Đang mổ xẻ sâu (${selectedModel.displayNameVi})...")

        val pass1Primary = buildModel(
            modelName = selectedModel.modelName,
            thinkingLevel = selectedModel.thinkingLevel,
            schema = deepAnalysisSchema,
            maxTokens = selectedModel.maxOutputTokens,
            instruction = pass1SystemPrompt
        )
        val pass1Fallback = buildModel(
            modelName = FALLBACK_MODEL_NAME,
            thinkingLevel = ThinkingLevel.MINIMAL,
            schema = deepAnalysisSchema,
            maxTokens = 8192,
            instruction = pass1SystemPrompt
        )

        val pass1Prompt = """
            Trình độ học viên: ${level.code} (${level.titleVi}, mục tiêu YKI & đi làm tại Phần Lan).
            Hãy mổ xẻ TOÀN DIỆN câu tiếng Phần Lan sau (không bỏ sót bất kỳ từ nào):
            "$sentence"

            Đảm bảo:
            1. Dịch tự nhiên + dịch sát từng cụm (literalChunks).
            2. Phân tích cấu trúc câu (structure): loại câu, mệnh đề, chủ ngữ, chuỗi động từ, tân ngữ, trạng ngữ.
            3. Nhóm liên kết từ (wordLinks) với wordIndices khớp đúng 0-based index của mảng words (bao gồm cụm động từ nhiều từ, rektio, đồng dạng kongruenssi, sở hữu).
            4. Phân tích MỌI TỪ (words): baseForm, wordType, stem, endings (tách riêng từng đuôi), grammarForm, consonantGradation, causedByWord, whyUsedHere, contrastiveMeaning (nếu dùng dạng khác nghĩa sẽ đổi sao), similarExample, vietnameseGloss, uncertain.
            5. Các điểm ngữ pháp gắn với formulaId trong kho Công thức.
        """.trimIndent()

        val (pass1JsonStr, usedFallbackPass1) = streamJsonWithFallback(
            primary = pass1Primary,
            fallback = pass1Fallback,
            primaryTimeoutMs = selectedModel.primaryTimeoutMs,
            prompt = pass1Prompt
        )
        if (pass1JsonStr.isBlank()) {
            throw IllegalStateException("Mô hình trả về dữ liệu trống ở bước phân tích.")
        }

        val initial = parsePass1Json(
            originalSentence = sentence,
            jsonString = pass1JsonStr,
            modelUsedLabel = if (usedFallbackPass1) "Gemini 3.5 Flash-Lite (Dự phòng)" else selectedModel.displayNameVi
        )

        // --- PASS 2: Independent Second AI Verification Check ---
        onStageChanged("Bước 2/2: AI kiểm duyệt chéo ngữ pháp & K-P-T...")

        return try {
            val pass2Primary = buildModel(
                modelName = VERIFY_MODEL_NAME,
                thinkingLevel = ThinkingLevel.LOW,
                schema = verificationSchema,
                maxTokens = 4096,
                instruction = pass2VerifierPrompt
            )
            val pass2Fallback = buildModel(
                modelName = FALLBACK_MODEL_NAME,
                thinkingLevel = ThinkingLevel.MINIMAL,
                schema = verificationSchema,
                maxTokens = 4096,
                instruction = pass2VerifierPrompt
            )

            val pass2Prompt = """
                Câu tiếng Phần Lan gốc:
                "$sentence"

                Bản phân tích JSON lần 1 cần kiểm duyệt:
                $pass1JsonStr

                Hãy kiểm tra từng từ trong mảng words (gốc từ, stem, từng đuôi endings, grammarForm, K-P-T, causedByWord, whyUsedHere). Nếu phát hiện bất kỳ sai sót nào, trả về các từ đã sửa trong updatedWords và tóm tắt rõ trong correctionsMade. Nếu nghi ngờ điểm nào, ghi rõ "Chưa chắc" và đặt uncertain = true.
            """.trimIndent()

            val (pass2JsonStr, _) = streamJsonWithFallback(
                primary = pass2Primary,
                fallback = pass2Fallback,
                primaryTimeoutMs = VERIFY_PRIMARY_TIMEOUT_MS,
                prompt = pass2Prompt
            )
            if (pass2JsonStr.isBlank()) {
                initial
            } else {
                applyVerificationPass(initial, pass2JsonStr)
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Log.w(TAG, "Second verification pass failed; returning pass-1 result with note", e)
            initial.copy(
                verifiedBySecondPass = false,
                verificationNoteVi = "Đã hoàn tất phân tích bước 1 (bước kiểm duyệt chéo lần 2 tạm gián đoạn — bạn có thể bấm Mổ xẻ lại nếu cần)."
            )
        }
    }

    private fun parsePass1Json(
        originalSentence: String,
        jsonString: String,
        modelUsedLabel: String
    ): DeepSentenceAnalysis {
        val json = JSONObject(jsonString)

        val chunks = mutableListOf<ChunkGloss>()
        val chunksArr = json.optJSONArray("literalChunks")
        if (chunksArr != null) {
            for (i in 0 until chunksArr.length()) {
                val obj = chunksArr.optJSONObject(i) ?: continue
                chunks.add(
                    ChunkGloss(
                        finnishChunk = obj.optString("finnishChunk", ""),
                        vietnameseGloss = obj.optString("vietnameseGloss", "")
                    )
                )
            }
        }

        val structObj = json.optJSONObject("structure")
        val structure = SentenceStructure(
            sentenceType = structObj?.optString("sentenceType", "").orEmpty(),
            clauses = structObj?.optJSONArray("clauses").toStringList(),
            subject = structObj?.optString("subject", "").orEmpty(),
            verbChain = structObj?.optString("verbChain", "").orEmpty(),
            obj = structObj?.optString("obj", "").orEmpty(),
            adverbials = structObj?.optString("adverbials", "").orEmpty()
        )

        val words = mutableListOf<DeepWordAnalysis>()
        val wordsArr = json.optJSONArray("words")
        if (wordsArr != null) {
            for (i in 0 until wordsArr.length()) {
                val obj = wordsArr.optJSONObject(i) ?: continue
                val baseForm = obj.optString("baseForm", "Chưa chắc")
                val grammarForm = obj.optString("grammarForm", "")
                val uncertain = obj.optBoolean("uncertain", false) ||
                    baseForm.contains("Chưa chắc", ignoreCase = true) ||
                    grammarForm.contains("Chưa chắc", ignoreCase = true)
                words.add(
                    DeepWordAnalysis(
                        index = obj.optInt("index", i),
                        wordInSentence = obj.optString("wordInSentence", ""),
                        baseForm = baseForm,
                        wordType = obj.optString("wordType", ""),
                        stem = obj.optString("stem", ""),
                        endings = obj.optJSONArray("endings").toStringList(),
                        grammarForm = grammarForm,
                        consonantGradation = obj.optString("consonantGradation", "Không"),
                        causedByWord = obj.optString("causedByWord", ""),
                        whyUsedHere = obj.optString("whyUsedHere", ""),
                        contrastiveMeaning = obj.optString("contrastiveMeaning", ""),
                        similarExample = obj.optString("similarExample", ""),
                        vietnameseGloss = obj.optString("vietnameseGloss", ""),
                        uncertain = uncertain
                    )
                )
            }
        }

        val wordLinks = mutableListOf<WordLinkGroup>()
        val linksArr = json.optJSONArray("wordLinks")
        if (linksArr != null) {
            for (i in 0 until linksArr.length()) {
                val obj = linksArr.optJSONObject(i) ?: continue
                val idxArr = obj.optJSONArray("wordIndices")
                val indices = buildList {
                    if (idxArr != null) {
                        for (j in 0 until idxArr.length()) {
                            val idxVal = idxArr.optInt(j, -1)
                            if (idxVal in words.indices) add(idxVal)
                        }
                    }
                }.distinct()
                if (indices.isNotEmpty()) {
                    wordLinks.add(
                        WordLinkGroup(
                            groupId = obj.optInt("groupId", i),
                            labelVi = obj.optString("labelVi", "Liên kết ${i + 1}"),
                            linkType = obj.optString("linkType", "agreement"),
                            wordIndices = indices,
                            headWord = obj.optString("headWord", ""),
                            relationVi = obj.optString("relationVi", "")
                        )
                    )
                }
            }
        }

        val grammarPoints = mutableListOf<LinkedGrammarPoint>()
        val gpArr = json.optJSONArray("grammarPoints")
        if (gpArr != null) {
            for (i in 0 until gpArr.length()) {
                val obj = gpArr.optJSONObject(i) ?: continue
                grammarPoints.add(
                    LinkedGrammarPoint(
                        titleVi = obj.optString("titleVi", ""),
                        explanationInSentenceVi = obj.optString("explanationInSentenceVi", ""),
                        formulaId = obj.optString("formulaId", "")
                    )
                )
            }
        }

        return DeepSentenceAnalysis(
            originalSentence = originalSentence,
            naturalTranslationVi = json.optString("naturalTranslationVi", ""),
            literalChunks = chunks,
            structure = structure,
            wordLinks = wordLinks,
            words = words,
            grammarPoints = grammarPoints,
            verifiedBySecondPass = false,
            verificationNoteVi = "",
            correctionsFromSecondPass = emptyList(),
            hasDoubt = words.any { it.uncertain },
            modelUsedLabel = modelUsedLabel
        )
    }

    private fun applyVerificationPass(
        initial: DeepSentenceAnalysis,
        pass2JsonStr: String
    ): DeepSentenceAnalysis {
        val json = JSONObject(pass2JsonStr)
        val noteVi = json.optString("verificationNoteVi", "Đã kiểm duyệt lần 2 hoàn tất.")
        val corrections = json.optJSONArray("correctionsMade").toStringList()
        val hasDoubtFlag = json.optBoolean("hasDoubt", false)

        val updatedMap = mutableMapOf<Int, JSONObject>()
        val updatedArr = json.optJSONArray("updatedWords")
        if (updatedArr != null) {
            for (i in 0 until updatedArr.length()) {
                val obj = updatedArr.optJSONObject(i) ?: continue
                val idx = obj.optInt("index", -1)
                if (idx >= 0) updatedMap[idx] = obj
            }
        }

        val mergedWords = initial.words.map { w ->
            val patch = updatedMap[w.index]
            if (patch == null) {
                w
            } else {
                val newBase = patch.optString("baseForm", w.baseForm).ifBlank { w.baseForm }
                val newGrammar = patch.optString("grammarForm", w.grammarForm).ifBlank { w.grammarForm }
                val newUncertain = patch.optBoolean("uncertain", w.uncertain) ||
                    newBase.contains("Chưa chắc", ignoreCase = true) ||
                    newGrammar.contains("Chưa chắc", ignoreCase = true)
                w.copy(
                    baseForm = newBase,
                    wordType = patch.optString("wordType", w.wordType).ifBlank { w.wordType },
                    stem = patch.optString("stem", w.stem).ifBlank { w.stem },
                    endings = patch.optJSONArray("endings")?.toStringList() ?: w.endings,
                    grammarForm = newGrammar,
                    consonantGradation = patch.optString("consonantGradation", w.consonantGradation)
                        .ifBlank { w.consonantGradation },
                    causedByWord = patch.optString("causedByWord", w.causedByWord)
                        .ifBlank { w.causedByWord },
                    whyUsedHere = patch.optString("whyUsedHere", w.whyUsedHere)
                        .ifBlank { w.whyUsedHere },
                    contrastiveMeaning = patch.optString("contrastiveMeaning", w.contrastiveMeaning)
                        .ifBlank { w.contrastiveMeaning },
                    uncertain = newUncertain
                )
            }
        }

        return initial.copy(
            words = mergedWords,
            verifiedBySecondPass = true,
            verificationNoteVi = noteVi,
            correctionsFromSecondPass = corrections,
            hasDoubt = hasDoubtFlag || mergedWords.any { it.uncertain }
        )
    }

    private fun JSONArray?.toStringList(): List<String> {
        if (this == null) return emptyList()
        return buildList {
            for (i in 0 until length()) {
                val s = optString(i, "").trim()
                if (s.isNotEmpty()) add(s)
            }
        }
    }
}
