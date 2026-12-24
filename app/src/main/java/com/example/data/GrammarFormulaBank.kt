package com.example.data

data class GrammarFormula(
    val id: String,
    val level: String,
    val category: String,
    val titleVi: String,
    val rulePattern: String,
    val memoryTipVi: String,
    val examples: List<Pair<String, String>>,
    val commonMistakeVi: String = ""
)

object GrammarFormulaBank {
    val formulas: List<GrammarFormula> =
        grammarBatch1 + grammarBatch2 + grammarBatch3 + grammarBatch4

    val allLevels: List<String> = listOf("Tất cả", "A1", "A2", "B1", "B2")

    val allCategories: List<String> by lazy {
        listOf("Tất cả") + formulas.map { it.category }.distinct()
    }

    fun findByIdOrKeyword(query: String): GrammarFormula? {
        val q = query.trim().lowercase()
        if (q.isEmpty()) return null
        return formulas.firstOrNull { it.id.equals(q, ignoreCase = true) }
            ?: formulas.firstOrNull {
                it.titleVi.lowercase().contains(q) ||
                    it.category.lowercase().contains(q) ||
                    it.id.contains(q) ||
                    it.rulePattern.lowercase().contains(q)
            }
    }

    fun search(
        query: String,
        levelFilter: String = "Tất cả",
        categoryFilter: String = "Tất cả"
    ): List<GrammarFormula> {
        val q = query.trim().lowercase()
        return formulas.filter { f ->
            val levelOk = levelFilter == "Tất cả" || f.level.equals(levelFilter, ignoreCase = true)
            val categoryOk = categoryFilter == "Tất cả" || f.category == categoryFilter
            val queryOk = q.isEmpty() ||
                f.titleVi.lowercase().contains(q) ||
                f.rulePattern.lowercase().contains(q) ||
                f.category.lowercase().contains(q) ||
                f.memoryTipVi.lowercase().contains(q) ||
                f.commonMistakeVi.lowercase().contains(q) ||
                f.id.lowercase().contains(q) ||
                f.examples.any { (fi, vi) ->
                    fi.lowercase().contains(q) || vi.lowercase().contains(q)
                }
            levelOk && categoryOk && queryOk
        }
    }
}
