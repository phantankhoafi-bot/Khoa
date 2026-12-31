package com.example.data

/**
 * Central read-only registry merging per-batch rich grammar detail files by formulaId.
 * Each batch of 8 formulas lives in its own immutable file so completed batches are never edited again.
 */
object GrammarFormulaDetailRegistry {
    val byId: Map<String, GrammarFormulaDetail> by lazy {
        buildMap {
            putAll(grammarDetailBatch01)
            putAll(grammarDetailBatch02)
            putAll(grammarDetailBatch03)
            putAll(grammarDetailBatch04)
            putAll(grammarDetailBatch05)
            putAll(grammarDetailBatch06)
            putAll(grammarDetailBatch07)
            putAll(grammarDetailBatch08)
            putAll(grammarDetailBatch09)
            putAll(grammarDetailBatch10)
            putAll(grammarDetailBatch11)
            putAll(grammarDetailBatch12)
            putAll(grammarDetailBatch13)
            putAll(grammarDetailBatch14)
            putAll(grammarDetailBatch15)
            putAll(grammarDetailBatch16)
            putAll(grammarDetailSample45)
        }
    }

    fun get(formulaId: String): GrammarFormulaDetail? = byId[formulaId]
}
