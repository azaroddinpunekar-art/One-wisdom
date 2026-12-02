package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.Send
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.BookmarkAdd
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.Clear
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Refresh
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.AppLanguage
import com.example.model.GuidanceSolution
import com.example.ui.GuidanceUiState
import com.example.ui.components.ScriptureVerseCard
import com.example.ui.components.shareVerseText

private data class QuickSituation(val labelEn: String, val labelHi: String, val promptEn: String, val promptHi: String)

private val quickSituations =
  listOf(
    QuickSituation(
      "Anxiety & Stress",
      "चिंता और तनाव",
      "I feel anxious and overwhelmed about my future. How can I find peace?",
      "मैं अपने भविष्य को लेकर बहुत चिंतित और तनाव में हूँ। मुझे शांति कैसे मिल सकती है?",
    ),
    QuickSituation(
      "Anger & Conflict",
      "क्रोध और विवाद",
      "Someone hurt me with harsh words. How should I control anger and respond?",
      "किसी के कठोर शब्दों से मुझे बहुत क्रोध और दुख हुआ है। मुझे कैसी प्रतिक्रिया देनी चाहिए?",
    ),
    QuickSituation(
      "Work & Fear of Failure",
      "कार्य और असफलता का डर",
      "I am working hard but afraid of failing. What do the scriptures say about duty?",
      "मैं कड़ी मेहनत कर रहा हूँ पर असफलता से डर लगता है। कर्तव्य पर ग्रंथ क्या कहते हैं?",
    ),
    QuickSituation(
      "Grief & Loss",
      "शोक और दुख",
      "I am going through heavy grief and loss. How do I find strength?",
      "मैं गहरे शोक और दुख से गुजर रहा हूँ। मुझे संबल और शक्ति कैसे मिले?",
    ),
    QuickSituation(
      "Honesty & Ethics",
      "सत्य और ईमानदारी",
      "I face pressure to lie for quick gain at work. What is the right path?",
      "काम पर लाभ के लिए झूठ बोलने का दबाव है। सही और नैतिक मार्ग क्या है?",
    ),
    QuickSituation(
      "Ego & Comparison",
      "अहंकार और तुलना",
      "I keep comparing myself to others and feeling proud or jealous.",
      "मैं खुद की दूसरों से तुलना करता रहता हूँ और ईर्ष्या या घमंड महसूस करता हूँ।",
    ),
  )

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun GuidanceScreen(
  language: AppLanguage,
  questionInput: String,
  guidanceState: GuidanceUiState,
  bookmarkedVerseIds: Set<String>,
  onQuestionChange: (String) -> Unit,
  onAskQuestion: (String?) -> Unit,
  onClearGuidance: () -> Unit,
  onToggleVerseBookmark: (String) -> Unit,
  onSaveReflection: (GuidanceSolution) -> Unit,
  modifier: Modifier = Modifier,
) {
  val context = LocalContext.current
  val keyboardController = LocalSoftwareKeyboardController.current
  var reflectionSavedId by remember(guidanceState) { mutableStateOf<String?>(null) }

  if (guidanceState is GuidanceUiState.Success || guidanceState is GuidanceUiState.Error) {
    BackHandler { onClearGuidance() }
  }

  LazyColumn(
    modifier = modifier.fillMaxSize(),
    contentPadding = PaddingValues(16.dp),
    verticalArrangement = Arrangement.spacedBy(16.dp),
  ) {
    // Editorial Hero Sanctuary Card
    item {
      Box(
        modifier =
          Modifier.fillMaxWidth()
            .height(176.dp)
            .clip(MaterialTheme.shapes.large)
      ) {
        Image(
          painter = painterResource(id = R.drawable.img_hero_sanctuary),
          contentDescription =
            if (language == AppLanguage.HINDI) "शांतिपूर्ण आध्यात्मिक सवेरा चित्र"
            else "Serene sanctuary dawn illustration",
          contentScale = ContentScale.Crop,
          modifier = Modifier.fillMaxSize(),
        )
        Box(
          modifier =
            Modifier.fillMaxSize()
              .background(
                Brush.verticalGradient(
                  colors = listOf(Color.Black.copy(alpha = 0.15f), Color.Black.copy(alpha = 0.72f))
                )
              )
        )
        Column(
          modifier = Modifier.align(Alignment.BottomStart).padding(16.dp),
          verticalArrangement = Arrangement.spacedBy(4.dp),
        ) {
          Text(
            text =
              if (language == AppLanguage.HINDI) "क़ुरआन और गीता से जीवन मार्गदर्शन"
              else "Daily Guidance from Quran & Gita",
            style = MaterialTheme.typography.headlineSmall,
            color = Color.White,
            fontWeight = FontWeight.SemiBold,
          )
          Text(
            text =
              if (language == AppLanguage.HINDI) {
                "जीवन के किसी भी प्रश्न का समाधान मूल पाठ, उच्चारण, अंग्रेज़ी व हिन्दी अनुवाद के साथ"
              } else {
                "Ask any life situation and reflect through original texts, transcripts, English & Hindi."
              },
            style = MaterialTheme.typography.bodySmall,
            color = Color.White.copy(alpha = 0.9f),
          )
        }
      }
    }

    // Question Input Card
    item {
      Card(
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth(),
      ) {
        Column(
          modifier = Modifier.padding(16.dp),
          verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
          Text(
            text =
              if (language == AppLanguage.HINDI) "अपनी स्थिति या प्रश्न लिखें"
              else "Share Your Question or Daily Situation",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface,
          )

          OutlinedTextField(
            value = questionInput,
            onValueChange = onQuestionChange,
            placeholder = {
              Text(
                text =
                  if (language == AppLanguage.HINDI) {
                    "उदाहरण: क्रोध या तनाव आने पर मन को शांत कैसे रखें?"
                  } else {
                    "e.g., How do I stay calm when treated unfairly at work?"
                  }
              )
            },
            minLines = 2,
            maxLines = 4,
            trailingIcon = {
              if (questionInput.isNotEmpty()) {
                IconButton(
                  onClick = { onQuestionChange("") },
                  modifier = Modifier.minimumInteractiveComponentSize().testTag("clear_question_button"),
                ) {
                  Icon(
                    imageVector = Icons.Outlined.Clear,
                    contentDescription = if (language == AppLanguage.HINDI) "साफ़ करें" else "Clear input",
                  )
                }
              }
            },
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Send),
            keyboardActions =
              KeyboardActions(
                onSend = {
                  keyboardController?.hide()
                  onAskQuestion(null)
                }
              ),
            shape = MaterialTheme.shapes.medium,
            modifier = Modifier.fillMaxWidth().testTag("question_input_field"),
          )

          Button(
            onClick = {
              keyboardController?.hide()
              onAskQuestion(null)
            },
            enabled = questionInput.isNotBlank() && guidanceState !is GuidanceUiState.Loading,
            shape = MaterialTheme.shapes.medium,
            modifier = Modifier.fillMaxWidth().minimumInteractiveComponentSize().testTag("get_guidance_button"),
          ) {
            Icon(
              imageVector = Icons.AutoMirrored.Outlined.Send,
              contentDescription = null,
              modifier = Modifier.size(18.dp),
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
              text =
                if (language == AppLanguage.HINDI) "शास्त्रों से समाधान देखें"
                else "Seek Scriptural Solution",
              style = MaterialTheme.typography.labelLarge,
            )
          }

          // Quick situations
          Text(
            text =
              if (language == AppLanguage.HINDI) "त्वरित जीवन विषय चुनें:"
              else "Or explore a common daily situation:",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
          FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp),
          ) {
            quickSituations.forEachIndexed { idx, item ->
              AssistChip(
                onClick = {
                  keyboardController?.hide()
                  val prompt =
                    if (language == AppLanguage.HINDI) item.promptHi else item.promptEn
                  onAskQuestion(prompt)
                },
                label = {
                  Text(if (language == AppLanguage.HINDI) item.labelHi else item.labelEn)
                },
                modifier = Modifier.testTag("quick_situation_chip_$idx"),
              )
            }
          }
        }
      }
    }

    // Loading / Error / Success Solution
    when (guidanceState) {
      GuidanceUiState.Idle -> {
        item {
          Card(
            shape = MaterialTheme.shapes.large,
            colors =
              CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f)
              ),
            modifier = Modifier.fillMaxWidth(),
          ) {
            Column(
              modifier = Modifier.padding(20.dp),
              horizontalAlignment = Alignment.CenterHorizontally,
              verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
              Icon(
                imageVector = Icons.Outlined.AutoAwesome,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(28.dp),
              )
              Text(
                text =
                  if (language == AppLanguage.HINDI) {
                    "हर उत्तर में आपको क़ुरआन (अरबी + लिप्यंतरण) और भगवद्गीता (संस्कृत + लिप्यंतरण) के साथ अंग्रेज़ी व हिन्दी अनुवाद और मानवता-सेतु मिलेगा।"
                  } else {
                    "Every solution pairs Quranic & Bhagavad Gita wisdom with original script, transcript, English & Hindi translations, and practical steps."
                  },
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
            }
          }
        }
      }

      GuidanceUiState.Loading -> {
        item {
          Box(
            modifier = Modifier.fillMaxWidth().padding(vertical = 28.dp),
            contentAlignment = Alignment.Center,
          ) {
            Column(
              horizontalAlignment = Alignment.CenterHorizontally,
              verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
              CircularProgressIndicator()
              Text(
                text =
                  if (language == AppLanguage.HINDI) "शास्त्रों से मार्गदर्शन तैयार किया जा रहा है..."
                  else "Preparing scriptural wisdom...",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
            }
          }
        }
      }

      is GuidanceUiState.Error -> {
        item {
          Card(
            colors =
              CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer),
            modifier = Modifier.fillMaxWidth(),
          ) {
            Column(
              modifier = Modifier.padding(16.dp),
              verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
              Text(
                text = guidanceState.message,
                color = MaterialTheme.colorScheme.onErrorContainer,
                style = MaterialTheme.typography.bodyMedium,
              )
              OutlinedButton(onClick = onClearGuidance) {
                Text(if (language == AppLanguage.HINDI) "पुनः प्रयास करें" else "Try Again")
              }
            }
          }
        }
      }

      is GuidanceUiState.Success -> {
        val solution = guidanceState.solution
        val isSaved = reflectionSavedId == solution.id

        item {
          Column(
            modifier = Modifier.fillMaxWidth().testTag("guidance_solution_section"),
            verticalArrangement = Arrangement.spacedBy(14.dp),
          ) {
            // Sample label + Title + Save action
            Card(
              shape = MaterialTheme.shapes.large,
              colors =
                CardDefaults.cardColors(
                  containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f)
                ),
              border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.3f)),
            ) {
              Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
              ) {
                Surface(
                  shape = RoundedCornerShape(8.dp),
                  color =
                    if (solution.isSampleOfflineResponse) MaterialTheme.colorScheme.tertiaryContainer
                    else MaterialTheme.colorScheme.primaryContainer,
                  contentColor =
                    if (solution.isSampleOfflineResponse) MaterialTheme.colorScheme.onTertiaryContainer
                    else MaterialTheme.colorScheme.onPrimaryContainer,
                ) {
                  Text(
                    text =
                      if (solution.isSampleOfflineResponse) {
                        if (language == AppLanguage.HINDI) "नमूना ऑफ़लाइन मार्गदर्शन"
                        else "SAMPLE OFFLINE RESPONSE"
                      } else {
                        if (language == AppLanguage.HINDI) "क़ुरआन और भगवद्गीता • जीवंत मार्गदर्शन"
                        else "QURAN & BHAGAVAD GITA • LIVE GUIDANCE"
                      },
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                  )
                }

                Text(
                  text =
                    if (language == AppLanguage.HINDI) solution.topicTitleHi
                    else solution.topicTitleEn,
                  style = MaterialTheme.typography.headlineSmall,
                  color = MaterialTheme.colorScheme.onSurface,
                )

                Text(
                  text =
                    if (language == AppLanguage.HINDI) solution.practicalAdviceHi
                    else solution.practicalAdviceEn,
                  style = MaterialTheme.typography.bodyLarge,
                  color = MaterialTheme.colorScheme.onSurface,
                )

                Row(
                  modifier = Modifier.fillMaxWidth(),
                  horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                  Button(
                    onClick = {
                      onSaveReflection(solution)
                      reflectionSavedId = solution.id
                    },
                    enabled = !isSaved,
                    colors =
                      ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary
                      ),
                    modifier = Modifier.weight(1f).minimumInteractiveComponentSize().testTag("save_reflection_button"),
                  ) {
                    Icon(
                      imageVector =
                        if (isSaved) Icons.Outlined.CheckCircle else Icons.Outlined.BookmarkAdd,
                      contentDescription = null,
                      modifier = Modifier.size(18.dp),
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                      text =
                        if (isSaved) {
                          if (language == AppLanguage.HINDI) "सहेजा गया" else "Saved"
                        } else {
                          if (language == AppLanguage.HINDI) "सहेजें" else "Save Reflection"
                        }
                    )
                  }
                  OutlinedButton(
                    onClick = onClearGuidance,
                    modifier = Modifier.minimumInteractiveComponentSize().testTag("reset_guidance_button"),
                  ) {
                    Icon(
                      imageVector = Icons.Outlined.Refresh,
                      contentDescription = null,
                      modifier = Modifier.size(18.dp),
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(if (language == AppLanguage.HINDI) "नया प्रश्न" else "New")
                  }
                }
              }
            }

            // Quran Viewpoint + Full Bilingual Verse Card
            Text(
              text =
                if (language == AppLanguage.HINDI) "क़ुरआन का दृष्टिकोण"
                else "Perspective of the Noble Quran",
              style = MaterialTheme.typography.titleLarge,
              color = MaterialTheme.colorScheme.primary,
            )
            Text(
              text =
                if (language == AppLanguage.HINDI) solution.quranPerspectiveHi
                else solution.quranPerspectiveEn,
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onSurface,
            )
            ScriptureVerseCard(
              verse = solution.quranVerse,
              language = language,
              isBookmarked = solution.quranVerse.id in bookmarkedVerseIds,
              onToggleBookmark = { onToggleVerseBookmark(solution.quranVerse.id) },
              onShare = { shareVerseText(context, solution.quranVerse) },
              initiallyExpandedApplication = true,
            )

            // Bhagavad Gita Viewpoint + Full Bilingual Verse Card
            Text(
              text =
                if (language == AppLanguage.HINDI) "श्रीमद्भगवद्गीता का दृष्टिकोण"
                else "Perspective of the Bhagavad Gita",
              style = MaterialTheme.typography.titleLarge,
              color = MaterialTheme.colorScheme.secondary,
            )
            Text(
              text =
                if (language == AppLanguage.HINDI) solution.gitaPerspectiveHi
                else solution.gitaPerspectiveEn,
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onSurface,
            )
            ScriptureVerseCard(
              verse = solution.gitaVerse,
              language = language,
              isBookmarked = solution.gitaVerse.id in bookmarkedVerseIds,
              onToggleBookmark = { onToggleVerseBookmark(solution.gitaVerse.id) },
              onShare = { shareVerseText(context, solution.gitaVerse) },
              initiallyExpandedApplication = true,
            )

            // Shared Humanitarian Bridge + Practical Action Steps
            Card(
              shape = MaterialTheme.shapes.large,
              colors =
                CardDefaults.cardColors(
                  containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.45f)
                ),
              border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.35f)),
            ) {
              Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
              ) {
                Row(
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                  Icon(
                    imageVector = Icons.Outlined.FavoriteBorder,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.secondary,
                  )
                  Text(
                    text =
                      if (language == AppLanguage.HINDI) "मानवता के लिए साझा संदेश"
                      else "Shared Bridge for Humanity",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.secondary,
                  )
                }
                Text(
                  text =
                    if (language == AppLanguage.HINDI) solution.humanityBridgeHi
                    else solution.humanityBridgeEn,
                  style = MaterialTheme.typography.bodyMedium,
                )

                Text(
                  text =
                    if (language == AppLanguage.HINDI) "आज के 3 व्यावहारिक कदम:"
                    else "3 Practical Steps for Today:",
                  style = MaterialTheme.typography.labelLarge,
                  color = MaterialTheme.colorScheme.onSurface,
                )
                val steps =
                  if (language == AppLanguage.HINDI) solution.actionStepsHi
                  else solution.actionStepsEn
                steps.forEachIndexed { index, step ->
                  Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.Top,
                  ) {
                    Text(
                      text = "${index + 1}.",
                      style = MaterialTheme.typography.labelLarge,
                      color = MaterialTheme.colorScheme.secondary,
                    )
                    Text(
                      text = step,
                      style = MaterialTheme.typography.bodyMedium,
                    )
                  }
                }
              }
            }
          }
        }
      }
    }

    item { Spacer(modifier = Modifier.height(16.dp)) }
  }
}
