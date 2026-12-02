package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.GuidanceRepository
import com.example.data.FirebaseAiGuidanceRepository
import com.example.data.ScriptureCatalog
import com.example.data.UserPreferencesRepository
import com.example.model.AppLanguage
import com.example.model.GuidanceSolution
import com.example.model.LifeTopic
import com.example.model.SavedReflection
import com.example.model.ScriptureSource
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

sealed interface GuidanceUiState {
  data object Idle : GuidanceUiState

  data object Loading : GuidanceUiState

  data class Success(val solution: GuidanceSolution) : GuidanceUiState

  data class Error(val message: String) : GuidanceUiState
}

class SacredWisdomViewModel(application: Application) : AndroidViewModel(application) {

  private val guidanceRepository: GuidanceRepository =
    FirebaseAiGuidanceRepository(application.applicationContext)
  private val prefsRepository = UserPreferencesRepository(application.applicationContext)

  val language: StateFlow<AppLanguage> =
    prefsRepository.appLanguage.stateIn(
      scope = viewModelScope,
      started = SharingStarted.WhileSubscribed(5_000),
      initialValue = AppLanguage.ENGLISH,
    )

  val bookmarkedVerseIds: StateFlow<Set<String>> =
    prefsRepository.bookmarkedVerseIds.stateIn(
      scope = viewModelScope,
      started = SharingStarted.WhileSubscribed(5_000),
      initialValue = emptySet(),
    )

  val bookmarkedSimilarityIds: StateFlow<Set<String>> =
    prefsRepository.bookmarkedSimilarityIds.stateIn(
      scope = viewModelScope,
      started = SharingStarted.WhileSubscribed(5_000),
      initialValue = emptySet(),
    )

  val savedReflections: StateFlow<List<SavedReflection>> =
    prefsRepository.savedReflections.stateIn(
      scope = viewModelScope,
      started = SharingStarted.WhileSubscribed(5_000),
      initialValue = emptyList(),
    )

  private val _questionInput = MutableStateFlow("")
  val questionInput: StateFlow<String> = _questionInput.asStateFlow()

  private val _guidanceState = MutableStateFlow<GuidanceUiState>(GuidanceUiState.Idle)
  val guidanceState: StateFlow<GuidanceUiState> = _guidanceState.asStateFlow()

  private val _selectedScripture = MutableStateFlow(ScriptureSource.QURAN)
  val selectedScripture: StateFlow<ScriptureSource> = _selectedScripture.asStateFlow()

  private val _selectedTopicFilter = MutableStateFlow<LifeTopic?>(null)
  val selectedTopicFilter: StateFlow<LifeTopic?> = _selectedTopicFilter.asStateFlow()

  private val _searchQuery = MutableStateFlow("")
  val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

  fun updateQuestionInput(text: String) {
    _questionInput.value = text
  }

  fun setLanguage(lang: AppLanguage) {
    viewModelScope.launch { prefsRepository.setLanguage(lang) }
  }

  fun toggleLanguage() {
    val next =
      if (language.value == AppLanguage.ENGLISH) AppLanguage.HINDI else AppLanguage.ENGLISH
    setLanguage(next)
  }

  fun selectScripture(source: ScriptureSource) {
    _selectedScripture.value = source
  }

  fun selectTopicFilter(topic: LifeTopic?) {
    _selectedTopicFilter.value = topic
  }

  fun updateSearchQuery(query: String) {
    _searchQuery.value = query
  }

  fun askSituation(promptOverride: String? = null) {
    val query = (promptOverride ?: _questionInput.value).trim()
    if (query.isEmpty()) return
    if (promptOverride != null) {
      _questionInput.value = promptOverride
    }

    viewModelScope.launch {
      _guidanceState.value = GuidanceUiState.Loading
      try {
        val solution = guidanceRepository.generateDailyGuidance(query)
        _guidanceState.value = GuidanceUiState.Success(solution)
      } catch (e: kotlinx.coroutines.TimeoutCancellationException) {
        android.util.Log.e("SacredWisdomVM", "Guidance generation timed out", e)
        _guidanceState.value =
          GuidanceUiState.Error(
            if (language.value == AppLanguage.HINDI) {
              "समय सीमा समाप्त हो गई (60 सेकंड)। कृपया पुनः प्रयास करें।"
            } else {
              "Guidance request timed out after 60 seconds. Please try again."
            }
          )
      } catch (e: CancellationException) {
        throw e
      } catch (e: Exception) {
        android.util.Log.e("SacredWisdomVM", "Firebase AI guidance failed", e)
        _guidanceState.value =
          GuidanceUiState.Error(
            e.localizedMessage ?: "Unable to generate guidance right now. Please try again."
          )
      }
    }
  }

  fun clearGuidance() {
    _guidanceState.value = GuidanceUiState.Idle
  }

  fun toggleVerseBookmark(verseId: String) {
    viewModelScope.launch { prefsRepository.toggleVerseBookmark(verseId) }
  }

  fun toggleSimilarityBookmark(similarityId: String) {
    viewModelScope.launch { prefsRepository.toggleSimilarityBookmark(similarityId) }
  }

  fun saveCurrentReflection(solution: GuidanceSolution) {
    viewModelScope.launch {
      prefsRepository.saveReflection(
        SavedReflection(
          id = solution.id,
          question = solution.question,
          topicTitleEn = solution.topicTitleEn,
          topicTitleHi = solution.topicTitleHi,
          quranRef = solution.quranVerse.referenceEn,
          gitaRef = solution.gitaVerse.referenceEn,
          takeawayEn = solution.humanityBridgeEn,
          takeawayHi = solution.humanityBridgeHi,
          timestampMillis = System.currentTimeMillis(),
        )
      )
    }
  }

  fun deleteSavedReflection(id: String) {
    viewModelScope.launch { prefsRepository.deleteReflection(id) }
  }

  val similarities = ScriptureCatalog.similarities
  val allVerses = ScriptureCatalog.allVerses
}
