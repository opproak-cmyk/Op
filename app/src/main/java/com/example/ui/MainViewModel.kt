package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.NepaliConstructionRepository
import com.example.data.ProgressPreferences
import com.example.model.AppTab
import com.example.model.AreaUnit
import com.example.model.BestPracticeTip
import com.example.model.ChecklistTask
import com.example.model.CostEstimate
import com.example.model.DetailSheetContent
import com.example.model.DocumentItem
import com.example.model.EbpsStep
import com.example.model.EssentialsSubTab
import com.example.model.FinishTier
import com.example.model.MaterialItem
import com.example.model.MistakePair
import com.example.model.OnlineServiceItem
import com.example.model.SearchResultItem
import com.example.model.TipCategory
import com.example.model.TipsSubTab
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class GharUiState(
    val currentTab: AppTab = AppTab.HOME,
    val essentialsSubTab: EssentialsSubTab = EssentialsSubTab.MATERIALS,
    val tipsSubTab: TipsSubTab = TipsSubTab.BEST_PRACTICES,
    val selectedTipCategory: TipCategory = TipCategory.ALL,
    val showOnlyBookmarkedTips: Boolean = false,
    val isSearchOpen: Boolean = false,
    val searchQuery: String = "",
    val activeDetailSheet: DetailSheetContent? = null,
    val showAddTaskDialog: Boolean = false,
    val materials: List<MaterialItem> = NepaliConstructionRepository.materials,
    val documents: List<DocumentItem> = NepaliConstructionRepository.documents,
    val ebpsSteps: List<EbpsStep> = NepaliConstructionRepository.ebpsSteps,
    val onlineServices: List<OnlineServiceItem> = NepaliConstructionRepository.onlineServices,
    val bestPractices: List<BestPracticeTip> = NepaliConstructionRepository.bestPractices,
    val mistakePairs: List<MistakePair> = NepaliConstructionRepository.mistakePairs,
    val defaultChecklist: List<ChecklistTask> = NepaliConstructionRepository.defaultChecklist,
    val customChecklist: List<ChecklistTask> = emptyList(),
    val completedTaskIds: Set<String> = emptySet(),
    val bookmarkedIds: Set<String> = emptySet(),
    val calcAreaValue: Float = 1000f,
    val calcAreaUnit: AreaUnit = AreaUnit.SQ_FT,
    val calcFloors: Float = 2.5f,
    val calcFinishTier: FinishTier = FinishTier.STANDARD
) {
    val allTasks: List<ChecklistTask> get() = defaultChecklist + customChecklist

    val completedCount: Int get() = allTasks.count { it.id in completedTaskIds }

    val progressFraction: Float
        get() = if (allTasks.isEmpty()) 0f else completedCount.toFloat() / allTasks.size.toFloat()

    val costEstimate: CostEstimate
        get() = NepaliConstructionRepository.estimateCostAndMaterials(
            areaValue = calcAreaValue,
            areaUnit = calcAreaUnit,
            floors = calcFloors,
            finishTier = calcFinishTier
        )

    val filteredTips: List<BestPracticeTip>
        get() = bestPractices.filter { tip ->
            val categoryMatch = selectedTipCategory == TipCategory.ALL || tip.category == selectedTipCategory
            val bookmarkMatch = !showOnlyBookmarkedTips || tip.id in bookmarkedIds
            categoryMatch && bookmarkMatch
        }

    val searchResults: List<SearchResultItem>
        get() {
            val q = searchQuery.trim().lowercase()
            if (q.isEmpty()) return emptyList()
            val results = mutableListOf<SearchResultItem>()
            materials.filter {
                it.name.lowercase().contains(q) ||
                    it.englishTag.lowercase().contains(q) ||
                    it.usageSummary.lowercase().contains(q) ||
                    it.searchKeywords.contains(q)
            }.forEach { results.add(SearchResultItem.MaterialResult(it)) }

            documents.filter {
                it.title.lowercase().contains(q) ||
                    it.whereToGet.lowercase().contains(q) ||
                    it.searchKeywords.contains(q)
            }.forEach { results.add(SearchResultItem.DocumentResult(it)) }

            onlineServices.filter {
                it.title.lowercase().contains(q) ||
                    it.englishTag.lowercase().contains(q) ||
                    it.summary.lowercase().contains(q) ||
                    it.searchKeywords.contains(q)
            }.forEach { results.add(SearchResultItem.OnlineResult(it)) }

            bestPractices.filter {
                it.title.lowercase().contains(q) ||
                    it.whatToDo.lowercase().contains(q) ||
                    it.benefitHighlight.lowercase().contains(q) ||
                    it.searchKeywords.contains(q)
            }.forEach { results.add(SearchResultItem.TipResult(it)) }

            return results
        }
}

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val preferences = ProgressPreferences(application.applicationContext)
    private val _uiState = MutableStateFlow(GharUiState())
    val uiState: StateFlow<GharUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            preferences.stateFlow.collect { saved ->
                _uiState.update { state ->
                    state.copy(
                        completedTaskIds = saved.completedTaskIds,
                        bookmarkedIds = saved.bookmarkedIds,
                        customChecklist = saved.customTasks,
                        calcAreaValue = saved.calcAreaValue,
                        calcAreaUnit = saved.calcAreaUnit,
                        calcFloors = saved.calcFloors,
                        calcFinishTier = saved.calcFinishTier
                    )
                }
            }
        }
    }

    fun selectTab(tab: AppTab) {
        _uiState.update { it.copy(currentTab = tab) }
    }

    fun openEssentials(subTab: EssentialsSubTab) {
        _uiState.update {
            it.copy(
                currentTab = AppTab.ESSENTIALS,
                essentialsSubTab = subTab
            )
        }
    }

    fun selectEssentialsSubTab(subTab: EssentialsSubTab) {
        _uiState.update { it.copy(essentialsSubTab = subTab) }
    }

    fun openTips(subTab: TipsSubTab) {
        _uiState.update {
            it.copy(
                currentTab = AppTab.TIPS,
                tipsSubTab = subTab
            )
        }
    }

    fun selectTipsSubTab(subTab: TipsSubTab) {
        _uiState.update { it.copy(tipsSubTab = subTab) }
    }

    fun selectTipCategory(category: TipCategory) {
        _uiState.update { it.copy(selectedTipCategory = category) }
    }

    fun toggleBookmarkedTipsFilter() {
        _uiState.update { it.copy(showOnlyBookmarkedTips = !it.showOnlyBookmarkedTips) }
    }

    fun openSearch() {
        _uiState.update { it.copy(isSearchOpen = true) }
    }

    fun closeSearch() {
        _uiState.update { it.copy(isSearchOpen = false, searchQuery = "") }
    }

    fun updateSearchQuery(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
    }

    fun showDetail(content: DetailSheetContent) {
        _uiState.update { it.copy(activeDetailSheet = content) }
    }

    fun dismissDetail() {
        _uiState.update { it.copy(activeDetailSheet = null) }
    }

    fun setAddTaskDialogVisible(visible: Boolean) {
        _uiState.update { it.copy(showAddTaskDialog = visible) }
    }

    fun toggleTask(taskId: String) {
        viewModelScope.launch { preferences.toggleTask(taskId) }
    }

    fun resetChecklist() {
        viewModelScope.launch { preferences.resetCompletedTasks() }
    }

    fun addCustomTask(title: String, detail: String) {
        if (title.isBlank()) return
        viewModelScope.launch {
            preferences.addCustomTask(title, detail)
            _uiState.update { it.copy(showAddTaskDialog = false) }
        }
    }

    fun deleteCustomTask(taskId: String) {
        viewModelScope.launch { preferences.deleteCustomTask(taskId) }
    }

    fun toggleBookmark(itemId: String) {
        viewModelScope.launch { preferences.toggleBookmark(itemId) }
    }

    fun updateCalculator(
        areaValue: Float? = null,
        areaUnit: AreaUnit? = null,
        floors: Float? = null,
        finishTier: FinishTier? = null
    ) {
        val current = _uiState.value
        val newUnit = areaUnit ?: current.calcAreaUnit
        val newArea = when {
            areaValue != null -> areaValue
            areaUnit != null && areaUnit != current.calcAreaUnit -> {
                if (newUnit == AreaUnit.ANNA) {
                    (current.calcAreaValue / NepaliConstructionRepository.SQ_FT_PER_ANNA.toFloat())
                        .coerceIn(2f, 16f)
                } else {
                    (current.calcAreaValue * NepaliConstructionRepository.SQ_FT_PER_ANNA.toFloat())
                        .coerceIn(500f, 3500f)
                }
            }
            else -> current.calcAreaValue
        }
        val newFloors = floors ?: current.calcFloors
        val newTier = finishTier ?: current.calcFinishTier

        _uiState.update {
            it.copy(
                calcAreaValue = newArea,
                calcAreaUnit = newUnit,
                calcFloors = newFloors,
                calcFinishTier = newTier
            )
        }
        viewModelScope.launch {
            preferences.saveCalculatorState(newArea, newUnit, newFloors, newTier)
        }
    }
}
