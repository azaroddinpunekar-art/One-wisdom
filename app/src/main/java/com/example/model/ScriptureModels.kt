package com.example.model

enum class AppLanguage(val label: String) {
  ENGLISH("English"),
  HINDI("हिन्दी"),
}

enum class ScriptureSource(val labelEn: String, val labelHi: String) {
  QURAN("The Noble Quran", "क़ुरआन मजीद"),
  BHAGAVAD_GITA("Bhagavad Gita", "श्रीमद्भगवद्गीता"),
}

enum class LifeTopic(val labelEn: String, val labelHi: String) {
  PEACE("Peace & Calm", "शांति और सुकून"),
  PATIENCE("Patience & Hope", "धैर्य और आशा"),
  DUTY("Purpose & Duty", "कर्म और कर्तव्य"),
  COMPASSION("Compassion", "करुणा और सेवा"),
  TRUTH("Truth & Justice", "सत्य और न्याय"),
  FORGIVENESS("Forgiveness", "क्षमा और सहिष्णुता"),
  GRATITUDE("Gratitude", "कृतज्ञता"),
  GRIEF("Grief & Healing", "शोक और संबल"),
  HUMILITY("Humility", "विनम्रता"),
}

data class ScriptureVerse(
  val id: String,
  val source: ScriptureSource,
  val referenceEn: String,
  val referenceHi: String,
  val topic: LifeTopic,
  val originalText: String,
  val transcript: String,
  val englishTranslation: String,
  val hindiTranslation: String,
  val dailyApplicationEn: String,
  val dailyApplicationHi: String,
) {
  fun reference(lang: AppLanguage): String =
    if (lang == AppLanguage.HINDI) referenceHi else referenceEn

  fun dailyApplication(lang: AppLanguage): String =
    if (lang == AppLanguage.HINDI) dailyApplicationHi else dailyApplicationEn
}

data class ScriptureSimilarity(
  val id: String,
  val titleEn: String,
  val titleHi: String,
  val humanityImpactEn: String,
  val humanityImpactHi: String,
  val quranVerse: ScriptureVerse,
  val gitaVerse: ScriptureVerse,
  val sharedTakeawayEn: String,
  val sharedTakeawayHi: String,
)

data class GuidanceSolution(
  val id: String,
  val question: String,
  val topicTitleEn: String,
  val topicTitleHi: String,
  val isSampleOfflineResponse: Boolean = true,
  val practicalAdviceEn: String,
  val practicalAdviceHi: String,
  val quranPerspectiveEn: String,
  val quranPerspectiveHi: String,
  val quranVerse: ScriptureVerse,
  val gitaPerspectiveEn: String,
  val gitaPerspectiveHi: String,
  val gitaVerse: ScriptureVerse,
  val humanityBridgeEn: String,
  val humanityBridgeHi: String,
  val actionStepsEn: List<String>,
  val actionStepsHi: List<String>,
)

data class SavedReflection(
  val id: String,
  val question: String,
  val topicTitleEn: String,
  val topicTitleHi: String,
  val quranRef: String,
  val gitaRef: String,
  val takeawayEn: String,
  val takeawayHi: String,
  val timestampMillis: Long,
)
