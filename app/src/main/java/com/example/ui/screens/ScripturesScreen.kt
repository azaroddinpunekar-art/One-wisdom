package com.example.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Clear
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.model.AppLanguage
import com.example.model.LifeTopic
import com.example.model.ScriptureSource
import com.example.model.ScriptureVerse
import com.example.ui.components.ScriptureVerseCard
import com.example.ui.components.shareVerseText

@Composable
fun ScripturesScreen(
  language: AppLanguage,
  allVerses: List<ScriptureVerse>,
  selectedScripture: ScriptureSource,
  selectedTopic: LifeTopic?,
  searchQuery: String,
  bookmarkedVerseIds: Set<String>,
  onSelectScripture: (ScriptureSource) -> Unit,
  onSelectTopic: (LifeTopic?) -> Unit,
  onSearchQueryChange: (String) -> Unit,
  onToggleBookmark: (String) -> Unit,
  modifier: Modifier = Modifier,
) {
  val context = LocalContext.current

  val filteredVerses by
    remember(allVerses, selectedScripture, selectedTopic, searchQuery) {
      derivedStateOf {
        val q = searchQuery.trim().lowercase()
        allVerses.filter { verse ->
          verse.source == selectedScripture &&
            (selectedTopic == null || verse.topic == selectedTopic) &&
            (q.isEmpty() ||
              verse.referenceEn.lowercase().contains(q) ||
              verse.referenceHi.lowercase().contains(q) ||
              verse.englishTranslation.lowercase().contains(q) ||
              verse.hindiTranslation.lowercase().contains(q) ||
              verse.transcript.lowercase().contains(q) ||
              verse.topic.labelEn.lowercase().contains(q) ||
              verse.topic.labelHi.lowercase().contains(q))
        }
      }
    }

  LazyColumn(
    modifier = modifier.fillMaxSize(),
    contentPadding = PaddingValues(16.dp),
    verticalArrangement = Arrangement.spacedBy(14.dp),
  ) {
    item {
      Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(
          text =
            if (language == AppLanguage.HINDI) "मूल शास्त्र और अनुवाद"
            else "Sacred Scriptures Explorer",
          style = MaterialTheme.typography.headlineMedium,
          color = MaterialTheme.colorScheme.onBackground,
        )
        Text(
          text =
            if (language == AppLanguage.HINDI) {
              "मूल अरबी/संस्कृत पाठ, उच्चारण (Transcript), तथा अंग्रेज़ी और हिन्दी अनुवाद"
            } else {
              "Read original Arabic & Sanskrit verses with transcript, English & Hindi translations."
            },
          style = MaterialTheme.typography.bodyMedium,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
        )

        // Quran / Bhagavad Gita Segmented Selector
        SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
          ScriptureSource.entries.forEachIndexed { index, source ->
            SegmentedButton(
              shape =
                SegmentedButtonDefaults.itemShape(
                  index = index,
                  count = ScriptureSource.entries.size,
                ),
              onClick = { onSelectScripture(source) },
              selected = selectedScripture == source,
              modifier = Modifier.testTag("scripture_tab_${source.name.lowercase()}"),
            ) {
              Text(
                text = if (language == AppLanguage.HINDI) source.labelHi else source.labelEn,
                maxLines = 1,
              )
            }
          }
        }

        // Search Bar
        OutlinedTextField(
          value = searchQuery,
          onValueChange = onSearchQueryChange,
          singleLine = true,
          leadingIcon = { Icon(imageVector = Icons.Outlined.Search, contentDescription = null) },
          trailingIcon = {
            if (searchQuery.isNotEmpty()) {
              IconButton(
                onClick = { onSearchQueryChange("") },
                modifier = Modifier.minimumInteractiveComponentSize(),
              ) {
                Icon(
                  imageVector = Icons.Outlined.Clear,
                  contentDescription =
                    if (language == AppLanguage.HINDI) "खोज साफ़ करें" else "Clear search",
                )
              }
            }
          },
          placeholder = {
            Text(
              if (language == AppLanguage.HINDI) "विषय, शब्द या अध्याय खोजें..."
              else "Search topic, verse, or keyword..."
            )
          },
          shape = MaterialTheme.shapes.medium,
          modifier = Modifier.fillMaxWidth().testTag("scripture_search_field"),
        )

        // Topic Filter Chips
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
          item {
            FilterChip(
              selected = selectedTopic == null,
              onClick = { onSelectTopic(null) },
              label = { Text(if (language == AppLanguage.HINDI) "सभी विषय" else "All Topics") },
              modifier = Modifier.testTag("topic_chip_all"),
            )
          }
          items(LifeTopic.entries) { topic ->
            FilterChip(
              selected = selectedTopic == topic,
              onClick = { onSelectTopic(if (selectedTopic == topic) null else topic) },
              label = { Text(if (language == AppLanguage.HINDI) topic.labelHi else topic.labelEn) },
              modifier = Modifier.testTag("topic_chip_${topic.name.lowercase()}"),
            )
          }
        }
      }
    }

    if (filteredVerses.isEmpty()) {
      item {
        Box(
          modifier = Modifier.fillMaxWidth().padding(vertical = 36.dp),
          contentAlignment = Alignment.Center,
        ) {
          Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            Icon(
              imageVector = Icons.Outlined.MenuBook,
              contentDescription = null,
              tint = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Text(
              text =
                if (language == AppLanguage.HINDI) "इस फ़िल्टर के लिए कोई आयत या श्लोक नहीं मिला।"
                else "No verses matched this topic or search.",
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
        }
      }
    } else {
      items(filteredVerses, key = { it.id }) { verse ->
        ScriptureVerseCard(
          verse = verse,
          language = language,
          isBookmarked = verse.id in bookmarkedVerseIds,
          onToggleBookmark = { onToggleBookmark(verse.id) },
          onShare = { shareVerseText(context, verse) },
        )
      }
    }

    item { Spacer(modifier = Modifier.height(16.dp)) }
  }
}
