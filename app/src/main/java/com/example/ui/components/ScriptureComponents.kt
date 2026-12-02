package com.example.ui.components

import android.content.Context
import android.content.Intent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.ExpandLess
import androidx.compose.material.icons.outlined.ExpandMore
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Share
import androidx.compose.material.icons.outlined.Translate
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
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.example.model.AppLanguage
import com.example.model.ScriptureSource
import com.example.model.ScriptureVerse
import com.example.ui.theme.ArabicScriptTextStyle
import com.example.ui.theme.DevanagariScriptTextStyle

@Composable
fun LanguageTogglePill(
  language: AppLanguage,
  onToggle: () -> Unit,
  modifier: Modifier = Modifier,
) {
  Surface(
    onClick = onToggle,
    shape = CircleShape,
    color = MaterialTheme.colorScheme.secondaryContainer,
    contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
    border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.35f)),
    modifier = modifier.minimumInteractiveComponentSize().testTag("language_toggle_button"),
  ) {
    Row(
      modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(6.dp),
    ) {
      Icon(
        imageVector = Icons.Outlined.Translate,
        contentDescription =
          if (language == AppLanguage.HINDI) "Switch language to English"
          else "भाषा को हिन्दी में बदलें",
        modifier = Modifier.size(16.dp),
      )
      Text(
        text = if (language == AppLanguage.ENGLISH) "EN • हिन्दी" else "हिन्दी • EN",
        style = MaterialTheme.typography.labelMedium,
        fontWeight = FontWeight.SemiBold,
      )
    }
  }
}

@Composable
fun SampleAiNoticeBanner(language: AppLanguage, modifier: Modifier = Modifier) {
  Surface(
    shape = MaterialTheme.shapes.medium,
    color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.65f),
    contentColor = MaterialTheme.colorScheme.onTertiaryContainer,
    border = BorderStroke(1.dp, MaterialTheme.colorScheme.tertiary.copy(alpha = 0.25f)),
    modifier = modifier.fillMaxWidth().testTag("firebase_ai_notice_banner"),
  ) {
    Row(
      modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
      Icon(
        imageVector = Icons.Outlined.Info,
        contentDescription = null,
        modifier = Modifier.size(18.dp),
        tint = MaterialTheme.colorScheme.tertiary,
      )
      Text(
        text =
          if (language == AppLanguage.HINDI) {
            "ऑफ़लाइन नमूना मार्गदर्शन मोड: किसी भी कस्टम प्रश्न के लिए लाइव AI उत्तर हेतु Firebase आवश्यक है।"
          } else {
            "Sample offline guidance mode: Live AI answers for custom questions require Firebase."
          },
        style = MaterialTheme.typography.bodySmall,
      )
    }
  }
}

@Composable
fun ScriptureVerseCard(
  verse: ScriptureVerse,
  language: AppLanguage,
  isBookmarked: Boolean,
  onToggleBookmark: () -> Unit,
  onShare: () -> Unit,
  modifier: Modifier = Modifier,
  initiallyExpandedApplication: Boolean = false,
) {
  val isQuran = verse.source == ScriptureSource.QURAN
  val accentColor =
    if (isQuran) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.secondary
  val accentContainer =
    if (isQuran) MaterialTheme.colorScheme.primaryContainer
    else MaterialTheme.colorScheme.secondaryContainer
  val onAccentContainer =
    if (isQuran) MaterialTheme.colorScheme.onPrimaryContainer
    else MaterialTheme.colorScheme.onSecondaryContainer

  var showApplication by rememberSaveable(verse.id) { mutableStateOf(initiallyExpandedApplication) }

  Card(
    modifier = modifier.fillMaxWidth().testTag("verse_card_${verse.id}"),
    shape = MaterialTheme.shapes.large,
    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
  ) {
    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
      // Header Row: Source Badge + Reference + Actions
      Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
      ) {
        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
          ) {
            Surface(
              shape = RoundedCornerShape(8.dp),
              color = accentContainer,
              contentColor = onAccentContainer,
            ) {
              Text(
                text =
                  if (language == AppLanguage.HINDI) verse.source.labelHi else verse.source.labelEn,
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
              )
            }
            Surface(
              shape = RoundedCornerShape(8.dp),
              color = MaterialTheme.colorScheme.surfaceVariant,
              contentColor = MaterialTheme.colorScheme.onSurfaceVariant,
            ) {
              Text(
                text =
                  if (language == AppLanguage.HINDI) verse.topic.labelHi else verse.topic.labelEn,
                style = MaterialTheme.typography.labelSmall,
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
              )
            }
          }
          Text(
            text = verse.reference(language),
            style = MaterialTheme.typography.titleMedium,
            color = accentColor,
          )
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
          IconButton(
            onClick = onShare,
            modifier = Modifier.minimumInteractiveComponentSize().testTag("share_${verse.id}"),
          ) {
            Icon(
              imageVector = Icons.Outlined.Share,
              contentDescription =
                if (language == AppLanguage.HINDI) "श्लोक या आयत साझा करें" else "Share verse",
              tint = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
          IconButton(
            onClick = onToggleBookmark,
            modifier = Modifier.minimumInteractiveComponentSize().testTag("bookmark_${verse.id}"),
          ) {
            Icon(
              imageVector =
                if (isBookmarked) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
              contentDescription =
                if (isBookmarked) {
                  if (language == AppLanguage.HINDI) "सहेजे गए से हटाएं" else "Remove bookmark"
                } else {
                  if (language == AppLanguage.HINDI) "सहेजें" else "Bookmark verse"
                },
              tint = if (isBookmarked) accentColor else MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
        }
      }

      // Original Script Panel (Arabic RTL or Sanskrit Devanagari)
      Box(
        modifier =
          Modifier.fillMaxWidth()
            .clip(MaterialTheme.shapes.medium)
            .background(accentContainer.copy(alpha = 0.35f))
            .padding(14.dp)
      ) {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
          Text(
            text =
              if (isQuran) {
                if (language == AppLanguage.HINDI) "मूल अरबी (Original Arabic)"
                else "Original Arabic"
              } else {
                if (language == AppLanguage.HINDI) "मूल संस्कृत (Original Sanskrit)"
                else "Original Sanskrit"
              },
            style = MaterialTheme.typography.labelSmall,
            color = accentColor,
            fontWeight = FontWeight.SemiBold,
          )
          if (isQuran) {
            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
              Text(
                text = verse.originalText,
                style = ArabicScriptTextStyle,
                color = MaterialTheme.colorScheme.onSurface,
                textAlign = TextAlign.Start,
                modifier = Modifier.fillMaxWidth(),
              )
            }
          } else {
            Text(
              text = verse.originalText,
              style = DevanagariScriptTextStyle,
              color = MaterialTheme.colorScheme.onSurface,
              modifier = Modifier.fillMaxWidth(),
            )
          }
        }
      }

      // Transcript / Transliteration Block
      Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
        Text(
          text =
            if (language == AppLanguage.HINDI) "लिप्यंतरण / उच्चारण (Transcript)"
            else "Transcript (Pronunciation)",
          style = MaterialTheme.typography.labelSmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
          fontWeight = FontWeight.SemiBold,
        )
        Text(
          text = verse.transcript,
          style = MaterialTheme.typography.bodyMedium,
          fontStyle = FontStyle.Italic,
          color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.88f),
        )
      }

      HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f))

      // Bilingual Translations (Always show BOTH English and Hindi clearly as requested!)
      Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        TranslationBlock(
          label =
            if (language == AppLanguage.HINDI) "अंग्रेज़ी अनुवाद (English)"
            else "English Translation",
          text = verse.englishTranslation,
          emphasize = language == AppLanguage.ENGLISH,
        )
        TranslationBlock(
          label =
            if (language == AppLanguage.HINDI) "हिन्दी अनुवाद"
            else "Hindi Translation (हिन्दी अनुवाद)",
          text = verse.hindiTranslation,
          emphasize = language == AppLanguage.HINDI,
        )
      }

      // Practical Daily Application Expandable Footer
      Surface(
        shape = MaterialTheme.shapes.small,
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
        modifier =
          Modifier.fillMaxWidth()
            .clip(MaterialTheme.shapes.small)
            .clickable { showApplication = !showApplication }
            .minimumInteractiveComponentSize()
            .testTag("toggle_insight_${verse.id}"),
      ) {
        Column(modifier = Modifier.padding(12.dp)) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
          ) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
              Icon(
                imageVector = Icons.Outlined.AutoAwesome,
                contentDescription = null,
                modifier = Modifier.size(16.dp),
                tint = accentColor,
              )
              Text(
                text =
                  if (language == AppLanguage.HINDI) "दैनिक जीवन में उपयोग"
                  else "Daily-Life Reflection",
                style = MaterialTheme.typography.labelLarge,
                color = accentColor,
              )
            }
            Icon(
              imageVector =
                if (showApplication) Icons.Outlined.ExpandLess else Icons.Outlined.ExpandMore,
              contentDescription =
                if (showApplication) "Collapse reflection" else "Expand reflection",
              tint = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
          AnimatedVisibility(visible = showApplication) {
            Text(
              text = verse.dailyApplication(language),
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onSurface,
              modifier = Modifier.padding(top = 8.dp),
            )
          }
        }
      }
    }
  }
}

@Composable
private fun TranslationBlock(label: String, text: String, emphasize: Boolean) {
  Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
    Text(
      text = label,
      style = MaterialTheme.typography.labelSmall,
      color =
        if (emphasize) MaterialTheme.colorScheme.primary
        else MaterialTheme.colorScheme.onSurfaceVariant,
      fontWeight = FontWeight.SemiBold,
    )
    Text(
      text = text,
      style = if (emphasize) MaterialTheme.typography.bodyLarge else MaterialTheme.typography.bodyMedium,
      color = MaterialTheme.colorScheme.onSurface,
    )
  }
}

fun shareVerseText(context: Context, verse: ScriptureVerse) {
  val text = buildString {
    appendLine("${verse.source.labelEn} — ${verse.referenceEn} (${verse.referenceHi})")
    appendLine()
    appendLine(verse.originalText)
    appendLine()
    appendLine("Transcript: ${verse.transcript}")
    appendLine()
    appendLine("English: ${verse.englishTranslation}")
    appendLine("हिन्दी: ${verse.hindiTranslation}")
  }
  val intent =
    Intent(Intent.ACTION_SEND).apply {
      type = "text/plain"
      putExtra(Intent.EXTRA_TEXT, text)
    }
  context.startActivity(Intent.createChooser(intent, "Share Verse"))
}
