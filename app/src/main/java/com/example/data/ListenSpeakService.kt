package com.example.data

import android.util.Log
import com.example.model.DialogueLine
import com.example.model.ListenTopic
import com.example.model.ListeningDialogueLesson
import com.example.model.ListeningQuestion
import com.example.model.PronunciationIssue
import com.example.model.SpeakingEvaluation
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

private const val TAG_LS_AI = "ListenSpeakService"
private const val LS_PRIMARY_MODEL = "gemini-3.5-flash-lite"
private const val LS_FALLBACK_MODEL = "gemini-4-hydrogen"

private const val LS_DIALOGUE_PRIMARY_TIMEOUT_MS = 32_000L
private const val LS_DIALOGUE_FALLBACK_TIMEOUT_MS = 35_000L
private const val LS_SPEECH_PRIMARY_TIMEOUT_MS = 35_000L
private const val LS_SPEECH_FALLBACK_TIMEOUT_MS = 35_000L
private const val LS_SHARED_POOL_SLOTS = 3

class ListenSpeakService(
    private val sharedCache: SharedAiCacheRepository? = null,
    private val openRouterClient: OpenRouterClient? = null
) {
    private val slotCounters = java.util.concurrent.ConcurrentHashMap<String, Int>()

    private fun nextSlot(bucketKey: String): Int {
        val current = slotCounters.getOrDefault(bucketKey, 0)
        slotCounters[bucketKey] = (current + 1) % LS_SHARED_POOL_SLOTS
        return current
    }

    private val dialogueSchema: Schema = Schema.obj(
        properties = mapOf(
            "titleFi" to Schema.string(description = "Short natural Finnish title of the dialogue."),
            "titleVi" to Schema.string(description = "Short natural Vietnamese title of the dialogue."),
            "contextVi" to Schema.string(description = "1-2 short Vietnamese sentences explaining who is speaking and the real-life situation in Finland."),
            "lines" to Schema.array(
                items = Schema.obj(
                    properties = mapOf(
                        "speaker" to Schema.string(description = "Speaker name (e.g., 'Mikko', 'Aino', 'Myyjä', 'Hoitaja')."),
                        "kirjakieli" to Schema.string(description = "Natural standard written Finnish (kirjakieli) version of the turn."),
                        "puhekieli" to Schema.string(description = "Authentic everyday spoken Finnish (puhekieli) version as Finns actually say it in daily life."),
                        "vietnamese" to Schema.string(description = "Concise, accurate, natural Vietnamese translation.")
                    )
                ),
                description = "6 to 8 conversational turns between 2 everyday speakers in Finland."
            ),
            "questions" to Schema.array(
                items = Schema.obj(
                    properties = mapOf(
                        "questionFi" to Schema.string(description = "Listening comprehension question in Finnish appropriate for the target CEFR level."),
                        "questionVi" to Schema.string(description = "Short Vietnamese translation of the question."),
                        "options" to Schema.array(
                            items = Schema.string(description = "Short Finnish answer choice with brief Vietnamese gloss in parentheses if helpful."),
                            description = "Exactly 4 answer choices."
                        ),
                        "correctIndex" to Schema.integer(description = "Zero-based index (0..3) of the single correct answer."),
                        "explanationVi" to Schema.string(description = "Concise Vietnamese explanation quoting the exact Finnish clue from the dialogue.")
                    )
                ),
                description = "Exactly 3 listening comprehension questions testing real understanding of the dialogue."
            ),
            "speakingPromptFi" to Schema.string(description = "A realistic Finnish follow-up prompt or roleplay line for the learner to speak aloud."),
            "speakingPromptVi" to Schema.string(description = "Clear Vietnamese instruction telling the learner what to say in Finnish.")
        )
    )

    private val speakingEvalSchema: Schema = Schema.obj(
        properties = mapOf(
            "recognizedFinnish" to Schema.string(description = "Exact Finnish words heard from the learner's recording (or cleaned recognized text). If silent/unclear, write '[không nghe rõ]'."),
            "pronunciationScore" to Schema.integer(description = "Pronunciation clarity score from 0 to 100 based on Finnish vowel length (a/aa), double consonants (k/kk, t/tt), umlauts (ä/ö/y), and stress on first syllable."),
            "naturalnessScore" to Schema.integer(description = "Grammar & Finnish naturalness score from 0 to 100."),
            "mispronouncedWords" to Schema.array(
                items = Schema.obj(
                    properties = mapOf(
                        "word" to Schema.string(description = "Exact Finnish word that was mispronounced, dropped, or awkwardly stressed."),
                        "issueVi" to Schema.string(description = "Short Vietnamese description of the exact phonetic/pronunciation mistake (e.g., 'đọc ngắn nguyên âm đôi aa', 'nhầm ä thành a', 'thiếu phụ âm đôi kk')."),
                        "howToFixVi" to Schema.string(description = "Short, actionable Vietnamese tip on how to pronounce it properly.")
                    )
                ),
                description = "List of specific mispronounced Finnish words (empty array ONLY if pronunciation was genuinely clean and accurate)."
            ),
            "naturalKirjakieli" to Schema.string(description = "More natural, grammatically polished standard written Finnish (Kirjakieli) sentence expressing the learner's intent."),
            "naturalPuhekieli" to Schema.string(description = "Authentic everyday spoken Finnish (Puhekieli) version native Finns would actually say."),
            "vietnameseMeaning" to Schema.string(description = "Natural, concise Vietnamese meaning of the improved Finnish sentence."),
            "coachSummaryVi" to Schema.string(description = "2 short encouraging Vietnamese sentences summarizing what was good and the #1 thing to fix next.")
        )
    )

    private fun buildDialogueModel(modelName: String, level: ThinkingLevel): GenerativeModel =
        Firebase.ai.generativeModel(
            modelName = modelName,
            generationConfig = generationConfig {
                responseMimeType = "application/json"
                responseSchema = dialogueSchema
                maxOutputTokens = 6144
                thinkingConfig = thinkingConfig { thinkingLevel = level }
            },
            systemInstruction = content {
                text(
                    """
                    Bạn là giáo viên tiếng Phần Lan bản ngữ chuyên thiết kế hội thoại đời sống thực tế tại Phần Lan cho người Việt (trình độ A1, A2, B1, B2).
                    QUY TẮC BẮT BUỘC:
                    1. Tạo hội thoại đời sống tự nhiên (6–8 lượt thoại), đúng độ khó CEFR được yêu cầu:
                       - A2: câu ngắn rõ ràng, ngữ pháp nền tảng (partitiivi, paikallissijat, mennyt aika), từ vựng sinh hoạt hằng ngày.
                       - B1: câu ghép tự nhiên, ý kiến/kế hoạch/giải quyết tình huống, rektio thông dụng, puhekieli đời thường.
                       - B2: sắc thái giao tiếp tự nhiên, thành ngữ đời sống, phân từ/bị động tự nhiên, lập luận rõ ràng.
                    2. MỖI lượt thoại PHẢI có cả bản Kirjakieli (văn viết chuẩn) và Puhekieli (khẩu ngữ thực tế như người Phần Lan nói hằng ngày: mä/sä/tää/ollaan/meen/tuutko...).
                    3. Dịch tiếng Việt ngắn gọn, tự nhiên, đúng ngữ cảnh (không dịch word-by-word cứng nhắc).
                    4. Tạo đúng 3 câu hỏi nghe hiểu (4 lựa chọn mỗi câu, đúng 1 đáp án đúng, giải thích ngắn trích dẫn chi tiết từ hội thoại).
                    5. Tạo 1 đề luyện nói gắn trực tiếp với tình huống hội thoại để học viên thực hành nói thành tiếng.
                    """.trimIndent()
                )
            }
        )

    private fun buildSpeakingEvalModel(modelName: String, level: ThinkingLevel): GenerativeModel =
        Firebase.ai.generativeModel(
            modelName = modelName,
            generationConfig = generationConfig {
                responseMimeType = "application/json"
                responseSchema = speakingEvalSchema
                maxOutputTokens = 2048
                thinkingConfig = thinkingConfig { thinkingLevel = level }
            },
            systemInstruction = content {
                text(
                    """
                    Bạn là huấn luyện viên phát âm và giao tiếp tiếng Phần Lan chuyên hướng dẫn người Việt.
                    QUY TẮC BẮT BUỘC:
                    1. Nghe thật kỹ (hoặc đối chiếu bản nhận giọng) để phát hiện CHÍNH XÁC các từ tiếng Phần Lan phát âm chưa chuẩn:
                       - Độ dài nguyên âm đơn/đôi (a vs aa, i vs ii, o vs oo...)
                       - Phụ âm đôi (kk, pp, tt, ss, ll, nn...)
                       - Nguyên âm ä, ö, y và nguyên âm đôi (uo, yö, ie, äy, öy)
                       - Trọng âm luôn rơi vào âm tiết đầu tiên trong tiếng Phần Lan.
                    2. Nếu file ghi âm im lặng, quá ồn hoặc không nghe rõ tiếng Phần Lan, ghi recognizedFinnish = "[không nghe rõ]", điểm 0, và nhắc người học nói gần micro hơn — KHÔNG BAO GIỜ bịa ra câu học viên không nói.
                    3. Luôn gợi ý câu tiếng Phần Lan tự nhiên hơn ở CẢ HAI DẠNG:
                       - naturalKirjakieli (văn viết chuẩn)
                       - naturalPuhekieli (khẩu ngữ người Phần Lan dùng hằng ngày)
                    4. Giải thích ngắn gọn, dễ hiểu bằng tiếng Việt, sát lỗi thực tế, không lan man.
                    """.trimIndent()
                )
            }
        )

    private val primaryDialogueModel by lazy { buildDialogueModel(LS_PRIMARY_MODEL, ThinkingLevel.MINIMAL) }
    private val fallbackDialogueModel by lazy { buildDialogueModel(LS_FALLBACK_MODEL, ThinkingLevel.LOW) }

    private val primarySpeechModel by lazy { buildSpeakingEvalModel(LS_PRIMARY_MODEL, ThinkingLevel.MINIMAL) }
    private val fallbackSpeechModel by lazy { buildSpeakingEvalModel(LS_FALLBACK_MODEL, ThinkingLevel.LOW) }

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
        input: Content,
        primaryTimeoutMs: Long,
        fallbackTimeoutMs: Long
    ): String {
        return try {
            withTimeout(primaryTimeoutMs) {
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
            streamFallback(fallback, input, fallbackTimeoutMs)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Throwable) {
            if (!isTransient(e)) throw e
            Log.w(TAG_LS_AI, "Primary ListenSpeak model failed transiently, switching to fallback", e)
            streamFallback(fallback, input, fallbackTimeoutMs)
        }
    }

    private suspend fun streamFallback(
        model: GenerativeModel,
        input: Content,
        timeoutMs: Long
    ): String = withTimeout(timeoutMs) {
        val sb = StringBuilder()
        model.generateContentStream(input).collect { chunk ->
            sb.append(chunk.text.orEmpty())
        }
        sb.toString()
    }

    suspend fun generateDialogueLesson(
        topic: ListenTopic,
        customTopic: String,
        levelCode: String
    ): ListeningDialogueLesson {
        val normalizedLevel = levelCode.uppercase().takeIf { it in setOf("A1", "A2", "B1", "B2") } ?: "B1"
        val cleanCustom = customTopic.trim()
        val scenario = if (cleanCustom.isNotEmpty()) {
            "Custom everyday situation in Finland requested by learner: \"$cleanCustom\""
        } else {
            topic.promptTopic
        }

        val prompt = content {
            text(
                """
                Tạo 1 bài luyện Nghe & Nói tiếng Phần Lan đời sống:
                - Trình độ CEFR: $normalizedLevel (chọn từ vựng và cấu trúc đúng chuẩn $normalizedLevel)
                - Chủ đề: $scenario
                - Độ dài: 6–8 lượt thoại tự nhiên, có đủ cả Kirjakieli, Puhekieli và bản dịch tiếng Việt.
                - Kèm đúng 3 câu hỏi nghe hiểu (4 lựa chọn/câu, giải thích tiếng Việt ngắn gọn).
                - Kèm 1 đề luyện nói phản xạ gắn với hội thoại.
                """.trimIndent()
            )
        }

        val cacheKey = if (cleanCustom.isEmpty()) {
            val slot = nextSlot("dialogue_${normalizedLevel}_${topic.id}")
            SharedAiCacheKey.forListenDialogue(topic.id, normalizedLevel, slot)
        } else {
            null
        }
        val cachedJson = cacheKey?.let { sharedCache?.getJson(it) }
        val jsonStr = if (!cachedJson.isNullOrBlank()) {
            cachedJson
        } else {
            val freshJson = if (openRouterClient?.isEnabledForOtherFeatures() == true) {
                val orPrompt = """
                    Tạo 1 bài luyện Nghe & Nói tiếng Phần Lan đời sống:
                    - Trình độ CEFR: $normalizedLevel
                    - Chủ đề: $scenario
                    Trả về JSON đúng cấu trúc:
                    {
                      "titleFi": "Tiêu đề tiếng Phần Lan",
                      "titleVi": "Tiêu đề tiếng Việt",
                      "contextVi": "1-2 câu mô tả tình huống tiếng Việt",
                      "lines": [
                        {
                          "speaker": "Tên người nói",
                          "kirjakieli": "Câu văn viết chuẩn tiếng Phần Lan",
                          "puhekieli": "Câu khẩu ngữ đời sống tiếng Phần Lan",
                          "vietnamese": "Bản dịch tiếng Việt tự nhiên"
                        }
                      ],
                      "questions": [
                        {
                          "questionFi": "Câu hỏi tiếng Phần Lan",
                          "questionVi": "Dịch tiếng Việt",
                          "options": ["A", "B", "C", "D"],
                          "correctIndex": 0,
                          "explanationVi": "Giải thích tiếng Việt ngắn"
                        }
                      ],
                      "speakingPromptFi": "Câu gợi ý luyện nói tiếng Phần Lan",
                      "speakingPromptVi": "Hướng dẫn luyện nói bằng tiếng Việt"
                    }
                    (6–8 lượt thoại, đúng 3 câu hỏi nghe hiểu).
                """.trimIndent()
                openRouterClient.completeJson(
                    systemPrompt = "Bạn là giáo viên tiếng Phần Lan bản ngữ thiết kế hội thoại thực tế (có đủ Kirjakieli, Puhekieli, dịch Việt, 3 câu hỏi nghe hiểu và đề luyện nói) cho người Việt.",
                    userPrompt = orPrompt,
                    maxTokens = 4096,
                    timeoutMs = 50_000L
                )
            } else {
                streamWithFailover(
                    primary = primaryDialogueModel,
                    fallback = fallbackDialogueModel,
                    input = prompt,
                    primaryTimeoutMs = LS_DIALOGUE_PRIMARY_TIMEOUT_MS,
                    fallbackTimeoutMs = LS_DIALOGUE_FALLBACK_TIMEOUT_MS
                )
            }
            if (cacheKey != null) {
                sharedCache?.putJson(
                    cacheKey = cacheKey,
                    kind = SharedAiCacheKind.LISTEN_DIALOGUE,
                    levelCode = normalizedLevel,
                    payloadJson = freshJson
                )
            }
            freshJson
        }

        val json = JSONObject(jsonStr)
        val linesArr = json.optJSONArray("lines")
        val lines = buildList {
            if (linesArr != null) {
                for (i in 0 until linesArr.length()) {
                    val obj = linesArr.optJSONObject(i) ?: continue
                    val kirja = obj.optString("kirjakieli", "").trim()
                    val puhe = obj.optString("puhekieli", "").trim()
                    if (kirja.isNotEmpty() || puhe.isNotEmpty()) {
                        add(
                            DialogueLine(
                                speaker = obj.optString("speaker", "Người ${i + 1}").ifBlank { "Người ${i + 1}" },
                                kirjakieli = kirja.ifBlank { puhe },
                                puhekieli = puhe.ifBlank { kirja },
                                vietnamese = obj.optString("vietnamese", "").trim()
                            )
                        )
                    }
                }
            }
        }
        if (lines.isEmpty()) {
            throw JSONException("Generated dialogue has no lines")
        }

        val qArr = json.optJSONArray("questions")
        val questions = buildList {
            if (qArr != null) {
                for (i in 0 until qArr.length()) {
                    val obj = qArr.optJSONObject(i) ?: continue
                    val optsArr = obj.optJSONArray("options")
                    val opts = buildList {
                        if (optsArr != null) {
                            for (j in 0 until optsArr.length()) {
                                val text = optsArr.optString(j, "").trim()
                                if (text.isNotEmpty()) add(text)
                            }
                        }
                    }
                    if (opts.size >= 2) {
                        val correct = obj.optInt("correctIndex", 0).coerceIn(0, opts.lastIndex)
                        add(
                            ListeningQuestion(
                                id = "q_${i}_${UUID.randomUUID().toString().take(6)}",
                                questionFi = obj.optString("questionFi", "").trim(),
                                questionVi = obj.optString("questionVi", "").trim(),
                                options = opts,
                                correctIndex = correct,
                                explanationVi = obj.optString("explanationVi", "").trim()
                            )
                        )
                    }
                }
            }
        }

        val fallbackSpeakFi = lines.lastOrNull()?.puhekieli.orEmpty()
        return ListeningDialogueLesson(
            id = "ls_${System.currentTimeMillis()}_${UUID.randomUUID().toString().take(5)}",
            levelCode = normalizedLevel,
            topicId = if (cleanCustom.isNotEmpty()) "custom" else topic.id,
            titleFi = json.optString("titleFi", topic.titleVi).ifBlank { topic.titleVi },
            titleVi = json.optString("titleVi", cleanCustom.ifBlank { topic.titleVi }).ifBlank { topic.titleVi },
            contextVi = json.optString("contextVi", "").trim(),
            lines = lines,
            questions = questions,
            speakingPromptFi = json.optString("speakingPromptFi", fallbackSpeakFi).ifBlank { fallbackSpeakFi },
            speakingPromptVi = json.optString(
                "speakingPromptVi",
                "Hãy nói lại hoặc trả lời tình huống trên bằng tiếng Phần Lan."
            ).trim()
        )
    }

    /**
     * Sends actual recorded AAC/M4A audio bytes directly to Gemini multimodal audio understanding
     * to detect real mispronounced Finnish words and suggest natural Kirjakieli + Puhekieli phrasing.
     */
    suspend fun evaluateRecordedAudio(
        audioBytes: ByteArray,
        targetReferenceFi: String,
        contextVi: String,
        levelCode: String
    ): SpeakingEvaluation {
        val normalizedLevel = levelCode.uppercase().takeIf { it in setOf("A1", "A2", "B1", "B2") } ?: "B1"
        val promptText = buildString {
            appendLine("Nghe thật kỹ đoạn ghi âm giọng nói tiếng Phần Lan của học viên Việt Nam (trình độ $normalizedLevel).")
            if (targetReferenceFi.isNotBlank()) {
                appendLine("- Câu mục tiêu / câu gợi ý: \"$targetReferenceFi\"")
            }
            if (contextVi.isNotBlank()) {
                appendLine("- Ngữ cảnh: $contextVi")
            }
            appendLine("Yêu cầu:")
            appendLine("1. Chép chính xác những gì học viên thực sự nói bằng tiếng Phần Lan vào recognizedFinnish (nếu im lặng/không rõ ghi '[không nghe rõ]').")
            appendLine("2. Chỉ rõ từng từ phát âm sai trong mispronouncedWords (nguyên âm đơn/đôi, phụ âm đôi, ä/ö/y, trọng âm đầu từ) kèm cách sửa ngắn gọn bằng tiếng Việt.")
            appendLine("3. Gợi ý câu tự nhiên hơn ở CẢ HAI DẠNG: naturalKirjakieli (văn viết chuẩn) và naturalPuhekieli (khẩu ngữ đời sống).")
        }

        val multimodalInput = content {
            inlineData(audioBytes, "audio/mp4")
            text(promptText)
        }

        val jsonStr = streamWithFailover(
            primary = primarySpeechModel,
            fallback = fallbackSpeechModel,
            input = multimodalInput,
            primaryTimeoutMs = LS_SPEECH_PRIMARY_TIMEOUT_MS,
            fallbackTimeoutMs = LS_SPEECH_FALLBACK_TIMEOUT_MS
        )

        return parseSpeakingEvaluation(jsonStr, targetReferenceFi)
    }

    /**
     * Evaluates Finnish text captured via Android's real SpeechRecognizer (fi-FI),
     * highlighting likely pronunciation/word mismatches and giving natural Kirjakieli + Puhekieli alternatives.
     */
    suspend fun evaluateRecognizedText(
        recognizedFi: String,
        targetReferenceFi: String,
        contextVi: String,
        levelCode: String
    ): SpeakingEvaluation {
        val normalizedLevel = levelCode.uppercase().takeIf { it in setOf("A1", "A2", "B1", "B2") } ?: "B1"
        val prompt = content {
            text(
                """
                Học viên Việt Nam (trình độ $normalizedLevel) vừa nói tiếng Phần Lan qua bộ nhận giọng fi-FI.
                - Máy nhận diện được: "$recognizedFi"
                - Câu mục tiêu / tình huống: "$targetReferenceFi"
                - Ngữ cảnh: $contextVi

                Yêu cầu:
                1. Giữ nguyên hoặc chuẩn hóa nhẹ câu máy nhận được vào recognizedFinnish.
                2. So sánh những từ bị nhận sai/thiếu/lệch âm do phát âm tiếng Phần Lan (nguyên âm dài, phụ âm đôi, ä/ö/y, chia đuôi) và liệt kê vào mispronouncedWords kèm cách đọc đúng.
                3. Đưa ra gợi ý câu tự nhiên hơn ở CẢ HAI DẠNG: naturalKirjakieli (văn viết chuẩn) và naturalPuhekieli (khẩu ngữ đời sống) cùng nghĩa tiếng Việt.
                """.trimIndent()
            )
        }

        val jsonStr = if (openRouterClient?.isEnabledForOtherFeatures() == true) {
            val orPrompt = """
                Học viên Việt Nam (trình độ $normalizedLevel) vừa nói tiếng Phần Lan qua bộ nhận giọng fi-FI.
                - Máy nhận diện được: "$recognizedFi"
                - Câu mục tiêu / tình huống: "$targetReferenceFi"
                - Ngữ cảnh: $contextVi

                Trả về JSON đúng cấu trúc:
                {
                  "recognizedFinnish": "Câu tiếng Phần Lan học viên đã nói",
                  "pronunciationScore": 80,
                  "naturalnessScore": 80,
                  "mispronouncedWords": [
                    { "word": "từ sai", "issueVi": "lỗi phát âm/nguyên âm đôi/phụ âm đôi", "howToFixVi": "cách đọc đúng" }
                  ],
                  "naturalKirjakieli": "Câu văn viết chuẩn tự nhiên hơn",
                  "naturalPuhekieli": "Câu khẩu ngữ tự nhiên hơn",
                  "vietnameseMeaning": "Nghĩa tiếng Việt",
                  "coachSummaryVi": "2 câu nhận xét ngắn gọn bằng tiếng Việt"
                }
            """.trimIndent()
            openRouterClient.completeJson(
                systemPrompt = "Bạn là huấn luyện viên phát âm và giao tiếp tiếng Phần Lan cho người Việt.",
                userPrompt = orPrompt,
                maxTokens = 2048,
                timeoutMs = 40_000L
            )
        } else {
            streamWithFailover(
                primary = primarySpeechModel,
                fallback = fallbackSpeechModel,
                input = prompt,
                primaryTimeoutMs = LS_SPEECH_PRIMARY_TIMEOUT_MS,
                fallbackTimeoutMs = LS_SPEECH_FALLBACK_TIMEOUT_MS
            )
        }

        return parseSpeakingEvaluation(jsonStr, targetReferenceFi)
    }

    private fun parseSpeakingEvaluation(jsonStr: String, targetReferenceFi: String): SpeakingEvaluation {
        val json = JSONObject(jsonStr)
        val issuesArr = json.optJSONArray("mispronouncedWords")
        val issues = buildList {
            if (issuesArr != null) {
                for (i in 0 until issuesArr.length()) {
                    val obj = issuesArr.optJSONObject(i) ?: continue
                    val word = obj.optString("word", "").trim()
                    if (word.isNotEmpty()) {
                        add(
                            PronunciationIssue(
                                word = word,
                                issueVi = obj.optString("issueVi", "").trim(),
                                howToFixVi = obj.optString("howToFixVi", "").trim()
                            )
                        )
                    }
                }
            }
        }

        return SpeakingEvaluation(
            targetReferenceFi = targetReferenceFi,
            recognizedFinnish = json.optString("recognizedFinnish", "[không nghe rõ]").ifBlank { "[không nghe rõ]" },
            pronunciationScore = json.optInt("pronunciationScore", 0).coerceIn(0, 100),
            naturalnessScore = json.optInt("naturalnessScore", 0).coerceIn(0, 100),
            mispronouncedWords = issues,
            naturalKirjakieli = json.optString("naturalKirjakieli", targetReferenceFi).trim(),
            naturalPuhekieli = json.optString("naturalPuhekieli", targetReferenceFi).trim(),
            vietnameseMeaning = json.optString("vietnameseMeaning", "").trim(),
            coachSummaryVi = json.optString("coachSummaryVi", "").trim()
        )
    }
}
