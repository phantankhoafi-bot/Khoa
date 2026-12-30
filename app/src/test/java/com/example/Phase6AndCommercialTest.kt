package com.example

import com.example.data.ArticleFetcher
import com.example.data.DeepArticleAnalyzerService
import com.example.data.GrammarFormulaBank
import com.example.data.OpenRouterApiException
import com.example.data.OpenRouterClient
import com.example.data.OpenRouterConfig
import com.example.data.SharedAiCacheKey
import com.example.model.ComicStyle
import com.example.model.DailyCardBucket
import com.example.model.DailyProgressCalculator
import com.example.model.DailyProgressState
import com.example.model.DailySrsSummary
import com.example.model.DeepSentenceAnalysis
import com.example.model.DeepWordAnalysis
import com.example.model.GeminiModelOption
import com.example.model.ORIGINAL_CHARACTER_BIBLE_EN
import com.example.model.PracticeCategory
import com.example.model.SavedWord
import com.example.model.SentenceStructure
import com.example.model.SrsRating
import com.example.model.SrsScheduler
import com.example.model.SrsWordRecord
import com.example.model.TodayPlanAction
import com.example.model.WeaknessItem
import com.example.util.FriendlyErrorMapper
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Assert.fail
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
class Phase6AndCommercialTest {

    // -------------------------------------------------------------------------
    // 1. 128 Finnish Grammar Formulas — Integrity, Uniqueness, Quality, Search
    // -------------------------------------------------------------------------
    @Test
    fun grammarFormulaBankHasExactly128UniqueCompleteFormulas() {
        val formulas = GrammarFormulaBank.formulas
        assertEquals("Grammar bank must contain exactly 128 formulas", 128, formulas.size)

        val uniqueIds = formulas.map { it.id.trim() }.toSet()
        assertEquals("All 128 formula IDs must be unique", 128, uniqueIds.size)

        val normalizedTitles = formulas.map {
            it.titleVi.replaceFirst(Regex("^\\d+\\.\\s*"), "").trim().lowercase()
        }.toSet()
        assertEquals("All 128 formula titles must be unique", 128, normalizedTitles.size)

        val allowedLevels = setOf("A1", "A2", "B1", "B2")
        val forbiddenTerms = listOf(
            "todo", "placeholder", "bước 1", "doraemon", "minecraft", "songoku", "voxel", "mèo ú"
        )

        formulas.forEach { f ->
            assertTrue("Formula ${f.id} has invalid level ${f.level}", f.level in allowedLevels)
            assertTrue("Formula ${f.id} has blank category", f.category.isNotBlank())
            assertTrue("Formula ${f.id} has blank titleVi", f.titleVi.isNotBlank())
            assertTrue("Formula ${f.id} has blank rulePattern", f.rulePattern.isNotBlank())
            assertTrue("Formula ${f.id} has blank memoryTipVi", f.memoryTipVi.isNotBlank())
            assertTrue("Formula ${f.id} has blank commonMistakeVi", f.commonMistakeVi.isNotBlank())
            assertTrue("Formula ${f.id} must have at least 2 examples", f.examples.size >= 2)
            f.examples.forEach { (fi, vi) ->
                assertTrue("Formula ${f.id} has blank Finnish example", fi.isNotBlank())
                assertTrue("Formula ${f.id} has blank Vietnamese example", vi.isNotBlank())
            }

            val combined = listOf(
                f.titleVi,
                f.rulePattern,
                f.memoryTipVi,
                f.commonMistakeVi,
                f.examples.joinToString(" ") { "${it.first} ${it.second}" }
            ).joinToString(" ").lowercase()

            forbiddenTerms.forEach { bad ->
                assertFalse("Formula ${f.id} contains forbidden term '$bad'", bad in combined)
            }
        }

        // All 4 CEFR levels must be populated and sum to 128
        val cefrProgress = DailyProgressCalculator.buildCefrProgress(formulas, emptySet())
        assertEquals(4, cefrProgress.size)
        assertEquals(128, cefrProgress.sumOf { it.totalFormulas })
        cefrProgress.forEach { row ->
            assertTrue("Level ${row.levelCode} should have formulas", row.totalFormulas > 0)
        }

        // Verify grammar accuracy fix for 'monta' + singular partitiivi
        val pluralPartitiivi = formulas.first { it.id == "partitiivi_monikko" }
        assertTrue(pluralPartitiivi.commonMistakeVi.contains("monta järveä"))

        // Verify search & filters
        val kptMatches = GrammarFormulaBank.search(query = "K-P-T")
        assertTrue("Search 'K-P-T' should return matches", kptMatches.isNotEmpty())
        val rektioB1 = GrammarFormulaBank.search(query = "rektio", levelFilter = "B1")
        assertTrue("Search 'rektio' at B1 should return matches", rektioB1.isNotEmpty())
        assertTrue(rektioB1.all { it.level == "B1" })
        val allViaEmpty = GrammarFormulaBank.search(query = "", levelFilter = "Tất cả", categoryFilter = "Tất cả")
        assertEquals(128, allViaEmpty.size)
    }

    // -------------------------------------------------------------------------
    // 2. XP, Daily Goal, Study Streak & Dynamic Today's Plan
    // -------------------------------------------------------------------------
    @Test
    fun xpDailyGoalAndStreakWorkDeterministicallyAcrossDays() {
        val day1 = 20_500L
        var state = DailyProgressState(dailyGoalXp = 50)

        // Day 1: award 20 XP -> streak becomes 1, goal not yet reached
        state = DailyProgressCalculator.awardXp(state, xpDelta = 20, todayEpochDay = day1)
        assertEquals(20, state.todayXp)
        assertEquals(20, state.totalXp)
        assertEquals(1, state.currentStreakDays)
        assertEquals(1, state.longestStreakDays)
        assertFalse(state.isDailyGoalReached)
        assertEquals(0.4f, state.goalProgressFraction, 0.001f)

        // Same Day 1: award 35 more XP -> goal reached, streak stays 1 (idempotent)
        state = DailyProgressCalculator.awardXp(state, xpDelta = 35, todayEpochDay = day1)
        assertEquals(55, state.todayXp)
        assertEquals(55, state.totalXp)
        assertEquals(1, state.currentStreakDays)
        assertEquals(1, state.longestStreakDays)
        assertTrue(state.isDailyGoalReached)
        assertEquals(1f, state.goalProgressFraction, 0.001f)

        // Consecutive Days 2..7 -> streak reaches 7
        for (offset in 1L..6L) {
            state = DailyProgressCalculator.awardXp(state, xpDelta = 15, todayEpochDay = day1 + offset)
        }
        assertEquals(7, state.currentStreakDays)
        assertEquals(7, state.longestStreakDays)
        assertEquals(15, state.todayXp)
        assertEquals(55 + 6 * 15, state.totalXp)

        // Skip 1 full day (jump from day1+6 to day1+8 -> gap = 2 days): streak breaks
        val afterGap = DailyProgressCalculator.normalizeForDay(state, todayEpochDay = day1 + 8L)
        assertEquals(0, afterGap.todayXp)
        assertEquals(0, afterGap.currentStreakDays)
        assertEquals(7, afterGap.longestStreakDays) // longest streak preserved!

        // Resume studying on day1+8 -> new streak starts at 1, longest stays 7
        val resumed = DailyProgressCalculator.awardXp(afterGap, xpDelta = 10, todayEpochDay = day1 + 8L)
        assertEquals(1, resumed.currentStreakDays)
        assertEquals(7, resumed.longestStreakDays)
        assertEquals(10, resumed.todayXp)

        // Toggle formula studied awards +5 XP; unmarking removes ID without losing XP
        val marked = DailyProgressCalculator.toggleFormulaStudied(resumed, "kpt_perus", day1 + 8L)
        assertTrue("kpt_perus" in marked.studiedFormulaIds)
        assertEquals(15, marked.todayXp)
        val unmarked = DailyProgressCalculator.toggleFormulaStudied(marked, "kpt_perus", day1 + 8L)
        assertFalse("kpt_perus" in unmarked.studiedFormulaIds)
        assertEquals(15, unmarked.todayXp)
    }

    @Test
    fun todayPlanPullsLiveFromSrsQueueAndWeaknesses() {
        val sampleWord = SavedWord(id = "w1", finnish = "tykätä", vietnamese = "thích")
        val srsSummary = DailySrsSummary(
            overdueCount = 3,
            forgottenCount = 2,
            newRemainingTodayCount = 5,
            newStudiedTodayCount = 0,
            queue = List(10) {
                com.example.model.ScheduledFlashcard(sampleWord, DailyCardBucket.OVERDUE, null)
            }
        )
        val weaknesses = listOf(
            WeaknessItem(
                id = "wk1",
                category = PracticeCategory.REKTIO,
                promptFi = "Tykkään ___",
                userWrongAnswer = "kahvia",
                correctAnswer = "kahvista",
                explanationVi = "tykätä + -sta/-stä",
                wrongCount = 4
            ),
            WeaknessItem(
                id = "wk2",
                category = PracticeCategory.KPT,
                promptFi = "pankki -> ___",
                userWrongAnswer = "pankkissa",
                correctAnswer = "pankissa",
                explanationVi = "kk -> k",
                wrongCount = 1
            )
        )

        val plan = DailyProgressCalculator.buildTodayPlan(
            srsSummary = srsSummary,
            weaknesses = weaknesses,
            studiedFormulaCount = 12,
            totalFormulaCount = 128,
            todayXp = 10,
            dailyGoalXp = 50
        )

        val srsPlan = plan.first { it.action == TodayPlanAction.OPEN_SRS_FLASHCARDS }
        assertTrue(srsPlan.titleVi.contains("10"))
        assertTrue(srsPlan.subtitleVi.contains("3 quá hạn"))
        assertTrue(srsPlan.subtitleVi.contains("2 hay quên"))
        assertTrue(srsPlan.subtitleVi.contains("5 từ mới"))

        val weaknessPlan = plan.first { it.action == TodayPlanAction.OPEN_WEAKNESS_PRACTICE }
        assertTrue(weaknessPlan.titleVi.contains("2 điểm yếu"))
        assertTrue(weaknessPlan.subtitleVi.contains("Rektio"))
        assertTrue(weaknessPlan.subtitleVi.contains("4 lần"))
    }

    // -------------------------------------------------------------------------
    // 3. Persona 9 — Heavy Long-Term User (2,500 Words Across 30 Days)
    // -------------------------------------------------------------------------
    @Test
    fun srsSchedulerHandles2500WordsAcross30DaysAccurately() {
        val dayMs = 86_400_000L
        val baseDayStart = 1_750_000_000_000L

        val words = (1..2500).map { idx ->
            SavedWord(
                id = "word_$idx",
                finnish = "sana$idx",
                vietnamese = "nghĩa $idx"
            )
        }
        val records = mutableMapOf<String, SrsWordRecord>()

        // Seed 600 words with pre-existing history (overdue, weak, future)
        for (i in 1..200) {
            records["word_$i"] = SrsWordRecord(
                wordId = "word_$i",
                nextDueAtMs = baseDayStart - (i % 5 + 1) * dayMs,
                intervalDays = 3,
                totalReviews = 3,
                lastReviewedAtMs = baseDayStart - 10 * dayMs
            )
        }
        for (i in 201..350) {
            records["word_$i"] = SrsWordRecord(
                wordId = "word_$i",
                nextDueAtMs = baseDayStart + 5 * dayMs,
                intervalDays = 7,
                lapseCount = 3,
                totalReviews = 5,
                lastRating = SrsRating.FORGOT,
                lastReviewedAtMs = baseDayStart - 2 * dayMs
            )
        }
        for (i in 351..600) {
            records["word_$i"] = SrsWordRecord(
                wordId = "word_$i",
                nextDueAtMs = baseDayStart + 14 * dayMs,
                intervalDays = 14,
                masteredStreak = 2,
                totalReviews = 4,
                lastRating = SrsRating.MASTERED,
                lastReviewedAtMs = baseDayStart - 3 * dayMs
            )
        }

        // Simulate 30 consecutive days
        for (day in 0 until 30) {
            val todayStart = baseDayStart + day * dayMs
            val nowMs = todayStart + 3_600_000L
            val summary = SrsScheduler.buildDailyQueue(
                words = words,
                records = records,
                newStudiedTodayIds = emptySet(),
                todayStartMs = todayStart,
                nowMs = nowMs
            )

            // New words per day must NEVER exceed 10 even with 1,900 unseen words
            assertTrue(
                "New words capped at 10 on day $day",
                summary.newRemainingTodayCount <= SrsScheduler.DAILY_NEW_WORD_LIMIT
            )

            // Priority order must be strictly OVERDUE -> FREQUENTLY_FORGOTTEN -> NEW_TODAY
            var lastRank = 0
            summary.queue.forEach { card ->
                val rank = when (card.bucket) {
                    DailyCardBucket.OVERDUE -> 1
                    DailyCardBucket.FREQUENTLY_FORGOTTEN -> 2
                    DailyCardBucket.NEW_TODAY -> 3
                    else -> 4
                }
                assertTrue("Queue out of priority order on day $day", rank >= lastRank)
                lastRank = rank
            }

            // Review top 25 cards each day with deterministic ratings
            summary.queue.take(25).forEachIndexed { idx, card ->
                val rating = when (idx % 4) {
                    0 -> SrsRating.MASTERED
                    1 -> SrsRating.GOOD
                    2 -> SrsRating.HARD
                    else -> SrsRating.FORGOT
                }
                records[card.word.id] = SrsScheduler.applyRating(
                    wordId = card.word.id,
                    existing = records[card.word.id],
                    rating = rating,
                    nowMs = nowMs
                )
            }
        }

        // Verify progressive MASTERED cap at 60 days
        var rec: SrsWordRecord? = null
        val t = baseDayStart
        rec = SrsScheduler.applyRating("cap_test", rec, SrsRating.MASTERED, t)
        assertEquals(7, rec.intervalDays)
        rec = SrsScheduler.applyRating("cap_test", rec, SrsRating.MASTERED, t)
        assertEquals(14, rec.intervalDays)
        rec = SrsScheduler.applyRating("cap_test", rec, SrsRating.MASTERED, t)
        assertEquals(30, rec.intervalDays)
        rec = SrsScheduler.applyRating("cap_test", rec, SrsRating.MASTERED, t)
        assertEquals(60, rec.intervalDays)
        rec = SrsScheduler.applyRating("cap_test", rec, SrsRating.MASTERED, t)
        assertEquals(60, rec.intervalDays)
    }

    // -------------------------------------------------------------------------
    // 4. Commercial Brand & IP Safety (Original Mascot Only)
    // -------------------------------------------------------------------------
    @Test
    fun comicMascotAndStylesContainNoThirdPartyTrademarks() {
        val forbidden = listOf("doraemon", "minecraft", "voxel", "songoku", "goku", "nobita")
        val combinedText = buildString {
            append(ORIGINAL_CHARACTER_BIBLE_EN)
            append(" ")
            ComicStyle.entries.forEach {
                append(it.labelVi).append(" ").append(it.subtitleVi).append(" ").append(it.artStyleLockEn).append(" ")
            }
        }.lowercase()

        forbidden.forEach { brand ->
            assertFalse("Comic mascot/style must not reference '$brand'", brand in combinedText)
        }

        // Legacy saved style ID still resolves safely without crashing
        assertEquals(ComicStyle.MEO_U_WATERCOLOR, ComicStyle.fromId("meo_u_voxel"))
    }

    @Test
    fun appCheckErrorGuidesPlayIntegrityWithoutManualTokenPrompt() {
        val msg = FriendlyErrorMapper.toVietnameseMessage(
            IllegalStateException("App Check attestation failed: 403")
        )
        assertTrue(msg.contains("Play Integrity"))
        assertFalse("Must never ask end users to copy a manual App Check token", msg.contains("chép mã"))
    }

    // -------------------------------------------------------------------------
    // 5. Strategy 1 + 2: Shared Cloud AI Cache & Flash-Lite Default Routing
    // -------------------------------------------------------------------------
    @Test
    fun sharedCacheKeysAreDeterministicNormalizedAndRuleCompliant() {
        val firestoreIdRegex = Regex("^[a-zA-Z0-9_\\-]+$")

        val k1 = SharedAiCacheKey.forSentenceAnalysis("  Minä   asun Suomessa. ", "b1", deepVerified = false)
        val k2 = SharedAiCacheKey.forSentenceAnalysis("minä asun suomessa.", "B1", deepVerified = false)
        val kDeep = SharedAiCacheKey.forSentenceAnalysis("minä asun suomessa.", "B1", deepVerified = true)
        val kLevelA2 = SharedAiCacheKey.forSentenceAnalysis("minä asun suomessa.", "A2", deepVerified = false)
        val kYt0 = SharedAiCacheKey.forYouTubeChunk("dQw4w9WgXcQ", 0)
        val kYt1 = SharedAiCacheKey.forYouTubeChunk("dQw4w9WgXcQ", 1)
        val kSlot0 = SharedAiCacheKey.forListenDialogue("cafe", "B1", 0)
        val kSlot1 = SharedAiCacheKey.forListenDialogue("cafe", "B1", 1)

        assertEquals("Normalized sentence keys must match", k1, k2)
        assertFalse("Fast and deep keys must stay distinct", k1 == kDeep)
        assertFalse("Different CEFR levels must stay distinct", k1 == kLevelA2)
        assertFalse("Different YouTube chunks must stay distinct", kYt0 == kYt1)
        assertFalse("Different pool slots must stay distinct", kSlot0 == kSlot1)

        listOf(k1, kDeep, kLevelA2, kYt0, kYt1, kSlot0, kSlot1).forEach { key ->
            assertTrue("Key '$key' must be <= 128 chars", key.length in 1..128)
            assertTrue("Key '$key' must match Firestore isValidId regex", firestoreIdRegex.matches(key))
        }
    }

    @Test
    fun defaultGeminiModelIsFlashLiteForCostOptimization() {
        assertEquals(GeminiModelOption.FLASH_LITE, GeminiModelOption.fromId(null))
        assertEquals(GeminiModelOption.fromId("unknown_id"), GeminiModelOption.FLASH_LITE)
        assertEquals("gemini-3.5-flash-lite", GeminiModelOption.FLASH_LITE.modelName)
    }

    @Test
    fun cachedSentenceAnalysisJsonRoundTripsCleanly() {
        val sample = DeepSentenceAnalysis(
            originalSentence = "Minä asun Suomessa.",
            naturalTranslationVi = "Tôi sống ở Phần Lan.",
            literalChunks = emptyList(),
            structure = SentenceStructure(
                sentenceType = "Câu đơn hiện tại",
                clauses = listOf("Minä asun Suomessa"),
                subject = "Minä",
                verbChain = "asun",
                obj = "",
                adverbials = "Suomessa"
            ),
            wordLinks = emptyList(),
            words = listOf(
                DeepWordAnalysis(
                    index = 0,
                    wordInSentence = "Suomessa",
                    baseForm = "Suomi",
                    wordType = "Danh từ riêng",
                    stem = "Suome-",
                    endings = listOf("-ssa"),
                    grammarForm = "Inessiivi số ít (-ssa)",
                    consonantGradation = "Không",
                    causedByWord = "asua",
                    whyUsedHere = "Chỉ vị trí ở bên trong quốc gia.",
                    contrastiveMeaning = "",
                    similarExample = "Asun Helsingissä. (Tôi sống ở Helsinki.)",
                    vietnameseGloss = "ở Phần Lan",
                    uncertain = false
                )
            ),
            grammarPoints = emptyList(),
            verifiedBySecondPass = false,
            verificationNoteVi = "Flash-Lite",
            correctionsFromSecondPass = emptyList(),
            hasDoubt = false,
            modelUsedLabel = "Gemini 3.5 Flash-Lite"
        )

        val serialized = DeepArticleAnalyzerService.serializeAnalysisForCache(sample)
        val restored = DeepArticleAnalyzerService.parseCachedAnalysisJson(sample.originalSentence, serialized)

        assertEquals(sample.naturalTranslationVi, restored.naturalTranslationVi)
        assertEquals(sample.structure.subject, restored.structure.subject)
        assertEquals(1, restored.words.size)
        assertEquals("Suomi", restored.words.first().baseForm)
        assertEquals(listOf("-ssa"), restored.words.first().endings)
        assertTrue(restored.modelUsedLabel.contains("Bộ nhớ chung"))
    }

    // -------------------------------------------------------------------------
    // 6. OpenRouter BYOK & Smart Article URL Normalization
    // -------------------------------------------------------------------------
    @Test
    fun openRouterConfigSanitizesKeyAndRespectsRoutingSwitches() {
        val empty = OpenRouterConfig(apiKey = "   \n\r\t ")
        assertFalse(empty.hasKey)
        assertFalse(empty.shouldUseForArticleAnalysis())
        assertFalse(empty.shouldUseForOtherFeatures())

        val configured = OpenRouterConfig(
            apiKey = "  sk-or-v1-test12345\r\n",
            modelId = "deepseek/deepseek-chat-v3-0324",
            enabledForArticleAnalysis = true,
            enabledForOtherFeatures = false
        )
        assertEquals("sk-or-v1-test12345", configured.sanitizedApiKey)
        assertTrue(configured.shouldUseForArticleAnalysis())
        assertFalse(configured.shouldUseForOtherFeatures())
        assertEquals("deepseek-chat-v3-0324", configured.shortModelLabel)
    }

    @Test
    fun openRouterClientExtractsCleanJsonFromCodeFencesAndProse() {
        val fenced = "```json\n{\"naturalTranslationVi\":\"Xin chào\",\"words\":[]}\n```"
        assertEquals(
            "{\"naturalTranslationVi\":\"Xin chào\",\"words\":[]}",
            OpenRouterClient.extractJsonObject(fenced)
        )

        val withPreamble = "Here is the JSON:\n{\"ok\":true}\nHope this helps!"
        assertEquals("{\"ok\":true}", OpenRouterClient.extractJsonObject(withPreamble))

        val responseJson = """
            {"choices":[{"message":{"role":"assistant","content":"{\"ok\":true}"}}]}
        """.trimIndent()
        assertEquals("{\"ok\":true}", OpenRouterClient.parseChoiceContent(responseJson))
    }

    @Test
    fun openRouterApiExceptionPassesFriendlyVietnameseMessageThroughMapper() {
        val err = OpenRouterApiException(402, "OpenRouter: Tài khoản đã hết credit/số dư (402).")
        assertEquals(err.message, FriendlyErrorMapper.toVietnameseMessage(err))
    }

    @Test
    fun articleFetcherExtractsDirtyPastedUrlAndBlocksPrivateHosts() {
        // Real screenshot case: user accidentally pasted quotes + trailing word
        assertEquals(
            "https://yle.fi/a/74-20262053",
            ArticleFetcher.normalizeUrl("'yle.fi/a/74-20262053 ủa")
        )
        assertEquals(
            "https://yle.fi/a/74-20262053",
            ArticleFetcher.normalizeUrl("https://yle.fi/a/74-20262053")
        )
        // SSRF protection: reject private/loopback/metadata hosts
        assertEquals(null, ArticleFetcher.normalizeUrl("http://localhost:8080/admin"))
        assertEquals(null, ArticleFetcher.normalizeUrl("http://127.0.0.1/secret"))
        assertEquals(null, ArticleFetcher.normalizeUrl("http://169.254.169.254/latest/meta-data/"))
        assertEquals(null, ArticleFetcher.normalizeUrl("http://192.168.1.1/"))
    }

    @Test
    fun openRouterClientStripsThinkBlocksAndRepairsTrailingCommas() {
        val withThinkAndBraces = """
            <think>
            Let's analyze {Presidentti} carefully before outputting JSON...
            </think>
            ```json
            {
              "naturalTranslationVi": "Tổng thống đã đến Phần Lan.",
              "words": [
                {"index": 0, "wordInSentence": "Presidentti",},
              ],
            }
            ```
        """.trimIndent()
        val extracted = OpenRouterClient.extractJsonObject(withThinkAndBraces)
        assertTrue("Expected valid repaired JSON", extracted != null)
        val obj = org.json.JSONObject(extracted!!)
        assertEquals("Tổng thống đã đến Phần Lan.", obj.getString("naturalTranslationVi"))
        assertEquals(1, obj.getJSONArray("words").length())

        val truncatedResponse = """
            {"choices":[{"finish_reason":"length","message":{"role":"assistant","content":""}}]}
        """.trimIndent()
        val parsedChoice = OpenRouterClient.parseChoiceResult(truncatedResponse)
        assertEquals("", parsedChoice.content)
        assertEquals("length", parsedChoice.finishReason)
    }

    @Test
    fun batchAnalysisModesExposeExpectedConcurrencyLevels() {
        assertEquals(1, com.example.model.BatchAnalysisMode.SEQUENTIAL_1.concurrency)
        assertEquals(2, com.example.model.BatchAnalysisMode.STABLE_2.concurrency)
        assertEquals(3, com.example.model.BatchAnalysisMode.FAST_3.concurrency)
    }

    @Test
    fun vocabImportParserHandlesPlainListsAnkiTxtAndPairs() {
        val sampleTxt = """
            # Danh sách từ ôn thi YKI
            1. revontuli
            - ystävä
            kauppa, kahvila; kirjasto
            talo - ngôi nhà
            kirja: quyển sách
            puhua	nói chuyện<br>Biến cách: puhun
            Revontuli
        """.trimIndent()

        val entries = com.example.data.VocabImportParser.parse(sampleTxt)
        assertEquals(8, entries.size)
        assertEquals("revontuli", entries[0].finnish)
        assertEquals("", entries[0].vietnameseHint)
        assertEquals("ystävä", entries[1].finnish)
        assertEquals("kauppa", entries[2].finnish)
        assertEquals("kahvila", entries[3].finnish)
        assertEquals("kirjasto", entries[4].finnish)
        assertEquals("talo", entries[5].finnish)
        assertEquals("ngôi nhà", entries[5].vietnameseHint)
        assertEquals("kirja", entries[6].finnish)
        assertEquals("quyển sách", entries[6].vietnameseHint)
        assertEquals("puhua", entries[7].finnish)
        assertTrue(entries[7].vietnameseHint.contains("nói chuyện"))
    }
}
