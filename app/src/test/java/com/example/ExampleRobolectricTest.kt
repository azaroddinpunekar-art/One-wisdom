package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.google.firebase.FirebaseApp
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

  @Test
  fun `read string from context`() {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val appName = context.getString(R.string.app_name)
    assertEquals("Sacred Wisdom", appName)
  }

  @Test
  fun `default firebase app initializes cleanly without duplicates`() {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val apps = FirebaseApp.getApps(context)
    assertTrue("Expected default FirebaseApp to be initialized", apps.isNotEmpty())
    val ensured = ensureFirebaseInitialized(context)
    assertNotNull(ensured)
    assertEquals(1, FirebaseApp.getApps(context).size)
  }
}
