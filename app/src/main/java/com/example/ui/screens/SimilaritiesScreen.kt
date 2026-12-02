package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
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
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.ExpandLess
import androidx.compose.material.icons.outlined.ExpandMore
import androidx.compose.material.icons.outlined.Handshake
import androidx.compose.material.icons.outlined.Public
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.AppLanguage
import com.example.model.ScriptureSimilarity
import com.example.ui.components.ScriptureVerseCard
import com.example.ui.components.shareVerseText

@Composable
fun SimilaritiesScreen(
  language: AppLanguage,
  similarities: List<ScriptureSimilarity>,
  bookmarkedSimilarityIds: Set<String>,
  bookmarkedVerseIds: Set<String>,
  onToggleSimilarityBookmark: (String) -> Unit,
  onToggleVerseBookmark: (String) -> Unit,
  modifier: Modifier = Modifier,
) {
  val context = LocalContext.current

  LazyColumn(
    modifier = modifier.fillMaxSize(),
    contentPadding = PaddingValues(16.dp),
    verticalArrangement = Arrangement.spacedBy(16.dp),
  ) {
    // Hero Humanity Bridge Banner
    item {
      Box(
        modifier =
          Modifier.fillMaxWidth()
            .height(176.dp)
            .clip(MaterialTheme.shapes.large)
      ) {
        Image(
          painter = painterResource(id = R.drawable.img_humanity_bridge),
          contentDescription =
            if (language == AppLanguage.HINDI) "मानवता एकता सेतु चित्र"
            else "Bridge of light representing shared humanity",
          contentScale = ContentScale.Crop,
          modifier = Modifier.fillMaxSize(),
        )
        Box(
          modifier =
            Modifier.fillMaxSize()
              .background(
                Brush.verticalGradient(
                  colors = listOf(Color.Black.copy(alpha = 0.1f), Color.Black.copy(alpha = 0.72f))
                )
              )
        )
        Column(
          modifier = Modifier.align(Alignment.BottomStart).padding(16.dp),
          verticalArrangement = Arrangement.spacedBy(4.dp),
        ) {
          Text(
            text =
              if (language == AppLanguage.HINDI) "मानवता के लिए साझा संदेश"
              else "Bridges Helpful for Humanity",
            style = MaterialTheme.typography.headlineSmall,
            color = Color.White,
            fontWeight = FontWeight.SemiBold,
          )
          Text(
            text =
              if (language == AppLanguage.HINDI) {
                "क़ुरआन और भगवद्गीता की वे समानताएँ जो विश्व शांति, करुणा और सद्भाव को बढ़ाती हैं"
              } else {
                "Shared ethical teachings in the Quran & Bhagavad Gita that uplift all of humanity."
              },
            style = MaterialTheme.typography.bodySmall,
            color = Color.White.copy(alpha = 0.9f),
          )
        }
      }
    }

    items(similarities, key = { it.id }) { similarity ->
      SimilarityComparisonCard(
        similarity = similarity,
        language = language,
        isBookmarked = similarity.id in bookmarkedSimilarityIds,
        bookmarkedVerseIds = bookmarkedVerseIds,
        onToggleBookmark = { onToggleSimilarityBookmark(similarity.id) },
        onToggleVerseBookmark = onToggleVerseBookmark,
        onShareVerse = { verse -> shareVerseText(context, verse) },
      )
    }

    item { Spacer(modifier = Modifier.height(16.dp)) }
  }
}

@Composable
fun SimilarityComparisonCard(
  similarity: ScriptureSimilarity,
  language: AppLanguage,
  isBookmarked: Boolean,
  bookmarkedVerseIds: Set<String>,
  onToggleBookmark: () -> Unit,
  onToggleVerseBookmark: (String) -> Unit,
  onShareVerse: (com.example.model.ScriptureVerse) -> Unit,
  initiallyExpanded: Boolean = false,
) {
  var expanded by rememberSaveable(similarity.id) { mutableStateOf(initiallyExpanded) }

  Card(
    modifier = Modifier.fillMaxWidth().testTag("similarity_card_${similarity.id}"),
    shape = MaterialTheme.shapes.large,
    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
  ) {
    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top,
        horizontalArrangement = Arrangement.SpaceBetween,
      ) {
        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(6.dp)) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
          ) {
            Icon(
              imageVector = Icons.Outlined.Public,
              contentDescription = null,
              modifier = Modifier.size(16.dp),
              tint = MaterialTheme.colorScheme.primary,
            )
            Text(
              text = "${similarity.quranVerse.reference(language)}  •  ${similarity.gitaVerse.reference(language)}",
              style = MaterialTheme.typography.labelSmall,
              color = MaterialTheme.colorScheme.primary,
              fontWeight = FontWeight.SemiBold,
            )
          }
          Text(
            text = if (language == AppLanguage.HINDI) similarity.titleHi else similarity.titleEn,
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.onSurface,
          )
        }

        IconButton(
          onClick = onToggleBookmark,
          modifier = Modifier.minimumInteractiveComponentSize().testTag("bookmark_${similarity.id}"),
        ) {
          Icon(
            imageVector =
              if (isBookmarked) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
            contentDescription =
              if (isBookmarked) {
                if (language == AppLanguage.HINDI) "समानता हटाएं" else "Remove bookmark"
              } else {
                if (language == AppLanguage.HINDI) "समानता सहेजें" else "Save similarity"
              },
            tint =
              if (isBookmarked) MaterialTheme.colorScheme.secondary
              else MaterialTheme.colorScheme.onSurfaceVariant,
          )
        }
      }

      Text(
        text =
          if (language == AppLanguage.HINDI) similarity.humanityImpactHi
          else similarity.humanityImpactEn,
        style = MaterialTheme.typography.bodyLarge,
        color = MaterialTheme.colorScheme.onSurface,
      )

      // Shared Takeaway Callout
      Surface(
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.25f)),
      ) {
        Row(
          modifier = Modifier.fillMaxWidth().padding(12.dp),
          horizontalArrangement = Arrangement.spacedBy(10.dp),
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Icon(
            imageVector = Icons.Outlined.Handshake,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.secondary,
          )
          Text(
            text =
              if (language == AppLanguage.HINDI) similarity.sharedTakeawayHi
              else similarity.sharedTakeawayEn,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Medium,
            color = MaterialTheme.colorScheme.onSecondaryContainer,
          )
        }
      }

      // Expand button to inspect original Arabic/Sanskrit + Transcript + English/Hindi verses side-by-side
      Surface(
        shape = MaterialTheme.shapes.small,
        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.4f),
        modifier =
          Modifier.fillMaxWidth()
            .clip(MaterialTheme.shapes.small)
            .clickable { expanded = !expanded }
            .minimumInteractiveComponentSize()
            .testTag("expand_similarity_${similarity.id}"),
      ) {
        Row(
          modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.SpaceBetween,
        ) {
          Text(
            text =
              if (expanded) {
                if (language == AppLanguage.HINDI) "मूल आयत और श्लोक छिपाएं"
                else "Hide Original Verses & Translations"
              } else {
                if (language == AppLanguage.HINDI) "मूल पाठ, उच्चारण व अनुवाद तुलना देखें"
                else "Compare Original Script, Transcript & Translations"
              },
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.primary,
          )
          Icon(
            imageVector = if (expanded) Icons.Outlined.ExpandLess else Icons.Outlined.ExpandMore,
            contentDescription = if (expanded) "Collapse" else "Expand",
            tint = MaterialTheme.colorScheme.primary,
          )
        }
      }

      AnimatedVisibility(visible = expanded) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
          HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
          BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
            if (maxWidth >= 620.dp) {
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
              ) {
                ScriptureVerseCard(
                  verse = similarity.quranVerse,
                  language = language,
                  isBookmarked = similarity.quranVerse.id in bookmarkedVerseIds,
                  onToggleBookmark = { onToggleVerseBookmark(similarity.quranVerse.id) },
                  onShare = { onShareVerse(similarity.quranVerse) },
                  modifier = Modifier.weight(1f),
                )
                ScriptureVerseCard(
                  verse = similarity.gitaVerse,
                  language = language,
                  isBookmarked = similarity.gitaVerse.id in bookmarkedVerseIds,
                  onToggleBookmark = { onToggleVerseBookmark(similarity.gitaVerse.id) },
                  onShare = { onShareVerse(similarity.gitaVerse) },
                  modifier = Modifier.weight(1f),
                )
              }
            } else {
              Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                ScriptureVerseCard(
                  verse = similarity.quranVerse,
                  language = language,
                  isBookmarked = similarity.quranVerse.id in bookmarkedVerseIds,
                  onToggleBookmark = { onToggleVerseBookmark(similarity.quranVerse.id) },
                  onShare = { onShareVerse(similarity.quranVerse) },
                )
                ScriptureVerseCard(
                  verse = similarity.gitaVerse,
                  language = language,
                  isBookmarked = similarity.gitaVerse.id in bookmarkedVerseIds,
                  onToggleBookmark = { onToggleVerseBookmark(similarity.gitaVerse.id) },
                  onShare = { onShareVerse(similarity.gitaVerse) },
                )
              }
            }
          }
        }
      }
    }
  }
}
