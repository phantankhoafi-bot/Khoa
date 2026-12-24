package com.example.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.LocalWriteTranslateStore
import com.example.data.WriteTranslateService
import com.example.model.SavedWritingRecord
import com.example.model.TranslationDrillItem
import com.example.model.TranslationDrillSet
import com.example.model.WriteTopic
import com.example.model.WritingFormat
import com.example.model.WritingPromptTask
import com.example.model.WritingSubmissionGrade
import com.example.util.FriendlyErrorMapper
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Semaphore
import kotlinx.coroutines.sync.withPermit
import kotlinx.coroutines.withContext
import java.util.UUID

private const val TAG_WT_VM = "WriteTranslateViewModel"

class WriteTranslateViewModel(
    private val service: WriteTranslateService,
    private val localStore: LocalWriteTranslateStore,
    initialLevelCode: String = "B1"
) : ViewModel() {

    private val _selectedLevelCode = MutableStateFlow(
        initialLevelCode.uppercase().takeIf { it in setOf("A1", "A2", "B1", "B2") } ?: "B1"
    )
    val selectedLevelCode: StateFlow<String> = _selectedLevelCode.asStateFlow()

    private val _selectedTopic = MutableStateFlow(WriteTopic.DAILY_LIFE)
    val selectedTopic: StateFlow<WriteTopic> = _selectedTopic.asStateFlow()

    private val _customTopic = MutableStateFlow("")
    val customTopic: StateFlow<String> = _customTopic.asStateFlow()

    // --- 5-sentence Vi->Fi drill ---
    private val _savedDrillSets = MutableStateFlow<List<TranslationDrillSet>>(emptyList())
    val savedDrillSets: StateFlow<List<TranslationDrillSet>> = _savedDrillSets.asStateFlow()

    private val _activeDrillSet = MutableStateFlow<TranslationDrillSet?>(null)
    val activeDrillSet: StateFlow<TranslationDrillSet?> = _activeDrillSet.asStateFlow()

    private val _isGeneratingDrill = MutableStateFlow(false)
    val isGeneratingDrill: StateFlow<Boolean> = _isGeneratingDrill.asStateFlow()

    private val _drillError = MutableStateFlow<String?>(null)
    val drillError: StateFlow<String?> = _drillError.asStateFlow()

    private val _isBatchGrading = MutableStateFlow(false)
    val isBatchGrading: StateFlow<Boolean> = _isBatchGrading.asStateFlow()

    // --- Message / Email / Paragraph Writing ---
    private val _selectedFormat = MutableStateFlow(WritingFormat.MESSAGE)
    val selectedFormat: StateFlow<WritingFormat> = _selectedFormat.asStateFlow()

    private val _activePromptTask = MutableStateFlow<WritingPromptTask?>(null)
    val activePromptTask: StateFlow<WritingPromptTask?> = _activePromptTask.asStateFlow()

    private val _isGeneratingPrompt = MutableStateFlow(false)
    val isGeneratingPrompt: StateFlow<Boolean> = _isGeneratingPrompt.asStateFlow()

    private val _promptError = MutableStateFlow<String?>(null)
    val promptError: StateFlow<String?> = _promptError.asStateFlow()

    private val _writingDraft = MutableStateFlow("")
    val writingDraft: StateFlow<String> = _writingDraft.asStateFlow()

    private val _isGradingWriting = MutableStateFlow(false)
    val isGradingWriting: StateFlow<Boolean> = _isGradingWriting.asStateFlow()

    private val _writingGrade = MutableStateFlow<WritingSubmissionGrade?>(null)
    val writingGrade: StateFlow<WritingSubmissionGrade?> = _writingGrade.asStateFlow()

    private val _writingGradeError = MutableStateFlow<String?>(null)
    val writingGradeError: StateFlow<String?> = _writingGradeError.asStateFlow()

    private val _savedWritingRecords = MutableStateFlow<List<SavedWritingRecord>>(emptyList())
    val savedWritingRecords: StateFlow<List<SavedWritingRecord>> = _savedWritingRecords.asStateFlow()

    private val _mistakeCounts = MutableStateFlow<Map<String, Int>>(emptyMap())
    val mistakeCounts: StateFlow<Map<String, Int>> = _mistakeCounts.asStateFlow()

    init {
        val snap = localStore.loadSnapshot()
        _savedDrillSets.value = snap.drillSets
        _activeDrillSet.value = snap.drillSets.firstOrNull()
        _savedWritingRecords.value = snap.writingRecords
        _mistakeCounts.value = snap.mistakeCounts
    }

    fun selectLevel(levelCode: String) {
        if (levelCode in setOf("A1", "A2", "B1", "B2")) {
            _selectedLevelCode.value = levelCode
        }
    }

    fun selectTopic(topic: WriteTopic) {
        _selectedTopic.value = topic
    }

    fun updateCustomTopic(value: String) {
        _customTopic.value = value
    }

    fun selectFormat(format: WritingFormat) {
        _selectedFormat.value = format
    }

    fun selectSavedDrillSet(set: TranslationDrillSet) {
        _activeDrillSet.value = set
        _drillError.value = null
    }

    fun generate5SentenceDrill() {
        if (_isGeneratingDrill.value) return
        _isGeneratingDrill.value = true
        _drillError.value = null

        val topic = _selectedTopic.value
        val custom = _customTopic.value
        val level = _selectedLevelCode.value

        viewModelScope.launch {
            try {
                val set = service.generate5SentenceDrill(
                    topic = topic,
                    customTopic = custom,
                    levelCode = level
                )
                val snap = withContext(Dispatchers.IO) {
                    localStore.upsertDrillSet(set)
                }
                _savedDrillSets.value = snap.drillSets
                _activeDrillSet.value = set
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG_WT_VM, "Failed to generate 5-sentence drill", e)
                _drillError.value = FriendlyErrorMapper.toVietnameseMessage(
                    e,
                    fallback = "Chưa tạo được bộ 5 câu dịch lúc này. Bấm Thử lại nhé."
                )
            } finally {
                _isGeneratingDrill.value = false
            }
        }
    }

    fun updateSentenceAnswer(itemIndex: Int, value: String) {
        val current = _activeDrillSet.value ?: return
        val updatedItems = current.items.map { item ->
            if (item.index == itemIndex) {
                item.copy(userInput = value, gradeError = null)
            } else {
                item
            }
        }
        _activeDrillSet.value = current.copy(items = updatedItems)
    }

    fun gradeSingleSentence(itemIndex: Int) {
        val set = _activeDrillSet.value ?: return
        val target = set.items.firstOrNull { it.index == itemIndex } ?: return
        if (target.isGrading) return
        val cleanInput = target.userInput.trim()
        if (cleanInput.isEmpty()) {
            updateDrillItem(itemIndex) {
                it.copy(gradeError = "Hãy nhập bản dịch tiếng Phần Lan trước khi chấm.")
            }
            return
        }

        viewModelScope.launch {
            gradeSentenceInternal(set.id, set.levelCode, target)
        }
    }

    fun gradeAllFilledSentences() {
        val set = _activeDrillSet.value ?: return
        if (_isBatchGrading.value) return
        val targets = set.items.filter { it.userInput.trim().isNotEmpty() && !it.isGrading }
        if (targets.isEmpty()) {
            _drillError.value = "Hãy nhập bản dịch tiếng Phần Lan cho ít nhất 1 câu rồi bấm chấm."
            return
        }
        _drillError.value = null
        _isBatchGrading.value = true

        viewModelScope.launch {
            try {
                val semaphore = Semaphore(3)
                coroutineScope {
                    targets.map { item ->
                        async {
                            semaphore.withPermit {
                                gradeSentenceInternal(set.id, set.levelCode, item)
                            }
                        }
                    }.awaitAll()
                }
            } finally {
                _isBatchGrading.value = false
            }
        }
    }

    private suspend fun gradeSentenceInternal(
        drillSetId: String,
        levelCode: String,
        item: TranslationDrillItem
    ) {
        updateDrillItemIfSetMatches(drillSetId, item.index) {
            it.copy(isGrading = true, gradeError = null)
        }
        try {
            val grade = service.gradeSentenceTranslation(
                vietnameseSource = item.vietnameseSentence,
                userFinnish = item.userInput.trim(),
                levelCode = levelCode,
                focusGrammarVi = item.focusGrammarVi
            )
            updateDrillItemIfSetMatches(drillSetId, item.index) {
                it.copy(isGrading = false, grade = grade, gradeError = null)
            }
            val updatedSet = _activeDrillSet.value
            if (updatedSet != null && updatedSet.id == drillSetId) {
                val snap = withContext(Dispatchers.IO) {
                    localStore.recordMistakes(grade.errors)
                    localStore.upsertDrillSet(updatedSet)
                }
                _savedDrillSets.value = snap.drillSets
                _mistakeCounts.value = snap.mistakeCounts
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Log.e(TAG_WT_VM, "Failed to grade sentence #${item.index}", e)
            val errMsg = FriendlyErrorMapper.toVietnameseMessage(
                e,
                fallback = "Chưa chấm được câu này. Bấm Thử lại nhé."
            )
            updateDrillItemIfSetMatches(drillSetId, item.index) {
                it.copy(isGrading = false, gradeError = errMsg)
            }
        }
    }

    private fun updateDrillItem(
        itemIndex: Int,
        transform: (TranslationDrillItem) -> TranslationDrillItem
    ) {
        val current = _activeDrillSet.value ?: return
        _activeDrillSet.value = current.copy(
            items = current.items.map { if (it.index == itemIndex) transform(it) else it }
        )
    }

    private fun updateDrillItemIfSetMatches(
        drillSetId: String,
        itemIndex: Int,
        transform: (TranslationDrillItem) -> TranslationDrillItem
    ) {
        val current = _activeDrillSet.value ?: return
        if (current.id != drillSetId) return
        _activeDrillSet.value = current.copy(
            items = current.items.map { if (it.index == itemIndex) transform(it) else it }
        )
    }

    // --- Writing Studio (Message / Email / Paragraph) ---

    fun generateWritingPrompt() {
        if (_isGeneratingPrompt.value) return
        _isGeneratingPrompt.value = true
        _promptError.value = null

        val format = _selectedFormat.value
        val topic = _selectedTopic.value
        val custom = _customTopic.value
        val level = _selectedLevelCode.value

        viewModelScope.launch {
            try {
                val task = service.generateWritingPrompt(
                    format = format,
                    topic = topic,
                    customTopic = custom,
                    levelCode = level
                )
                _activePromptTask.value = task
                _writingGrade.value = null
                _writingGradeError.value = null
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG_WT_VM, "Failed to generate writing prompt", e)
                _promptError.value = FriendlyErrorMapper.toVietnameseMessage(
                    e,
                    fallback = "Chưa tạo được đề luyện viết lúc này. Bấm Thử lại nhé."
                )
            } finally {
                _isGeneratingPrompt.value = false
            }
        }
    }

    fun clearWritingPromptForFreeWrite() {
        _activePromptTask.value = null
        _writingGrade.value = null
        _writingGradeError.value = null
    }

    fun updateWritingDraft(value: String) {
        _writingDraft.value = value
        if (_writingGradeError.value != null) _writingGradeError.value = null
    }

    fun selectSavedWritingRecord(record: SavedWritingRecord) {
        _writingDraft.value = record.grade.userText
        _writingGrade.value = record.grade
        _writingGradeError.value = null
        WritingFormat.entries.firstOrNull { it.id == record.formatId }?.let {
            _selectedFormat.value = it
        }
    }

    fun gradeWritingSubmission() {
        if (_isGradingWriting.value) return
        val draft = _writingDraft.value.trim()
        if (draft.length < 8) {
            _writingGradeError.value = "Hãy viết ít nhất 1–2 câu tiếng Phần Lan rồi bấm Chấm bài."
            return
        }
        _isGradingWriting.value = true
        _writingGradeError.value = null

        val format = _selectedFormat.value
        val level = _selectedLevelCode.value
        val promptTask = _activePromptTask.value
        val promptCtx = promptTask?.let {
            buildString {
                append(it.instructionVi)
                if (it.requiredPointsVi.isNotEmpty()) {
                    append(" Các ý cần có: ")
                    append(it.requiredPointsVi.joinToString("; "))
                }
            }
        }.orEmpty()

        viewModelScope.launch {
            try {
                val grade = service.gradeWritingSubmission(
                    format = format,
                    levelCode = level,
                    promptInstructionVi = promptCtx,
                    userTextFi = draft
                )
                _writingGrade.value = grade

                val record = SavedWritingRecord(
                    id = "wr_${System.currentTimeMillis()}_${UUID.randomUUID().toString().take(5)}",
                    formatId = format.id,
                    levelCode = level,
                    titleVi = promptTask?.titleVi ?: "${format.labelVi} tự viết",
                    promptInstructionVi = promptCtx,
                    grade = grade
                )
                val snap = withContext(Dispatchers.IO) {
                    localStore.saveWritingRecord(record)
                }
                _savedWritingRecords.value = snap.writingRecords
                _mistakeCounts.value = snap.mistakeCounts
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG_WT_VM, "Failed to grade writing submission", e)
                _writingGradeError.value = FriendlyErrorMapper.toVietnameseMessage(
                    e,
                    fallback = "Chưa chấm được bài viết lúc này. Bấm Thử lại nhé."
                )
            } finally {
                _isGradingWriting.value = false
            }
        }
    }
}
