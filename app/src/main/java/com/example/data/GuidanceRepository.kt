package com.example.data

import android.content.Context
import android.util.Log
import com.example.ensureFirebaseInitialized
import com.example.model.GuidanceSolution
import com.example.model.LifeTopic
import com.example.model.ScriptureSource
import com.example.model.ScriptureVerse
import com.google.firebase.Firebase
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.Schema
import com.google.firebase.ai.type.content
import com.google.firebase.ai.type.generationConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.withTimeout
import org.json.JSONObject

private const val TAG = "FirebaseGuidanceRepo"

/**
 * Abstraction for generating daily-life solutions from the Quran and Bhagavad Gita.
 */
interface GuidanceRepository {
  suspend fun generateDailyGuidance(question: String): GuidanceSolution
}

/**
 * Live Gemini implementation powered by Firebase AI Logic (`gemini-3.8-flash`)
 * using structured JSON output (`responseSchema`).
 */
class FirebaseAiGuidanceRepository(private val appContext: Context? = null) : GuidanceRepository {

  private val guidanceSchema =
    Schema.obj(
      properties =
        mapOf(
          "topic" to
            Schema.enumeration(
              values = LifeTopic.entries.map { it.name },
              description = "Closest matching life topic category",
            ),
          "topicTitleEn" to
            Schema.string(description = "Concise title summarizing the guidance in English"),
          "topicTitleHi" to
            Schema.string(description = "Concise title summarizing the guidance in Hindi"),
          "practicalAdviceEn" to
            Schema.string(
              description = "Compassionate, practical daily-life counsel in English (2-3 sentences)"
            ),
          "practicalAdviceHi" to
            Schema.string(
              description = "Compassionate, practical daily-life counsel in Hindi (2-3 sentences)"
            ),
          "quranPerspectiveEn" to
            Schema.string(
              description = "How the Noble Quran addresses this situation in English (2 sentences)"
            ),
          "quranPerspectiveHi" to
            Schema.string(
              description = "How the Noble Quran addresses this situation in Hindi (2 sentences)"
            ),
          "quranReferenceEn" to
            Schema.string(description = "Surah name and verse number in English, e.g. Surah Ar-Ra'd 13:28"),
          "quranReferenceHi" to
            Schema.string(description = "Surah name and verse number in Hindi, e.g. सूरह अर-रअद 13:28"),
          "quranOriginalArabic" to
            Schema.string(description = "Authentic original Arabic text of the Quranic verse"),
          "quranTranscript" to
            Schema.string(description = "Clear Romanized pronunciation transcript of the Arabic verse"),
          "quranEnglish" to
            Schema.string(description = "Accurate English translation of the Quranic verse"),
          "quranHindi" to
            Schema.string(description = "Accurate Hindi (Devanagari) translation of the Quranic verse"),
          "quranDailyApplicationEn" to
            Schema.string(description = "Practical daily application of the Quranic verse in English"),
          "quranDailyApplicationHi" to
            Schema.string(description = "Practical daily application of the Quranic verse in Hindi"),
          "gitaPerspectiveEn" to
            Schema.string(
              description = "How the Bhagavad Gita addresses this situation in English (2 sentences)"
            ),
          "gitaPerspectiveHi" to
            Schema.string(
              description = "How the Bhagavad Gita addresses this situation in Hindi (2 sentences)"
            ),
          "gitaReferenceEn" to
            Schema.string(description = "Chapter and verse in English, e.g. Bhagavad Gita 2.47"),
          "gitaReferenceHi" to
            Schema.string(description = "Chapter and verse in Hindi, e.g. श्रीमद्भगवद्गीता 2.47"),
          "gitaOriginalSanskrit" to
            Schema.string(description = "Authentic original Devanagari Sanskrit text of the shloka"),
          "gitaTranscript" to
            Schema.string(description = "Clear Romanized pronunciation transcript of the Sanskrit shloka"),
          "gitaEnglish" to
            Schema.string(description = "Accurate English translation of the Bhagavad Gita shloka"),
          "gitaHindi" to
            Schema.string(description = "Accurate Hindi (Devanagari) translation of the shloka"),
          "gitaDailyApplicationEn" to
            Schema.string(description = "Practical daily application of the Bhagavad Gita shloka in English"),
          "gitaDailyApplicationHi" to
            Schema.string(description = "Practical daily application of the Bhagavad Gita shloka in Hindi"),
          "humanityBridgeEn" to
            Schema.string(
              description =
                "Shared ethical similarity between both scriptures helpful for humanity in English"
            ),
          "humanityBridgeHi" to
            Schema.string(
              description =
                "Shared ethical similarity between both scriptures helpful for humanity in Hindi"
            ),
          "actionStepsEn" to
            Schema.array(
              items = Schema.string(),
              description = "Exactly 3 concrete daily-life action steps in English",
            ),
          "actionStepsHi" to
            Schema.array(
              items = Schema.string(),
              description = "Exactly 3 concrete daily-life action steps in Hindi",
            ),
        )
    )

  private val model by lazy {
    appContext?.let { ensureFirebaseInitialized(it) }
    Firebase.ai.generativeModel(
      modelName = "gemini-3.8-flash",
      generationConfig =
        generationConfig {
          responseMimeType = "application/json"
          responseSchema = guidanceSchema
          temperature = 0.5f
        },
      systemInstruction =
        content {
          text(
            "You are a respectful, scholarly interfaith counselor knowledgeable in both the Noble Quran " +
              "and the Bhagavad Gita. For any daily-life question or situation (asked in English, Hindi, " +
              "or Hinglish), provide compassionate, practical guidance grounded in one authentic Quranic " +
              "verse and one authentic Bhagavad Gita shloka. Always include accurate original Arabic " +
              "and Devanagari Sanskrit text, clear Romanized transcripts, natural English and Hindi " +
              "translations, and a unifying humanitarian takeaway."
          )
        },
    )
  }

  override suspend fun generateDailyGuidance(question: String): GuidanceSolution {
    appContext?.let { ensureFirebaseInitialized(it) }
    val cleanQuestion = question.trim()
    val prompt =
      """
      Daily-life question or situation: "$cleanQuestion"

      Respond with structured JSON providing:
      - Practical daily-life guidance in both English and Hindi
      - One highly relevant authentic Quranic verse (original Arabic, Romanized transcript, English translation, Hindi translation, and daily application)
      - One highly relevant authentic Bhagavad Gita shloka (original Devanagari Sanskrit, Romanized transcript, English translation, Hindi translation, and daily application)
      - The shared humanitarian similarity between these two teachings and 3 practical steps for today in both English and Hindi.
      """.trimIndent()

    val response =
      try {
        withTimeout(60_000L) { model.generateContent(prompt) }
      } catch (e: TimeoutCancellationException) {
        Log.e(TAG, "Gemini guidance generation timed out", e)
        throw IllegalStateException("Guidance request timed out after 60 seconds. Please try again.", e)
      } catch (e: CancellationException) {
        throw e
      } catch (e: Exception) {
        Log.e(TAG, "Firebase AI guidance generation failed", e)
        throw e
      }

    val jsonText =
      response.text ?: throw IllegalStateException("Model returned an empty response.")

    val json = JSONObject(jsonText)
    val topicName = json.optString("topic", LifeTopic.PEACE.name)
    val topic = LifeTopic.entries.firstOrNull { it.name == topicName } ?: LifeTopic.PEACE
    val timestamp = System.currentTimeMillis()

    val quranVerse =
      ScriptureVerse(
        id = "ai_q_$timestamp",
        source = ScriptureSource.QURAN,
        referenceEn = json.getString("quranReferenceEn"),
        referenceHi = json.getString("quranReferenceHi"),
        topic = topic,
        originalText = json.getString("quranOriginalArabic"),
        transcript = json.getString("quranTranscript"),
        englishTranslation = json.getString("quranEnglish"),
        hindiTranslation = json.getString("quranHindi"),
        dailyApplicationEn = json.getString("quranDailyApplicationEn"),
        dailyApplicationHi = json.getString("quranDailyApplicationHi"),
      )

    val gitaVerse =
      ScriptureVerse(
        id = "ai_g_$timestamp",
        source = ScriptureSource.BHAGAVAD_GITA,
        referenceEn = json.getString("gitaReferenceEn"),
        referenceHi = json.getString("gitaReferenceHi"),
        topic = topic,
        originalText = json.getString("gitaOriginalSanskrit"),
        transcript = json.getString("gitaTranscript"),
        englishTranslation = json.getString("gitaEnglish"),
        hindiTranslation = json.getString("gitaHindi"),
        dailyApplicationEn = json.getString("gitaDailyApplicationEn"),
        dailyApplicationHi = json.getString("gitaDailyApplicationHi"),
      )

    val stepsEnArray = json.getJSONArray("actionStepsEn")
    val stepsEn = (0 until stepsEnArray.length()).map { stepsEnArray.getString(it) }

    val stepsHiArray = json.getJSONArray("actionStepsHi")
    val stepsHi = (0 until stepsHiArray.length()).map { stepsHiArray.getString(it) }

    return GuidanceSolution(
      id = "ai_$timestamp",
      question = cleanQuestion,
      topicTitleEn = json.getString("topicTitleEn"),
      topicTitleHi = json.getString("topicTitleHi"),
      isSampleOfflineResponse = false,
      practicalAdviceEn = json.getString("practicalAdviceEn"),
      practicalAdviceHi = json.getString("practicalAdviceHi"),
      quranPerspectiveEn = json.getString("quranPerspectiveEn"),
      quranPerspectiveHi = json.getString("quranPerspectiveHi"),
      quranVerse = quranVerse,
      gitaPerspectiveEn = json.getString("gitaPerspectiveEn"),
      gitaPerspectiveHi = json.getString("gitaPerspectiveHi"),
      gitaVerse = gitaVerse,
      humanityBridgeEn = json.getString("humanityBridgeEn"),
      humanityBridgeHi = json.getString("humanityBridgeHi"),
      actionStepsEn = stepsEn,
      actionStepsHi = stepsHi,
    )
  }
}
