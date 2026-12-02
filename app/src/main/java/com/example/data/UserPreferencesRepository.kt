package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.model.AppLanguage
import com.example.model.SavedReflection
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.json.JSONArray
import org.json.JSONObject

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "sacred_wisdom_prefs")

class UserPreferencesRepository(private val context: Context) {

  private object Keys {
    val APP_LANGUAGE = stringPreferencesKey("app_language")
    val BOOKMARKED_VERSES = stringSetPreferencesKey("bookmarked_verses")
    val BOOKMARKED_SIMILARITIES = stringSetPreferencesKey("bookmarked_similarities")
    val SAVED_REFLECTIONS_JSON = stringPreferencesKey("saved_reflections_json")
  }

  val appLanguage: Flow<AppLanguage> =
    context.dataStore.data.map { prefs ->
      when (prefs[Keys.APP_LANGUAGE]) {
        AppLanguage.HINDI.name -> AppLanguage.HINDI
        else -> AppLanguage.ENGLISH
      }
    }

  val bookmarkedVerseIds: Flow<Set<String>> =
    context.dataStore.data.map { prefs -> prefs[Keys.BOOKMARKED_VERSES] ?: emptySet() }

  val bookmarkedSimilarityIds: Flow<Set<String>> =
    context.dataStore.data.map { prefs -> prefs[Keys.BOOKMARKED_SIMILARITIES] ?: emptySet() }

  val savedReflections: Flow<List<SavedReflection>> =
    context.dataStore.data.map { prefs ->
      decodeReflections(prefs[Keys.SAVED_REFLECTIONS_JSON].orEmpty())
    }

  suspend fun setLanguage(language: AppLanguage) {
    context.dataStore.edit { prefs -> prefs[Keys.APP_LANGUAGE] = language.name }
  }

  suspend fun toggleVerseBookmark(verseId: String) {
    context.dataStore.edit { prefs ->
      val current = prefs[Keys.BOOKMARKED_VERSES] ?: emptySet()
      prefs[Keys.BOOKMARKED_VERSES] =
        if (verseId in current) current - verseId else current + verseId
    }
  }

  suspend fun toggleSimilarityBookmark(similarityId: String) {
    context.dataStore.edit { prefs ->
      val current = prefs[Keys.BOOKMARKED_SIMILARITIES] ?: emptySet()
      prefs[Keys.BOOKMARKED_SIMILARITIES] =
        if (similarityId in current) current - similarityId else current + similarityId
    }
  }

  suspend fun saveReflection(reflection: SavedReflection) {
    context.dataStore.edit { prefs ->
      val current = decodeReflections(prefs[Keys.SAVED_REFLECTIONS_JSON].orEmpty()).toMutableList()
      if (current.none { it.question.equals(reflection.question, ignoreCase = true) }) {
        current.add(0, reflection)
      }
      prefs[Keys.SAVED_REFLECTIONS_JSON] = encodeReflections(current.take(25))
    }
  }

  suspend fun deleteReflection(reflectionId: String) {
    context.dataStore.edit { prefs ->
      val current = decodeReflections(prefs[Keys.SAVED_REFLECTIONS_JSON].orEmpty())
      val updated = current.filterNot { it.id == reflectionId }
      prefs[Keys.SAVED_REFLECTIONS_JSON] = encodeReflections(updated)
    }
  }

  private fun encodeReflections(items: List<SavedReflection>): String {
    val array = JSONArray()
    items.forEach { item ->
      val obj =
        JSONObject().apply {
          put("id", item.id)
          put("question", item.question)
          put("topicTitleEn", item.topicTitleEn)
          put("topicTitleHi", item.topicTitleHi)
          put("quranRef", item.quranRef)
          put("gitaRef", item.gitaRef)
          put("takeawayEn", item.takeawayEn)
          put("takeawayHi", item.takeawayHi)
          put("timestampMillis", item.timestampMillis)
        }
      array.put(obj)
    }
    return array.toString()
  }

  private fun decodeReflections(raw: String): List<SavedReflection> {
    if (raw.isBlank()) return emptyList()
    return try {
      val array = JSONArray(raw)
      buildList {
        for (i in 0 until array.length()) {
          val obj = array.getJSONObject(i)
          add(
            SavedReflection(
              id = obj.getString("id"),
              question = obj.getString("question"),
              topicTitleEn = obj.getString("topicTitleEn"),
              topicTitleHi = obj.getString("topicTitleHi"),
              quranRef = obj.getString("quranRef"),
              gitaRef = obj.getString("gitaRef"),
              takeawayEn = obj.getString("takeawayEn"),
              takeawayHi = obj.getString("takeawayHi"),
              timestampMillis = obj.optLong("timestampMillis", 0L),
            )
          )
        }
      }
    } catch (_: Exception) {
      emptyList()
    }
  }
}
