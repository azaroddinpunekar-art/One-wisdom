package com.example

import com.example.data.ScriptureCatalog
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {
  @Test
  fun addition_isCorrect() {
    assertEquals(4, 2 + 2)
  }

  @Test
  fun scriptureCatalogAndSimilaritiesAreCompleteInEnglishAndHindi() {
    assertTrue(ScriptureCatalog.quranVerses.isNotEmpty())
    assertTrue(ScriptureCatalog.gitaVerses.isNotEmpty())
    ScriptureCatalog.allVerses.forEach { verse ->
      assertTrue(verse.originalText.isNotBlank())
      assertTrue(verse.transcript.isNotBlank())
      assertTrue(verse.englishTranslation.isNotBlank())
      assertTrue(verse.hindiTranslation.isNotBlank())
      assertTrue(verse.dailyApplicationEn.isNotBlank())
      assertTrue(verse.dailyApplicationHi.isNotBlank())
    }
    assertTrue(ScriptureCatalog.similarities.isNotEmpty())
    ScriptureCatalog.similarities.forEach { sim ->
      assertTrue(sim.humanityImpactEn.isNotBlank())
      assertTrue(sim.humanityImpactHi.isNotBlank())
      assertTrue(sim.sharedTakeawayEn.isNotBlank())
      assertTrue(sim.sharedTakeawayHi.isNotBlank())
    }
  }
}
