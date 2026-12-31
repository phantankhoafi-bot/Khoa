package com.example

import com.example.data.GrammarFormulaBank
import com.example.data.GrammarFormulaDetailRegistry
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class GrammarFormulaDetailTest {

    @Test
    fun bankPreserves128FormulasAndFormula45SampleIntegrity() {
        val all = GrammarFormulaBank.formulas
        assertEquals(128, all.size)

        // Formula #45 is at index 44
        val f45 = all[44]
        assertEquals("potentiaali", f45.id)
        assertEquals("B2", f45.level)
        assertTrue(f45.titleVi.startsWith("45."))

        val detail = f45.detail
        assertNotNull(detail)
        detail!!

        assertTrue(detail.meaningAndUsageVi.isNotBlank())
        assertTrue(detail.formationSteps.size >= 5)
        assertTrue(detail.tables.size >= 4)
        assertTrue(detail.exceptionsVi.isNotEmpty())
        assertEquals(6, detail.richExamples.size)
        assertTrue(detail.richExamples.all { "**" in it.finnishMarked })
        assertTrue(detail.commonMistakes.size in 2..3)
        assertTrue(detail.comparisons.isNotEmpty())
        assertTrue(detail.registerComparisonVi.isNotBlank())
        assertTrue(detail.memoryTipDetailedVi.isNotBlank())
        assertEquals(3, detail.selfCheckQuestions.size)

        val searchable = detail.searchableText()
        listOf(
            "tullee",
            "purree",
            "noussee",
            "halunnee",
            "ei tulle",
            "ei liene",
            "lienee lähtenyt",
            "tultaneen"
        ).forEach { form ->
            assertTrue("Expected form '$form' in formula #45 detail", form in searchable)
        }

        // Search inside rich detail finds #45
        assertTrue(GrammarFormulaBank.search("tultaneen").any { it.id == "potentiaali" })
    }

    @Test
    fun all128FormulasHaveCompleteValidatedRichDetails() {
        val all = GrammarFormulaBank.formulas
        assertEquals("Bank must contain exactly 128 formulas", 128, all.size)
        assertEquals("All 128 formula IDs must be unique", 128, all.map { it.id }.toSet().size)
        assertEquals("Registry must contain exactly 128 formula details", 128, GrammarFormulaDetailRegistry.byId.size)

        val forbiddenEditorialSubstrings = listOf(
            "tương tự như trên",
            "chờ làm sau",
            "TODO",
            "Đúng hơn:",
            "— Sai:",
            "(sửa 2 lỗi!)",
            "sai→",
            "sai →"
        )

        all.forEachIndexed { idx, formula ->
            val num = idx + 1
            val prefix = "#$num (${formula.id})"
            assertTrue("$prefix title must not be blank", formula.titleVi.isNotBlank())
            if (num <= 64) {
                assertTrue("$prefix title must start with '$num.'", formula.titleVi.startsWith("$num."))
            }

            val detail = formula.detail
            assertNotNull("$prefix must have rich detail", detail)
            detail!!
            assertEquals("$prefix detail.formulaId mismatch", formula.id, detail.formulaId)

            assertTrue("$prefix meaningAndUsageVi blank", detail.meaningAndUsageVi.isNotBlank())
            assertTrue("$prefix formationSteps empty", detail.formationSteps.isNotEmpty())
            assertTrue("$prefix tables empty", detail.tables.isNotEmpty())
            assertEquals("$prefix must have exactly 6 richExamples", 6, detail.richExamples.size)

            detail.richExamples.forEachIndexed { exIdx, ex ->
                assertTrue(
                    "$prefix example #${exIdx + 1} missing ** highlight marker: '${ex.finnishMarked}'",
                    "**" in ex.finnishMarked
                )
                assertTrue(
                    "$prefix example #${exIdx + 1} missing Vietnamese translation",
                    ex.vietnamese.isNotBlank()
                )
                assertTrue(
                    "$prefix example #${exIdx + 1} missing difficulty label",
                    ex.difficultyVi.isNotBlank()
                )
            }

            assertTrue(
                "$prefix must have 2..3 commonMistakes, got ${detail.commonMistakes.size}",
                detail.commonMistakes.size in 2..3
            )
            detail.commonMistakes.forEachIndexed { mIdx, m ->
                assertTrue("$prefix mistake #${mIdx + 1} wrongFi blank", m.wrongFi.isNotBlank())
                assertTrue("$prefix mistake #${mIdx + 1} rightFi blank", m.rightFi.isNotBlank())
                assertTrue("$prefix mistake #${mIdx + 1} reasonVi blank", m.reasonVi.isNotBlank())
            }

            assertTrue("$prefix memoryTipDetailedVi blank", detail.memoryTipDetailedVi.isNotBlank())
            assertEquals("$prefix must have exactly 3 selfCheckQuestions", 3, detail.selfCheckQuestions.size)
            detail.selfCheckQuestions.forEachIndexed { qIdx, q ->
                assertTrue("$prefix selfCheck #${qIdx + 1} promptVi blank", q.promptVi.isNotBlank())
                assertTrue("$prefix selfCheck #${qIdx + 1} answerFi blank", q.answerFi.isNotBlank())
                assertTrue("$prefix selfCheck #${qIdx + 1} explanationVi blank", q.explanationVi.isNotBlank())
            }

            val fullBlob = buildString {
                append(detail.searchableText())
                append(' ')
                detail.tables.forEach { append(it.footnoteVi).append(' ') }
                detail.richExamples.forEach { append(it.noteVi).append(' ') }
                detail.comparisons.forEach { append(it.exampleFi).append(' ').append(it.exampleVi).append(' ') }
                detail.selfCheckQuestions.forEach { append(it.explanationVi).append(' ') }
            }
            forbiddenEditorialSubstrings.forEach { bad ->
                assertFalse(
                    "$prefix contains forbidden editorial/placeholder text '$bad'",
                    fullBlob.contains(bad, ignoreCase = true)
                )
            }
        }

        // Verify key legacy corrections are active
        val f12 = all.first { it.id == "genetiivi_omistus" }
        assertFalse("#12 correctedCommonMistakeVi must not flag 'työn kanssa' as wrong", "työn kanssa" in f12.commonMistakeVi)

        val f42 = all.first { it.id == "passiivi" }
        assertTrue("#42 correctedRulePattern must include -raan/-staan", "raan" in f42.rulePattern && "staan" in f42.rulePattern)

        val f125 = all.first { it.id == "sanatyypit_e_as_in_us" }
        assertTrue("#125 correctedRulePattern must include -ukse- subgroup", "-ukse-" in f125.rulePattern)
    }
}
