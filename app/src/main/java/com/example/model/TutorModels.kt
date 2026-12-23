package com.example.model

import androidx.annotation.Keep
import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.IgnoreExtraProperties
import com.google.firebase.firestore.ServerTimestamp

enum class CefrLevel(
    val code: String,
    val titleVi: String,
    val descriptionVi: String,
    val sampleSentenceFi: String
) {
    A1(
        code = "A1",
        titleVi = "Mới bắt đầu",
        descriptionVi = "Câu ngắn hằng ngày, thì hiện tại, các cách cơ bản như partitiivi và inessiivi.",
        sampleSentenceFi = "Minä asun isossa talossa Helsingissä ja juon kahvia."
    ),
    A2(
        code = "A2",
        titleVi = "Sơ cấp",
        descriptionVi = "Giao tiếp thông dụng, thì quá khứ, biến đổi phụ âm k-p-t và văn nói cơ bản.",
        sampleSentenceFi = "Eilen kävin kaupassa ja ostin tuoretta leipää sekä maitoa."
    ),
    B1(
        code = "B1",
        titleVi = "Trung cấp",
        descriptionVi = "Câu phức, dạng bị động, phân từ và phân biệt rõ văn nói (puhekieli) với văn viết.",
        sampleSentenceFi = "Vaikka satoi vettä, lähdimme kävelemään puistoon työpäivän jälkeen."
    ),
    B2(
        code = "B2",
        titleVi = "Trung cao cấp",
        descriptionVi = "Cấu trúc nâng cao, sắc thái ngữ nghĩa tinh tế và cách diễn đạt tự nhiên như người bản xứ.",
        sampleSentenceFi = "Opiskeltuani suomea pari vuotta huomasin ymmärtäväni myös puhekieltä paremmin."
    );

    companion object {
        fun fromCode(raw: String?): CefrLevel =
            entries.firstOrNull { it.code.equals(raw, ignoreCase = true) } ?: A1
    }
}

enum class TranslateDirection(val labelVi: String, val promptHint: String) {
    AUTO("Tự động", "Tự động nhận diện hướng dịch giữa tiếng Việt và tiếng Phần Lan."),
    FI_TO_VI("Phần Lan → Việt", "Dịch từ tiếng Phần Lan sang tiếng Việt."),
    VI_TO_FI("Việt → Phần Lan", "Dịch từ tiếng Việt sang tiếng Phần Lan.")
}

@Keep
@IgnoreExtraProperties
data class UserProfile(
    @DocumentId val id: String = "",
    val userId: String = "",
    val cefrLevel: String = "A1",
    val displayName: String = "",
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class SavedWord(
    @DocumentId val id: String = "",
    val userId: String = "",
    val finnish: String = "",
    val vietnamese: String = "",
    val wordType: String = "",
    val keyForms: String = "",
    val spokenForm: String = "",
    val exampleSentence: String = "",
    val notes: String = "",
    val masteryLevel: Long = 0L,
    val reviewCount: Long = 0L,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

data class WordGrammarRow(
    val formInSentence: String,
    val baseForm: String,
    val wordType: String,
    val caseOrVerbForm: String,
    val ending: String,
    val consonantGradation: String,
    val whyUsedHere: String
)

data class GrammarAnalysisResult(
    val extractedText: String,
    val naturalMeaningVi: String,
    val hasError: Boolean,
    val correctedSentence: String,
    val errorReasonVi: String,
    val levelNoteVi: String,
    val words: List<WordGrammarRow>
)

data class WordKeyForms(
    val category: String, // "noun", "verb", "other"
    val nominative: String = "",
    val genitive: String = "",
    val partitive: String = "",
    val illative: String = "",
    val partitivePlural: String = "",
    val minaPresent: String = "",
    val minaPast: String = "",
    val pastParticiple: String = "",
    val otherNotes: String = ""
) {
    fun toCompactSummary(): String {
        return when (category.lowercase()) {
            "noun" -> listOfNotNull(
                nominative.takeIf { it.isNotBlank() }?.let { "Nom: $it" },
                genitive.takeIf { it.isNotBlank() }?.let { "Gen: $it" },
                partitive.takeIf { it.isNotBlank() }?.let { "Part: $it" },
                illative.takeIf { it.isNotBlank() }?.let { "Ill: $it" },
                partitivePlural.takeIf { it.isNotBlank() }?.let { "Part pl: $it" }
            ).joinToString(" • ")
            "verb" -> listOfNotNull(
                minaPresent.takeIf { it.isNotBlank() }?.let { "Minä hiện tại: $it" },
                minaPast.takeIf { it.isNotBlank() }?.let { "Minä quá khứ: $it" },
                pastParticiple.takeIf { it.isNotBlank() }?.let { "Quá khứ phân từ: $it" }
            ).joinToString(" • ")
            else -> otherNotes
        }
    }
}

data class TranslationExample(
    val finnish: String,
    val vietnamese: String
)

data class TranslationResult(
    val extractedText: String,
    val sourceLanguage: String,
    val translation: String,
    val singleWord: Boolean,
    val finnishBaseForm: String,
    val vietnameseMeaning: String,
    val wordType: String,
    val keyForms: WordKeyForms?,
    val standardForm: String,
    val spokenForm: String,
    val spokenNoteVi: String,
    val examples: List<TranslationExample>,
    val hasError: Boolean,
    val correctedInput: String,
    val errorReasonVi: String,
    val certaintyNoteVi: String
)

data class ChatMessage(
    val id: String,
    val fromUser: Boolean,
    val text: String,
    val attachedPhotoLabel: String? = null,
    val streaming: Boolean = false
)

sealed interface AiUiState<out T> {
    data object Idle : AiUiState<Nothing>
    data object Loading : AiUiState<Nothing>
    data class Success<T>(val data: T) : AiUiState<T>
    data class Error(val message: String) : AiUiState<Nothing>
}

sealed interface DataUiState<out T> {
    data object Loading : DataUiState<Nothing>
    data class Success<T>(val data: T) : DataUiState<T>
    data class Error(val message: String) : DataUiState<Nothing>
}
