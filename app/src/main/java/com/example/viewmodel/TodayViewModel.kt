package com.example.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.GrammarFormula
import com.example.data.GrammarFormulaBank
import com.example.data.LocalDailyProgressStore
import com.example.model.CefrLevelProgress
import com.example.model.DailyProgressCalculator
import com.example.model.DailyProgressState
import com.example.model.TodaySubTab
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class TodayUiState(
    val activeSubTab: TodaySubTab = TodaySubTab.OVERVIEW,
    val progress: DailyProgressState = DailyProgressState(),
    val levelProgress: List<CefrLevelProgress> = DailyProgressCalculator.buildCefrProgress(
        GrammarFormulaBank.formulas,
        emptySet()
    ),
    val searchQuery: String = "",
    val selectedLevelFilter: String = "Tất cả",
    val selectedCategoryFilter: String = "Tất cả",
    val filteredFormulas: List<GrammarFormula> = GrammarFormulaBank.formulas,
    val expandedFormulaId: String? = null
)

class TodayViewModel(application: Application) : AndroidViewModel(application) {

    private val store = LocalDailyProgressStore(application)
    private var currentUserId: String? = null

    private val _uiState = MutableStateFlow(TodayUiState())
    val uiState: StateFlow<TodayUiState> = _uiState.asStateFlow()

    fun bindUser(userId: String?) {
        if (userId.isNullOrBlank()) {
            currentUserId = null
            _uiState.update {
                TodayUiState()
            }
            return
        }
        if (currentUserId == userId) {
            // Refresh day boundary in case user kept app open past midnight
            val today = DailyProgressCalculator.currentEpochDay()
            val normalized = DailyProgressCalculator.normalizeForDay(_uiState.value.progress, today)
            if (normalized != _uiState.value.progress) {
                persistAndPublish(userId, normalized)
            }
            return
        }
        currentUserId = userId
        viewModelScope.launch(Dispatchers.IO) {
            val loaded = store.load(userId)
            val today = DailyProgressCalculator.currentEpochDay()
            val normalized = DailyProgressCalculator.normalizeForDay(loaded, today)
            if (normalized != loaded) {
                store.save(userId, normalized)
            }
            _uiState.update { state ->
                state.copy(
                    progress = normalized,
                    levelProgress = DailyProgressCalculator.buildCefrProgress(
                        GrammarFormulaBank.formulas,
                        normalized.studiedFormulaIds
                    )
                )
            }
        }
    }

    fun selectSubTab(tab: TodaySubTab) {
        _uiState.update { it.copy(activeSubTab = tab) }
    }

    fun setDailyGoalXp(xp: Int) {
        val uid = currentUserId ?: return
        val bounded = xp.coerceIn(10, 500)
        val updated = _uiState.value.progress.copy(dailyGoalXp = bounded)
        persistAndPublish(uid, updated)
    }

    fun awardXp(xpDelta: Int) {
        val uid = currentUserId ?: return
        if (xpDelta <= 0) return
        val today = DailyProgressCalculator.currentEpochDay()
        val updated = DailyProgressCalculator.awardXp(_uiState.value.progress, xpDelta, today)
        persistAndPublish(uid, updated)
    }

    fun toggleFormulaStudied(formulaId: String) {
        val uid = currentUserId ?: return
        val today = DailyProgressCalculator.currentEpochDay()
        val updated = DailyProgressCalculator.toggleFormulaStudied(_uiState.value.progress, formulaId, today)
        persistAndPublish(uid, updated)
    }

    fun updateSearchQuery(query: String) {
        _uiState.update { state ->
            state.copy(
                searchQuery = query,
                filteredFormulas = GrammarFormulaBank.search(
                    query = query,
                    levelFilter = state.selectedLevelFilter,
                    categoryFilter = state.selectedCategoryFilter
                )
            )
        }
    }

    fun selectLevelFilter(level: String) {
        _uiState.update { state ->
            state.copy(
                selectedLevelFilter = level,
                filteredFormulas = GrammarFormulaBank.search(
                    query = state.searchQuery,
                    levelFilter = level,
                    categoryFilter = state.selectedCategoryFilter
                )
            )
        }
    }

    fun selectCategoryFilter(category: String) {
        _uiState.update { state ->
            state.copy(
                selectedCategoryFilter = category,
                filteredFormulas = GrammarFormulaBank.search(
                    query = state.searchQuery,
                    levelFilter = state.selectedLevelFilter,
                    categoryFilter = category
                )
            )
        }
    }

    fun clearFilters() {
        _uiState.update { state ->
            state.copy(
                searchQuery = "",
                selectedLevelFilter = "Tất cả",
                selectedCategoryFilter = "Tất cả",
                filteredFormulas = GrammarFormulaBank.formulas
            )
        }
    }

    fun toggleFormulaExpanded(formulaId: String) {
        _uiState.update { state ->
            state.copy(
                expandedFormulaId = if (state.expandedFormulaId == formulaId) null else formulaId
            )
        }
    }

    fun resetInMemory() {
        currentUserId = null
        _uiState.value = TodayUiState()
    }

    private fun persistAndPublish(userId: String, progress: DailyProgressState) {
        _uiState.update { state ->
            state.copy(
                progress = progress,
                levelProgress = DailyProgressCalculator.buildCefrProgress(
                    GrammarFormulaBank.formulas,
                    progress.studiedFormulaIds
                )
            )
        }
        viewModelScope.launch(Dispatchers.IO) {
            store.save(userId, progress)
        }
    }
}
