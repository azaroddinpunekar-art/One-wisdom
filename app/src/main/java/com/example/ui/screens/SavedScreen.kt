package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Bookmarks
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.model.AppLanguage
import com.example.model.SavedReflection
import com.example.model.ScriptureSimilarity
import com.example.model.ScriptureVerse
import com.example.ui.components.ScriptureVerseCard
import com.example.ui.components.shareVerseText

@Composable
fun SavedScreen(
  language: AppLanguage,
  savedReflections: List<SavedReflection>,
  bookmarkedVerses: List<ScriptureVerse>,
  bookmarkedSimilarities: List<ScriptureSimilarity>,
  bookmarkedVerseIds: Set<String>,
  onDeleteReflection: (String) -> Unit,
  onToggleVerseBookmark: (String) -> Unit,
  onToggleSimilarityBookmark: (String) -> Unit,
  onNavigateToGuidance: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val context = LocalContext.current
  val isEmpty =
    savedReflections.isEmpty() && bookmarkedVerses.isEmpty() && bookmarkedSimilarities.isEmpty()

  if (isEmpty) {
    Box(
      modifier = modifier.fillMaxSize().padding(24.dp),
      contentAlignment = Alignment.Center,
    ) {
      Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp),
      ) {
        Icon(
          imageVector = Icons.Outlined.Bookmarks,
          contentDescription = null,
          tint = MaterialTheme.colorScheme.primary,
          modifier = Modifier.size(48.dp),
        )
        Text(
          text =
            if (language == AppLanguage.HINDI) "अभी कुछ भी सहेजा नहीं गया है"
            else "Your Sanctuary Is Ready",
          style = MaterialTheme.typography.headlineSmall,
          textAlign = TextAlign.Center,
        )
        Text(
          text =
            if (language == AppLanguage.HINDI) {
              "अपने जीवन-प्रश्नों के उत्तर, पसंदीदा आयतें, श्लोक या मानवता-समानताएँ यहाँ सहेजें।"
            } else {
              "Bookmark verses, humanity bridges, or daily-life reflections to revisit them anytime."
            },
          style = MaterialTheme.typography.bodyMedium,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
          textAlign = TextAlign.Center,
        )
        Button(
          onClick = onNavigateToGuidance,
          modifier = Modifier.minimumInteractiveComponentSize().testTag("empty_saved_explore_btn"),
        ) {
          Text(
            if (language == AppLanguage.HINDI) "मार्गदर्शन पूछें" else "Ask a Daily Question"
          )
        }
      }
    }
    return
  }

  LazyColumn(
    modifier = modifier.fillMaxSize(),
    contentPadding = PaddingValues(16.dp),
    verticalArrangement = Arrangement.spacedBy(16.dp),
  ) {
    item {
      Text(
        text =
          if (language == AppLanguage.HINDI) "सहेजे गए चिंतन और श्लोक"
          else "Saved Wisdom & Bookmarks",
        style = MaterialTheme.typography.headlineMedium,
      )
    }

    if (savedReflections.isNotEmpty()) {
      item {
        Text(
          text =
            if (language == AppLanguage.HINDI) "दैनिक जीवन के उत्तर (${savedReflections.size})"
            else "Saved Daily Reflections (${savedReflections.size})",
          style = MaterialTheme.typography.titleMedium,
          color = MaterialTheme.colorScheme.primary,
        )
      }
      items(savedReflections, key = { it.id }) { reflection ->
        Card(
          shape = MaterialTheme.shapes.large,
          colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
          border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
          modifier = Modifier.fillMaxWidth().testTag("saved_reflection_${reflection.id}"),
        ) {
          Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              verticalAlignment = Alignment.Top,
              horizontalArrangement = Arrangement.SpaceBetween,
            ) {
              Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                  text =
                    if (language == AppLanguage.HINDI) reflection.topicTitleHi
                    else reflection.topicTitleEn,
                  style = MaterialTheme.typography.labelMedium,
                  color = MaterialTheme.colorScheme.primary,
                  fontWeight = FontWeight.Bold,
                )
                Text(
                  text = "\"${reflection.question}\"",
                  style = MaterialTheme.typography.titleMedium,
                )
              }
              IconButton(
                onClick = { onDeleteReflection(reflection.id) },
                modifier = Modifier.minimumInteractiveComponentSize().testTag("delete_reflection_${reflection.id}"),
              ) {
                Icon(
                  imageVector = Icons.Outlined.DeleteOutline,
                  contentDescription =
                    if (language == AppLanguage.HINDI) "चिंतन हटाएं" else "Delete reflection",
                  tint = MaterialTheme.colorScheme.onSurfaceVariant,
                )
              }
            }
            Text(
              text =
                if (language == AppLanguage.HINDI) reflection.takeawayHi else reflection.takeawayEn,
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onSurface,
            )
            Text(
              text = "${reflection.quranRef}  •  ${reflection.gitaRef}",
              style = MaterialTheme.typography.labelSmall,
              color = MaterialTheme.colorScheme.secondary,
            )
          }
        }
      }
    }

    if (bookmarkedSimilarities.isNotEmpty()) {
      item {
        Text(
          text =
            if (language == AppLanguage.HINDI) "सहेजी गई समानताएँ (${bookmarkedSimilarities.size})"
            else "Saved Humanity Bridges (${bookmarkedSimilarities.size})",
          style = MaterialTheme.typography.titleMedium,
          color = MaterialTheme.colorScheme.secondary,
        )
      }
      items(bookmarkedSimilarities, key = { it.id }) { similarity ->
        SimilarityComparisonCard(
          similarity = similarity,
          language = language,
          isBookmarked = true,
          bookmarkedVerseIds = bookmarkedVerseIds,
          onToggleBookmark = { onToggleSimilarityBookmark(similarity.id) },
          onToggleVerseBookmark = onToggleVerseBookmark,
          onShareVerse = { verse -> shareVerseText(context, verse) },
        )
      }
    }

    if (bookmarkedVerses.isNotEmpty()) {
      item {
        Text(
          text =
            if (language == AppLanguage.HINDI) "सहेजी गई आयतें व श्लोक (${bookmarkedVerses.size})"
            else "Saved Verses (${bookmarkedVerses.size})",
          style = MaterialTheme.typography.titleMedium,
          color = MaterialTheme.colorScheme.primary,
        )
      }
      items(bookmarkedVerses, key = { it.id }) { verse ->
        ScriptureVerseCard(
          verse = verse,
          language = language,
          isBookmarked = true,
          onToggleBookmark = { onToggleVerseBookmark(verse.id) },
          onShare = { shareVerseText(context, verse) },
        )
      }
    }

    item { Spacer(modifier = Modifier.height(16.dp)) }
  }
}
