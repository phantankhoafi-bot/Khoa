package com.example.data

/**
 * Rich, structured detail content for each of the 128 Finnish grammar formulas.
 * Empty/blank fields are omitted in UI automatically so inapplicable sections are never fabricated.
 */
data class GrammarFormationStep(
    val titleVi: String,
    val detailVi: String
)

data class GrammarInflectionTable(
    val titleVi: String,
    val headers: List<String>,
    val rows: List<List<String>>,
    val footnoteVi: String = ""
)

data class GrammarRichExample(
    val difficultyVi: String,
    /** Finnish sentence using **...** around the applied grammar form to render bold highlight. */
    val finnishMarked: String,
    val vietnamese: String,
    val noteVi: String = ""
) {
    val plainFinnish: String
        get() = finnishMarked.replace("**", "")
}

data class GrammarMistakeItem(
    val wrongFi: String,
    val rightFi: String,
    val reasonVi: String
)

data class GrammarComparisonItem(
    val otherStructureVi: String,
    val differenceVi: String,
    val exampleFi: String = "",
    val exampleVi: String = ""
)

data class GrammarSelfCheckItem(
    val promptVi: String,
    val answerFi: String,
    val explanationVi: String
)

data class GrammarFormulaDetail(
    val formulaId: String,
    /** 1. Nghĩa và khi nào dùng */
    val meaningAndUsageVi: String = "",
    /** 2. Cách tạo từng bước (thân từ, K-P-T, hòa âm nguyên âm, đồng hóa âm) */
    val formationSteps: List<GrammarFormationStep> = emptyList(),
    /** 3. Bảng biến đổi (động từ 6 ngôi khẳng định + phủ định; danh từ số ít + số nhiều) */
    val tables: List<GrammarInflectionTable> = emptyList(),
    /** 4. Ngoại lệ, bất quy tắc */
    val exceptionsVi: List<String> = emptyList(),
    /** 5. 6 ví dụ từ dễ đến khó có tô đậm phần áp dụng + nút nghe */
    val richExamples: List<GrammarRichExample> = emptyList(),
    /** 6. 2–3 lỗi người Việt hay gặp (❌ -> ✅) và lý do */
    val commonMistakes: List<GrammarMistakeItem> = emptyList(),
    /** 7. Phân biệt với cấu trúc dễ nhầm */
    val comparisons: List<GrammarComparisonItem> = emptyList(),
    /** 8. Văn viết (kirjakieli) và văn nói (puhekieli) khác gì */
    val registerComparisonVi: String = "",
    val registerPairs: List<Pair<String, String>> = emptyList(),
    /** 9. Mẹo nhớ + 3 câu tự kiểm tra có đáp án */
    val memoryTipDetailedVi: String = "",
    val selfCheckQuestions: List<GrammarSelfCheckItem> = emptyList(),
    /** Optional corrected summary fields to replace inaccurate legacy card previews */
    val correctedRulePattern: String? = null,
    val correctedMemoryTipVi: String? = null,
    val correctedCommonMistakeVi: String? = null
) {
    fun searchableText(): String = buildString {
        append(meaningAndUsageVi).append(' ')
        formationSteps.forEach { append(it.titleVi).append(' ').append(it.detailVi).append(' ') }
        tables.forEach { t ->
            append(t.titleVi).append(' ')
            t.rows.forEach { r -> r.forEach { append(it).append(' ') } }
        }
        exceptionsVi.forEach { append(it).append(' ') }
        richExamples.forEach { append(it.plainFinnish).append(' ').append(it.vietnamese).append(' ') }
        commonMistakes.forEach { append(it.wrongFi).append(' ').append(it.rightFi).append(' ').append(it.reasonVi).append(' ') }
        comparisons.forEach { append(it.otherStructureVi).append(' ').append(it.differenceVi).append(' ') }
        append(registerComparisonVi).append(' ')
        append(memoryTipDetailedVi).append(' ')
        selfCheckQuestions.forEach { append(it.promptVi).append(' ').append(it.answerFi).append(' ') }
    }.lowercase()
}
